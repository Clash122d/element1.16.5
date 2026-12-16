// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.api;

import net.william278.husksync.data.DataSnapshot;
import java.util.function.Consumer;
import net.william278.husksync.libraries.desertwell.util.ThrowingConsumer;
import net.william278.husksync.data.Data;
import org.bukkit.inventory.ItemStack;
import java.util.Objects;
import java.util.function.Function;
import net.william278.husksync.data.DataHolder;
import net.william278.husksync.data.BukkitData;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.william278.husksync.user.User;
import net.william278.husksync.user.BukkitUser;
import org.bukkit.entity.Player;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.BukkitHuskSync;

public class BukkitHuskSyncAPI extends HuskSyncAPI
{
    private static BukkitHuskSyncAPI instance;
    
    @ApiStatus.Internal
    private BukkitHuskSyncAPI(@NotNull final BukkitHuskSync plugin) {
        super(plugin);
    }
    
    @NotNull
    public static BukkitHuskSyncAPI getInstance() {
        if (BukkitHuskSyncAPI.instance == null) {
            throw new NotRegisteredException();
        }
        return BukkitHuskSyncAPI.instance;
    }
    
    @ApiStatus.Internal
    public static void register(@NotNull final BukkitHuskSync plugin) {
        BukkitHuskSyncAPI.instance = new BukkitHuskSyncAPI(plugin);
    }
    
    @ApiStatus.Internal
    public static void unregister() {
        BukkitHuskSyncAPI.instance = null;
    }
    
    @NotNull
    public BukkitUser getUser(@NotNull final Player player) {
        return BukkitUser.adapt(player, this.plugin);
    }
    
    public CompletableFuture<Optional<BukkitData.Items.Inventory>> getCurrentInventory(@NotNull final User user) {
        return this.getCurrentData(user).thenApply(data -> {
            data.flatMap(DataHolder::getInventory);
            final Class obj;
            Objects.requireNonNull(obj);
            final Optional optional;
            return optional.map(obj::cast);
        });
    }
    
    public CompletableFuture<Optional<ItemStack[]>> getCurrentInventoryContents(@NotNull final User user) {
        return this.getCurrentInventory(user).thenApply(inventory -> inventory.map(BukkitData.Items::getContents));
    }
    
    public void setCurrentInventory(@NotNull final User user, @NotNull final BukkitData.Items.Inventory contents) {
        this.editCurrentData(user, dataHolder -> dataHolder.setInventory(contents));
    }
    
    public void setCurrentInventoryContents(@NotNull final User user, @NotNull final ItemStack[] contents) {
        this.editCurrentData(user, dataHolder -> dataHolder.getInventory().ifPresent(inv -> inv.setContents(this.adaptItems(contents))));
    }
    
    public void editCurrentInventory(@NotNull final User user, final ThrowingConsumer<BukkitData.Items.Inventory> editor) {
        this.editCurrentData(user, dataHolder -> {
            dataHolder.getInventory();
            final Class obj;
            Objects.requireNonNull(obj);
            final Optional<Data.Items.Inventory> optional;
            optional.map((Function<? super Data.Items.Inventory, ?>)obj::cast).ifPresent(editor);
        });
    }
    
    public void editCurrentInventoryContents(@NotNull final User user, final ThrowingConsumer<ItemStack[]> editor) {
        this.editCurrentData(user, dataHolder -> {
            dataHolder.getInventory();
            final Class obj;
            Objects.requireNonNull(obj);
            final Optional<Data.Items.Inventory> optional;
            optional.map((Function<? super Data.Items.Inventory, ?>)obj::cast).ifPresent(inventory -> editor.accept(inventory.getContents()));
        });
    }
    
    public CompletableFuture<Optional<BukkitData.Items.EnderChest>> getCurrentEnderChest(@NotNull final User user) {
        return this.getCurrentData(user).thenApply(data -> {
            data.flatMap(DataHolder::getEnderChest);
            final Class obj;
            Objects.requireNonNull(obj);
            final Optional optional;
            return optional.map(obj::cast);
        });
    }
    
    public CompletableFuture<Optional<ItemStack[]>> getCurrentEnderChestContents(@NotNull final User user) {
        return this.getCurrentEnderChest(user).thenApply(enderChest -> enderChest.map(BukkitData.Items::getContents));
    }
    
    public void setCurrentEnderChest(@NotNull final User user, @NotNull final BukkitData.Items.EnderChest contents) {
        this.editCurrentData(user, dataHolder -> dataHolder.setEnderChest(contents));
    }
    
    public void setCurrentEnderChestContents(@NotNull final User user, @NotNull final ItemStack[] contents) {
        this.editCurrentData(user, dataHolder -> dataHolder.getEnderChest().ifPresent(enderChest -> enderChest.setContents(this.adaptItems(contents))));
    }
    
    public void editCurrentEnderChest(@NotNull final User user, final Consumer<BukkitData.Items.EnderChest> editor) {
        this.editCurrentData(user, dataHolder -> {
            dataHolder.getEnderChest();
            final Class obj;
            Objects.requireNonNull(obj);
            final Optional<Data.Items.EnderChest> optional;
            optional.map((Function<? super Data.Items.EnderChest, ?>)obj::cast).ifPresent(editor);
        });
    }
    
    public void editCurrentEnderChestContents(@NotNull final User user, final Consumer<ItemStack[]> editor) {
        this.editCurrentData(user, dataHolder -> {
            dataHolder.getEnderChest();
            final Class obj;
            Objects.requireNonNull(obj);
            final Optional<Data.Items.EnderChest> optional;
            optional.map((Function<? super Data.Items.EnderChest, ?>)obj::cast).ifPresent(enderChest -> editor.accept(enderChest.getContents()));
        });
    }
    
    @NotNull
    public BukkitData.Items adaptItems(@NotNull final ItemStack[] contents) {
        return BukkitData.Items.ItemArray.adapt(contents);
    }
}
