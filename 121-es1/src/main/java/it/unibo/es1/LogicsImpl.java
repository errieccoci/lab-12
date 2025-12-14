package it.unibo.es1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of the Logics interface.
 */
public class LogicsImpl implements Logics {

    //private static final String ERROR_MESSAGE = "Unimplemented method";
    private final List<Integer> buttonList;

    /**
     * Constructor.
     *
     * @param size the size of the logics
     */
    public LogicsImpl(final int size) {
        if (size > 0) {
            buttonList = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                buttonList.add(0);
            }
        } else {
            throw new IllegalArgumentException("size is less/equal to 0.");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int size() {
        return buttonList.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Integer> values() {
        return new ArrayList<>(buttonList);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Boolean> enabledStates() {
        return buttonList.stream().map(x -> x < buttonList.size()).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hit(final int elem) {
        final int newValue = buttonList.get(elem) + (enabledStates().get(elem) ? 1 : 0);
        buttonList.set(elem, newValue);
        return newValue;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String result() {
        return buttonList.stream().map(Object::toString).collect(Collectors.joining(",", "<<", ">>"));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean toQuit() {
        return buttonList.stream().allMatch(x -> buttonList.getFirst().equals(x));
    }
}
