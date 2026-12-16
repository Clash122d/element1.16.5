// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats.repository.entity;

import lombok.Generated;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "elementwarps_statistics")
@Table(name = "elementwarps_statistics")
public class ElementWarpsStatisticsEntity implements StatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Integer id;
    @Column(name = "uuid")
    private UUID uuid;
    @Column(name = "warps_count")
    private Long warpsCount;
    @Column(name = "time_added")
    private Long timeAdded;
    
    public ElementWarpsStatisticsEntity(final UUID uuid, final Long warpsCount, final Long timeAdded) {
        this.uuid = uuid;
        this.warpsCount = warpsCount;
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public Integer getId() {
        return this.id;
    }
    
    @Generated
    @Override
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Long getWarpsCount() {
        return this.warpsCount;
    }
    
    @Generated
    @Override
    public Long getTimeAdded() {
        return this.timeAdded;
    }
    
    @Generated
    public void setId(final Integer id) {
        this.id = id;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setWarpsCount(final Long warpsCount) {
        this.warpsCount = warpsCount;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public ElementWarpsStatisticsEntity() {
    }
    
    @Generated
    public ElementWarpsStatisticsEntity(final Integer id, final UUID uuid, final Long warpsCount, final Long timeAdded) {
        this.id = id;
        this.uuid = uuid;
        this.warpsCount = warpsCount;
        this.timeAdded = timeAdded;
    }
}
