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

@Entity(name = "element_metrics_player_leaved_spawn_abilities")
@Table(name = "element_metrics_player_leaved_spawn_abilities", indexes = { @Index(name = "idx_element_metrics_player_leaved_spawn_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_leaved_spawn_time_added", columnList = "time_added") })
public class PlayerLeavedSpawnAbilitiesEntity implements PlayerStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "not_set_abilities", nullable = false)
    private boolean isNotSetAbilities;
    @Column(name = "not_set_element", nullable = false)
    private boolean isNotSetElement;
    @Column(name = "abilities_set_count", nullable = false)
    private int abilitiesSetCount;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerLeavedSpawnAbilitiesEntity(final String playerName, final boolean isNotSetAbilities, final boolean isNotSetElement, final int abilitiesSetCount, final Long timeAdded) {
        this.playerName = playerName;
        this.isNotSetAbilities = isNotSetAbilities;
        this.isNotSetElement = isNotSetElement;
        this.abilitiesSetCount = abilitiesSetCount;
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
    public boolean isNotSetAbilities() {
        return this.isNotSetAbilities;
    }
    
    @Generated
    public boolean isNotSetElement() {
        return this.isNotSetElement;
    }
    
    @Generated
    public int getAbilitiesSetCount() {
        return this.abilitiesSetCount;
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
    public void setNotSetAbilities(final boolean isNotSetAbilities) {
        this.isNotSetAbilities = isNotSetAbilities;
    }
    
    @Generated
    public void setNotSetElement(final boolean isNotSetElement) {
        this.isNotSetElement = isNotSetElement;
    }
    
    @Generated
    public void setAbilitiesSetCount(final int abilitiesSetCount) {
        this.abilitiesSetCount = abilitiesSetCount;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerLeavedSpawnAbilitiesEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerLeavedSpawnAbilitiesEntity(id=" + this.getId() + ", playerName=" + this.getPlayerName() + ", isNotSetAbilities=" + this.isNotSetAbilities() + ", isNotSetElement=" + this.isNotSetElement() + ", abilitiesSetCount=" + this.getAbilitiesSetCount() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerLeavedSpawnAbilitiesEntity)) {
            return false;
        }
        final PlayerLeavedSpawnAbilitiesEntity other = (PlayerLeavedSpawnAbilitiesEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isNotSetAbilities() != other.isNotSetAbilities()) {
            return false;
        }
        if (this.isNotSetElement() != other.isNotSetElement()) {
            return false;
        }
        if (this.getAbilitiesSetCount() != other.getAbilitiesSetCount()) {
            return false;
        }
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        Label_0104: {
            if (this$id == null) {
                if (other$id == null) {
                    break Label_0104;
                }
            }
            else if (this$id.equals(other$id)) {
                break Label_0104;
            }
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0141: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0141;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0141;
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
        return other instanceof PlayerLeavedSpawnAbilitiesEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isNotSetAbilities() ? 79 : 97);
        result = result * 59 + (this.isNotSetElement() ? 79 : 97);
        result = result * 59 + this.getAbilitiesSetCount();
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        return result;
    }
}
