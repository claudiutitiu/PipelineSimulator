package instructions;

import core.ALU;

public class ITypeInstruction extends Instruction {
    private int rs;
    private int rt;
    private int immediate;
    private int signExtendedImmediate;

    protected ITypeInstruction(int rawBinary) {
        super(rawBinary);
        decode();
    }

    @Override
    public void decode() {
        this.rs = (rawBinary >> 21) & 0x1F;
        this.rt = (rawBinary >> 16) & 0x1F;
        this.immediate = rawBinary & 0xFFFF;

        if ((this.immediate & 0x8000) != 0) {
            // cu semn
            this.signExtendedImmediate = this.immediate | 0xFFFF0000;
        } else {
            this.signExtendedImmediate = this.immediate;
        }

        setInstructionName(this.opcode);
    }

    private void setInstructionName(int opcode) {
        switch (opcode) {
            case 0x08:
                this.name = "addi";
                break;
            case 0x0C:
                this.name = "andi";
                break;
            case 0x0D:
                this.name = "ori";
                break;
            case 0x23:
                this.name = "lw";
                break;
            case 0x2B:
                this.name = "sw";
                break;
            case 0x04:
                this.name = "beq";
                break;
            case 0x05:
                this.name = "bne";
                break;
            default:
                this.name = "unknown_i";
        }
    }

    @Override
    public int getDestinationRegister() {
        if (this.name.equals("addi") || this.name.equals("andi") || this.name.equals("ori") || this.name.equals("lw")) {
            return this.rt;
        }
        return 0;
    }

    @Override
    public int getALUFunction() {
        switch (this.opcode) {
            case 0x08:
                return ALU.FUNC_ADDI;
            case 0x0C:
                return ALU.FUNC_ANDI;
            case 0x0D:
                return ALU.FUNC_ORI;
            case 0x23:
            case 0x2B:
                return ALU.FUNC_ADD;
            case 0x04:
            case 0x05:
                return ALU.FUNC_SUB;
            default:
                return ALU.FUNC_NOP;
        }
    }

    @Override
    public int getSourceRegister1() {
        return this.rs;
    }

    @Override
    public int getSourceRegister2() {
        if (this.name.equals("sw") || this.name.equals("beq") || this.name.equals("bne")) {
            return this.rt;
        }
        return 0;
    }

    @Override
    public int getSignExtendedImmediate() {
        return this.signExtendedImmediate;
    }
}
