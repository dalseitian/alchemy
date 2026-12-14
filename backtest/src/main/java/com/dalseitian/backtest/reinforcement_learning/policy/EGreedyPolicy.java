package com.dalseitian.backtest.reinforcement_learning.policy;

import com.dalseitian.backtest.reinforcement_learning.generic.*;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;

/// Epsilon-Greedy policy refers to a policy that takes the action with the best expected outcome most of the time,
/// and picks a completely random action with a small probability of `epsilon`
public class EGreedyPolicy<State extends RLState, Action extends RLAction> implements RLPolicy<State, Action> {
    private final Random random = new SecureRandom();
    private final float epsilon;
    public EGreedyPolicy(float epsilon) {
        this.epsilon = epsilon;
    }

    @Override
    public Action pickAction(State state, List<RLEstimate<State, Action>> availableActions) {

        if (random.nextFloat()<epsilon) {
            return availableActions.get(random.nextInt(availableActions.size())).action();
        }

        RLEstimate<State, Action> bestAction = availableActions.getFirst();
        for (RLEstimate<State, Action> action : availableActions) {
            if (action.value()>bestAction.value()) {
                bestAction = action;
            }
        }

        return bestAction.action();
    }
}
