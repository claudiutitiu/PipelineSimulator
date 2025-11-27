package hardware;

import instructions.Instruction;

public class MEM_WB_Register extends PipelineRegister {

    private int readALUResult;
    private int readMemoryData;
    private int readDestinationRegister;
    private Instruction readInstruction;
    private ControlSignals readControl;

    private int writeALUResult;
    private int writeMemoryData;
    private int writeDestinationRegister;
    private Instruction writeInstruction;
    private ControlSignals writeControl;

    public MEM_WB_Register() {
        this.readControl = new ControlSignals();
        this.writeControl = new ControlSignals();
    }

    @Override
    public void update() {
        this.readALUResult = this.writeALUResult;
        this.readMemoryData = this.writeMemoryData;
        this.readDestinationRegister = this.writeDestinationRegister;
        this.readInstruction = this.writeInstruction;
        this.readControl = this.writeControl;
    }

    public int getReadALUResult() {
        return readALUResult;
    }

    public int getReadMemoryData() {
        return readMemoryData;
    }

    public int getReadDestinationRegister() {
        return readDestinationRegister;
    }

    public ControlSignals getReadControl() {
        return readControl;
    }

    public Instruction getReadInstruction() {
        return readInstruction;
    }

    public void setWriteALUResult(int result) {
        this.writeALUResult = result;
    }

    public void setWriteMemoryData(int data) {
        this.writeMemoryData = data;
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