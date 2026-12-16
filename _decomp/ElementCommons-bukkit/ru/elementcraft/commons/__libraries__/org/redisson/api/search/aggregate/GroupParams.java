// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class GroupParams implements GroupBy
{
    private List<String> fieldNames;
    private List<Reducer> reducers;
    
    GroupParams(final List<String> fieldNames) {
        this.reducers = Collections.emptyList();
        this.fieldNames = fieldNames;
    }
    
    @Override
    public GroupBy reducers(final Reducer... reducers) {
        this.reducers = Arrays.asList(reducers);
        return this;
    }
    
    public List<String> getFieldNames() {
        return this.fieldNames;
    }
    
    public List<Reducer> getReducers() {
        return this.reducers;
    }
}
