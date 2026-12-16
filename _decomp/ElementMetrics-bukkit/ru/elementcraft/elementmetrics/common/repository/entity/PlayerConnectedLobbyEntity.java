// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository.entity;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_metrics_player_connected_lobby")
@Table(name = "element_metrics_player_connected_lobby", indexes = { @Index(name = "idx_element_metrics_player_connected_lobby_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_connected_lobby_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_player_connected_lobby_pt", columnList = "player_name, time_added") })
public class PlayerConnectedLobbyEntity implements PlayerStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "time_needed", nullable = false)
    private long timeNeeded;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerConnectedLobbyEntity(final String playerName, final Long timeNeeded, final Long timeAdded) {
        this.playerName = playerName;
        this.timeNeeded = timeNeeded;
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
    public long getTimeNeeded() {
        return this.timeNeeded;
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
    public void setTimeNeeded(final long timeNeeded) {
        this.timeNeeded = timeNeeded;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerConnectedLobbyEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerConnectedLobbyEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", timeNeeded=" + this.getTimeNeeded() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerConnectedLobbyEntity)) {
            return false;
        }
        final PlayerConnectedLobbyEntity other = (PlayerConnectedLobbyEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getTimeNeeded() != other.getTimeNeeded()) {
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
        if (this$playerName == null) {
            if (other$playerName == null) {
                return true;
            }
        }
        else if (this$playerName.equals(other$playerName)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerConnectedLobbyEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $timeNeeded = this.getTimeNeeded();
        result = result * 59 + (int)($timeNeeded >>> 32 ^ $timeNeeded);
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        return result;
    }
}
