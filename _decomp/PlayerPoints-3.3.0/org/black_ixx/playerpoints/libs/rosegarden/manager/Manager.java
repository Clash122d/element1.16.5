// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.manager;

import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public abstract class Manager
{
    protected final RosePlugin rosePlugin;
    
    public Manager(final RosePlugin rosePlugin) {
        this.rosePlugin = rosePlugin;
    }
    
    public abstract void reload();
    
    public abstract void disable();
}
