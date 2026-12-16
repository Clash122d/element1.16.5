// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.rating;

import lombok.Generated;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class LeagueMenuConfiguration
{
    private int minRating;
    private int maxRating;
    private ItemConfiguration ready;
    private ItemConfiguration locked;
    private ItemConfiguration taken;
    private List<String> rewards;
    
    @Generated
    public int getMinRating() {
        return this.minRating;
    }
    
    @Generated
    public int getMaxRating() {
        return this.maxRating;
    }
    
    @Generated
    public ItemConfiguration getReady() {
        return this.ready;
    }
    
    @Generated
    public ItemConfiguration getLocked() {
        return this.locked;
    }
    
    @Generated
    public ItemConfiguration getTaken() {
        return this.taken;
    }
    
    @Generated
    public List<String> getRewards() {
        return this.rewards;
    }
    
    @Generated
    public void setMinRating(final int minRating) {
        this.minRating = minRating;
    }
    
    @Generated
    public void setMaxRating(final int maxRating) {
        this.maxRating = maxRating;
    }
    
    @Generated
    public void setReady(final ItemConfiguration ready) {
        this.ready = ready;
    }
    
    @Generated
    public void setLocked(final ItemConfiguration locked) {
        this.locked = locked;
    }
    
    @Generated
    public void setTaken(final ItemConfiguration taken) {
        this.taken = taken;
    }
    
    @Generated
    public void setRewards(final List<String> rewards) {
        this.rewards = rewards;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LeagueMenuConfiguration)) {
            return false;
        }
        final LeagueMenuConfiguration other = (LeagueMenuConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getMinRating() != other.getMinRating()) {
            return false;
        }
        if (this.getMaxRating() != other.getMaxRating()) {
            return false;
        }
        final Object this$ready = this.getReady();
        final Object other$ready = other.getReady();
        Label_0091: {
            if (this$ready == null) {
                if (other$ready == null) {
                    break Label_0091;
                }
            }
            else if (this$ready.equals(other$ready)) {
                break Label_0091;
            }
            return false;
        }
        final Object this$locked = this.getLocked();
        final Object other$locked = other.getLocked();
        Label_0128: {
            if (this$locked == null) {
                if (other$locked == null) {
                    break Label_0128;
                }
            }
            else if (this$locked.equals(other$locked)) {
                break Label_0128;
            }
            return false;
        }
        final Object this$taken = this.getTaken();
        final Object other$taken = other.getTaken();
        Label_0165: {
            if (this$taken == null) {
                if (other$taken == null) {
                    break Label_0165;
                }
            }
            else if (this$taken.equals(other$taken)) {
                break Label_0165;
            }
            return false;
        }
        final Object this$rewards = this.getRewards();
        final Object other$rewards = other.getRewards();
        if (this$rewards == null) {
            if (other$rewards == null) {
                return true;
            }
        }
        else if (this$rewards.equals(other$rewards)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof LeagueMenuConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getMinRating();
        result = result * 59 + this.getMaxRating();
        final Object $ready = this.getReady();
        result = result * 59 + (($ready == null) ? 43 : $ready.hashCode());
        final Object $locked = this.getLocked();
        result = result * 59 + (($locked == null) ? 43 : $locked.hashCode());
        final Object $taken = this.getTaken();
        result = result * 59 + (($taken == null) ? 43 : $taken.hashCode());
        final Object $rewards = this.getRewards();
        result = result * 59 + (($rewards == null) ? 43 : $rewards.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "LeagueMenuConfiguration(minRating=" + this.getMinRating() + ", maxRating=" + this.getMaxRating() + ", ready=" + String.valueOf(this.getReady()) + ", locked=" + String.valueOf(this.getLocked()) + ", taken=" + String.valueOf(this.getTaken()) + ", rewards=" + String.valueOf(this.getRewards());
    }
    
    @Generated
    public LeagueMenuConfiguration(final int minRating, final int maxRating, final ItemConfiguration ready, final ItemConfiguration locked, final ItemConfiguration taken, final List<String> rewards) {
        this.minRating = minRating;
        this.maxRating = maxRating;
        this.ready = ready;
        this.locked = locked;
        this.taken = taken;
        this.rewards = rewards;
    }
    
    @Generated
    public LeagueMenuConfiguration() {
    }
}
