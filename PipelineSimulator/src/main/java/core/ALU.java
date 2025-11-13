package core;

public class ALU {
    public static final int FUNC_ADD = 0;
    public static final int FUNC_SUB = 1;
    public static final int FUNC_SLT = 2;
    public static final int FUNC_AND = 3;
    public static final int FUNC_OR  = 4;
    public static final int FUNC_SLL = 5;
    public static final int FUNC_JR  = 6;
    public static final int FUNC_NOP = 99;

    public static final int FUNC_ADDI = 7;
    public static final int FUNC_ANDI = 8;
    public static final int FUNC_ORI  = 9;

    public static final int FUNC_JUMP = 10;

    private boolean zeroFlag = false;

    public int execute(int operandA, int operandB, int aluFunction) {
        int result = 0;

        switch (aluFunction) {
            case FUNC_ADD:
            case FUNC_ADDI:
                result = operandA + operandB;
                break;

            case FUNC_SUB:
                result = operandA - operandB;
                break;

            case FUNC_SLT:
                result = (operandA < operandB) ? 1 : 0;
                break;

            case FUNC_AND:
            case FUNC_ANDI:
                result = operandA & operandB;
                break;

            case FUNC_OR:
            case FUNC_ORI:
                result = operandA | operandB;
                break;

            case FUNC_SLL:
                result = operandA << operandB;
                break;

            case FUNC_JR:
            case FUNC_JUMP:
            case FUNC_NOP:
                result = 0;
                break;

            default:
                System.err.println("ALU Error: Unknown function code " + aluFunction);
                break;
        }

        if(result == 0) {
            zeroFlag = true;
        }else {
            zeroFlag = false;
        }

        return result;
    }

    public boolean isZero() {
        return zeroFlag;
    }
}
