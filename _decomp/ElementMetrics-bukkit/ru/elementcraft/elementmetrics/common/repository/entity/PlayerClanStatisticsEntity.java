// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository.entity;

import lombok.Generated;
import ru.elementcraft.elementmetrics.common.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NaturalId;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_metrics_player_clan_statistics")
@Table(name = "element_metrics_player_clan_statistics", indexes = { @Index(name = "idx_element_metrics_player_clan_statistics_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_clan_statistics_player_uuid", columnList = "player_uuid"), @Index(name = "idx_element_metrics_player_clan_statistics_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_player_clan_statistics_pt", columnList = "player_name, time_added") })
public class PlayerClanStatisticsEntity implements PlayerUniqueStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @NaturalId
    @Column(name = "player_uuid", nullable = false)
    private UUID Uuid;
    @Column(name = "event_type", nullable = false)
    private EventType eventType;
    @Column(name = "player_playtime")
    private long playerPlaytime;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerClanStatisticsEntity(final String playerName, final UUID Uuid, final EventType eventType, final long playerPlaytime, final long timeAdded) {
        this.playerName = playerName;
        this.Uuid = Uuid;
        this.playerPlaytime = playerPlaytime;
        this.eventType = eventType;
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
    public EventType getEventType() {
        return this.eventType;
    }
    
    @Generated
    public long getPlayerPlaytime() {
        return this.playerPlaytime;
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
    public void setEventType(final EventType eventType) {
        this.eventType = eventType;
    }
    
    @Generated
    public void setPlayerPlaytime(final long playerPlaytime) {
        this.playerPlaytime = playerPlaytime;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerClanStatisticsEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerClanStatisticsEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", Uuid=" + String.valueOf(this.getUuid()) + ", eventType=" + String.valueOf(this.getEventType()) + ", playerPlaytime=" + this.getPlayerPlaytime() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerClanStatisticsEntity)) {
            return false;
        }
        final PlayerClanStatisticsEntity other = (PlayerClanStatisticsEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getPlayerPlaytime() != other.getPlayerPlaytime()) {
            return false;
        }
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        Label_0079: {
            if (this$id == null) {
                if (other$id == null) {
                    break Label_0079;
                }
            }
            else if (this$id.equals(other$id)) {
                break Label_0079;
            }
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0116: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0116;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0116;
            }
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0153: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0153;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0153;
            }
            return false;
        }
        final Object this$Uuid = this.getUuid();
        final Object other$Uuid = other.getUuid();
        Label_0190: {
            if (this$Uuid == null) {
                if (other$Uuid == null) {
                    break Label_0190;
                }
            }
            else if (this$Uuid.equals(other$Uuid)) {
                break Label_0190;
            }
            return false;
        }
        final Object this$eventType = this.getEventType();
        final Object other$eventType = other.getEventType();
        if (this$eventType == null) {
            if (other$eventType == null) {
                return true;
            }
        }
        else if (this$eventType.equals(other$eventType)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerClanStatisticsEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $playerPlaytime = this.getPlayerPlaytime();
        result = result * 59 + (int)($playerPlaytime >>> 32 ^ $playerPlaytime);
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $Uuid = this.getUuid();
        result = result * 59 + (($Uuid == null) ? 43 : $Uuid.hashCode());
        final Object $eventType = this.getEventType();
        result = result * 59 + (($eventType == null) ? 43 : $eventType.hashCode());
        return result;
    }
}
