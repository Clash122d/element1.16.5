// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository.entity;

import lombok.Generated;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_metrics_player_enderchest_purchase_slot_element_vault")
@Table(name = "element_metrics_player_enderchest_purchase_slot_element_vault", indexes = { @Index(name = "idx_element_metrics_enderchest_purchase_element_player_name", columnList = "player_name"), @Index(name = "idx_element_metrics_enderchest_purchase_element_vault_uuid", columnList = "uuid"), @Index(name = "idx_element_metrics_enderchest_purchase_element_vault_slot", columnList = "slot"), @Index(name = "idx_element_metrics_enderchest_purchase_element_vault_time_added", columnList = "time_added"), @Index(name = "idx_element_metrics_enderchest_purchase_element_vault_pt", columnList = "player_name, time_added") })
public class PlayerPurchaseEnderChestSlotElementVaultEntity implements PlayerUniqueStatisticsEntity
{
    @Id
    @Column(name = "player_name", nullable = false)
    private String playerName;
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "slot", nullable = false)
    private int slot;
    @Column(name = "price", nullable = false)
    private int price;
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    
    public PlayerPurchaseEnderChestSlotElementVaultEntity(final String playerName, final UUID uuid, final int slot, final int price, final long timeAdded) {
        this.playerName = playerName;
        this.uuid = uuid;
        this.slot = slot;
        this.price = price;
        this.timeAdded = timeAdded;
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
    public int getSlot() {
        return this.slot;
    }
    
    @Generated
    public int getPrice() {
        return this.price;
    }
    
    @Generated
    @Override
    public Long getTimeAdded() {
        return this.timeAdded;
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
    public void setSlot(final int slot) {
        this.slot = slot;
    }
    
    @Generated
    public void setPrice(final int price) {
        this.price = price;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public PlayerPurchaseEnderChestSlotElementVaultEntity() {
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerPurchaseEnderChestSlotElementVaultEntity(playerName=" + this.getPlayerName() + ", uuid=" + String.valueOf(this.getUuid()) + ", slot=" + this.getSlot() + ", price=" + this.getPrice() + ", timeAdded=" + this.getTimeAdded();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerPurchaseEnderChestSlotElementVaultEntity)) {
            return false;
        }
        final PlayerPurchaseEnderChestSlotElementVaultEntity other = (PlayerPurchaseEnderChestSlotElementVaultEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getSlot() != other.getSlot()) {
            return false;
        }
        if (this.getPrice() != other.getPrice()) {
            return false;
        }
        final Object this$timeAdded = this.getTimeAdded();
        final Object other$timeAdded = other.getTimeAdded();
        Label_0091: {
            if (this$timeAdded == null) {
                if (other$timeAdded == null) {
                    break Label_0091;
                }
            }
            else if (this$timeAdded.equals(other$timeAdded)) {
                break Label_0091;
            }
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0128: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0128;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0128;
            }
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        if (this$uuid == null) {
            if (other$uuid == null) {
                return true;
            }
        }
        else if (this$uuid.equals(other$uuid)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerPurchaseEnderChestSlotElementVaultEntity;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getSlot();
        result = result * 59 + this.getPrice();
        final Object $timeAdded = this.getTimeAdded();
        result = result * 59 + (($timeAdded == null) ? 43 : $timeAdded.hashCode());
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        return result;
    }
}
