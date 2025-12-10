package core;

import hardware.*;
import hazards.HazardDetectionUnit;

public class Simulator {
    private final RegisterFile registerFile;
    private Memory memory;
    private final ALU alu;
    private final PC pc;
    private final ControlUnit controlUnit;

    private final IF_ID_Register ifid;
    private final ID_EX_Register idex;
    private final EX_MEM_Register exmem;
    private final MEM_WB_Register memwb;

    private final StageIF stageIF;
    private final StageID stageID;
    private final StageEX stageEX;
    private final StageMEM stageMEM;
    private final StageWB stageWB;

    private final HazardDetectionUnit hazardDetectionUnit;

    private final Pipeline pipeline;

    private final SingleCycle singleCycleMode;

    public Simulator() {
        this.registerFile = new RegisterFile();
        this.memory = new Memory();
        this.pc = new PC();
        this.alu = new ALU();
        this.controlUnit = new ControlUnit();

        this.ifid = new IF_ID_Register();
        this.idex = new ID_EX_Register();
        this.exmem = new EX_MEM_Register();
        this.memwb = new MEM_WB_Register();

        this.hazardDetectionUnit = new HazardDetectionUnit();

        this.stageIF = new StageIF(this.pc, this.memory);
        this.stageID = new StageID(this.controlUnit, this.registerFile, this.hazardDetectionUnit);
        this.stageEX = new StageEX(this.alu, exmem, memwb);
        this.stageMEM = new StageMEM(this.memory);
        this.stageWB = new StageWB(this.registerFile);

        this.pipeline = new Pipeline(stageIF, stageID, stageEX, stageMEM, stageWB, ifid, idex, exmem, memwb,
                hazardDetectionUnit, pc, memory);
        this.singleCycleMode = new SingleCycle(this);
    }

    public RegisterFile getRegisterFile() {
        return registerFile;
    }

    public Memory getMemory() {
        return memory;
    }

    public void setMemory(Memory memory) {
        this.memory = memory;
    }

    public ALU getALU() {
        return alu;
    }

    public PC getPC() {
        return pc;
    }

    public ControlUnit getControlUnit() {
        return controlUnit;
    }

    public SingleCycle getSingleCycleMode() {
        return this.singleCycleMode;
    }

    public Pipeline getPipeline() {
        return this.pipeline;
    }

    public IF_ID_Register getIfidRegister() {
        return ifid;
    }

    public ID_EX_Register getIdexRegister() {
        return idex;
    }

    public EX_MEM_Register getExmemRegister() {
        return exmem;
    }

    public MEM_WB_Register getMemwbRegister() {
        return memwb;
    }

    public void runSingleCycleStep() {
        this.singleCycleMode.executeInstruction();
    }

    public void runPipelineStep() {
        this.pipeline.runClockCycle();
    }
}
