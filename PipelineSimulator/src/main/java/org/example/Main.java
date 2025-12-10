package org.example;

import core.Simulator;
import hardware.Memory;
import parser.HaskellOutputLoader;

import java.io.IOException;

public class Main {
    static Simulator mipsSimulator;

    static Memory dataMemory;

    public static void main(String[] args) {

        mipsSimulator = new Simulator();

        if (args.length == 0) {
            System.err.println("Eroare: Vă rugăm să specificați modul de execuție (singleCycle sau pipelineNaiv).");
            return;
        }

        if (args[0].equals("singleCycle")) {
            // addi $1, $0, 5
            // nop
            // nop
            // addi $2, $0, 7
            // nop
            // nop
            // add $8, $1, $2
            // sw $3, 4($0)
            loadProgram();
            runSingleCycle();
        } else if (args[0].equals("pipelineNaiv")) {
            // addi $1, $0, 5
            // nop
            // nop
            // addi $2, $0, 7
            // nop
            // nop
            // add $8, $1, $2
            // sw $3, 4($0)
            loadProgram();
            runPipelineNaiv();
        } else if (args[0].equals("pipeline")) {
            loadProgram2();
            runPipeline();
        }

    }

    private static void loadProgram2() {
        Memory dataMemory = mipsSimulator.getMemory();
        String programFilePath = "C:/Desktop/facultate/an3/sem1/SSC/Proiect_SSC/PipelineSimulator/src/main/java/org/example/test_hazarde.asm.txt";

        // addi $1, $0, 10
        // addi $2, $0, 20
        // add $16, $1, $2
        // add $16, $16, $1
        // lw $8, 0($0)
        // add $8, $8, $8
        // beq $8, $0, 2
        // addi $8, $0, 49
        // j HALT
        // nop

        // CRITICAL: Load program FIRST, then initialize data
        try {
            HaskellOutputLoader.loadProgram(dataMemory, programFilePath);
        } catch (IOException e) {
            System.err.println("Eroare la citirea fișierului de program: " + e.getMessage());
            return;
        }

        // NOW initialize data memory (after program is loaded)
        try {
            dataMemory.writeWord(0x00400028, 50);
            System.out.println("Memoria de Date inițializată: Adresa 0x00400028 a primit valoarea 50.");
        } catch (Exception e) {
            System.err.println("Eroare la inițializarea memoriei de date: " + e.getMessage());
        }

        mipsSimulator.setMemory(dataMemory);
        System.out.println("Program MIPS încărcat în memorie. Rulare Pipeline începută.");
    }

    private static void loadProgram() {
        String programFilePath = "C:/Desktop/facultate/an3/sem1/SSC/Proiect_SSC/PipelineSimulator/src/main/java/org/example/test_program.asm.txt";

        // addi $1, $0, 5
        // nop
        // nop
        // addi $2, $0, 7
        // nop
        // nop
        // add $8, $1, $2
        // sw $3, 4($0)

        try {
            HaskellOutputLoader.loadProgram(mipsSimulator.getMemory(), programFilePath);

        } catch (IOException e) {
            System.err.println("Eroare la citirea fișierului de program: " + e.getMessage());
            return;
        }

        System.out.println("Program MIPS încărcat în memorie. Rulare Pipeline Naiv începută.");
    }

    private static void runPipelineNaiv() {
        int maxCycles = 50;
        int cycles = 0;

        while ((mipsSimulator.getPC().getCurrentAddress() < mipsSimulator.getMemory().getInstructionEndAddress()
                || !mipsSimulator.getPipeline().isFinished()) && cycles < maxCycles) {
            System.out.println("\n--- CICLU # " + (cycles + 1) + " (Pipeline Naiv) ---");

            mipsSimulator.runPipelineStep();

            printDebugState(mipsSimulator);

            cycles++;
        }

        System.out.println("\n--- Rulare Pipeline Naiv Finalizată în " + cycles + " cicluri. ---");
    }

    private static void runPipeline() {
        int maxCycles = 50;
        int cycles = 0;

        while (mipsSimulator.getPC().getCurrentAddress() < mipsSimulator.getMemory().getInstructionEndAddress()
                && cycles < maxCycles) {

            System.out.println("\n--- CICLU # " + (cycles + 1) + " (Pipeline) ---");

            mipsSimulator.runPipelineStep();

            printDebugState(mipsSimulator);

            cycles++;
        }

        System.out.println("\n--- Rulare Pipeline Finalizată în " + cycles + " cicluri. ---");
    }

    private static void runSingleCycle() {
        int maxCycles = 50;
        int cycles = 0;

        while (mipsSimulator.getPC().getCurrentAddress() < mipsSimulator.getMemory().getInstructionEndAddress()
                && cycles < maxCycles) {

            System.out.println("\n--- CICLU # " + (cycles + 1) + " (Single-Cycle) ---");

            mipsSimulator.runSingleCycleStep();

            printDebugState(mipsSimulator);

            cycles++;
        }

        System.out.println("\n--- Rulare Single-Cycle Finalizată în " + cycles + " cicluri. ---");
    }

    private static void printDebugState(Simulator simulator) {

        int currentPC = simulator.getPC().getCurrentAddress();
        System.out.printf("PC (Adresa curentă): 0x%08X\n", currentPC);

        System.out.println("Starea Registrelor Cheie (R0-R31):");

        System.out.printf("$0 (zero): %-10d", simulator.getRegisterFile().readRegister(0));

        int[] keyRegisters = { 1, 2, 8, 16 };

        for (int i = 0; i < keyRegisters.length; i++) {
            int regNum = keyRegisters[i];
            int value = simulator.getRegisterFile().readRegister(regNum);

            System.out.printf("$%d (R%d): %-10d", regNum, regNum, value);
            if ((i + 2) % 4 == 0) {
                System.out.println();
                System.out.print("              ");
            }
        }

        int raValue = simulator.getRegisterFile().readRegister(31);
        System.out.printf("\n$31 (ra): %-10d\n", raValue);

        try {
            int rawNextInstr = simulator.getMemory().readWord(currentPC);
            System.out.printf("Următoarea Instrucțiune: 0x%08X\n", rawNextInstr);
        } catch (Exception e) {
            System.out.println("Următoarea Instrucțiune: Memorie invalidă.");
        }
    }
}