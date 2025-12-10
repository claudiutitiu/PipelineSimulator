package core;

import hardware.ID_EX_Register;
import hardware.EX_MEM_Register;
import hardware.MEM_WB_Register;
import hardware.ControlSignals;
import core.ALU;
import hazards.ForwardingUnit;
import hazards.ForwardingSignals;

public class StageEX {

    private final ALU alu;
    private final ALUControl aluControl;

    private final ForwardingUnit forwardingUnit;
    private final EX_MEM_Register exmem;
    private final MEM_WB_Register memwb;

    public StageEX(ALU alu, EX_MEM_Register exmem, MEM_WB_Register memwb) {
        this.alu = alu;
        this.aluControl = new ALUControl();
        this.forwardingUnit = new ForwardingUnit();
        this.exmem = exmem;
        this.memwb = memwb;
    }

    public void process(ID_EX_Register idex, EX_MEM_Register exmem) {
        ControlSignals signals = idex.getReadControl();

        int operandA = idex.getReadReadData1();
        int operandB_rt = idex.getReadReadData2();

        int signExtImm = idex.getReadSignExtendedImmediate();
        int rtNum = idex.getReadRtRegisterNum();
        int rdNum = idex.getReadRdRegisterNum();

        ForwardingSignals fwdSignals = this.forwardingUnit.checkForwarding(idex, this.exmem, this.memwb);

        int aluOperandA;
        if (fwdSignals.getForwardA() == 1) {
            aluOperandA = this.exmem.getReadALUResult();
        } else if (fwdSignals.getForwardA() == 2) {
            boolean memWbMemToReg = this.memwb.getReadControl().MemToReg;

            if (memWbMemToReg) {
                aluOperandA = this.memwb.getReadMemoryData();
            } else {
                aluOperandA = this.memwb.getReadALUResult();
            }
        } else {
            aluOperandA = operandA;
        }

        int forwardedOperandB = operandB_rt;
        if (fwdSignals.getForwardB() == 1) {
            forwardedOperandB = this.exmem.getReadALUResult();
        } else if (fwdSignals.getForwardB() == 2) {
            boolean memWbMemToReg = this.memwb.getReadControl().MemToReg;

            if (memWbMemToReg) {
                forwardedOperandB = this.memwb.getReadMemoryData();
            } else {
                forwardedOperandB = this.memwb.getReadALUResult();
            }
        }

        int aluOperandB;
        if (signals.ALUSrc) {
            aluOperandB = signExtImm;
        } else {
            aluOperandB = forwardedOperandB;
        }

        int aluFunction = aluControl.getALUFunction(signals.ALUOp, idex.getReadInstruction());
        int aluResult = alu.execute(aluOperandA, aluOperandB, aluFunction);

        int destinationRegister;
        if (signals.RegDst) {
            destinationRegister = rdNum;
        } else {
            destinationRegister = rtNum;
        }

        int pcPlus4 = idex.getReadPcPlus4();
        int sgnExtImm = idex.getReadSignExtendedImmediate();

        int branchTargetAddress = pcPlus4 + (sgnExtImm << 2);

        boolean branchTaken = false;

        if (signals.Branch) {
            if (aluResult == 0) {
                branchTaken = true;
            }
        }

        exmem.setWriteControl(signals);
        exmem.setWriteALUResult(aluResult);
        exmem.setWriteWriteDataToMemory(forwardedOperandB);
        exmem.setWriteDestinationRegister(destinationRegister);
        exmem.setWriteInstruction(idex.getReadInstruction());

        exmem.setWriteBranchTaken(branchTaken);
        exmem.setWriteBranchTargetAddress(branchTargetAddress);

    }
}
