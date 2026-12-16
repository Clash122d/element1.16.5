// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.repository.entity;

import lombok.Generated;
import java.util.Collection;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CollectionTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import org.bukkit.entity.EntityType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "missions")
@Table(name = "missions")
public class MissionEntity
{
    @Id
    @Column(name = "uuid")
    private UUID uuid;
    @Column(name = "mission")
    private int mission;
    @Column(name = "first")
    private boolean first;
    @Column(name = "address")
    private String address;
    @Column(name = "multi_account")
    private boolean multiAccount;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "missions_entity_kills")
    private Map<EntityType, EntityKill> entityKills;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "missions_entity_magic_kills")
    private Map<EntityType, EntityKill> entityMagicKills;
    
    public MissionEntity(final UUID uuid) {
        this(uuid, 1, true, null, false, new HashMap<EntityType, EntityKill>(), new HashMap<EntityType, EntityKill>());
    }
    
    public MissionEntity(final UUID uuid, final int mission, final boolean first, final String address, final boolean multiAccount, final Map<EntityType, EntityKill> entityKills, final Map<EntityType, EntityKill> entityMagicKills) {
        this.entityKills = new HashMap<EntityType, EntityKill>();
        this.entityMagicKills = new HashMap<EntityType, EntityKill>();
        this.uuid = uuid;
        this.first = first;
        this.address = address;
        this.multiAccount = multiAccount;
        this.mission = mission;
        this.entityKills = entityKills;
        this.entityMagicKills = entityMagicKills;
    }
    
    public EntityKill getOrCreateEntityKill(final EntityType entityType) {
        return this.entityKills.computeIfAbsent(entityType, entityType1 -> new EntityKill(entityType1, 0));
    }
    
    public Collection<EntityKill> getAllEntityKills() {
        return this.entityKills.values();
    }
    
    public EntityKill getOrCreateEntityMagicKill(final EntityType entityType) {
        return this.entityMagicKills.computeIfAbsent(entityType, entityType1 -> new EntityKill(entityType1, 0));
    }
    
    public Collection<EntityKill> getAllEntityMagicKills() {
        return this.entityMagicKills.values();
    }
    
    public void resetKills() {
        this.entityKills = new HashMap<EntityType, EntityKill>();
        this.entityMagicKills = new HashMap<EntityType, EntityKill>();
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public int getMission() {
        return this.mission;
    }
    
    @Generated
    public boolean isFirst() {
        return this.first;
    }
    
    @Generated
    public String getAddress() {
        return this.address;
    }
    
    @Generated
    public boolean isMultiAccount() {
        return this.multiAccount;
    }
    
    @Generated
    public Map<EntityType, EntityKill> getEntityKills() {
        return this.entityKills;
    }
    
    @Generated
    public Map<EntityType, EntityKill> getEntityMagicKills() {
        return this.entityMagicKills;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setMission(final int mission) {
        this.mission = mission;
    }
    
    @Generated
    public void setFirst(final boolean first) {
        this.first = first;
    }
    
    @Generated
    public void setAddress(final String address) {
        this.address = address;
    }
    
    @Generated
    public void setMultiAccount(final boolean multiAccount) {
        this.multiAccount = multiAccount;
    }
    
    @Generated
    public void setEntityKills(final Map<EntityType, EntityKill> entityKills) {
        this.entityKills = entityKills;
    }
    
    @Generated
    public void setEntityMagicKills(final Map<EntityType, EntityKill> entityMagicKills) {
        this.entityMagicKills = entityMagicKills;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MissionEntity(uuid=" + String.valueOf(this.getUuid()) + ", mission=" + this.getMission() + ", first=" + this.isFirst() + ", address=" + this.getAddress() + ", multiAccount=" + this.isMultiAccount() + ", entityKills=" + String.valueOf(this.getEntityKills()) + ", entityMagicKills=" + String.valueOf(this.getEntityMagicKills());
    }
    
    @Generated
    public MissionEntity() {
        this.entityKills = new HashMap<EntityType, EntityKill>();
        this.entityMagicKills = new HashMap<EntityType, EntityKill>();
    }
}
