// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.List;
import java.util.Collection;

public class LongSlotCallback implements SlotCallback<Long, Long>
{
    private final Object[] params;
    
    public LongSlotCallback() {
        this(null);
    }
    
    public LongSlotCallback(final Object[] params) {
        this.params = params;
    }
    
    @Override
    public Long onResult(final Collection<Long> result) {
        return result.stream().mapToLong(r -> r).sum();
    }
    
    @Override
    public Object[] createParams(final List<Object> params) {
        if (this.params != null) {
            return this.params;
        }
        return super.createParams(params);
    }
}
