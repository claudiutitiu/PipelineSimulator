package core;

import hardware.ControlSignals;

public class ControllUnit {
    private static final int R_TYPE_OP  = 0x00;
    private static final int LW_OP      = 0x23;
    private static final int SW_OP      = 0x2B;
    private static final int BEQ_OP     = 0x04;
    private static final int BNE_OP     = 0x05;
    private static final int J_OP       = 0x02;
    private static final int JAL_OP     = 0x03;
    private static final int ADDI_OP    = 0x08;
    private static final int ANDI_OP    = 0x0C;
    private static final int ORI_OP     = 0x0D;

    public ControlSignals generateSignals(int opcode) {
        ControlSignals signals = new ControlSignals();

        signals.RegDst = false;
        signals.ALUSrc = false;
        signals.ALUOp  = 0b00;
        signals.Branch = false;
        signals.MemRead = false;
        signals.MemWrite = false;
        signals.RegWrite = false;
        signals.MemToReg = false;
        signals.Jump = false;

        switch (opcode) {
            case R_TYPE_OP:
                signals.RegDst = true;
                signals.ALUOp  = 0b10;
                signals.RegWrite = true;
                break;

            case LW_OP:
                signals.ALUSrc = true;
                signals.MemRead = true;
                signals.RegWrite = true;
                signals.MemToReg = true;
                break;

            case SW_OP:
                signals.ALUSrc = true;
                signals.MemWrite = true;
                break;

            case BEQ_OP:
            case BNE_OP:
                signals.ALUOp  = 0b01;
                signals.Branch = true;
                break;

            case J_OP:
                signals.Jump = true;
                break;

            case JAL_OP:
                signals.Jump = true;
                signals.RegWrite = true;
                break;

            case ADDI_OP:
                signals.ALUSrc = true;
                signals.RegWrite = true;
                break;

            case ANDI_OP:
            case ORI_OP:
                signals.ALUSrc = true;
                signals.ALUOp  = 0b11;
                signals.RegWrite = true;
                break;

            default:
                break;
        }

        return signals;
    }
}
