// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class FunctionStats
{
    private final RunningFunction runningFunction;
    private final Map<String, Engine> engines;
    
    public FunctionStats(final RunningFunction runningFunction, final Map<String, Engine> engines) {
        this.runningFunction = runningFunction;
        this.engines = engines;
    }
    
    public RunningFunction getRunningFunction() {
        return this.runningFunction;
    }
    
    public Map<String, Engine> getEngines() {
        return this.engines;
    }
    
    public static class Engine
    {
        private final Long libraries;
        private final Long functions;
        
        public Engine(final Long libraries, final Long functions) {
            this.libraries = libraries;
            this.functions = functions;
        }
        
        public Long getLibraries() {
            return this.libraries;
        }
        
        public Long getFunctions() {
            return this.functions;
        }
    }
    
    public static class RunningFunction
    {
        private final String name;
        private final List<Object> command;
        private final Duration duration;
        
        public RunningFunction(final String name, final List<Object> command, final Duration duration) {
            this.name = name;
            this.command = command;
            this.duration = duration;
        }
        
        public String getName() {
            return this.name;
        }
        
        public List<Object> getCommand() {
            return this.command;
        }
        
        public Duration getDuration() {
            return this.duration;
        }
    }
}
