// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.repository.entites;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;

@Embeddable
public class LeagueEntity
{
    @Column(name = "slot_id")
    private Integer slotId;
    @Column(name = "first", nullable = false)
    private boolean first;
    @Column(name = "allowed", nullable = false)
    private boolean allowed;
    @Column(name = "taken", nullable = false)
    private boolean taken;
    
    @Generated
    public Integer getSlotId() {
        return this.slotId;
    }
    
    @Generated
    public boolean isFirst() {
        return this.first;
    }
    
    @Generated
    public boolean isAllowed() {
        return this.allowed;
    }
    
    @Generated
    public boolean isTaken() {
        return this.taken;
    }
    
    @Generated
    public void setSlotId(final Integer slotId) {
        this.slotId = slotId;
    }
    
    @Generated
    public void setFirst(final boolean first) {
        this.first = first;
    }
    
    @Generated
    public void setAllowed(final boolean allowed) {
        this.allowed = allowed;
    }
    
    @Generated
    public void setTaken(final boolean taken) {
        this.taken = taken;
    }
    
    @Generated
    public LeagueEntity() {
    }
    
    @Generated
    public LeagueEntity(final Integer slotId, final boolean first, final boolean allowed, final boolean taken) {
        this.slotId = slotId;
        this.first = first;
        this.allowed = allowed;
        this.taken = taken;
    }
    
    @Generated
    @Override
    public String toString() {
        return "LeagueEntity(slotId=" + this.getSlotId() + ", first=" + this.isFirst() + ", allowed=" + this.isAllowed() + ", taken=" + this.isTaken();
    }
}
