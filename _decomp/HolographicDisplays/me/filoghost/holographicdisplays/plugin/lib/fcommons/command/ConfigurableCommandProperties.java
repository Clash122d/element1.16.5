// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command;

public abstract class ConfigurableCommandProperties implements CommandProperties
{
    private String name;
    private String permission;
    private String permissionMessage;
    private String usageArgs;
    private int minArgs;
    
    @Override
    public final String getName() {
        return this.name;
    }
    
    public final void setName(final String name) {
        if (this.name != null) {
            throw new IllegalStateException("can set name only once");
        }
        this.name = name;
    }
    
    @Override
    public final String getPermission() {
        return this.permission;
    }
    
    public final void setPermission(final String permission) {
        this.permission = permission;
    }
    
    @Override
    public final String getPermissionMessage() {
        return this.permissionMessage;
    }
    
    public final void setPermissionMessage(final String permissionMessage) {
        this.permissionMessage = permissionMessage;
    }
    
    @Override
    public final String getUsageArgs() {
        return this.usageArgs;
    }
    
    public final void setUsageArgs(final String usageArgs) {
        this.usageArgs = usageArgs;
    }
    
    @Override
    public final int getMinArgs() {
        return this.minArgs;
    }
    
    public final void setMinArgs(final int minArgs) {
        this.minArgs = minArgs;
    }
}
