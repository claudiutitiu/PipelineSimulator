package hardware;

public class ControlSignals {
    public boolean RegDst;    // 1: rd; 0: rt
    public boolean ALUSrc;    // 1: imd; 0: rt
    public int ALUOp;         // 0: lw/sw, 1: beq, 2: R-type
    public boolean Branch;
    public boolean MemRead;
    public boolean MemWrite;
    public boolean RegWrite;
    public boolean MemToReg;  // 1: mem; 0: ALU
    public boolean Jump;
}