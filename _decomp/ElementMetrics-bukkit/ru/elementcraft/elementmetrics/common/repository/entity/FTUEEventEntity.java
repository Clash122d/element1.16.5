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
import ru.elementcraft.commons.__libraries__.jakarta.persistence.UniqueConstraint;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_metrics_ftue_event")
@Table(name = "element_metrics_ftue_event", indexes = { @Index(name = "idx_element_metrics_ftue_event_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_ftue_event_uuid", columnList = "uuid"), @Index(name = "idx_element_metrics_ftue_event_event_name", columnList = "event_name"), @Index(name = "idx_element_metrics_ftue_event_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_ftue_event_et", columnList = "event_name, time_added"), @Index(name = "idx_element_metrics_ftue_event_pe", columnList = "player_name, event_name") }, uniqueConstraints = { @UniqueConstraint(name = "uc_element_metrics_ftue_event_pe", columnNames = { "player_name", "event_name" }) })
public class FTUEEventEntity implements PlayerUniqueStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "event_name", nullable = false)
    private String eventName;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public FTUEEventEntity(final String playerName, final UUID uuid, final String eventName, final long timeAdded) {
        this.playerName = playerName;
        this.uuid = uuid;
        this.eventName = eventName;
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
    public String getEventName() {
        return this.eventName;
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
    public void setEventName(final String eventName) {
        this.eventName = eventName;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public FTUEEventEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "FTUEEventEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", uuid=" + String.valueOf(this.getUuid()) + ", eventName=" + this.getEventName() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof FTUEEventEntity)) {
            return false;
        }
        final FTUEEventEntity other = (FTUEEventEntity)o;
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
        final Object this$eventName = this.getEventName();
        final Object other$eventName = other.getEventName();
        if (this$eventName == null) {
            if (other$eventName == null) {
                return true;
            }
        }
        else if (this$eventName.equals(other$eventName)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof FTUEEventEntity;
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
        final Object $eventName = this.getEventName();
        result = result * 59 + (($eventName == null) ? 43 : $eventName.hashCode());
        return result;
    }
}
