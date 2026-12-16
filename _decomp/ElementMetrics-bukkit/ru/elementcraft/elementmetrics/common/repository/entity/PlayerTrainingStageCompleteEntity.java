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

@Entity(name = "element_metrics_player_training_stage_complete_entity")
@Table(name = "element_metrics_player_training_stage_complete_entity", indexes = { @Index(name = "idx_element_metrics_player_training_stage_complete_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_training_stage_complete_time_added", columnList = "time_added") })
public class PlayerTrainingStageCompleteEntity implements PlayerStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "level_number")
    private int levelNumber;
    @Column(name = "stage_number")
    private int stageNumber;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerTrainingStageCompleteEntity(final String playerName, final int levelNumber, final int stageNumber, final long timeAdded) {
        this.playerName = playerName;
        this.levelNumber = levelNumber;
        this.stageNumber = stageNumber;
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
    public int getLevelNumber() {
        return this.levelNumber;
    }
    
    @Generated
    public int getStageNumber() {
        return this.stageNumber;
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
    public void setLevelNumber(final int levelNumber) {
        this.levelNumber = levelNumber;
    }
    
    @Generated
    public void setStageNumber(final int stageNumber) {
        this.stageNumber = stageNumber;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerTrainingStageCompleteEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerTrainingStageCompleteEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", levelNumber=" + this.getLevelNumber() + ", stageNumber=" + this.getStageNumber() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerTrainingStageCompleteEntity)) {
            return false;
        }
        final PlayerTrainingStageCompleteEntity other = (PlayerTrainingStageCompleteEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getLevelNumber() != other.getLevelNumber()) {
            return false;
        }
        if (this.getStageNumber() != other.getStageNumber()) {
            return false;
        }
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        Label_0091: {
            if (this$id == null) {
                if (other$id == null) {
                    break Label_0091;
                }
            }
            else if (this$id.equals(other$id)) {
                break Label_0091;
            }
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0128: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0128;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0128;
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
        return other instanceof PlayerTrainingStageCompleteEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getLevelNumber();
        result = result * 59 + this.getStageNumber();
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        return result;
    }
}
