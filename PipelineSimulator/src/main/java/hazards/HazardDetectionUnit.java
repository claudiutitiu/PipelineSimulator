package hazards;

import hardware.ID_EX_Register;
import hardware.IF_ID_Register;

public class HazardDetectionUnit {
    public boolean shouldStall(IF_ID_Register ifid, ID_EX_Register idex) {
        boolean lwInEX = idex.getReadControl().MemRead;
        if (!lwInEX) {
            return false;
        }

        int lwDestReg = idex.getReadInstruction().getDestinationRegister();
        if (lwDestReg == 0) {
            return false;
        }

        int nextInstrRS = ifid.getReadInstruction().getSourceRegister1();
        int nextInstrRT = ifid.getReadInstruction().getSourceRegister2();
        if (lwDestReg == nextInstrRS || lwDestReg == nextInstrRT) {
            return true;
        }

        return false;
    }
}
