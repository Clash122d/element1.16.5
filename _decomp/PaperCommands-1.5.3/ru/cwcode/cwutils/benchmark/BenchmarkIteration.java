// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.benchmark;

import java.util.ArrayList;
import java.util.List;

public class BenchmarkIteration
{
    List<BenchmarkStage> stages;
    
    public BenchmarkIteration() {
        this.stages = new ArrayList<BenchmarkStage>();
    }
    
    public void newStage(final String stage, final Long time) {
        this.stopLastStage(time);
        this.addStage(stage, time);
    }
    
    public void stopLastStage(final Long time) {
        if (this.stages.size() == 0) {
            return;
        }
        final BenchmarkStage benchmarkStage = this.stages.get(this.stages.size() - 1);
        if (benchmarkStage.isStarted()) {
            benchmarkStage.stop(time);
        }
    }
    
    private void addStage(final String stage, final Long time) {
        this.stages.add(new BenchmarkStage(stage, time));
    }
}
