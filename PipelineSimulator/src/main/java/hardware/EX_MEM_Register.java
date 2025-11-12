package hardware;

public class EX_MEM_Register {
    private int aluResult;
    private int readData2;
    private boolean zeroFlag;
    private int writeRegisterNum;

    private ControlSignals control;

    public EX_MEM_Register() {
        this.control = new ControlSignals();
    }

    public int getAluResult() {
        return aluResult;
    }
    public void setAluResult(int aluResult) {
        this.aluResult = aluResult;
    }

    public int getReadData2() {
        return readData2;
    }
    public void setReadData2(int readData2) {
        this.readData2 = readData2;
    }

    public boolean isZeroFlag() {
        return zeroFlag;
    }
    public void setZeroFlag(boolean zeroFlag) {
        this.zeroFlag = zeroFlag;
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
