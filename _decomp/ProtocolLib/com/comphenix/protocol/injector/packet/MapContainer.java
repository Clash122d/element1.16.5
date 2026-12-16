// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.packet;

import com.google.common.base.Preconditions;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;

public class MapContainer
{
    private final FieldAccessor modCountField;
    private int lastModCount;
    private final Object source;
    private boolean changed;
    
    public MapContainer(final Object source) {
        this.source = source;
        this.changed = false;
        Preconditions.checkNotNull((Object)(this.modCountField = Accessors.getFieldAccessorOrNull(source.getClass(), "modCount", Integer.TYPE)), (Object)("unable to retrieve modCount field for " + source.getClass()));
        this.lastModCount = this.getModificationCount();
    }
    
    public boolean hasChanged() {
        this.checkChanged();
        return this.changed;
    }
    
    public void setChanged(final boolean changed) {
        this.changed = changed;
    }
    
    protected void checkChanged() {
        if (!this.changed && this.getModificationCount() != this.lastModCount) {
            this.lastModCount = this.getModificationCount();
            this.changed = true;
        }
    }
    
    private int getModificationCount() {
        return (int)this.modCountField.get(this.source);
    }
}
