package com.dalseitian.backtest.reinforcement_learning.generic;

/// The base interface that can be used to write custom loggers for episodic environments
public interface RLLogger<Environment extends RLEnvironment> {
    /// Invoked every step after an agent takes an action `actionTaken` in the given state `state` and receives the
    /// reward `reward`
    void logStep(RLState<Environment> state, RLAction<Environment> actionTaken, float reward);

    /// Invoked once after an episode ends
    void logEpisodeEnd();
}
