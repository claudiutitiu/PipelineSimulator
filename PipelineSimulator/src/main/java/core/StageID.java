package core;

import hardware.ControlSignals;
import hardware.ID_EX_Register;
import hardware.IF_ID_Register;
import hardware.RegisterFile;
import instructions.Instruction;
import instructions.ITypeInstruction;
import instructions.RTypeInstruction;
import hazards.HazardDetectionUnit;

public class StageID {
    private final ControlUnit controlUnit;
    private final RegisterFile regFile;
    private final HazardDetectionUnit hazardDetectionUnit;

    public StageID(ControlUnit controlUnit, RegisterFile regFile, HazardDetectionUnit hazardDetectionUnit) {
        this.controlUnit = controlUnit;
        this.regFile = regFile;
        this.hazardDetectionUnit = hazardDetectionUnit;
    }

    public void process(IF_ID_Register ifid, ID_EX_Register idex) {

        Instruction instr = ifid.getReadInstruction();
        int pcPlus4 = ifid.getReadPCPlus4();

        if (instr == null) {
            idex.setWriteControl(new ControlSignals());
            idex.setWriteInstruction(null);
            return;
        }

        boolean needsStall = hazardDetectionUnit.shouldStall(ifid, idex);

        if (needsStall) {
            idex.setWriteControl(new ControlSignals());

            idex.setWritePcPlus4(0);
            idex.setWriteReadData1(0);
            idex.setWriteReadData2(0);
            idex.setWriteSignExtendedImmediate(0);
            idex.setWriteRtRegisterNum(0);
            idex.setWriteRdRegisterNum(0);
            idex.setWriteInstruction(null);

            return;
        }

        ControlSignals signals = controlUnit.generateSignals(instr.getOpcode());

        int readData1 = regFile.readRegister(instr.getSourceRegister1());
        int readData2 = regFile.readRegister(instr.getSourceRegister2());

        int signExtImm = 0;
        int rtNum = 0;
        int rdNum = 0;

        if (instr instanceof ITypeInstruction iTypeInstr) {
            signExtImm = iTypeInstr.getSignExtendedImmediate();
            rtNum = iTypeInstr.getDestinationRegister();
        } else if (instr instanceof RTypeInstruction rTypeInstr) {
            rtNum = rTypeInstr.getSourceRegister2();
            rdNum = rTypeInstr.getDestinationRegister();
        }
        idex.setWriteControl(signals);

        idex.setWritePcPlus4(pcPlus4);
        idex.setWriteReadData1(readData1);
        idex.setWriteReadData2(readData2);

        idex.setWriteSignExtendedImmediate(signExtImm);

        idex.setWriteRtRegisterNum(rtNum);
        idex.setWriteRdRegisterNum(rdNum);

        idex.setWriteInstruction(instr);
    }

    public void injectStallBubble(ID_EX_Register idex) {
        idex.setWriteControl(new ControlSignals());

        idex.setWritePcPlus4(0);
        idex.setWriteReadData1(0);
        idex.setWriteReadData2(0);
        idex.setWriteSignExtendedImmediate(0);
        idex.setWriteRtRegisterNum(0);
        idex.setWriteRdRegisterNum(0);
        idex.setWriteInstruction(null);
    }
}