// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;

public class FunctionLibrary
{
    private final String name;
    private final String engine;
    private final String code;
    private final List<Function> functions;
    
    public FunctionLibrary(final String name, final String engine, final String code, final List<Function> functions) {
        this.name = name;
        this.engine = engine;
        this.code = code;
        this.functions = functions;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getEngine() {
        return this.engine;
    }
    
    public String getCode() {
        return this.code;
    }
    
    public List<Function> getFunctions() {
        return this.functions;
    }
    
    public enum Flag
    {
        NO_WRITES, 
        ALLOW_OOM, 
        ALLOW_STALE, 
        NO_CLUSTER;
    }
    
    public static class Function
    {
        private final String name;
        private final String description;
        private final List<Flag> flags;
        
        public Function(final String name, final String description, final List<Flag> flags) {
            this.name = name;
            this.description = description;
            this.flags = flags;
        }
        
        public List<Flag> getFlags() {
            return this.flags;
        }
        
        public String getDescription() {
            return this.description;
        }
        
        public String getName() {
            return this.name;
        }
    }
}
