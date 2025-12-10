package hazards;

import hardware.ID_EX_Register;
import hardware.EX_MEM_Register;
import hardware.MEM_WB_Register;
import hardware.ControlSignals;

public class ForwardingUnit {

    // Returnează un cod care indică sursa de forwarding (0: None, 1: EX/MEM, 2:
    // MEM/WB)
    public ForwardingSignals checkForwarding(ID_EX_Register idex, EX_MEM_Register exmem, MEM_WB_Register memwb) {

        if (idex.getReadInstruction() == null) {
            return new ForwardingSignals();
        }

        ForwardingSignals signals = new ForwardingSignals();

        int rs = idex.getReadInstruction().getSourceRegister1();
        int rt = idex.getReadInstruction().getSourceRegister2();

        int exMemRd = exmem.getReadDestinationRegister();
        boolean exMemRegWrite = exmem.getReadControl().RegWrite;

        int memWbRd = memwb.getReadDestinationRegister();
        boolean memWbRegWrite = memwb.getReadControl().RegWrite;

        // hazard EX/MEM
        if (exMemRegWrite && exMemRd != 0) {
            if (exMemRd == rs)
                signals.setForwardA(1);
            if (exMemRd == rt)
                signals.setForwardB(1);
        }

        // hazard MEM/WB
        if (memWbRegWrite && memWbRd != 0) {
            if (memWbRd == rs && signals.getForwardA() == 0) {
                signals.setForwardA(2);
            }

            if (memWbRd == rt && signals.getForwardB() == 0) {
                signals.setForwardB(2);
            }
        }

        return signals;
    }
}