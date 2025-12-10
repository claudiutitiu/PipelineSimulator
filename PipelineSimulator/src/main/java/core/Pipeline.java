package core;

import hardware.*;
import instructions.Instruction;
import hazards.HazardDetectionUnit;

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

    private final HazardDetectionUnit hazardUnit;

    private final PC pc;
    private final Memory memory;

    private int cycleCount;

    public Pipeline(StageIF stageIF, StageID stageID, StageEX stageEX, StageMEM stageMEM, StageWB stageWB,
            IF_ID_Register ifid, ID_EX_Register idex, EX_MEM_Register exmem, MEM_WB_Register memwb,
            HazardDetectionUnit hazardUnit, PC pc, Memory memory) {
        this.stageIF = stageIF;
        this.stageID = stageID;
        this.stageEX = stageEX;
        this.stageMEM = stageMEM;
        this.stageWB = stageWB;

        this.ifid = ifid;
        this.idex = idex;
        this.exmem = exmem;
        this.memwb = memwb;

        this.hazardUnit = hazardUnit;
        this.pc = pc;
        this.memory = memory;

        this.cycleCount = 0;
    }

    public void runClockCycle() {
        this.cycleCount++;
        System.out.println("--- Ciclu de Ceas #" + this.cycleCount + " ---");

        stageWB.process(memwb);
        stageMEM.process(exmem, memwb);
        stageEX.process(idex, exmem);

        memwb.update();
        exmem.update();

        boolean needsStall = hazardUnit.shouldStall(ifid, idex);
        boolean branchTaken = exmem.getReadBranchTaken();

        if (branchTaken) {
            ifid.setWriteInstruction(null);

            idex.setWriteControl(new ControlSignals());
            idex.setWriteInstruction(null);

            int targetAddress = exmem.getReadBranchTargetAddress();

            stageIF.setProgramCounter(targetAddress);

        } else if (needsStall) {
            stageID.injectStallBubble(idex);
        } else {
            stageID.process(ifid, idex);
            stageIF.process(ifid);
        }

        idex.update();
        if (!needsStall) {
            ifid.update();
        }

        System.out.println("Ciclu încheiat. Datele au fost transferate.");
    }

    private boolean isInstructionEmpty(Instruction instr) {
        return instr == null || instr.getName() == null || instr.getName().equals("nop");
    }

    public boolean isFinished() {
        // Pipeline este finalizat când:
        // 1. Nu mai sunt instrucțiuni de preluat din memorie (PC >=
        // instructionEndAddress)
        // 2. ȘI toate registrele pipeline sunt goale

        boolean noMoreInstructions = pc.getCurrentAddress() >= memory.getInstructionEndAddress();

        boolean ifidEmpty = isInstructionEmpty(ifid.getReadInstruction());
        boolean idexEmpty = isInstructionEmpty(idex.getReadInstruction());
        boolean exmemEmpty = isInstructionEmpty(exmem.getReadInstruction());
        boolean memwbEmpty = isInstructionEmpty(memwb.getReadInstruction());

        boolean pipelineEmpty = ifidEmpty && idexEmpty && exmemEmpty && memwbEmpty;

        return noMoreInstructions && pipelineEmpty;
    }

    public int getCycleCount() {
        return cycleCount;
    }
}
