// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.repository.entity;

import java.util.Arrays;
import lombok.Generated;
import ru.elementcraft.elementabilitycollector.repository.SlotsConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;

@Embeddable
public class SlotsEntity
{
    @Column(name = "slot_id")
    private Integer slotId;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "slots")
    @Convert(converter = SlotsConverter.class)
    private String[] slots;
    
    @Generated
    public Integer getSlotId() {
        return this.slotId;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getDescription() {
        return this.description;
    }
    
    @Generated
    public String[] getSlots() {
        return this.slots;
    }
    
    @Generated
    public void setSlotId(final Integer slotId) {
        this.slotId = slotId;
    }
    
    @Generated
    public void setName(final String name) {
        this.name = name;
    }
    
    @Generated
    public void setDescription(final String description) {
        this.description = description;
    }
    
    @Generated
    public void setSlots(final String[] slots) {
        this.slots = slots;
    }
    
    @Generated
    public SlotsEntity() {
        this.name = null;
        this.description = null;
        this.slots = null;
    }
    
    @Generated
    public SlotsEntity(final Integer slotId, final String name, final String description, final String[] slots) {
        this.name = null;
        this.description = null;
        this.slots = null;
        this.slotId = slotId;
        this.name = name;
        this.description = description;
        this.slots = slots;
    }
    
    @Generated
    @Override
    public String toString() {
        return "SlotsEntity(slotId=" + this.getSlotId() + ", name=" + this.getName() + ", description=" + this.getDescription() + ", slots=" + Arrays.deepToString(this.getSlots());
    }
}
