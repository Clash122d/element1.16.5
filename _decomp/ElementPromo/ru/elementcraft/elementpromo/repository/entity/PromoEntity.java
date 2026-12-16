// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo.repository.entity;

import lombok.Generated;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_promo_players")
@Table(name = "element_promo_players", indexes = { @Index(name = "idx_element_promo_players_uuid", columnList = "uuid"), @Index(name = "idx_element_promo_players_name", columnList = "name") })
public class PromoEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "address", nullable = false)
    private String address;
    @Column(name = "until", nullable = false)
    private Long until;
    
    public PromoEntity(final UUID uuid, final String name, final String address, final Long until) {
        this.uuid = uuid;
        this.name = name;
        this.address = address;
        this.until = until;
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
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getAddress() {
        return this.address;
    }
    
    @Generated
    public Long getUntil() {
        return this.until;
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
    public void setName(final String name) {
        this.name = name;
    }
    
    @Generated
    public void setAddress(final String address) {
        this.address = address;
    }
    
    @Generated
    public void setUntil(final Long until) {
        this.until = until;
    }
    
    @Generated
    public PromoEntity() {
    }
}
