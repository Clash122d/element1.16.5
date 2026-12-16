// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders.conditions.simple;

import me.neznamy.tab.api.TabPlayer;

public class PermissionCondition extends SimpleCondition
{
    private String permission;
    
    public PermissionCondition(final String line) {
        this.permission = line.split(":")[1];
    }
    
    @Override
    public boolean isMet(final TabPlayer p) {
        return p.hasPermission(this.permission);
    }
}
