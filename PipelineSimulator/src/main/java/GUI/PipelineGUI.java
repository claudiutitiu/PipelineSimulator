package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import core.Simulator;
import hardware.PipelineRegister;
import hardware.RegisterFile;

public class PipelineGUI extends JFrame {

    private Simulator simulator;

    private JButton stepButton;
    private JButton runButton;
    private JTextArea registerDisplay;
    private JPanel pipelinePanel;

    public PipelineGUI(Simulator sim) {
        this.simulator = sim;
        setTitle("MIPS Pipeline Simulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        initializeComponents();
        layoutComponents();

        pack();
        setVisible(true);
        updateDisplay();
    }

    private void initializeComponents() {
        stepButton = new JButton("STEP (S)");
        runButton = new JButton("RUN (R)");

        registerDisplay = new JTextArea(10, 40);
        registerDisplay.setEditable(false);

        pipelinePanel = new JPanel();
        pipelinePanel.setLayout(new GridLayout(1, 5));

        stepButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stepSimulation();
            }
        });

        runButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runSimulation();
            }
        });
    }

    private void layoutComponents() {
        JPanel controlPanel = new JPanel();
        controlPanel.add(stepButton);
        controlPanel.add(runButton);
        add(controlPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Stări Pipeline"));
        centerPanel.add(pipelinePanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        JPanel registerPanel = new JPanel(new BorderLayout());
        registerPanel.setBorder(BorderFactory.createTitledBorder("Registre Generale"));
        registerPanel.add(new JScrollPane(registerDisplay), BorderLayout.CENTER);
        add(registerPanel, BorderLayout.SOUTH);
    }

    private String formatRegisters(RegisterFile rf) {
        StringBuilder sb = new StringBuilder();
        sb.append("Starea Registrelor (R0-R31):\n");
        sb.append("============================\n\n");

        for (int i = 0; i < 32; i++) {
            int value = rf.readRegister(i);
            sb.append(String.format("$%-2d (R%-2d): %-10d", i, i, value));

            if ((i + 1) % 4 == 0) {
                sb.append("\n");
            } else {
                sb.append("    ");
            }
        }

        return sb.toString();
    }

    private void stepSimulation() {
        if (!simulator.getPipeline().isFinished()) {
            simulator.runPipelineStep();
            updateDisplay();
        } else {
            JOptionPane.showMessageDialog(this, "Simularea s-a terminat.");
        }
    }

    private void runSimulation() {
        new Thread(() -> {
            while (!simulator.getPipeline().isFinished()) {
                simulator.runPipelineStep();
                SwingUtilities.invokeLater(() -> updateDisplay());

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            SwingUtilities
                    .invokeLater(() -> JOptionPane.showMessageDialog(PipelineGUI.this, "Simularea s-a terminat!"));
        }).start();
    }

    private void updateDisplay() {
        registerDisplay.setText(formatRegisters(simulator.getRegisterFile()));

        pipelinePanel.removeAll();

        pipelinePanel.add(createStageDisplay("IF/ID", simulator.getIfidRegister()));
        pipelinePanel.add(createStageDisplay("ID/EX", simulator.getIdexRegister()));
        pipelinePanel.add(createStageDisplay("EX/MEM", simulator.getExmemRegister()));
        pipelinePanel.add(createStageDisplay("MEM/WB", simulator.getMemwbRegister()));

        pipelinePanel.revalidate();
        pipelinePanel.repaint();

        setTitle("MIPS Pipeline Simulator - Ciclu #" + simulator.getPipeline().getCycleCount());
    }

    private JComponent createStageDisplay(String stageName, PipelineRegister reg) {
        JTextArea area = new JTextArea(15, 15);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 11));

        StringBuilder content = new StringBuilder();
        content.append(stageName).append("\n");
        content.append("================\n");

        if (reg.getReadInstruction() != null) {
            content.append("Instr: ").append(reg.getReadInstruction().getName()).append("\n");
        } else {
            content.append("Instr: NOP\n");
        }

        area.setText(content.toString());
        return new JScrollPane(area);
    }
}