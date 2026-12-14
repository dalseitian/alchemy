package rl_tests.nonfinite_states.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimate;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/// This is an estimator that converts the continuous field into tiny increments of countable fragments and binds values
/// with each (state fragment, action) pair, and evaluates a floating point by linearly interpolating the two closest
/// samples.
public class NFLinearEstimator implements RLEstimator<NFState, NFAction> {
    private final float alpha = .001f;
    private final float resolution = .1f;
    private final HashMap<FStateActionPair,Float> values = new HashMap<>();

    @Override
    public List<RLEstimate<NFState, NFAction>> estimate(NFState state, List<NFAction> availableActions) {
        List<RLEstimate<NFState, NFAction>> estimates = new ArrayList<>();
        for (NFAction action : availableActions) {
            estimates.add(new RLEstimate<>(state,action,estimate(state,action)));
        }

        return estimates;
    }

    private float estimate(NFState state, NFAction action) {
        float position = state.position()*resolution;
        int floor = (int)Math.floor(position);
        int neighbor = floor+1;
        float t = position-floor;

        return
            getValue(new FStateActionPair(floor,action)) * (1-t) +
            getValue(new FStateActionPair(neighbor, action)) * t;
    }

    private float getValue(FStateActionPair pair) {
        if (!values.containsKey(pair)) {
            values.put(pair, 0f);
        }
        return values.get(pair);
    }

    @Override
    public void learn(NFState state, NFAction action, float reward) {
        float pos = state.position()*resolution;
        int floor = (int)Math.floor(pos);
        int neighbor = floor+1;

        float t = pos-floor;

        float qf = values.get(new FStateActionPair(floor,action));
        float qn = values.get(new FStateActionPair(neighbor, action));

        qf = qf + alpha * (1-t) * (reward - qf);
        qn = qn + alpha * t * (reward - qn);

        values.put(new FStateActionPair(floor,action), qf);
        values.put(new FStateActionPair(neighbor, action), qn);
    }
}
