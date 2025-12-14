package it.unibo.es2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

/**
 * Interface defining the logic for a slot-based application.
 */
public class LogicsImpl implements Logics {

    private static final String SPACE = " ";
    private static final String STAR = "*";
    private final Map<Integer, String> mappa;
    private final int size;

    /**
     * Costructor.
     * 
     * @param pair the side of the matrix.
     */
    public LogicsImpl(final int pair) {
        final int sizee = pair * pair;
        this.size = pair;
        mappa = new HashMap<>(sizee);

        for (int i = 0; i < sizee; i++) {
            mappa.put(i, SPACE);
        }
    }

    /**
     * The number of slots.
     *
     * @return the number of slots
     */
    @Override
    public int size() {
        return mappa.size();
    }

    /**
     * The current values for every slot.
     *
     * @return ordered list of the integers in each slot
     */
    private List<String> values() {
        return mappa.entrySet().stream().map(Entry::getValue).collect(Collectors.toList());
    }

    /**
     * The enabled/disabled states of each position.
     *
     * @return ordered booleans stating whether a slot is enabled
     */
    @Override
    public List<Boolean> enabledStates() {
        return values().stream().map(SPACE::equals).collect(Collectors.toList());
    }

    /**
     * Increment the value of the specified slot.
     *
     * @param elem the slot to increment
     * @return the new value a button should show after being pressed
     */
    @Override
    public String hit(final Pair<Integer, Integer> elem) {
        final String newc = SPACE.equals(mappa.get(elem.y() * size + elem.x())) ? STAR : SPACE;
        mappa.put(elem.x() + size * elem.y(), newc);
        return newc;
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
