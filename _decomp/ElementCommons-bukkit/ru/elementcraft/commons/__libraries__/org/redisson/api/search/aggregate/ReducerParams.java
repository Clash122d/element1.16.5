// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

import java.util.Arrays;
import java.util.List;

public final class ReducerParams implements Reducer
{
    private String as;
    private String functionName;
    private List<String> args;
    
    ReducerParams(final String functionName, final String... args) {
        this.functionName = functionName;
        this.args = Arrays.asList(args);
    }
    
    @Override
    public Reducer as(final String alias) {
        this.as = alias;
        return this;
    }
    
    public String getAs() {
        return this.as;
    }
    
    public String getFunctionName() {
        return this.functionName;
    }
    
    public List<String> getArgs() {
        return this.args;
    }
}
