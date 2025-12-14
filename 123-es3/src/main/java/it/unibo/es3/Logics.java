package it.unibo.es3;

import java.util.List;
import java.util.Map;

/**
 * Interface defining the logic for a slot-based application.
 */
public interface Logics {

    /**
     * The number of slots.
     *
     * @return the number of slots
     */
    int size();

    /**
     * The current values for every slot.
     *
     * @return ordered list of the integers in each slot
     */
    Map<Integer, List<String>> values();

    /**
     * The enabled/disabled states of each position.
     *
     * @return ordered booleans stating whether a slot is enabled
     */
    List<Boolean> enabledStates();

    /**
     * Increment the value of the specified slot.
     *
     * @param pair the slot to increment
     */
    void hit(Pair<Integer, Integer> pair);

    /**
     * Returns the current state as a string.
     *
     * @return the current state as a string
     */
    String result();

    /**
     * True if it is time to quit (i.e., all slots have the same value).
     *
     * @return whether it is time to quit
     */
    boolean toQuit();
}
