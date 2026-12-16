// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item;

import com.saicone.rtag.util.ServerInstance;

public interface ItemMirror
{
    default float getDeprecationVersion() {
        return (float)(ServerInstance.MAJOR_VERSION + 1);
    }
    
    default float getMinVersion() {
        return 8.0f;
    }
    
    default void upgrade(final Object compound, final String id, final float from, final float to) {
    }
    
    default void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
    }
    
    default void downgrade(final Object compound, final String id, final float from, final float to) {
    }
    
    default void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
    }
}
