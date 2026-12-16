// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.List;
import java.util.Collection;

public class VoidSlotCallback implements SlotCallback<Void, Void>
{
    private final Object[] params;
    
    public VoidSlotCallback() {
        this(null);
    }
    
    public VoidSlotCallback(final Object[] params) {
        this.params = params;
    }
    
    @Override
    public Void onResult(final Collection<Void> result) {
        return null;
    }
    
    @Override
    public Object[] createParams(final List<Object> params) {
        if (this.params != null) {
            return this.params;
        }
        return super.createParams(params);
    }
}
