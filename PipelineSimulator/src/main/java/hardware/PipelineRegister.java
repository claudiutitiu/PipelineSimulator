package hardware;

import instructions.Instruction;

public abstract class PipelineRegister {
    public void update() {

    }

    // Abstract method to get the current instruction in this pipeline register
    public abstract Instruction getReadInstruction();
}