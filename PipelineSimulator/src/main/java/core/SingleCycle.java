package core;

import hardware.ControlSignals;
import hardware.Memory;
import hardware.PC;
import hardware.RegisterFile;
import instructions.Instruction;

public class SingleCycle {
    private final Simulator simulator;
    private final RegisterFile regFile;
    private final Memory memory;
    private final ALU alu;
    private final PC pc;
    private final ControllUnit controlUnit;

    public SingleCycle(Simulator simulator) {
        this.simulator = simulator;

        this.regFile = simulator.getRegisterFile();
        this.memory = simulator.getMemory();
        this.alu = simulator.getALU();
        this.pc = simulator.getPC();
        this.controlUnit = simulator.getControlUnit();
    }

    public void executeInstruction() {
        int currentPC = pc.getCurrentAddress();

        // IF
        int rawInstruction = memory.readWord(currentPC);

        // ID
        Instruction instr = Instruction.createInstruction(rawInstruction);
        instr.decode();

        ControlSignals signals = controlUnit.generateSignals(instr.getOpcode());

        int readData1 = regFile.readRegister(instr.getSourceRegister1());
        int readData2 = regFile.readRegister(instr.getSourceRegister2());


        // EX
        int aluOperandB;
        if(signals.ALUSrc){
            aluOperandB = instr.getSignExtendedImmediate();
        }else {
            aluOperandB = readData2;
        }

        int aluResult = alu.execute(readData1, aluOperandB, instr.getALUFunction());
        boolean zeroFlag = alu.isZero();

        pc.incrementByFour();

        if (signals.Jump) {
            pc.setAddress(instr.getJumpTargetAddress(currentPC));
        }

        if (signals.Branch && ((signals.ALUOp == 0b01 && zeroFlag) || (signals.ALUOp == 0b01 && instr.getName().equals("bne") && !zeroFlag))) {
            pc.setAddress(currentPC + 4 + (instr.getSignExtendedImmediate() << 2));
        }


        // MEM
        int memData = 0;
        if (signals.MemRead) {
            memData = memory.readWord(aluResult);
        }
        if (signals.MemWrite) {
            memory.writeWord(aluResult, readData2);
        }

        // WB
        if (signals.RegWrite) {
            int writeData;
            if (signals.MemToReg) {
                writeData = memData;
            } else if (instr.getName().equals("jal")) {
                writeData = currentPC + 4;
            } else {
                writeData = aluResult;
            }

            regFile.writeRegister(instr.getDestinationRegister(), writeData);
        }

    }
}
