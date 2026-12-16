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

@Entity(name = "element_metrics_player_players_purchases")
@Table(name = "element_metrics_player_players_purchases", indexes = { @Index(name = "idx_element_metrics_player_players_uuid", columnList = "uuid"), @Index(name = "idx_element_metrics_player_players_purchases_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_player_players_purchases_purchase_name", columnList = "purchase_name"), @Index(name = "idx_element_metrics_player_players_purchases_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_player_players_purchases_pt", columnList = "player_name, time_added") })
public class PlayerPurchaseEntity implements PlayerUniqueStatisticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "purchase_name", nullable = false)
    private String purchaseName;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerPurchaseEntity(final UUID uuid, final String playerName, final String purchaseName, final Long timeAdded) {
        this.uuid = uuid;
        this.playerName = playerName;
        this.purchaseName = purchaseName;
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
    public String getPurchaseName() {
        return this.purchaseName;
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
    public void setPurchaseName(final String purchaseName) {
        this.purchaseName = purchaseName;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerPurchaseEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerPurchaseEntity(id=" + this.getId() + ", uuid=" + String.valueOf(this.getUuid()) + ", playerName=" + this.getPlayerName() + ", purchaseName=" + this.getPurchaseName() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerPurchaseEntity)) {
            return false;
        }
        final PlayerPurchaseEntity other = (PlayerPurchaseEntity)o;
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
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0139: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0139;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0176: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0176;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$purchaseName = this.getPurchaseName();
        final Object other$purchaseName = other.getPurchaseName();
        if (this$purchaseName == null) {
            if (other$purchaseName == null) {
                return true;
            }
        }
        else if (this$purchaseName.equals(other$purchaseName)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerPurchaseEntity;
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
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $purchaseName = this.getPurchaseName();
        result = result * 59 + (($purchaseName == null) ? 43 : $purchaseName.hashCode());
        return result;
    }
}
