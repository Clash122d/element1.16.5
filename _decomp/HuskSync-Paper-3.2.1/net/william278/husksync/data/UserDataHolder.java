// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import net.william278.husksync.libraries.annotations.ApiStatus;
import java.util.Iterator;
import net.william278.husksync.HuskSync;
import java.util.logging.Level;
import net.william278.husksync.libraries.desertwell.util.ThrowingConsumer;
import net.william278.husksync.libraries.annotations.NotNull;
import java.util.HashMap;
import java.util.Optional;
import java.util.Map;

public interface UserDataHolder extends DataHolder
{
    @NotNull
    default Map<Identifier, Data> getData() {
        return this.getPlugin().getRegisteredDataTypes().stream().filter(type -> type.isCustom() || this.getPlugin().getSettings().isSyncFeatureEnabled(type)).map(id -> Map.entry(id, this.getData(id))).filter(data -> data.getValue().isPresent()).collect(HashMap::new, (map, data) -> map.put(data.getKey(), data.getValue().get()), HashMap::putAll);
    }
    
    default void setData(@NotNull final Identifier identifier, @NotNull final Data data) {
        this.getPlugin().runSync(() -> data.apply(this, this.getPlugin()));
    }
    
    @NotNull
    default DataSnapshot.Packed createSnapshot(@NotNull final DataSnapshot.SaveCause saveCause) {
        return DataSnapshot.builder(this.getPlugin()).data(this.getData()).saveCause(saveCause).buildAndPack();
    }
    
    default void applySnapshot(@NotNull final DataSnapshot.Packed snapshot, @NotNull final ThrowingConsumer<Boolean> runAfter) {
        final HuskSync plugin = this.getPlugin();
        DataSnapshot.Unpacked unpacked;
        try {
            unpacked = snapshot.unpack(plugin);
        }
        catch (final Throwable e) {
            plugin.log(Level.SEVERE, String.format("Failed to unpack data snapshot for %s", this.getUsername()), e);
            return;
        }
        plugin.runSync(() -> {
            try {
                unpacked.getData().entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<Identifier, Data> entry = iterator.next();
                    final Identifier identifier = entry.getKey();
                    if (plugin.getSettings().isSyncFeatureEnabled(identifier)) {
                        if (identifier.isCustom()) {
                            this.getCustomDataStore().put(identifier, entry.getValue());
                        }
                        entry.getValue().apply(this, plugin);
                    }
                }
            }
            catch (final Throwable e2) {
                plugin.log(Level.SEVERE, String.format("Failed to apply data snapshot to %s", this.getUsername()), e2);
                plugin.runAsync(() -> runAfter.accept(false));
                return;
            }
            plugin.runAsync(() -> runAfter.accept(true));
        });
    }
    
    default void setInventory(@NotNull final Data.Items.Inventory inventory) {
        this.setData(Identifier.INVENTORY, inventory);
    }
    
    default void setEnderChest(@NotNull final Data.Items.EnderChest enderChest) {
        this.setData(Identifier.ENDER_CHEST, enderChest);
    }
    
    default void setPotionEffects(@NotNull final Data.PotionEffects potionEffects) {
        this.setData(Identifier.POTION_EFFECTS, potionEffects);
    }
    
    default void setAdvancements(@NotNull final Data.Advancements advancements) {
        this.setData(Identifier.ADVANCEMENTS, advancements);
    }
    
    default void setLocation(@NotNull final Data.Location location) {
        this.setData(Identifier.LOCATION, location);
    }
    
    default void setStatistics(@NotNull final Data.Statistics statistics) {
        this.setData(Identifier.STATISTICS, statistics);
    }
    
    default void setHealth(@NotNull final Data.Health health) {
        this.setData(Identifier.HEALTH, health);
    }
    
    default void setHunger(@NotNull final Data.Hunger hunger) {
        this.setData(Identifier.HUNGER, hunger);
    }
    
    default void setExperience(@NotNull final Data.Experience experience) {
        this.setData(Identifier.EXPERIENCE, experience);
    }
    
    default void setGameMode(@NotNull final Data.GameMode gameMode) {
        this.setData(Identifier.GAME_MODE, gameMode);
    }
    
    default void setPersistentData(@NotNull final Data.PersistentData persistentData) {
        this.setData(Identifier.PERSISTENT_DATA, persistentData);
    }
    
    @NotNull
    String getUsername();
    
    @NotNull
    Map<Identifier, Data> getCustomDataStore();
    
    @NotNull
    @ApiStatus.Internal
    HuskSync getPlugin();
}
