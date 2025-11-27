package core;

import hardware.ControlSignals;
import hardware.Memory;
import hardware.PC;
import hardware.RegisterFile;
import instructions.ITypeInstruction;
import instructions.Instruction;
import instructions.JTypeInstruction;

public class SingleCycle {
    private final Simulator simulator;
    private final RegisterFile regFile;
    private final Memory memory;
    private final ALU alu;
    private final PC pc;
    private final ControlUnit controlUnit;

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
        int nextPC = currentPC + 4;

        // IF
        int rawInstruction = memory.readWord(currentPC);

        // ID
        Instruction instr = Instruction.createInstruction(rawInstruction);
        ControlSignals signals = controlUnit.generateSignals(instr.getOpcode());

        int readData1 = regFile.readRegister(instr.getSourceRegister1());
        int readData2 = regFile.readRegister(instr.getSourceRegister2());

        int signExtImm = 0;
        if (instr instanceof ITypeInstruction iTypeInstr) {
            signExtImm = iTypeInstr.getSignExtendedImmediate();
        }

        // EX
        int aluOperandB;
        if (signals.ALUSrc) {
            aluOperandB = instr.getSignExtendedImmediate();
        } else {
            aluOperandB = readData2;
        }

        int aluResult = alu.execute(readData1, aluOperandB, instr.getALUFunction());
        boolean zeroFlag = alu.isZero();

        if (signals.Jump) {
            if (instr instanceof JTypeInstruction jTypeInstr) {
                nextPC = jTypeInstr.getJumpTargetAddress(currentPC);
            }
        }

        if (signals.Branch) {
            boolean branchTaken = false;
            if (signals.ALUOp == 0b01) {
                if (zeroFlag && instr.getName().equals("beq")) {
                    branchTaken = true;
                } else if (!zeroFlag && instr.getName().equals("bne")) {
                    branchTaken = true;
                }
            }

            if (branchTaken) {
                nextPC = currentPC + 4 + (signExtImm << 2);
            }
        }
        pc.setAddress(nextPC);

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
