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

@Entity(name = "essentials_statistics")
@Table(name = "essentials_statistics")
public class EssentialsStatisticsEntity implements StatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Integer id;
    @Column(name = "uuid")
    private UUID uuid;
    @Column(name = "home_count")
    private Integer homeCount;
    @Column(name = "time_added")
    private Long timeAdded;
    
    public EssentialsStatisticsEntity(final UUID uuid, final Integer homeCount, final Long timeAdded) {
        this.uuid = uuid;
        this.homeCount = homeCount;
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
    public Integer getHomeCount() {
        return this.homeCount;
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
    public void setHomeCount(final Integer homeCount) {
        this.homeCount = homeCount;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public EssentialsStatisticsEntity() {
    }
    
    @Generated
    public EssentialsStatisticsEntity(final Integer id, final UUID uuid, final Integer homeCount, final Long timeAdded) {
        this.id = id;
        this.uuid = uuid;
        this.homeCount = homeCount;
        this.timeAdded = timeAdded;
    }
}
