// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.requires;

import org.bukkit.command.CommandSender;

public class RequiresPermission<T extends CommandSender> implements Requires<T>
{
    private String permission;
    
    public RequiresPermission(final String permission) {
        this.permission = permission;
    }
    
    @Override
    public boolean check(final T sender) {
        return sender.hasPermission(this.permission);
    }
    
    @Override
    public String toString() {
        return "RequiresPermission(permission=" + this.permission;
    }
}
