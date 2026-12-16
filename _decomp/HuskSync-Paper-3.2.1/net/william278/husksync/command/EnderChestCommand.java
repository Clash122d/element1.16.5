// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import java.util.Optional;
import net.william278.husksync.data.Data;
import java.time.format.DateTimeFormatter;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import java.util.function.Consumer;
import java.util.Objects;
import net.william278.husksync.user.User;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.OnlineUser;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class EnderChestCommand extends ItemsCommand
{
    public EnderChestCommand(@NotNull final HuskSync plugin) {
        super(plugin, List.of("enderchest", "echest", "openechest"));
    }
    
    @Override
    protected void showItems(@NotNull final OnlineUser viewer, @NotNull final DataSnapshot.Unpacked snapshot, @NotNull final User user, final boolean allowEdit) {
        final Optional<Data.Items.EnderChest> optionalEnderChest = snapshot.getEnderChest();
        if (optionalEnderChest.isEmpty()) {
            final Optional<MineDown> locale = this.plugin.getLocales().getLocale("error_no_data_to_display");
            Objects.requireNonNull(viewer);
            locale.ifPresent(viewer::sendMessage);
            return;
        }
        final Optional<MineDown> locale2 = this.plugin.getLocales().getLocale("ender_chest_viewer_opened", user.getUsername(), snapshot.getTimestamp().format(DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm")));
        Objects.requireNonNull(viewer);
        locale2.ifPresent(viewer::sendMessage);
        final Data.Items.EnderChest enderChest = optionalEnderChest.get();
        viewer.showGui(enderChest, this.plugin.getLocales().getLocale("ender_chest_viewer_menu_title", user.getUsername()).orElse(new MineDown(String.format("%s's Ender Chest", user.getUsername()))), allowEdit, enderChest.getSlotCount(), itemsOnClose -> {
            if (allowEdit && !enderChest.equals(itemsOnClose)) {
                this.plugin.runAsync(() -> this.updateItems(viewer, itemsOnClose, user));
            }
        });
    }
    
    private void updateItems(@NotNull final OnlineUser viewer, @NotNull final Data.Items items, @NotNull final User user) {
        final Optional<DataSnapshot.Packed> latestData = this.plugin.getDatabase().getLatestSnapshot(user);
        if (latestData.isEmpty()) {
            final Optional<MineDown> locale = this.plugin.getLocales().getLocale("error_no_data_to_display");
            Objects.requireNonNull(viewer);
            locale.ifPresent(viewer::sendMessage);
            return;
        }
        final DataSnapshot.Packed snapshot = latestData.get().copy();
        snapshot.edit(this.plugin, data -> {
            data.setSaveCause(DataSnapshot.SaveCause.ENDERCHEST_COMMAND);
            data.setPinned(this.plugin.getSettings().doAutoPin(DataSnapshot.SaveCause.ENDERCHEST_COMMAND));
            data.getEnderChest().ifPresent(enderChest -> enderChest.setContents(items));
            return;
        });
        this.plugin.getDatabase().addSnapshot(user, snapshot);
        this.plugin.getRedisManager().sendUserDataUpdate(user, snapshot);
    }
}
