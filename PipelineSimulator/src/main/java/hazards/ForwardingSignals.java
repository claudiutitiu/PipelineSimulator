package hazards;

public class ForwardingSignals {
    // Semnal pentru operandul A (de obicei rs)
    // 0: Nicio redirecționare necesară (folosește valoarea din registrul ID/EX)
    // 1: Redirecționează de la EX/MEM (rezultatul cel mai recent)
    // 2: Redirecționează de la MEM/WB (rezultatul final)
    private int ForwardA = 0;

    // Semnal pentru operandul B (de obicei rt sau immediate)
    // 0: Nicio redirecționare necesară (folosește valoarea din registrul ID/EX)
    // 1: Redirecționează de la EX/MEM (rezultatul cel mai recent)
    // 2: Redirecționează de la MEM/WB (rezultatul final)
    private int ForwardB = 0;

    public void setForwardA(int ForwardA) {
        this.ForwardA = ForwardA;
    }
    public int getForwardA() {
        return ForwardA;
    }
    public void setForwardB(int ForwardB) {
        this.ForwardB = ForwardB;
    }
    public int getForwardB() {
        return ForwardB;
    }
}
