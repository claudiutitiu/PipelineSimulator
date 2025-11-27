package core;

import hardware.*;
import instructions.Instruction;

public class Pipeline {
    private final StageIF stageIF;
    private final StageID stageID;
    private final StageEX stageEX;
    private final StageMEM stageMEM;
    private final StageWB stageWB;

    private final IF_ID_Register ifid;
    private final ID_EX_Register idex;
    private final EX_MEM_Register exmem;
    private final MEM_WB_Register memwb;

    private int cycleCount;

    public Pipeline(StageIF stageIF, StageID stageID, StageEX stageEX, StageMEM stageMEM, StageWB stageWB,
            IF_ID_Register ifid, ID_EX_Register idex, EX_MEM_Register exmem, MEM_WB_Register memwb) {

        this.stageIF = stageIF;
        this.stageID = stageID;
        this.stageEX = stageEX;
        this.stageMEM = stageMEM;
        this.stageWB = stageWB;

        this.ifid = ifid;
        this.idex = idex;
        this.exmem = exmem;
        this.memwb = memwb;

        this.cycleCount = 0;
    }

    public void runClockCycle() {
        this.cycleCount++;
        System.out.println("--- Ciclu de Ceas #" + this.cycleCount + " ---");

        stageWB.process(memwb);
        stageMEM.process(exmem, memwb);
        stageEX.process(idex, exmem);
        stageID.process(ifid, idex);
        stageIF.process(ifid);

        memwb.update();
        exmem.update();
        idex.update();
        ifid.update();

        System.out.println("Ciclu încheiat. Datele au fost transferate.");
    }

    private boolean isInstructionEmpty(Instruction instr) {
        return instr == null || instr.getName() == null || instr.getName().equals("nop");
    }

    public boolean isFinished() {

        boolean ifidEmpty = isInstructionEmpty(ifid.getReadInstruction());
        boolean idexEmpty = isInstructionEmpty(idex.getReadInstruction());
        boolean exmemEmpty = isInstructionEmpty(exmem.getReadInstruction());
        boolean memwbEmpty = isInstructionEmpty(memwb.getReadInstruction());

        return ifidEmpty && idexEmpty && exmemEmpty && memwbEmpty;
    }
}
