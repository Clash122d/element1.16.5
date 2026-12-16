// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.config;

import lombok.Generated;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class ChanceCommandConfiguration
{
    private int change;
    private List<String> commands;
    
    @Generated
    public int getChange() {
        return this.change;
    }
    
    @Generated
    public List<String> getCommands() {
        return this.commands;
    }
    
    @Generated
    public void setChange(final int change) {
        this.change = change;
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
        if (!(o instanceof ChanceCommandConfiguration)) {
            return false;
        }
        final ChanceCommandConfiguration other = (ChanceCommandConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getChange() != other.getChange()) {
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
        return other instanceof ChanceCommandConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getChange();
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ChanceCommandConfiguration(change=" + this.getChange() + ", commands=" + String.valueOf(this.getCommands());
    }
    
    @Generated
    public ChanceCommandConfiguration() {
    }
    
    @Generated
    public ChanceCommandConfiguration(final int change, final List<String> commands) {
        this.change = change;
        this.commands = commands;
    }
}
