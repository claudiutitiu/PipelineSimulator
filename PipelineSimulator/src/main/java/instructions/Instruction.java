package instructions;

public abstract class Instruction {
    private static final int R_TYPE_OP  = 0x00;
    private static final int J_OP       = 0x02;
    private static final int JAL_OP     = 0x03;


    protected final int rawBinary;
    protected final int opcode;

    protected String name;

    protected Instruction(int rawBinary) {
        this.rawBinary = rawBinary;
        this.opcode = (rawBinary >>> 26);
    }

    public int getOpcode() {
        return this.opcode;
    }

    public int getRawBinary() {
        return this.rawBinary;
    }

    public String getName() {
        return this.name;
    }

    public static Instruction createInstruction(int rawInstruction) {

        int opcode = (rawInstruction >>> 26);
        switch (opcode) {
            case R_TYPE_OP:
                return new RTypeInstruction(rawInstruction);

            case J_OP:
            case JAL_OP:
                return new JTypeInstruction(rawInstruction);

            default:
                return new ITypeInstruction(rawInstruction);
        }
    }


    public abstract void decode();

    public abstract int getDestinationRegister();

    public abstract int getALUFunction();

    public abstract int getSourceRegister1();
    public abstract int getSourceRegister2();

    public int getSignExtendedImmediate() {
        return 0;
    }

    public int getJumpTargetAddress(int currentPC) {
        return 0;
    }
}
