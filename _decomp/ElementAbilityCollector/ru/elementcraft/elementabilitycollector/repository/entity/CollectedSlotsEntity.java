// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.repository.entity;

import lombok.Generated;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CollectionTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "collected_slots")
@Table(name = "collected_slots")
public class CollectedSlotsEntity
{
    @Id
    @Column(name = "uuid")
    private UUID uuid;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "slots")
    private Map<Integer, SlotsEntity> slots;
    
    public CollectedSlotsEntity(final UUID uuid) {
        this(uuid, new HashMap<Integer, SlotsEntity>());
    }
    
    public CollectedSlotsEntity(final UUID uuid, final Map<Integer, SlotsEntity> slots) {
        this.slots = new HashMap<Integer, SlotsEntity>();
        this.uuid = uuid;
        this.slots = slots;
    }
    
    public SlotsEntity getSlotsById(final int id) {
        return this.slots.get(id);
    }
    
    public void addSlots(final SlotsEntity slotsEntity) {
        this.slots.put(slotsEntity.getSlotId(), slotsEntity);
    }
    
    public void removeSlots(final int id) {
        this.slots.remove(id);
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Map<Integer, SlotsEntity> getSlots() {
        return this.slots;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setSlots(final Map<Integer, SlotsEntity> slots) {
        this.slots = slots;
    }
    
    @Generated
    public CollectedSlotsEntity() {
        this.slots = new HashMap<Integer, SlotsEntity>();
    }
}
