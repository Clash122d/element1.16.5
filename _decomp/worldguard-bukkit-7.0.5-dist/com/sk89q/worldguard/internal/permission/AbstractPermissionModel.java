// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.permission;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.internal.PermissionModel;

public abstract class AbstractPermissionModel implements PermissionModel
{
    private final Actor sender;
    
    protected AbstractPermissionModel(final Actor sender) {
        Preconditions.checkNotNull((Object)sender);
        this.sender = sender;
    }
    
    public Actor getSender() {
        return this.sender;
    }
    
    protected boolean hasPluginPermission(final String permission) {
        return this.getSender().hasPermission("worldguard." + permission);
    }
}
