// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.repository.entity;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "daily_rewards")
@Table(name = "daily_rewards")
public class DailyRewardsEntity
{
    @Id
    @Column(name = "uuid")
    private UUID uuid;
    @Column(name = "day")
    private int day;
    @Column(name = "time")
    private long lastTime;
    @Column(name = "newbie")
    private boolean newbie;
    
    public DailyRewardsEntity(final UUID uuid) {
        this.uuid = uuid;
        this.day = 1;
        this.lastTime = System.currentTimeMillis();
        this.newbie = true;
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public int getDay() {
        return this.day;
    }
    
    @Generated
    public long getLastTime() {
        return this.lastTime;
    }
    
    @Generated
    public boolean isNewbie() {
        return this.newbie;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setDay(final int day) {
        this.day = day;
    }
    
    @Generated
    public void setLastTime(final long lastTime) {
        this.lastTime = lastTime;
    }
    
    @Generated
    public void setNewbie(final boolean newbie) {
        this.newbie = newbie;
    }
    
    @Generated
    public DailyRewardsEntity() {
    }
    
    @Generated
    public DailyRewardsEntity(final UUID uuid, final int day, final long lastTime, final boolean newbie) {
        this.uuid = uuid;
        this.day = day;
        this.lastTime = lastTime;
        this.newbie = newbie;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DailyRewardsEntity(uuid=" + String.valueOf(this.getUuid()) + ", day=" + this.getDay() + ", lastTime=" + this.getLastTime() + ", newbie=" + this.isNewbie();
    }
}
