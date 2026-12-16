// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import java.util.function.Function;
import java.util.Objects;
import java.util.Optional;
import net.william278.husksync.libraries.annotations.NotNull;
import java.util.Map;

public interface DataHolder
{
    @NotNull
    Map<Identifier, Data> getData();
    
    default Optional<? extends Data> getData(@NotNull final Identifier identifier) {
        return Optional.ofNullable(this.getData().get(identifier));
    }
    
    default void setData(@NotNull final Identifier identifier, @NotNull final Data data) {
        this.getData().put(identifier, data);
    }
    
    @NotNull
    default Optional<Data.Items.Inventory> getInventory() {
        final Optional<? extends Data> data = this.getData(Identifier.INVENTORY);
        final Class<Data.Items.Inventory> obj = Data.Items.Inventory.class;
        Objects.requireNonNull(obj);
        return (Optional<Data.Items.Inventory>)data.map((Function<? super Data, ?>)obj::cast);
    }
    
    default void setInventory(@NotNull final Data.Items.Inventory inventory) {
        this.setData(Identifier.INVENTORY, inventory);
    }
    
    @NotNull
    default Optional<Data.Items.EnderChest> getEnderChest() {
        final Optional<? extends Data> data = this.getData(Identifier.ENDER_CHEST);
        final Class<Data.Items.EnderChest> obj = Data.Items.EnderChest.class;
        Objects.requireNonNull(obj);
        return (Optional<Data.Items.EnderChest>)data.map((Function<? super Data, ?>)obj::cast);
    }
    
    default void setEnderChest(@NotNull final Data.Items.EnderChest enderChest) {
        this.setData(Identifier.ENDER_CHEST, enderChest);
    }
    
    @NotNull
    default Optional<Data.PotionEffects> getPotionEffects() {
        final Optional<? extends Data> data = this.getData(Identifier.POTION_EFFECTS);
        final Class<Data.PotionEffects> obj = Data.PotionEffects.class;
        Objects.requireNonNull(obj);
        return (Optional<Data.PotionEffects>)data.map((Function<? super Data, ?>)obj::cast);
    }
    
    default void setPotionEffects(@NotNull final Data.PotionEffects potionEffects) {
        this.setData(Identifier.POTION_EFFECTS, potionEffects);
    }
    
    @NotNull
    default Optional<Data.Advancements> getAdvancements() {
        final Optional<? extends Data> data = this.getData(Identifier.ADVANCEMENTS);
        final Class<Data.Advancements> obj = Data.Advancements.class;
        Objects.requireNonNull(obj);
        return (Optional<Data.Advancements>)data.map((Function<? super Data, ?>)obj::cast);
    }
    
    default void setAdvancements(@NotNull final Data.Advancements advancements) {
        this.setData(Identifier.ADVANCEMENTS, advancements);
    }
    
    @NotNull
    default Optional<Data.Location> getLocation() {
        return Optional.ofNullable(this.getData().get(Identifier.LOCATION));
    }
    
    default void setLocation(@NotNull final Data.Location location) {
        this.getData().put(Identifier.LOCATION, location);
    }
    
    @NotNull
    default Optional<Data.Statistics> getStatistics() {
        return Optional.ofNullable(this.getData().get(Identifier.STATISTICS));
    }
    
    default void setStatistics(@NotNull final Data.Statistics statistics) {
        this.getData().put(Identifier.STATISTICS, statistics);
    }
    
    @NotNull
    default Optional<Data.Health> getHealth() {
        return Optional.ofNullable(this.getData().get(Identifier.HEALTH));
    }
    
    default void setHealth(@NotNull final Data.Health health) {
        this.getData().put(Identifier.HEALTH, health);
    }
    
    @NotNull
    default Optional<Data.Hunger> getHunger() {
        return Optional.ofNullable(this.getData().get(Identifier.HUNGER));
    }
    
    default void setHunger(@NotNull final Data.Hunger hunger) {
        this.getData().put(Identifier.HUNGER, hunger);
    }
    
    @NotNull
    default Optional<Data.Experience> getExperience() {
        return Optional.ofNullable(this.getData().get(Identifier.EXPERIENCE));
    }
    
    default void setExperience(@NotNull final Data.Experience experience) {
        this.getData().put(Identifier.EXPERIENCE, experience);
    }
    
    @NotNull
    default Optional<Data.GameMode> getGameMode() {
        return Optional.ofNullable(this.getData().get(Identifier.GAME_MODE));
    }
    
    default void setGameMode(@NotNull final Data.GameMode gameMode) {
        this.getData().put(Identifier.GAME_MODE, gameMode);
    }
    
    @NotNull
    default Optional<Data.PersistentData> getPersistentData() {
        return Optional.ofNullable(this.getData().get(Identifier.PERSISTENT_DATA));
    }
    
    default void setPersistentData(@NotNull final Data.PersistentData persistentData) {
        this.getData().put(Identifier.PERSISTENT_DATA, persistentData);
    }
}
