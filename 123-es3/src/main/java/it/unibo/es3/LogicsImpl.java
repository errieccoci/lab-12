package it.unibo.es3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Interface defining the logic for a slot-based application.
 */
public class LogicsImpl implements Logics {

    public static final String STAR = "*";
    private static final String SPACE = " ";
    private final Map<Integer, List<String>> matrix;

    /**
     * Costructor.
     * 
     * @param size size of a width
     */
    public LogicsImpl(final int size) {
        matrix = new HashMap<>();
        if (size <= 0) {
            throw new IllegalArgumentException("size not valid.");
        }
        for (int i = 0; i < size; i++) {
            matrix.put(i, new ArrayList<>());
            for (int y = 0; y < size; y++) {
                matrix.get(i).add(SPACE);
            }
        }
    }

    /**
     * The number of slots.
     *
     * @return the number of slots
     */
    @Override
    public int size() {
        return matrix.size();
    }

    /**
     * The current values for every slot.
     *
     * @return ordered list of the integers in each slot
     */
    @Override
    public Map<Integer, List<String>> values() {
        return new HashMap<>(matrix);
    }

    /**
     * The enabled/disabled states of each position.
     *
     * @return ordered booleans stating whether a slot is enabled
     */
    @Override
    public List<Boolean> enabledStates() {
        return matrix.values()
        .stream()
        .flatMap(list -> list.stream().map(STAR::equals))
        .collect(Collectors.toList());
    }

    /**
     * Increment the value of the specified slot.
     *
     * @param pair the slot to increment
     */
    @Override
    public void hit(final Pair<Integer, Integer> pair) {
        final int xPos = pair.x();
        final int yPos = pair.y();
        if (SPACE.equals(matrix.get(yPos).get(xPos))) {
            return;
        }

        for (int y = yPos - 1; y <= yPos + 1; y++) {
            for (int x = xPos - 1; x <= xPos + 1; x++) {
                if (0 <= x && x < matrix.size() && 0 <= y && y < matrix.size()) {
                    putString(new Pair<>(x, y), STAR);
                }
            }
        }
    }

    /**
     * Put a specific caracter in the matrix.
     * 
     * @param pair the coordinates. 
     * @param string the string to put into
     */
    public void putString(final Pair<Integer, Integer> pair, final String string) {
        if (!SPACE.equals(string) && !STAR.equals(string)) {
            throw new IllegalArgumentException("string not valid.");
        }
        matrix.get(pair.y()).set(pair.x(), string);
    }

    /**
     * Returns the current state as a string.
     *
     * @return the current state as a string
     */
    @Override
    public String result() {
        return matrix.toString();
    }

    /**
     * True if it is time to quit (i.e., all slots have the same value).
     *
     * @return whether it is time to quit
     */
    @Override
    public boolean toQuit() {
        return enabledStates().stream().allMatch(x -> x.equals(true));
    }
}
