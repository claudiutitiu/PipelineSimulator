package instructions;

import core.ALU;

public class RTypeInstruction extends Instruction {
    private int rs;
    private int rt;
    private int rd;
    private int shamt;
    private int funct;

    protected RTypeInstruction(int rawBinary) {
        super(rawBinary);
        decode();
    }

    @Override
    public void decode() {
        this.rs = (rawBinary >> 21) & 0x1F;
        this.rt = (rawBinary >> 16) & 0x1F;
        this.rd = (rawBinary >> 11) & 0x1F;
        this.shamt = (rawBinary >> 6) & 0x1F;
        this.funct = rawBinary & 0x3F;

        setInstructionName(this.funct);
    }

    private void setInstructionName(int funct) {
        switch (funct) {
            case 0x20:
                this.name = "add";
                break;
            case 0x22:
                this.name = "sub";
                break;
            case 0x24:
                this.name = "and";
                break;
            case 0x25:
                this.name = "or";
                break;
            case 0x2A:
                this.name = "slt";
                break;
            case 0x00:
                this.name = (shamt == 0) ? "nop" : "sll";
                break;
            case 0x08:
                this.name = "jr";
                break;
            default:
                this.name = "unknown_r";
        }
    }

    @Override
    public int getDestinationRegister() {
        if (this.funct == 0x08 /* jr */) {
            return 0;
        }
        return this.rd;
    }

    @Override
    public int getALUFunction() {
        switch (this.funct) {
            case 0x20:
                return ALU.FUNC_ADD;
            case 0x22:
                return ALU.FUNC_SUB;
            case 0x24:
                return ALU.FUNC_AND;
            case 0x25:
                return ALU.FUNC_OR;
            case 0x2A:
                return ALU.FUNC_SLT;
            case 0x00:
                return ALU.FUNC_SLL;
            case 0x08:
                return ALU.FUNC_JR;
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
        if (this.name.equals("jr")) {
            return 0;
        }

        return this.rt;
    }
}
