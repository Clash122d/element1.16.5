// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.repository.entity;

import lombok.Generated;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_test_donate_logs")
@Table(name = "element_test_donate_logs")
public class TestPlayerLogEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", unique = true, nullable = false)
    private Integer id;
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    @Column(name = "action", nullable = false)
    private String action;
    @Column(name = "data", nullable = false)
    private String data;
    
    public TestPlayerLogEntity(final UUID uuid, final long timeAdded, final String action, final String data) {
        this.uuid = uuid;
        this.timeAdded = timeAdded;
        this.action = action;
        this.data = data;
    }
    
    @Generated
    public Integer getId() {
        return this.id;
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Long getTimeAdded() {
        return this.timeAdded;
    }
    
    @Generated
    public String getAction() {
        return this.action;
    }
    
    @Generated
    public String getData() {
        return this.data;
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
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public void setAction(final String action) {
        this.action = action;
    }
    
    @Generated
    public void setData(final String data) {
        this.data = data;
    }
    
    @Generated
    public TestPlayerLogEntity() {
    }
    
    @Generated
    public TestPlayerLogEntity(final Integer id, final UUID uuid, final Long timeAdded, final String action, final String data) {
        this.id = id;
        this.uuid = uuid;
        this.timeAdded = timeAdded;
        this.action = action;
        this.data = data;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TestPlayerLogEntity(id=" + this.getId() + ", uuid=" + String.valueOf(this.getUuid()) + ", timeAdded=" + this.getTimeAdded() + ", action=" + this.getAction() + ", data=" + this.getData();
    }
}
