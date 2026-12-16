// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.config;

import lombok.Generated;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class ExecuteConfig
{
    private List<String> commands;
    private int delay;
    
    @Generated
    public ExecuteConfig() {
        this.commands = List.of("elementlastcmd sync");
        this.delay = 1;
    }
    
    @Generated
    public List<String> getCommands() {
        return this.commands;
    }
    
    @Generated
    public int getDelay() {
        return this.delay;
    }
    
    @Generated
    public void setCommands(final List<String> commands) {
        this.commands = commands;
    }
    
    @Generated
    public void setDelay(final int delay) {
        this.delay = delay;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExecuteConfig)) {
            return false;
        }
        final ExecuteConfig other = (ExecuteConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getDelay() != other.getDelay()) {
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
        return other instanceof ExecuteConfig;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getDelay();
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ExecuteConfig(commands=" + String.valueOf(this.getCommands()) + ", delay=" + this.getDelay();
    }
}
