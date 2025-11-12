package hardware;

public class IF_ID_Register {
    private int pcPlus4;
    private int instruction;

    public void setPcPlus4(int value) {
        this.pcPlus4 = value;
    }

    public int getPcPlus4() {
        return pcPlus4;
    }

    public void setInstruction(int value) {
        this.instruction = value;
    }

    public int getInstruction() {
        return instruction;
    }
}
