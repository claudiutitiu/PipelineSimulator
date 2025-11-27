package org.example;

import core.Simulator;
import parser.HaskellOutputLoader;

import java.io.IOException;

public class Main {
    static Simulator mipsSimulator;

    public static void main(String[] args) {

        mipsSimulator = new Simulator();

        if (args.length == 0) {
            System.err.println("Eroare: Vă rugăm să specificați modul de execuție (singleCycle sau pipelineNaiv).");
            return;
        }

        //addi $1, $0, 5
        //nop
        //nop
        //addi $2, $0, 7
        //nop
        //nop
        //add $8, $1, $2
        //sw $3, 4($0)
        loadProgram();


        if (args[0].equals("singleCycle")) {
            runSingleCycle();
        } else if (args[0].equals("pipelineNaiv")) {
            runPipelineNaiv();
        }

    }

    private static void loadProgram(){
        String programFilePath = "C:/Desktop/facultate/an3/sem1/SSC/Proiect_SSC/PipelineSimulator/src/main/java/org/example/test_program.asm.txt";

        //addi $1, $0, 5
        //nop
        //nop
        //addi $2, $0, 7
        //nop
        //nop
        //add $8, $1, $2
        //sw $3, 4($0)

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