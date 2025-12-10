package hardware;

import instructions.Instruction;

public class IF_ID_Register extends PipelineRegister {
    private int readPCPlus4;
    private Instruction readInstruction;

    private int writePCPlus4;
    private Instruction writeInstruction;

    @Override
    public void update() {
        this.readPCPlus4 = this.writePCPlus4;
        this.readInstruction = this.writeInstruction;

        this.writePCPlus4 = 0;
        this.writeInstruction = null;
    }

    public int getReadPCPlus4() {
        return readPCPlus4;
    }

    public Instruction getReadInstruction() {
        return readInstruction;
    }

    public void setWritePCPlus4(int writePCPlus4) {
        this.writePCPlus4 = writePCPlus4;
    }

    public void setWriteInstruction(Instruction writeInstruction) {
        this.writeInstruction = writeInstruction;

        if (writeInstruction == null) {
            this.writePCPlus4 = 0;
        }
    }
}
