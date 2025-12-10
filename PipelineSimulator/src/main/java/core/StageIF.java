package core;

import hardware.IF_ID_Register;
import hardware.PC;
import hardware.Memory;
import instructions.Instruction;

public class StageIF {

    private final PC pc;
    private final Memory memory;

    public StageIF(PC pc, Memory memory) {
        this.pc = pc;
        this.memory = memory;
    }

    public void process(IF_ID_Register ifid) {
        int currentPC = pc.getCurrentAddress();
        int nextPC = currentPC + 4;

        int rawInstruction;
        try {
            rawInstruction = memory.readWord(currentPC);
        } catch (Exception e) {
            rawInstruction = 0x00000000;
        }

        Instruction instr = Instruction.createInstruction(rawInstruction);

        ifid.setWriteInstruction(instr);
        ifid.setWritePCPlus4(nextPC);

        pc.setAddress(nextPC);
    }

    public void setProgramCounter(int address) {
        this.pc.setAddress(address);
    }
}