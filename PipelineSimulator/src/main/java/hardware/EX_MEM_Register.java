package hardware;

import instructions.Instruction;

public class EX_MEM_Register extends PipelineRegister {

    private int readALUResult;
    private int readWriteDataToMemory;
    private int readDestinationRegister;
    private Instruction readInstruction;
    private ControlSignals readControl;
    private boolean readBranchTaken;
    private int readBranchTargetAddress;

    private int writeBranchTargetAddress;
    private boolean writeBranchTaken;
    private int writeALUResult;
    private int writeWriteDataToMemory;
    private int writeDestinationRegister;
    private Instruction writeInstruction;
    private ControlSignals writeControl;

    public EX_MEM_Register() {
        this.readControl = new ControlSignals();
        this.writeControl = new ControlSignals();
    }

    @Override
    public void update() {
        this.readALUResult = this.writeALUResult;
        this.readWriteDataToMemory = this.writeWriteDataToMemory;
        this.readDestinationRegister = this.writeDestinationRegister;
        this.readInstruction = this.writeInstruction;
        this.readBranchTaken = this.writeBranchTaken;
        this.readBranchTargetAddress = this.writeBranchTargetAddress;

        if (this.writeControl != null) {
            this.readControl = this.writeControl;
        } else {
            this.readControl = new ControlSignals();
        }

        this.writeBranchTaken = false;
        this.writeBranchTargetAddress = 0;
        this.writeALUResult = 0;
        this.writeWriteDataToMemory = 0;
        this.writeDestinationRegister = 0;
        this.writeInstruction = null;
        this.writeControl = null;
    }

    public int getReadALUResult() {
        return readALUResult;
    }

    public int getReadWriteDataToMemory() {
        return readWriteDataToMemory;
    }

    public ControlSignals getReadControl() {
        return readControl;
    }

    public int getReadDestinationRegister() {
        return readDestinationRegister;
    }

    public Instruction getReadInstruction() {
        return readInstruction;
    }

    public boolean getReadBranchTaken() {
        return readBranchTaken;
    }

    public int getReadBranchTargetAddress() {
        return readBranchTargetAddress;
    }


    public void setWriteBranchTargetAddress(int address) {
        this.writeBranchTargetAddress = address;
    }

    public void setWriteBranchTaken(boolean taken) {
        this.writeBranchTaken = taken;
    }

    public void setWriteALUResult(int result) {
        this.writeALUResult = result;
    }

    public void setWriteWriteDataToMemory(int data) {
        this.writeWriteDataToMemory = data;
    }

    public void setWriteDestinationRegister(int reg) {
        this.writeDestinationRegister = reg;
    }

    public void setWriteControl(ControlSignals control) {
        this.writeControl = control;
    }

    public void setWriteInstruction(Instruction instruction) {
        this.writeInstruction = instruction;
    }

}