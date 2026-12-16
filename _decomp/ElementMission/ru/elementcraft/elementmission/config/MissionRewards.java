// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.config;

import lombok.Generated;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MissionRewards
{
    private Map<String, List<String>> commands;
    
    @Generated
    public Map<String, List<String>> getCommands() {
        return this.commands;
    }
    
    @Generated
    public void setCommands(final Map<String, List<String>> commands) {
        this.commands = commands;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MissionRewards)) {
            return false;
        }
        final MissionRewards other = (MissionRewards)o;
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
        return other instanceof MissionRewards;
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
        return "MissionRewards(commands=" + String.valueOf(this.getCommands());
    }
    
    @Generated
    public MissionRewards(final Map<String, List<String>> commands) {
        this.commands = commands;
    }
    
    @Generated
    public MissionRewards() {
    }
}
