package it.unibo.es3;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.io.Serial;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * GUI for the game.
 */
public final class GUI extends JFrame {

    @Serial
    private static final long serialVersionUID = 1L;
    private final Map<JButton, Pair<Integer, Integer>> mappa = new HashMap<>();
    private final Map<Integer, List<JButton>> matrix = new HashMap<>();
    private final Random random = new Random(); 
    private final transient LogicsImpl logic;

    /**
     * Constructor.
     *
     * @param width the size of the grid
     */
    public GUI(final int width) {
        logic = new LogicsImpl(width);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        // Create a panel with a grid layout
        final JPanel panel = new JPanel(new GridLayout(width, width));
        this.getContentPane().add(panel);
        // Create buttons and add them to the panel
        for (int i = 0; i < width; i++) {
            matrix.put(i, new ArrayList<>());
            for (int j = 0; j < width; j++) {
                final var pos = new Pair<>(j, i);
                final JButton button = new JButton();
                matrix.get(i).add(button);
                mappa.put(button, pos);
                button.setText(" ");
                button.addActionListener(e -> {
                   logic.hit(mappa.get(button));
                   update();
                   if (logic.toQuit()) {
                        dispose();
                   }
                });
                panel.add(button);
            }
        }

        for (int i = 0; i < 3; i++) {
            logic.putString(
                new Pair<>(random.nextInt(0, width), random.nextInt(0, width)),
                LogicsImpl.STAR
            );
        }
        update();
        pack();
        this.setVisible(true);
    }

    private void update() {
        final var buttons = new ArrayList<>(mappa.keySet());
        for (final var button : buttons) {
            int y = -1;
            for (final var entry : matrix.entrySet()) {
                if (entry.getValue().contains(button)) {
                    y = entry.getKey();
                    break;
                }
            }
            if (y == -1) {
                continue;
            }
            final int x = matrix.get(y).indexOf(button);
            if (LogicsImpl.STAR.equals(logic.values().get(y).get(x))) {
                button.setText(LogicsImpl.STAR);
            }
        }

    }
}
