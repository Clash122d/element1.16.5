// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository.entity;

import lombok.Generated;
import ru.elementcraft.elementmetrics.common.EventType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_metrics_player_referral_action")
@Table(name = "element_metrics_player_referral_action", indexes = { @Index(name = "idx_element_metrics_player_referral_action_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_referral_action_referral_name", columnList = "referral_name"), @Index(name = "idx_element_metrics_player_referral_action_event_type", columnList = "event_type"), @Index(name = "idx_element_metrics_player_referral_action_time_added", columnList = "time_added") })
public class PlayerReferralActionEntity implements PlayerStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "referral_name", nullable = false)
    private String referralName;
    @Column(name = "event_type", nullable = false)
    private EventType eventType;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerReferralActionEntity(final String playerName, final String referralName, final EventType eventType, final Long timeAdded) {
        this.playerName = playerName;
        this.referralName = referralName;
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
    public String getReferralName() {
        return this.referralName;
    }
    
    @Generated
    public EventType getEventType() {
        return this.eventType;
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
    public void setReferralName(final String referralName) {
        this.referralName = referralName;
    }
    
    @Generated
    public void setEventType(final EventType eventType) {
        this.eventType = eventType;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerReferralActionEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerReferralActionEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", referralName=" + this.getReferralName() + ", eventType=" + String.valueOf(this.getEventType()) + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerReferralActionEntity)) {
            return false;
        }
        final PlayerReferralActionEntity other = (PlayerReferralActionEntity)o;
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
        final Object this$referralName = this.getReferralName();
        final Object other$referralName = other.getReferralName();
        Label_0176: {
            if (this$referralName == null) {
                if (other$referralName == null) {
                    break Label_0176;
                }
            }
            else if (this$referralName.equals(other$referralName)) {
                break Label_0176;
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
        return other instanceof PlayerReferralActionEntity;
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
        final Object $referralName = this.getReferralName();
        result = result * 59 + (($referralName == null) ? 43 : $referralName.hashCode());
        final Object $eventType = this.getEventType();
        result = result * 59 + (($eventType == null) ? 43 : $eventType.hashCode());
        return result;
    }
}
