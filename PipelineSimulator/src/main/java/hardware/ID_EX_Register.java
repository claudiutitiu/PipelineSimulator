package hardware;

import instructions.Instruction;

public class ID_EX_Register extends PipelineRegister {

    private int readPcPlus4;
    private int readReadData1;
    private int readReadData2;
    private int readSignExtendedImmediate;
    private int readRtRegisterNum;
    private int readRdRegisterNum;
    private ControlSignals readControl;
    private Instruction readInstruction;

    private int writePcPlus4;
    private int writeReadData1;
    private int writeReadData2;
    private int writeSignExtendedImmediate;
    private int writeRtRegisterNum;
    private int writeRdRegisterNum;
    private ControlSignals writeControl;
    private Instruction writeInstruction;

    public ID_EX_Register() {
        this.readControl = new ControlSignals();
        this.writeControl = new ControlSignals();
    }

    @Override
    public void update() {
        this.readPcPlus4 = this.writePcPlus4;
        this.readReadData1 = this.writeReadData1;
        this.readReadData2 = this.writeReadData2;
        this.readSignExtendedImmediate = this.writeSignExtendedImmediate;
        this.readRtRegisterNum = this.writeRtRegisterNum;
        this.readRdRegisterNum = this.writeRdRegisterNum;
        this.readControl = this.writeControl;
        this.readInstruction = this.writeInstruction;

        this.writePcPlus4 = 0;
        this.writeReadData1 = 0;
        this.writeReadData2 = 0;
        this.writeSignExtendedImmediate = 0;
        this.writeRtRegisterNum = 0;
        this.writeRdRegisterNum = 0;
        // this.readControl = new ControlSignals(); // REMOVED: This was wiping out the
        // signals!
        this.writeControl = new ControlSignals();
        this.writeInstruction = null;
    }

    public int getReadReadData1() {
        return readReadData1;
    }

    public int getReadReadData2() {
        return readReadData2;
    }

    public int getReadSignExtendedImmediate() {
        return readSignExtendedImmediate;
    }

    public ControlSignals getReadControl() {
        return readControl;
    }

    public int getReadRtRegisterNum() {
        return readRtRegisterNum;
    }

    public int getReadRdRegisterNum() {
        return readRdRegisterNum;
    }

    public int getReadPcPlus4() {
        return readPcPlus4;
    }

    public Instruction getReadInstruction() {
        return readInstruction;
    }

    public void setWriteReadData1(int data) {
        this.writeReadData1 = data;
    }

    public void setWriteReadData2(int data) {
        this.writeReadData2 = data;
    }

    public void setWriteControl(ControlSignals control) {
        this.writeControl = control;
    }

    public void setWriteRtRegisterNum(int num) {
        this.writeRtRegisterNum = num;
    }

    public void setWriteRdRegisterNum(int num) {
        this.writeRdRegisterNum = num;
    }

    public void setWritePcPlus4(int num) {
        this.writePcPlus4 = num;
    }

    public void setWriteSignExtendedImmediate(int num) {
        this.writeSignExtendedImmediate = num;
    }

    public void setWriteInstruction(Instruction instruction) {
        this.writeInstruction = instruction;
    }

}