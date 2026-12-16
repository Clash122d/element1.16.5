// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

public class CommandInfo
{
    private final String[] aliases;
    private final Object registeredWith;
    private final String usage;
    private final String desc;
    private final String[] permissions;
    
    public CommandInfo(final String usage, final String desc, final String[] aliases, final Object registeredWith) {
        this(usage, desc, aliases, registeredWith, null);
    }
    
    public CommandInfo(final String usage, final String desc, final String[] aliases, final Object registeredWith, final String[] permissions) {
        this.usage = usage;
        this.desc = desc;
        this.aliases = aliases;
        this.permissions = permissions;
        this.registeredWith = registeredWith;
    }
    
    public String[] getAliases() {
        return this.aliases;
    }
    
    public String getName() {
        return this.aliases[0];
    }
    
    public String getUsage() {
        return this.usage;
    }
    
    public String getDesc() {
        return this.desc;
    }
    
    public String[] getPermissions() {
        return this.permissions;
    }
    
    public Object getRegisteredWith() {
        return this.registeredWith;
    }
}
