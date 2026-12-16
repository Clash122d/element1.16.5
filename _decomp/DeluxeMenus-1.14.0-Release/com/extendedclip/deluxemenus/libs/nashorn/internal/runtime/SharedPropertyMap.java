// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.lang.invoke.SwitchPoint;

public final class SharedPropertyMap extends PropertyMap
{
    private SwitchPoint switchPoint;
    private static final long serialVersionUID = 2166297719721778876L;
    
    SharedPropertyMap(final PropertyMap map) {
        super(map);
        this.switchPoint = new SwitchPoint();
    }
    
    @Override
    public void propertyChanged(final Property property) {
        this.invalidateSwitchPoint();
        super.propertyChanged(property);
    }
    
    @Override
    synchronized boolean isValidSharedProtoMap() {
        return this.switchPoint != null;
    }
    
    @Override
    synchronized SwitchPoint getSharedProtoSwitchPoint() {
        return this.switchPoint;
    }
    
    synchronized void invalidateSwitchPoint() {
        if (this.switchPoint != null) {
            assert !this.switchPoint.hasBeenInvalidated();
            SwitchPoint.invalidateAll(new SwitchPoint[] { this.switchPoint });
            this.switchPoint = null;
        }
    }
}
