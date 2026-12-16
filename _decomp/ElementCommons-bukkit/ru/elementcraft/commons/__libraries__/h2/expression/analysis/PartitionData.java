// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public final class PartitionData
{
    private Object data;
    private Value result;
    private HashMap<Integer, Value> orderedResult;
    
    PartitionData(final Object data) {
        this.data = data;
    }
    
    Object getData() {
        return this.data;
    }
    
    Value getResult() {
        return this.result;
    }
    
    void setResult(final Value result) {
        this.result = result;
        this.data = null;
    }
    
    HashMap<Integer, Value> getOrderedResult() {
        return this.orderedResult;
    }
    
    void setOrderedResult(final HashMap<Integer, Value> orderedResult) {
        this.orderedResult = orderedResult;
        this.data = null;
    }
}
