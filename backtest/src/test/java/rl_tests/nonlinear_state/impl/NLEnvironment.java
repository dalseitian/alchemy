package rl_tests.nonlinear_state.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEnvironment;

import java.util.List;

public class NLEnvironment implements RLEnvironment<NLState,NLAction> {
    private float position;
    @Override
    public void initializeEpisode() {
        position = 0;
    }

    @Override
    public NLState getState() {
        return new NLState(position,Math.abs(position)>=10);
    }

    @Override
    public List<NLAction> getActions() {
        return List.of(NLAction.Left,NLAction.Right);
    }

    @Override
    public float step(NLAction action) {
        switch (action) {
            case Left:
                position -= 0.1f;
                break;
            case Right:
                position += 0.1f;
                break;
        }

        if (position<10) return -.1f;
        return 100;
    }

    @Override
    public List<NLAction> getActions(NLState state) {
        return getActions();
    }
}
