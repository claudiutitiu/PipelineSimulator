package core;

import hardware.Memory;
import hardware.PC;
import hardware.RegisterFile;

public class Simulator {
    private final RegisterFile registerFile;
    private final Memory memory;
    private final ALU alu;
    private final PC pc;
    private final ControllUnit controlUnit;
    private final SingleCycle singleCycleMode;

    public Simulator() {
        this.registerFile = new RegisterFile();
        this.memory = new Memory();
        this.pc = new PC();
        this.alu = new ALU();
        this.controlUnit = new ControllUnit();

        this.singleCycleMode = new SingleCycle(this);
    }

    public RegisterFile getRegisterFile() {
        return registerFile;
    }

    public Memory getMemory() {
        return memory;
    }

    public ALU getALU() {
        return alu;
    }

    public PC getPC() {
        return pc;
    }

    public ControllUnit getControlUnit() {
        return controlUnit;
    }

    public SingleCycle getSingleCycleMode() {
        return this.singleCycleMode;
    }

    public void runSingleCycleStep() {
        this.singleCycleMode.executeInstruction();
    }
}
