// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository.entity;

import lombok.Generated;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_metrics_player_donate")
@Table(name = "element_metrics_player_donate", indexes = { @Index(name = "idx_element_metrics_player_donate_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_donate_uuid", columnList = "uuid"), @Index(name = "idx_element_metrics_player_donate_address", columnList = "address"), @Index(name = "idx_element_metrics_player_donate_donate", columnList = "donate"), @Index(name = "idx_element_metrics_player_donate_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_player_donate_pt", columnList = "player_name, time_added") })
public class PlayerDonateEntity implements PlayerUniqueStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "address", nullable = false)
    private String address;
    @Column(name = "donate", nullable = false)
    private String donate;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerDonateEntity(final String playerName, final UUID uuid, final String address, final String donate, final Long timeAdded) {
        this.playerName = playerName;
        this.uuid = uuid;
        this.address = address;
        this.donate = donate;
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public Long getId() {
        return this.id;
    }
    
    @Generated
    @Override
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Generated
    @Override
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public String getAddress() {
        return this.address;
    }
    
    @Generated
    public String getDonate() {
        return this.donate;
    }
    
    @Generated
    @Override
    public Long getTimeAdded() {
        return this.timeAdded;
    }
    
    @Generated
    public void setId(final Long id) {
        this.id = id;
    }
    
    @Generated
    public void setPlayerName(final String playerName) {
        this.playerName = playerName;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setAddress(final String address) {
        this.address = address;
    }
    
    @Generated
    public void setDonate(final String donate) {
        this.donate = donate;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerDonateEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerDonateEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", uuid=" + String.valueOf(this.getUuid()) + ", address=" + this.getAddress() + ", donate=" + this.getDonate() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerDonateEntity)) {
            return false;
        }
        final PlayerDonateEntity other = (PlayerDonateEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        Label_0065: {
            if (this$id == null) {
                if (other$id == null) {
                    break Label_0065;
                }
            }
            else if (this$id.equals(other$id)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0102: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0102;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0139: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0139;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0176: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0176;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$address = this.getAddress();
        final Object other$address = other.getAddress();
        Label_0213: {
            if (this$address == null) {
                if (other$address == null) {
                    break Label_0213;
                }
            }
            else if (this$address.equals(other$address)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$donate = this.getDonate();
        final Object other$donate = other.getDonate();
        if (this$donate == null) {
            if (other$donate == null) {
                return true;
            }
        }
        else if (this$donate.equals(other$donate)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerDonateEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $address = this.getAddress();
        result = result * 59 + (($address == null) ? 43 : $address.hashCode());
        final Object $donate = this.getDonate();
        result = result * 59 + (($donate == null) ? 43 : $donate.hashCode());
        return result;
    }
}
