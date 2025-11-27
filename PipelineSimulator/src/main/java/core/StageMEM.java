package core;

import hardware.EX_MEM_Register;
import hardware.MEM_WB_Register;
import hardware.ControlSignals;
import hardware.Memory;

public class StageMEM {

    private final Memory memory;

    public StageMEM(Memory memory) {
        this.memory = memory;
    }

    public void process(EX_MEM_Register exmem, MEM_WB_Register memwb) {

        ControlSignals signals = exmem.getReadControl();
        int aluResult = exmem.getReadALUResult();
        int writeDataToMemory = exmem.getReadWriteDataToMemory();
        int destinationRegister = exmem.getReadDestinationRegister();

        int memData = 0;

        if (signals.MemWrite) {
            memory.writeWord(aluResult, writeDataToMemory);
        }

        if (signals.MemRead) {
            memData = memory.readWord(aluResult);
        }

        memwb.setWriteControl(signals);
        memwb.setWriteALUResult(aluResult);
        memwb.setWriteMemoryData(memData);
        memwb.setWriteDestinationRegister(destinationRegister);
        memwb.setWriteInstruction(exmem.getReadInstruction());
    }
}