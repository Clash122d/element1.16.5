// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.List;
import java.util.Collection;

public class IntegerSlotCallback implements SlotCallback<Integer, Integer>
{
    private final Object[] params;
    
    public IntegerSlotCallback() {
        this(null);
    }
    
    public IntegerSlotCallback(final Object[] params) {
        this.params = params;
    }
    
    @Override
    public Integer onResult(final Collection<Integer> result) {
        return result.stream().mapToInt(r -> r).sum();
    }
    
    @Override
    public Object[] createParams(final List<Object> params) {
        if (this.params != null) {
            return this.params;
        }
        return super.createParams(params);
    }
}
