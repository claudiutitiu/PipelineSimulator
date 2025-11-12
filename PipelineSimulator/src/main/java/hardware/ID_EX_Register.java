package hardware;

public class ID_EX_Register {
    private int pcPlus4;

    private int readData1;
    private int readData2;

    private int signExtendedImmediate;

    private int rtRegisterNum;
    private int rdRegisterNum;

    private ControlSignals control;

    public ID_EX_Register() {
        this.control = new ControlSignals();
    }

    public int getPcPlus4() {
        return pcPlus4;
    }
    public void setPcPlus4(int pcPlus4) {
        this.pcPlus4 = pcPlus4;
    }

    public int getReadData1() {
        return readData1;
    }
    public void setReadData1(int readData1) {
        this.readData1 = readData1;
    }

    public int getReadData2() {
        return readData2;
    }
    public void setReadData2(int readData2) {
        this.readData2 = readData2;
    }

    public int getSignExtendedImmediate() {
        return signExtendedImmediate;
    }
    public void setSignExtendedImmediate(int signExtendedImmediate) {
        this.signExtendedImmediate = signExtendedImmediate;
    }

    public int getRtRegisterNum() {
        return rtRegisterNum;
    }
    public void setRtRegisterNum(int rtRegisterNum) {
        this.rtRegisterNum = rtRegisterNum;
    }

    public int getRdRegisterNum() {
        return rdRegisterNum;
    }
    public void setRdRegisterNum(int rdRegisterNum) {
        this.rdRegisterNum = rdRegisterNum;
    }

    public ControlSignals getControl() {
        return control;
    }
    public void setControl(ControlSignals control) {
        this.control = control;
    }
}
