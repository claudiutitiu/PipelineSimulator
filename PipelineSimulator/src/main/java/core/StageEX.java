package core;

import hardware.ID_EX_Register;
import hardware.EX_MEM_Register;
import hardware.ControlSignals;
import core.ALU;

public class StageEX {

    private final ALU alu;
    private final ALUControl aluControl;

    public StageEX(ALU alu) {
        this.alu = alu;
        this.aluControl = new ALUControl();
    }

    public void process(ID_EX_Register idex, EX_MEM_Register exmem) {
        ControlSignals signals = idex.getReadControl();
        int operandA = idex.getReadReadData1();
        int operandB_rt = idex.getReadReadData2();
        int signExtImm = idex.getReadSignExtendedImmediate();
        int rtNum = idex.getReadRtRegisterNum();
        int rdNum = idex.getReadRdRegisterNum();

        int aluOperandB;
        if (signals.ALUSrc) {
            aluOperandB = signExtImm;
        } else {
            aluOperandB = operandB_rt;
        }

        int aluFunction = aluControl.getALUFunction(signals.ALUOp, idex.getReadInstruction());
        int aluResult = alu.execute(operandA, aluOperandB, aluFunction);

        int destinationRegister;
        if (signals.RegDst) {
            destinationRegister = rdNum;
        } else {
            destinationRegister = rtNum;
        }

        exmem.setWriteControl(signals);
        exmem.setWriteALUResult(aluResult);
        exmem.setWriteWriteDataToMemory(operandB_rt);
        exmem.setWriteDestinationRegister(destinationRegister);

        exmem.setWriteInstruction(idex.getReadInstruction());

    }
}
