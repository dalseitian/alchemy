package rl_tests.lineTest.impl.alg;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimate;
import com.dalseitian.backtest.reinforcement_learning.generic.RLPolicy;
import rl_tests.lineTest.impl.*;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;

public class EGreedyPolicy implements RLPolicy<LineState, LineAction> {
    private final Random random = new SecureRandom();
    private final float epsilon;
    public EGreedyPolicy(float epsilon) {
        this.epsilon = epsilon;
    }

    @Override
    public LineAction pickAction(LineState state, List<RLEstimate<LineState, LineAction>> availableActions) {

        if (random.nextFloat()<epsilon) {
            return availableActions.get(random.nextInt(availableActions.size())).action;
        }

        RLEstimate<LineState, LineAction> bestAction = availableActions.getFirst();
        for (RLEstimate<LineState, LineAction> action : availableActions) {
            if (action.value>bestAction.value) {
                bestAction = action;
            }
        }

        return bestAction.action;
    }
}
