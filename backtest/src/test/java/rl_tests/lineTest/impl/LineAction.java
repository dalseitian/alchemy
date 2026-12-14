package rl_tests.lineTest.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLAction;

/// Defines every possible action that can be taken by the agent
/// In LineEnvironment, an agent can go Left or Right by exactly one unit.
public enum LineAction implements RLAction {
    Left,
    Right
}
