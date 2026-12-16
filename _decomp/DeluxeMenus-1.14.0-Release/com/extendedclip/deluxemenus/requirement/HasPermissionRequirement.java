// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import com.extendedclip.deluxemenus.menu.MenuHolder;

public class HasPermissionRequirement extends Requirement
{
    private final String perm;
    private final boolean invert;
    
    public HasPermissionRequirement(final String permission, final boolean invert) {
        this.perm = permission;
        this.invert = invert;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        final String check = holder.setPlaceholders(this.perm);
        if (this.invert) {
            return !holder.getViewer().hasPermission(check);
        }
        return holder.getViewer().hasPermission(check);
    }
}
