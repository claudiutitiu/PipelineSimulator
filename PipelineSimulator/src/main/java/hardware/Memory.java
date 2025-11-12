package hardware;

public class Memory {
    //4MB
    private static final int MEMORY_SIZE_WORDS = 1024 * 1024;
    private final int[] memoryArray;

    public static final int CODE_START_ADDRESS = 0x00400000;
    public static final int DATA_START_ADDRESS = 0x10000000;


    public Memory() {
        this.memoryArray = new int[MEMORY_SIZE_WORDS];
    }

    private int getWordIndex(int byteAddress) {
        if (byteAddress % 4 != 0) {
            throw new IllegalArgumentException("Adresa nu este aliniată la cuvânt: " + byteAddress);
        }

        int offset = byteAddress - CODE_START_ADDRESS;

        return offset / 4;
    }

    public int readWord(int address) {
        int index = getWordIndex(address);

        if (index < 0 || index >= MEMORY_SIZE_WORDS) {
            throw new ArrayIndexOutOfBoundsException("Adresă de memorie în afara limitelor: " + address);
        }

        return memoryArray[index];
    }
    public void writeWord(int address, int value) {
        int index = getWordIndex(address);

        if (index < 0 || index >= MEMORY_SIZE_WORDS) {
            throw new ArrayIndexOutOfBoundsException("Adresă de memorie în afara limitelor: " + address);
        }

        memoryArray[index] = value;
    }

    public int[] getAllMemoryClone() {
        return memoryArray.clone();
    }
}
