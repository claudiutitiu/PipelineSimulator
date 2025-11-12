package hardware;

public class PC {
    private int currentAddress;

    public PC() {
        this.currentAddress = 0x00400000;
    }

    public int getCurrentAddress() {
        return currentAddress;
    }

    public void setAddress(int newAddress) {
        if (newAddress % 4 != 0) {
            throw new IllegalArgumentException("Noua adresă a PC-ului nu este aliniată la cuvânt: " + newAddress);
        }
        this.currentAddress = newAddress;
    }

    public void incrementByFour() {
        this.currentAddress += 4;
    }
}
