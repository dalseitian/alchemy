package rl_tests.lineTest.impl.alg;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimate;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;
import rl_tests.lineTest.impl.LineAction;
import rl_tests.lineTest.impl.LineState;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/// SARSA is an algorithm used in reinforcement learning that updates the estimates of finite amounts of states by
/// slowly adjusting them by `alpha`. The name comes from (State, Action, Reward, State\', Action\'), which means
/// SARSA updates the estimates without waiting for the end of the episode, unlike the Monte Carlos.
///
/// Note: This is likely not an accurate implementation of SARSA, as this was only something that I wrote to see
/// if the agent can learn, so treat this as something that is kinda like SARSA.
public class SARSA implements RLEstimator<LineState, LineAction> {
    private final float alpha = .01f;
    private final float epsilon = .5f;

    private final HashMap<StateActionPair,Float> values = new HashMap<>();

    @Override
    public List<RLEstimate<LineState, LineAction>> estimate(LineState state, List<LineAction> availableActions) {

        List<RLEstimate<LineState, LineAction>> estimates = new LinkedList<>();

        for (LineAction action : availableActions) {
            estimates.add(estimate(state,action));
        }

        return estimates;
    }

    private RLEstimate<LineState,LineAction> estimate(LineState state, LineAction action) {
        float val = getValue(new StateActionPair(state,action));
        return new RLEstimate<>(state, action, val);
    }

    private float getValue(StateActionPair key) {
        if (!values.containsKey(key))
            values.put(key,0f);

        return values.get(key);
    }

    @Override
    public void learn(LineState state, LineAction action, float reward) {
        int pos = state.position();
        switch (action) {
            case Left -> pos--;
            case Right -> pos++;
        }

        float q = estimate(state,action).value();
        float nextEstimate = 0;

        if (!state.isTerminal()) nextEstimate = estimate(new LineState(pos,pos>=10 || pos<=-10),action).value();
        q = q + alpha*(reward + epsilon*nextEstimate - q);

        values.put(new StateActionPair(state,action),q);
    }
}
