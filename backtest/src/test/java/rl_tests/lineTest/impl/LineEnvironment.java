package rl_tests.lineTest.impl;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEnvironment;

/// A test environment of which the goal is to reach to the number 10.
/// The agent can go 1 unit to the left or to the right.
///
/// The episode ends when the agent reaches to 10 or -10, every action has a reward of -1, except if you land on 10,
/// you get a non-negative reward.
public class LineEnvironment implements RLEnvironment<LineState,LineAction> {
    private int position = 0;
    private Random random = new SecureRandom();
    @Override
    public void initializeEpisode() {
        position = random.nextInt(-3,3);
    }

    @Override
    public LineState getState() {
        return new LineState(position, position >= 10 || position<=-10);
    }

    @Override
    public List<LineAction> getActions() {
        return List.of(LineAction.Left,LineAction.Right);
    }

    @Override
    public List<LineAction> getActions(LineState state) {
        return getActions();
    }

    @Override
    public float step(LineAction action) {
        switch (action) {
            case LineAction.Left:
                position--;
                break;
            case LineAction.Right:
                position++;
                break;
        }
        if (position<10) return -1;
        return 100;
    }
}
