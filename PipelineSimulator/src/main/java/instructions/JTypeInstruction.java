package instructions;

import core.ALU;

public class JTypeInstruction extends Instruction {
    private int address;
    private int jumpTargetAddress;

    protected JTypeInstruction(int rawBinary) {
        super(rawBinary);
        decode();
    }

    @Override
    public void decode() {
        this.address = rawBinary & 0x3FFFFFF;

        //jumpTargetAddress = (PC_plus_4_din_IFID_Register & 0xF0000000) | (this.address << 2); -- pipeline
        this.jumpTargetAddress = (this.address << 2);
        setInstructionName(this.opcode);
    }

    private void setInstructionName(int opcode) {
        switch (opcode) {
            case 0x02: this.name = "j"; break;
            case 0x03: this.name = "jal"; break;

            default: this.name = "unknown_j";
        }
    }

    @Override
    public int getDestinationRegister() {
        if (this.name.equals("jal")) {
            return 31;
        }
        return 0;
    }

    @Override
    public int getALUFunction() {
        return ALU.FUNC_JUMP;
    }

    @Override
    public int getSourceRegister1() {
        return 0;
    }

    @Override
    public int getSourceRegister2() {
        return 0;
    }

    @Override
    public int getJumpTargetAddress(final int address) {
        return this.jumpTargetAddress;
    }
}
