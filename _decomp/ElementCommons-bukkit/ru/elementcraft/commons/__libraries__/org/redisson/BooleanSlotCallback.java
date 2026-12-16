// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.List;
import java.util.Collection;

public class BooleanSlotCallback implements SlotCallback<Boolean, Boolean>
{
    private final Object[] params;
    
    public BooleanSlotCallback() {
        this(null);
    }
    
    public BooleanSlotCallback(final Object[] params) {
        this.params = params;
    }
    
    @Override
    public Boolean onResult(final Collection<Boolean> res) {
        return res.contains(true);
    }
    
    @Override
    public Object[] createParams(final List<Object> params) {
        if (this.params != null) {
            return this.params;
        }
        return super.createParams(params);
    }
}
