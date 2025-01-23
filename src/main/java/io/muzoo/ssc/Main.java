package io.muzoo.ssc;

import io.muzoo.ssc.assignment.tracker.SscAssignment;


public class Main extends SscAssignment {

    public static void main(String[] args) {
        RunnerConfig runnerConfig = new RunnerConfig(args);
        runnerConfig.run();
    }
}
