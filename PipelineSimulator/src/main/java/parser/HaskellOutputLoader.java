package parser;

import hardware.Memory;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class HaskellOutputLoader {
    private static final String SEP = " ";

    public static void loadProgram(Memory memory, String outputFilePath) throws FileNotFoundException {
        int currentPC = Memory.CODE_START_ADDRESS;

        try (Scanner scanner = new Scanner(new File(outputFilePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty())
                    continue;

                int encodedInstruction = parseBinaryLine(line);

                memory.writeWord(currentPC, encodedInstruction);

                currentPC += 4;
            }
        }

        memory.setInstructionEndAddress(currentPC);

        System.out.println("Instrucțiunile codificate au fost încărcate în memorie de la " +
                String.format("0x%08X", Memory.CODE_START_ADDRESS) +
                " până la " + String.format("0x%08X", currentPC - 4));
    }

    private static int parseBinaryLine(String line) {
        String fullBinaryString = line.replaceAll(SEP, "");

        if (fullBinaryString.length() != 32) {
            System.err.println("Avertisment: Linia nu are 32 de biți: " + line);
            return 0;
        }

        long instructionLong = Long.parseUnsignedLong(fullBinaryString, 2);

        return (int) instructionLong;
    }
}
