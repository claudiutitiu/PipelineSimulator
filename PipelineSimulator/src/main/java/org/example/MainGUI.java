package org.example;

import core.Simulator;
import hardware.Memory;
import parser.HaskellOutputLoader;
import GUI.PipelineGUI;

import javax.swing.*;
import java.io.IOException;

public class MainGUI {
    public static void main(String[] args) {
        Simulator mipsSimulator = new Simulator();
        loadProgram(mipsSimulator);
        SwingUtilities.invokeLater(() -> {
            new PipelineGUI(mipsSimulator);
        });
    }

    private static void loadProgram(Simulator mipsSimulator) {
        Memory dataMemory = mipsSimulator.getMemory();
        String programFilePath = "C:/Desktop/facultate/an3/sem1/SSC/Proiect_SSC/PipelineSimulator/src/main/java/org/example/test_hazarde.asm.txt";

        try {
            HaskellOutputLoader.loadProgram(dataMemory, programFilePath);
            System.out.println("Program MIPS încărcat cu succes!");
        } catch (IOException e) {
            System.err.println("Eroare la citirea fișierului de program: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                    "Eroare la încărcarea programului: " + e.getMessage(),
                    "Eroare",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        try {
            dataMemory.writeWord(0x00400028, 50);
            System.out.println("Memoria de Date inițializată: Adresa 0x00400028 = 50");
        } catch (Exception e) {
            System.err.println("Eroare la inițializarea memoriei de date: " + e.getMessage());
        }

        mipsSimulator.setMemory(dataMemory);
    }
}
