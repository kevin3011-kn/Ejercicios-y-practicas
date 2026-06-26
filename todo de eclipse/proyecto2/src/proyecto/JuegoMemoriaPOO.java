package proyecto;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class JuegoMemoriaPOO {
    private static final int MATRIX_SIZE = 2;
    private static final Color DEFAULT_COLOR = Color.WHITE;
    private static final Color LIT_COLOR = Color.GREEN;

    private JFrame frame;
    private JButton[][] buttons;
    private List<Integer> sequence;
    private int sequenceIndex;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    JuegoMemoriaPOO game = new JuegoMemoriaPOO();
                    game.start();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void start() {
        initialize();
        startGame();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contentPane = new JPanel();
        frame.setContentPane(contentPane);
        contentPane.setLayout(new GridLayout(MATRIX_SIZE, MATRIX_SIZE));

        buttons = new JButton[MATRIX_SIZE][MATRIX_SIZE];
        sequence = new ArrayList<>();
        sequenceIndex = 0;

        initializeButtons(contentPane);
    }

    private void initializeButtons(JPanel panel) {
        for (int row = 0; row < MATRIX_SIZE; row++) {
            for (int col = 0; col < MATRIX_SIZE; col++) {
                JButton button = new JButton();
                button.setBackground(DEFAULT_COLOR);
                button.addActionListener(new ButtonClickListener());
                buttons[row][col] = button;
                panel.add(button);
            }
        }
    }

    private void startGame() {
        sequence.clear();
        sequenceIndex = 0;
        generateNextSequence();
        playSequence();
    }

    private void generateNextSequence() {
        Random random = new Random();
        int nextSection = random.nextInt(MATRIX_SIZE * MATRIX_SIZE);
        sequence.add(nextSection);
    }

    private void playSequence() {
        setButtonsEnabled(false);

        for (Integer section : sequence) {
            illuminateSection(section);
            waitTime(1000); // Espera 1 segundo
            restoreSection(section);
            waitTime(500); // Espera 0.5 segundos entre secciones
        }

        setButtonsEnabled(true);
    }

    private void illuminateSection(int section) {
        int row = section / MATRIX_SIZE;
        int col = section % MATRIX_SIZE;
        buttons[row][col].setBackground(LIT_COLOR);
    }

    private void restoreSection(int section) {
        int row = section / MATRIX_SIZE;
        int col = section % MATRIX_SIZE;
        buttons[row][col].setBackground(DEFAULT_COLOR);
    }

    private void setButtonsEnabled(boolean enabled) {
        for (int row = 0; row < MATRIX_SIZE; row++) {
            for (int col = 0; col < MATRIX_SIZE; col++) {
                buttons[row][col].setEnabled(enabled);
            }
        }
    }

    private void checkButtonClicked(int section) {
        if (section == sequence.get(sequenceIndex)) {
            sequenceIndex++;

            if (sequenceIndex == sequence.size()) {
                JOptionPane.showMessageDialog(frame, "¡Secuencia correcta! Siguiente ronda.");
                generateNextSequence();
                sequenceIndex = 0;
                playSequence();
            }
        } else {
            JOptionPane.showMessageDialog(frame, "¡Secuencia incorrecta! Fin del juego.");
            System.exit(0);
        }
    }

    private void waitTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            JButton clickedButton = (JButton) e.getSource();
            int section = -1;

            for (int row = 0; row < MATRIX_SIZE; row++) {
                for (int col = 0; col < MATRIX_SIZE; col++) {
                    if (buttons[row][col] == clickedButton) {
                        section = row * MATRIX_SIZE + col;
                        break;
                    }
                }
            }

            checkButtonClicked(section);
        }
    }
}       