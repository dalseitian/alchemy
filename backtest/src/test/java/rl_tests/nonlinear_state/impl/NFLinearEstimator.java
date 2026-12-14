package rl_tests.nonlinear_state.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimate;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;

import java.util.ArrayList;
import java.util.List;

/// This is an estimator that uses some kind of linear regression between the last 2 (state,action) pairs.
/// The estimated line will approach towards the target line with a super steady rate, that is `alphaSlope` for the
/// slope and `alphaBias` for the constant.
public class NFLinearEstimator implements RLEstimator<NFState, NFAction> {
    private float slope=0, bias = 0;

    private int step = 1;
    private final float alphaSlope = .001f;
    private final float alphaBias = .001f;

    private float lastPos = 0;
    private float lastReward = 0;


    @Override
    public List<RLEstimate<NFState, NFAction>> estimate(NFState state, List<NFAction> availableActions) {
        List<RLEstimate<NFState, NFAction>> estimates = new ArrayList<>();
        for (NFAction action : availableActions) {
            estimates.add(new RLEstimate<>(state,action,estimate(state,action)));
        }

        return estimates;
    }

    private float estimate(NFState state, NFAction action) {
        float offset = 0;
        switch (action) {
            case Left -> offset = -1;
            case Right -> offset = 1;
        }
        return (state.position()+offset*.1f)*slope+bias;
    }

    @Override
    public void learn(NFState state, NFAction action, float reward) {
        float pos = state.position();
        switch(action) {
            case Left -> pos-=.1f;
            case Right -> pos+=.1f;
        }

        float targetSlope = (reward-lastReward)/(pos-lastPos);
        if (!Float.isFinite(targetSlope)) targetSlope = slope;

        slope = slope + alphaSlope * (1f/step) * Math.min(Math.abs(pos),1) * (targetSlope - slope);
        bias = bias + alphaBias * (1f/step) * (reward - estimate(state,action));

        lastPos = pos;
        lastReward = reward;

        step = (step+1) % 1000;
        if (step==0) step = 1;
    }

    @Override
    public String toString() {
        return "Estimator(slope=" + slope + ", bias=" + bias + ")";
    }
}
