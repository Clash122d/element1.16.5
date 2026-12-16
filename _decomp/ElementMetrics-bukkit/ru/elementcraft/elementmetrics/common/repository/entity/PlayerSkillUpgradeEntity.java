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

@Entity(name = "element_metrics_player_skill_upgrade")
@Table(name = "element_metrics_player_skill_upgrade", indexes = { @Index(name = "idx_element_metrics_player_skill_upgrade_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_skill_upgrade_skill_name", columnList = "skill_name"), @Index(name = "idx_element_metrics_player_skill_upgrade_upgrade_mode", columnList = "upgrade_mode"), @Index(name = "idx_element_metrics_player_skill_upgrade_time_added", columnList = "time_added") })
public class PlayerSkillUpgradeEntity implements PlayerStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "skill_name")
    private String skillName;
    @Column(name = "new_level")
    private int newLevel;
    @Column(name = "upgrade_mode")
    private String upgradeMode;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerSkillUpgradeEntity(final String playerName, final String skillName, final String upgradeMode, final int newLevel, final long timeAdded) {
        this.playerName = playerName;
        this.skillName = skillName;
        this.upgradeMode = upgradeMode;
        this.newLevel = newLevel;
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
    public String getSkillName() {
        return this.skillName;
    }
    
    @Generated
    public int getNewLevel() {
        return this.newLevel;
    }
    
    @Generated
    public String getUpgradeMode() {
        return this.upgradeMode;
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
    public void setSkillName(final String skillName) {
        this.skillName = skillName;
    }
    
    @Generated
    public void setNewLevel(final int newLevel) {
        this.newLevel = newLevel;
    }
    
    @Generated
    public void setUpgradeMode(final String upgradeMode) {
        this.upgradeMode = upgradeMode;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerSkillUpgradeEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerSkillUpgradeEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", skillName=" + this.getSkillName() + ", newLevel=" + this.getNewLevel() + ", upgradeMode=" + this.getUpgradeMode() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerSkillUpgradeEntity)) {
            return false;
        }
        final PlayerSkillUpgradeEntity other = (PlayerSkillUpgradeEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getNewLevel() != other.getNewLevel()) {
            return false;
        }
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        Label_0078: {
            if (this$id == null) {
                if (other$id == null) {
                    break Label_0078;
                }
            }
            else if (this$id.equals(other$id)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0115: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0115;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0152: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0152;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0152;
            }
            return false;
        }
        final Object this$skillName = this.getSkillName();
        final Object other$skillName = other.getSkillName();
        Label_0189: {
            if (this$skillName == null) {
                if (other$skillName == null) {
                    break Label_0189;
                }
            }
            else if (this$skillName.equals(other$skillName)) {
                break Label_0189;
            }
            return false;
        }
        final Object this$upgradeMode = this.getUpgradeMode();
        final Object other$upgradeMode = other.getUpgradeMode();
        if (this$upgradeMode == null) {
            if (other$upgradeMode == null) {
                return true;
            }
        }
        else if (this$upgradeMode.equals(other$upgradeMode)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerSkillUpgradeEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getNewLevel();
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $skillName = this.getSkillName();
        result = result * 59 + (($skillName == null) ? 43 : $skillName.hashCode());
        final Object $upgradeMode = this.getUpgradeMode();
        result = result * 59 + (($upgradeMode == null) ? 43 : $upgradeMode.hashCode());
        return result;
    }
}
