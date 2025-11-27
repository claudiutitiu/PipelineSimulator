package hardware;

public class Memory {
    // 4MB
    private static final int MEMORY_SIZE_WORDS = 1024 * 1024;
    private final int[] memoryArray;

    public static final int CODE_START_ADDRESS = 0x00400000;
    public static final int DATA_START_ADDRESS = 0x10000000;

    private int instructionEndAddress = CODE_START_ADDRESS;

    public Memory() {
        this.memoryArray = new int[MEMORY_SIZE_WORDS];
    }

    private int getWordIndex(int byteAddress) {
        if (byteAddress % 4 != 0) {
            throw new IllegalArgumentException("Adresa nu este aliniată la cuvânt: " + byteAddress);
        }

        int index;

        if (byteAddress >= CODE_START_ADDRESS) {
            int offset = byteAddress - CODE_START_ADDRESS;
            index = offset / 4;

        } else if (byteAddress >= DATA_START_ADDRESS) {
            throw new IllegalArgumentException("Acces neimplementat la zona de date mare: " + byteAddress);

        } else if (byteAddress >= 0) {
            index = byteAddress / 4;

        } else {
            throw new IllegalArgumentException("Adresa MIPS este în zona de Kernel/Rezervată.");
        }

        if (index < 0 || index >= MEMORY_SIZE_WORDS) {
            throw new ArrayIndexOutOfBoundsException("Adresă indexată în afara limitelor tabloului: " + index);
        }

        return index;
    }

    public void setInstructionEndAddress(int address) {
        this.instructionEndAddress = address;
    }

    public int getInstructionEndAddress() {
        return this.instructionEndAddress;
    }

    public int readWord(int address) {
        int index = getWordIndex(address);

        return memoryArray[index];
    }

    public void writeWord(int address, int value) {
        int index = getWordIndex(address);

        memoryArray[index] = value;
    }

    public int[] getAllMemoryClone() {
        return memoryArray.clone();
    }
}
