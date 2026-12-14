package com.dalseitian.backtest.reinforcement_learning.generic;

import java.util.List;

/// Interface that defines an agent that can navigate through and process the rewards within an episodic environment
public interface RLAgent<Environment extends RLEnvironment> {
    RLAction<Environment> pickAction(RLState<Environment> state, List<RLAction<Environment>> actions);

    /// Informs the agent about the reward of a state-action pair
    void reward(RLState<Environment> state, RLAction<Environment> actionTaken, float reward);
}
