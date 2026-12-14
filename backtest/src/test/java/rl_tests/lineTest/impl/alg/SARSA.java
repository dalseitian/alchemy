package rl_tests.lineTest.impl.alg;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimate;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;
import rl_tests.lineTest.impl.LineAction;
import rl_tests.lineTest.impl.LineState;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/// SARSA is an algorithm used in reinforcement learning that updates the estimates of finite amounts of states by
/// slowly adjusting them by `alpha`.
///
/// The adjustment also includes the next state and outcome of it, hence the name
/// (State, Action, Reward, State\', Action\'). The factor of this _foreseeing_ is `epsilon`
///
/// Note: This is likely not an accurate implementation of SARSA, as this was only something that I wrote to see
/// if the agent can learn, so treat this as something that is kinda like SARSA, but it uses state values instead of
/// (state, action) pairs.
public class SARSA implements RLEstimator<LineState, LineAction> {
    private final float alpha = .01f;
    private final float epsilon = 1f;
    private final HashMap<Integer,Float> values = new HashMap<>();
    @Override
    public List<RLEstimate<LineState, LineAction>> estimate(LineState state, List<LineAction> availableActions) {

        List<RLEstimate<LineState, LineAction>> estimates = new LinkedList<>();

        for (LineAction action : availableActions) {
            estimates.add(estimate(state,action));
        }

        return estimates;
    }

    private RLEstimate<LineState,LineAction> estimate(LineState state, LineAction action) {

        int pos = state.position();
        switch (action) {
            case Left -> pos--;
            case Right -> pos++;
        }

        float val = getValue(pos);

        return new RLEstimate<>(state, action, val);
    }

    private float getValue(int key) {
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
        q = q + alpha*(reward + epsilon*estimate(new LineState(pos,false),action).value() - q);

        values.put(pos,q);
    }
}
