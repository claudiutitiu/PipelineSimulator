package hardware;

public class MEM_WB_Register {
    private int readDataFromMemory;
    private int aluResult;
    private int writeRegisterNum;
    private ControlSignals control;

    public MEM_WB_Register() {
        this.control = new ControlSignals();
    }

    public int getReadDataFromMemory() {
        return readDataFromMemory;
    }
    public void setReadDataFromMemory(int readDataFromMemory) {
        this.readDataFromMemory = readDataFromMemory;
    }

    public int getAluResult() {
        return aluResult;
    }
    public void setAluResult(int aluResult) {
        this.aluResult = aluResult;
    }

    public int getWriteRegisterNum() {
        return writeRegisterNum;
    }
    public void setWriteRegisterNum(int writeRegisterNum) {
        this.writeRegisterNum = writeRegisterNum;
    }

    public ControlSignals getControl() {
        return control;
    }
    public void setControl(ControlSignals control) {
        this.control = control;
    }
}
