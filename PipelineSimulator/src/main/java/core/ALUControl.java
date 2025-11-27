package core;

import instructions.Instruction;
import instructions.RTypeInstruction;

public class ALUControl {

    public int getALUFunction(int aluOp, Instruction instruction) {

        switch (aluOp) {
            case 0b00: // LW/SW
                return ALU.FUNC_ADD;

            case 0b01: // BEQ/BNE
                return ALU.FUNC_SUB;

            case 0b10: // R-Type
                if (instruction instanceof RTypeInstruction) {
                    return instruction.getALUFunction();
                }
                return ALU.FUNC_NOP;

            case 0b11: // I-Type logic (ANDI, ORI)
                int opcode = instruction.getOpcode();
                if (opcode == 0x0C) { // ANDI
                    return ALU.FUNC_ANDI;
                } else if (opcode == 0x0D) { // ORI
                    return ALU.FUNC_ORI;
                }
                return ALU.FUNC_NOP;

            default:
                return ALU.FUNC_NOP;
        }
    }
}
