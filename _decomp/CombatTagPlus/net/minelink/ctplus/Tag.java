// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import lombok.Generated;
import org.bukkit.util.NumberConversions;
import net.minelink.ctplus.compat.api.NpcPlayerHelper;
import java.util.UUID;
import org.bukkit.entity.Player;

public final class Tag
{
    private final long tagTime;
    private final Player victim;
    private long expireTime;
    private UUID victimId;
    private String victimName;
    private UUID attackerId;
    private String attackerName;
    
    public Tag(final NpcPlayerHelper helper, final long expireTime, final Player victim, final Player attacker) {
        this.tagTime = System.currentTimeMillis();
        this.expireTime = expireTime;
        this.victim = victim;
        if (victim != null) {
            if (helper.isNpc(victim)) {
                this.victimId = helper.getIdentity(victim).getId();
                this.victimName = helper.getIdentity(victim).getName();
            }
            else {
                this.victimId = victim.getUniqueId();
                this.victimName = victim.getName();
            }
        }
        if (attacker != null) {
            if (helper.isNpc(attacker)) {
                this.attackerId = helper.getIdentity(attacker).getId();
                this.attackerName = helper.getIdentity(attacker).getName();
            }
            else {
                this.attackerId = attacker.getUniqueId();
                this.attackerName = attacker.getName();
            }
        }
    }
    
    public int getTagDuration() {
        final long currentTime = System.currentTimeMillis();
        return (this.expireTime > currentTime) ? NumberConversions.ceil((this.expireTime - currentTime) / 1000.0) : 0;
    }
    
    public boolean isExpired() {
        return this.getTagDuration() < 1;
    }
    
    @Generated
    public long getTagTime() {
        return this.tagTime;
    }
    
    @Generated
    public Player getVictim() {
        return this.victim;
    }
    
    @Generated
    public long getExpireTime() {
        return this.expireTime;
    }
    
    @Generated
    public UUID getVictimId() {
        return this.victimId;
    }
    
    @Generated
    public String getVictimName() {
        return this.victimName;
    }
    
    @Generated
    public UUID getAttackerId() {
        return this.attackerId;
    }
    
    @Generated
    public String getAttackerName() {
        return this.attackerName;
    }
    
    @Generated
    public void setExpireTime(final long expireTime) {
        this.expireTime = expireTime;
    }
    
    @Generated
    public void setVictimId(final UUID victimId) {
        this.victimId = victimId;
    }
    
    @Generated
    public void setVictimName(final String victimName) {
        this.victimName = victimName;
    }
    
    @Generated
    public void setAttackerId(final UUID attackerId) {
        this.attackerId = attackerId;
    }
    
    @Generated
    public void setAttackerName(final String attackerName) {
        this.attackerName = attackerName;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Tag)) {
            return false;
        }
        final Tag other = (Tag)o;
        if (this.getTagTime() != other.getTagTime()) {
            return false;
        }
        if (this.getExpireTime() != other.getExpireTime()) {
            return false;
        }
        final Object this$victim = this.getVictim();
        final Object other$victim = other.getVictim();
        Label_0083: {
            if (this$victim == null) {
                if (other$victim == null) {
                    break Label_0083;
                }
            }
            else if (this$victim.equals(other$victim)) {
                break Label_0083;
            }
            return false;
        }
        final Object this$victimId = this.getVictimId();
        final Object other$victimId = other.getVictimId();
        Label_0120: {
            if (this$victimId == null) {
                if (other$victimId == null) {
                    break Label_0120;
                }
            }
            else if (this$victimId.equals(other$victimId)) {
                break Label_0120;
            }
            return false;
        }
        final Object this$victimName = this.getVictimName();
        final Object other$victimName = other.getVictimName();
        Label_0157: {
            if (this$victimName == null) {
                if (other$victimName == null) {
                    break Label_0157;
                }
            }
            else if (this$victimName.equals(other$victimName)) {
                break Label_0157;
            }
            return false;
        }
        final Object this$attackerId = this.getAttackerId();
        final Object other$attackerId = other.getAttackerId();
        Label_0194: {
            if (this$attackerId == null) {
                if (other$attackerId == null) {
                    break Label_0194;
                }
            }
            else if (this$attackerId.equals(other$attackerId)) {
                break Label_0194;
            }
            return false;
        }
        final Object this$attackerName = this.getAttackerName();
        final Object other$attackerName = other.getAttackerName();
        if (this$attackerName == null) {
            if (other$attackerName == null) {
                return true;
            }
        }
        else if (this$attackerName.equals(other$attackerName)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $tagTime = this.getTagTime();
        result = result * 59 + (int)($tagTime >>> 32 ^ $tagTime);
        final long $expireTime = this.getExpireTime();
        result = result * 59 + (int)($expireTime >>> 32 ^ $expireTime);
        final Object $victim = this.getVictim();
        result = result * 59 + (($victim == null) ? 43 : $victim.hashCode());
        final Object $victimId = this.getVictimId();
        result = result * 59 + (($victimId == null) ? 43 : $victimId.hashCode());
        final Object $victimName = this.getVictimName();
        result = result * 59 + (($victimName == null) ? 43 : $victimName.hashCode());
        final Object $attackerId = this.getAttackerId();
        result = result * 59 + (($attackerId == null) ? 43 : $attackerId.hashCode());
        final Object $attackerName = this.getAttackerName();
        result = result * 59 + (($attackerName == null) ? 43 : $attackerName.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Tag(tagTime=" + this.getTagTime() + ", victim=" + String.valueOf(this.getVictim()) + ", expireTime=" + this.getExpireTime() + ", victimId=" + String.valueOf(this.getVictimId()) + ", victimName=" + this.getVictimName() + ", attackerId=" + String.valueOf(this.getAttackerId()) + ", attackerName=" + this.getAttackerName();
    }
}
