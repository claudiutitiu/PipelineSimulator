package hardware;

public class RegisterFile {
    private final int[] registers;
    private static final int NUM_REGISTERS = 32;

    public RegisterFile() {
        this.registers = new int[NUM_REGISTERS];
    }

    public int readRegister(int registerNum) {
        if (registerNum < 0 || registerNum >= NUM_REGISTERS) {
            throw new IllegalArgumentException("Număr de registru invalid: " + registerNum);
        }

        return registers[registerNum];
    }

    public void writeRegister(int registerNum, int value) {
        if (registerNum < 0 || registerNum >= NUM_REGISTERS) {
            throw new IllegalArgumentException("Număr de registru invalid: " + registerNum);
        }

        if (registerNum == 0) {
            return;
        }

        registers[registerNum] = value;
    }

    public int[] getAllRegistersClone() {
        return registers.clone();
    }
}
