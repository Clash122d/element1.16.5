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

@Entity(name = "element_metrics_player_teleport_pvp")
@Table(name = "element_metrics_player_teleport_pvp", indexes = { @Index(name = "idx_element_metrics_player_teleport_pvp_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_teleport_pvp_player_uuid", columnList = "player_uuid"), @Index(name = "idx_element_metrics_player_teleport_pvp_time_added", columnList = "time_added") })
public class PlayerTeleportedPvpEntity implements PlayerUniqueStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "player_uuid", nullable = false)
    private UUID Uuid;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerTeleportedPvpEntity(final String playerName, final UUID Uuid, final long timeAdded) {
        this.playerName = playerName;
        this.Uuid = Uuid;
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
        return this.Uuid;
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
    public void setUuid(final UUID Uuid) {
        this.Uuid = Uuid;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerTeleportedPvpEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerTeleportedPvpEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", Uuid=" + String.valueOf(this.getUuid()) + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerTeleportedPvpEntity)) {
            return false;
        }
        final PlayerTeleportedPvpEntity other = (PlayerTeleportedPvpEntity)o;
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
        final Object this$Uuid = this.getUuid();
        final Object other$Uuid = other.getUuid();
        if (this$Uuid == null) {
            if (other$Uuid == null) {
                return true;
            }
        }
        else if (this$Uuid.equals(other$Uuid)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerTeleportedPvpEntity;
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
        final Object $Uuid = this.getUuid();
        result = result * 59 + (($Uuid == null) ? 43 : $Uuid.hashCode());
        return result;
    }
}
