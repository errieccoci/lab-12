package it.unibo.es2;

import java.util.List;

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
     * The enabled/disabled states of each position.
     *
     * @return ordered booleans stating whether a slot is enabled
     */
    List<Boolean> enabledStates();

    /**
     * Increment the value of the specified slot.
     *
     * @param elem the slot to increment
     * @return the new value a button should show after being pressed
     */
    String hit(Pair<Integer, Integer> elem);

    /**
     * True if it is time to quit (i.e., all slots have the same value).
     *
     * @return whether it is time to quit
     */
    boolean toQuit();
}
