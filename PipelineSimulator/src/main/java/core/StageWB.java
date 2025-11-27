package core;

import hardware.MEM_WB_Register;
import hardware.ControlSignals;
import hardware.RegisterFile;

public class StageWB {

    private final RegisterFile regFile;

    public StageWB(RegisterFile regFile) {
        this.regFile = regFile;
    }

    public void process(MEM_WB_Register memwb) {
        ControlSignals signals = memwb.getReadControl();
        int aluResult = memwb.getReadALUResult();
        int memData = memwb.getReadMemoryData();
        int destinationRegister = memwb.getReadDestinationRegister();

        if (signals.RegWrite) {
            int writeData;

            if (signals.MemToReg) {
                writeData = memData;
            } else {
                writeData = aluResult;
            }

            regFile.writeRegister(destinationRegister, writeData);
        }
    }
}