// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.config;

import java.util.ArrayList;
import lombok.Generated;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class CommandGroupConfig
{
    private List<String> commands;
    
    @Generated
    public List<String> getCommands() {
        return this.commands;
    }
    
    @Generated
    public void setCommands(final List<String> commands) {
        this.commands = commands;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CommandGroupConfig)) {
            return false;
        }
        final CommandGroupConfig other = (CommandGroupConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$commands = this.getCommands();
        final Object other$commands = other.getCommands();
        if (this$commands == null) {
            if (other$commands == null) {
                return true;
            }
        }
        else if (this$commands.equals(other$commands)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof CommandGroupConfig;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CommandGroupConfig(commands=" + String.valueOf(this.getCommands());
    }
    
    @Generated
    public CommandGroupConfig(final List<String> commands) {
        this.commands = new ArrayList<String>();
        this.commands = commands;
    }
    
    @Generated
    public CommandGroupConfig() {
        this.commands = new ArrayList<String>();
    }
}
