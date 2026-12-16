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

@Entity(name = "element_metrics_player_winter_keeper_complete")
@Table(name = "element_metrics_player_winter_keeper_complete", indexes = { @Index(name = "idx_element_metrics_player_winter_keeper_complete_uuid", columnList = "uuid"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_world_name", columnList = "world_name"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_domain_name", columnList = "domain_name"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_server_name", columnList = "server_name"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_quest_id", columnList = "quest_id"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_quest_sub_id", columnList = "quest_sub_id"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_player_winter_keeper_complete_pt", columnList = "player_name, time_added") })
public class PlayerWinterKeeperCompleteEntity implements PlayerWorldStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "world_name", nullable = false)
    private String worldName;
    @Column(name = "domain_name", nullable = false)
    private String domainName;
    @Column(name = "server_name", nullable = false)
    private String serverName;
    @Column(name = "quest_id", nullable = false)
    private Integer questId;
    @Column(name = "quest_sub_id", nullable = false)
    private Integer questSubId;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerWinterKeeperCompleteEntity(final UUID uuid, final String playerName, final String worldName, final String domainName, final String serverName, final Integer questId, final Integer questSubId, final Long timeAdded) {
        this.uuid = uuid;
        this.playerName = playerName;
        this.worldName = worldName;
        this.domainName = domainName;
        this.serverName = serverName;
        this.questId = questId;
        this.questSubId = questSubId;
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public Long getId() {
        return this.id;
    }
    
    @Generated
    @Override
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    @Override
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Generated
    @Override
    public String getWorldName() {
        return this.worldName;
    }
    
    @Generated
    @Override
    public String getDomainName() {
        return this.domainName;
    }
    
    @Generated
    @Override
    public String getServerName() {
        return this.serverName;
    }
    
    @Generated
    public Integer getQuestId() {
        return this.questId;
    }
    
    @Generated
    public Integer getQuestSubId() {
        return this.questSubId;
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
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setPlayerName(final String playerName) {
        this.playerName = playerName;
    }
    
    @Generated
    public void setWorldName(final String worldName) {
        this.worldName = worldName;
    }
    
    @Generated
    public void setDomainName(final String domainName) {
        this.domainName = domainName;
    }
    
    @Generated
    public void setServerName(final String serverName) {
        this.serverName = serverName;
    }
    
    @Generated
    public void setQuestId(final Integer questId) {
        this.questId = questId;
    }
    
    @Generated
    public void setQuestSubId(final Integer questSubId) {
        this.questSubId = questSubId;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerWinterKeeperCompleteEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerWinterKeeperCompleteEntity(id=" + this.getId() + ", uuid=" + String.valueOf(this.getUuid()) + ", playerName=" + this.getPlayerName() + ", worldName=" + this.getWorldName() + ", domainName=" + this.getDomainName() + ", serverName=" + this.getServerName() + ", questId=" + this.getQuestId() + ", questSubId=" + this.getQuestSubId() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerWinterKeeperCompleteEntity)) {
            return false;
        }
        final PlayerWinterKeeperCompleteEntity other = (PlayerWinterKeeperCompleteEntity)o;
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
        final Object this$questId = this.getQuestId();
        final Object other$questId = other.getQuestId();
        Label_0102: {
            if (this$questId == null) {
                if (other$questId == null) {
                    break Label_0102;
                }
            }
            else if (this$questId.equals(other$questId)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$questSubId = this.getQuestSubId();
        final Object other$questSubId = other.getQuestSubId();
        Label_0139: {
            if (this$questSubId == null) {
                if (other$questSubId == null) {
                    break Label_0139;
                }
            }
            else if (this$questSubId.equals(other$questSubId)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0176: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0176;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0213: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0213;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0250: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0250;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0250;
            }
            return false;
        }
        final Object this$worldName = this.getWorldName();
        final Object other$worldName = other.getWorldName();
        Label_0287: {
            if (this$worldName == null) {
                if (other$worldName == null) {
                    break Label_0287;
                }
            }
            else if (this$worldName.equals(other$worldName)) {
                break Label_0287;
            }
            return false;
        }
        final Object this$domainName = this.getDomainName();
        final Object other$domainName = other.getDomainName();
        Label_0324: {
            if (this$domainName == null) {
                if (other$domainName == null) {
                    break Label_0324;
                }
            }
            else if (this$domainName.equals(other$domainName)) {
                break Label_0324;
            }
            return false;
        }
        final Object this$serverName = this.getServerName();
        final Object other$serverName = other.getServerName();
        if (this$serverName == null) {
            if (other$serverName == null) {
                return true;
            }
        }
        else if (this$serverName.equals(other$serverName)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerWinterKeeperCompleteEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $questId = this.getQuestId();
        result = result * 59 + (($questId == null) ? 43 : $questId.hashCode());
        final Object $questSubId = this.getQuestSubId();
        result = result * 59 + (($questSubId == null) ? 43 : $questSubId.hashCode());
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $worldName = this.getWorldName();
        result = result * 59 + (($worldName == null) ? 43 : $worldName.hashCode());
        final Object $domainName = this.getDomainName();
        result = result * 59 + (($domainName == null) ? 43 : $domainName.hashCode());
        final Object $serverName = this.getServerName();
        result = result * 59 + (($serverName == null) ? 43 : $serverName.hashCode());
        return result;
    }
}
