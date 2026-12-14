package rl_tests.nonfinite_states.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEnvironment;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;

/// The same `LineEnvironment` implemented to have continuous/non-finite states.
/// When an agent takes an action, it can go towards that direction in a small, random amount.
public class NFEnvironment implements RLEnvironment<NFState, NFAction> {
    private float position;
    private final Random random = new SecureRandom();
    @Override
    public void initializeEpisode() {
        position = 0;
    }

    @Override
    public NFState getState() {
        return new NFState(position,Math.abs(position)>=10);
    }

    @Override
    public List<NFAction> getActions() {
        return List.of(NFAction.Left, NFAction.Right);
    }

    @Override
    public float step(NFAction action) {
        float delta = 0;
        switch (action) {
            case Left:
                delta = -1;
                break;
            case Right:
                delta = 1;
                break;
        }
        position += delta * random.nextFloat(.1f,.4f);
        if (position<10) return -.1f;
        return 100;
    }

    @Override
    public List<NFAction> getActions(NFState state) {
        return getActions();
    }
}
