package rl_tests.nonlinear_state.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimate;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;

import java.util.ArrayList;
import java.util.List;

public class NLLinearEstimator implements RLEstimator<NLState,NLAction> {
    private float slope=0, bias = 0;

    private final float alphaSlope = .001f;
    private final float alphaBias = .001f;

    private float lastPos = 0;
    private float lastReward = 0;


    @Override
    public List<RLEstimate<NLState, NLAction>> estimate(NLState state, List<NLAction> availableActions) {
        List<RLEstimate<NLState,NLAction>> estimates = new ArrayList<>();
        for (NLAction action : availableActions) {
            estimates.add(new RLEstimate<>(state,action,estimate(state,action)));
        }

        return estimates;
    }

    private float estimate(NLState state, NLAction action) {
        float offset = 0;
        switch (action) {
            case Left -> offset = -1;
            case Right -> offset = 1;
        }
        return (state.position()+offset*.1f)*slope+bias;
    }

    @Override
    public void learn(NLState state, NLAction action, float reward) {
        float pos = state.position();
        switch(action) {
            case Left -> pos-=.1f;
            case Right -> pos+=.1f;
        }

        float targetSlope = (reward-lastReward)/(pos-lastPos);
        if (!Float.isFinite(targetSlope)) targetSlope = slope;

        slope = slope + alphaSlope * Math.min(Math.abs(pos),1) * (targetSlope - slope);
        bias = bias + alphaBias * (reward - estimate(state,action));

        lastPos = pos;
        lastReward = reward;
    }

    @Override
    public String toString() {
        return "Estimator(slope=" + slope + ", bias=" + bias + ")";
    }
}
