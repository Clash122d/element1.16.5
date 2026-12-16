// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import net.william278.husksync.BukkitHuskSync;
import net.william278.husksync.util.BukkitMapPersister;
import java.util.Map;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import java.util.Collection;
import org.bukkit.inventory.PlayerInventory;
import java.util.Optional;
import net.william278.husksync.libraries.annotations.NotNull;

public interface BukkitUserDataHolder extends UserDataHolder
{
    default Optional<? extends Data> getData(@NotNull final Identifier id) {
        if (!id.isCustom()) {
            final String keyValue = id.getKeyValue();
            return switch (keyValue) {
                case "inventory" -> this.getInventory();
                case "ender_chest" -> this.getEnderChest();
                case "potion_effects" -> this.getPotionEffects();
                case "advancements" -> this.getAdvancements();
                case "location" -> this.getLocation();
                case "statistics" -> this.getStatistics();
                case "health" -> this.getHealth();
                case "hunger" -> this.getHunger();
                case "experience" -> this.getExperience();
                case "game_mode" -> this.getGameMode();
                case "persistent_data" -> this.getPersistentData();
                default -> throw new IllegalStateException(String.format("Unexpected data type: %s", id));
            };
        }
        return Optional.ofNullable(this.getCustomDataStore().get(id));
    }
    
    default void setData(@NotNull final Identifier id, @NotNull final Data data) {
        if (id.isCustom()) {
            this.getCustomDataStore().put(id, data);
        }
        super.setData(id, data);
    }
    
    @NotNull
    default Optional<Data.Items.Inventory> getInventory() {
        if (this.isDead() && !this.getPlugin().getSettings().doSynchronizeDeadPlayersChangingServer()) {
            return (Optional<Data.Items.Inventory>)Optional.of(BukkitData.Items.Inventory.empty());
        }
        final PlayerInventory inventory = this.getBukkitPlayer().getInventory();
        return (Optional<Data.Items.Inventory>)Optional.of(BukkitData.Items.Inventory.from(this.getMapPersister().persistLockedMaps(inventory.getContents(), this.getBukkitPlayer()), inventory.getHeldItemSlot()));
    }
    
    @NotNull
    default Optional<Data.Items.EnderChest> getEnderChest() {
        return (Optional<Data.Items.EnderChest>)Optional.of(BukkitData.Items.EnderChest.adapt(this.getMapPersister().persistLockedMaps(this.getBukkitPlayer().getEnderChest().getContents(), this.getBukkitPlayer())));
    }
    
    @NotNull
    default Optional<Data.PotionEffects> getPotionEffects() {
        return (Optional<Data.PotionEffects>)Optional.of(BukkitData.PotionEffects.from(this.getBukkitPlayer().getActivePotionEffects()));
    }
    
    @NotNull
    default Optional<Data.Advancements> getAdvancements() {
        return (Optional<Data.Advancements>)Optional.of(BukkitData.Advancements.adapt(this.getBukkitPlayer()));
    }
    
    @NotNull
    default Optional<Data.Location> getLocation() {
        return (Optional<Data.Location>)Optional.of(BukkitData.Location.adapt(this.getBukkitPlayer().getLocation()));
    }
    
    @NotNull
    default Optional<Data.Statistics> getStatistics() {
        return (Optional<Data.Statistics>)Optional.of(BukkitData.Statistics.adapt(this.getBukkitPlayer()));
    }
    
    @NotNull
    default Optional<Data.Health> getHealth() {
        return (Optional<Data.Health>)Optional.of(BukkitData.Health.adapt(this.getBukkitPlayer()));
    }
    
    @NotNull
    default Optional<Data.Hunger> getHunger() {
        return (Optional<Data.Hunger>)Optional.of(BukkitData.Hunger.adapt(this.getBukkitPlayer()));
    }
    
    @NotNull
    default Optional<Data.Experience> getExperience() {
        return (Optional<Data.Experience>)Optional.of(BukkitData.Experience.adapt(this.getBukkitPlayer()));
    }
    
    @NotNull
    default Optional<Data.GameMode> getGameMode() {
        return (Optional<Data.GameMode>)Optional.of(BukkitData.GameMode.adapt(this.getBukkitPlayer()));
    }
    
    @NotNull
    default Optional<Data.PersistentData> getPersistentData() {
        return (Optional<Data.PersistentData>)Optional.of(BukkitData.PersistentData.adapt(this.getBukkitPlayer().getPersistentDataContainer()));
    }
    
    boolean isDead();
    
    @NotNull
    Player getBukkitPlayer();
    
    @NotNull
    Map<Identifier, Data> getCustomDataStore();
    
    @NotNull
    default BukkitMapPersister getMapPersister() {
        return (BukkitHuskSync)this.getPlugin();
    }
}
