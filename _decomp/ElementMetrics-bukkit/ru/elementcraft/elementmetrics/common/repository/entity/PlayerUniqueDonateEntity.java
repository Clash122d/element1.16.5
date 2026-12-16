// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository.entity;

import lombok.Generated;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_metrics_player_unique_donate")
@Table(name = "element_metrics_player_unique_donate", indexes = { @Index(name = "idx_element_metrics_donate_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_donate_uuid", columnList = "uuid"), @Index(name = "idx_element_metrics_donate_address", columnList = "address"), @Index(name = "idx_element_metrics_donate_donate", columnList = "donate"), @Index(name = "idx_element_metrics_donate_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_donate_last_join", columnList = "last_join"), @Index(name = "idx_element_metrics_donate_pt", columnList = "player_name, time_added") })
public class PlayerUniqueDonateEntity implements PlayerUniqueStatisticsEntity
{
    @Id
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
    @Column(name = "last_join", nullable = false)
    private Long lastJoin;
    
    public PlayerUniqueDonateEntity(final String playerName, final UUID uuid, final String address, final String donate, final Long timeAdded, final Long lastJoin) {
        this.playerName = playerName;
        this.uuid = uuid;
        this.address = address;
        this.donate = donate;
        this.timeAdded = timeAdded;
        this.lastJoin = lastJoin;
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
    public Long getLastJoin() {
        return this.lastJoin;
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
    public void setLastJoin(final Long lastJoin) {
        this.lastJoin = lastJoin;
    }
    
    @Generated
    public PlayerUniqueDonateEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerUniqueDonateEntity(playerName=" + this.getPlayerName() + ", uuid=" + String.valueOf(this.getUuid()) + ", address=" + this.getAddress() + ", donate=" + this.getDonate() + ", timeAdded=" + this.getTimeAdded() + ", lastJoin=" + this.getLastJoin();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerUniqueDonateEntity)) {
            return false;
        }
        final PlayerUniqueDonateEntity other = (PlayerUniqueDonateEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0065: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0065;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$lastJoin = this.getLastJoin();
        final Object other$lastJoin = other.getLastJoin();
        Label_0102: {
            if (this$lastJoin == null) {
                if (other$lastJoin == null) {
                    break Label_0102;
                }
            }
            else if (this$lastJoin.equals(other$lastJoin)) {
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
        return other instanceof PlayerUniqueDonateEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $lastJoin = this.getLastJoin();
        result = result * 59 + (($lastJoin == null) ? 43 : $lastJoin.hashCode());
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
