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

@Entity(name = "worldguard_statistics")
@Table(name = "worldguard_statistics")
public class WorldGuardStatisticsEntity implements StatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Integer id;
    @Column(name = "uuid")
    private UUID uuid;
    @Column(name = "regions_count")
    private Integer regionsCount;
    @Column(name = "regions_volume")
    private Integer regionsVolume;
    @Column(name = "time_added")
    private Long timeAdded;
    
    public WorldGuardStatisticsEntity(final UUID uuid, final Integer regionsCount, final Integer regionsVolume, final Long timeAdded) {
        this.uuid = uuid;
        this.regionsCount = regionsCount;
        this.regionsVolume = regionsVolume;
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
    public Integer getRegionsCount() {
        return this.regionsCount;
    }
    
    @Generated
    public Integer getRegionsVolume() {
        return this.regionsVolume;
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
    public void setRegionsCount(final Integer regionsCount) {
        this.regionsCount = regionsCount;
    }
    
    @Generated
    public void setRegionsVolume(final Integer regionsVolume) {
        this.regionsVolume = regionsVolume;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public WorldGuardStatisticsEntity() {
    }
    
    @Generated
    public WorldGuardStatisticsEntity(final Integer id, final UUID uuid, final Integer regionsCount, final Integer regionsVolume, final Long timeAdded) {
        this.id = id;
        this.uuid = uuid;
        this.regionsCount = regionsCount;
        this.regionsVolume = regionsVolume;
        this.timeAdded = timeAdded;
    }
}
