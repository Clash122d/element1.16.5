// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import java.util.StringJoiner;
import java.util.List;
import java.util.Optional;
import net.william278.husksync.config.Locales;
import java.util.Locale;
import net.william278.husksync.data.Data;
import java.time.format.DateTimeFormatter;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import java.util.function.Consumer;
import java.util.Objects;
import net.william278.husksync.user.CommandUser;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.User;
import net.william278.husksync.HuskSync;

public class DataSnapshotOverview
{
    private final HuskSync plugin;
    private final User dataOwner;
    private final DataSnapshot.Unpacked snapshot;
    private final long snapshotSize;
    
    private DataSnapshotOverview(@NotNull final DataSnapshot.Unpacked snapshot, final long snapshotSize, @NotNull final User dataOwner, @NotNull final HuskSync plugin) {
        this.snapshot = snapshot;
        this.snapshotSize = snapshotSize;
        this.dataOwner = dataOwner;
        this.plugin = plugin;
    }
    
    @NotNull
    public static DataSnapshotOverview of(@NotNull final DataSnapshot.Unpacked snapshot, final long snapshotSize, @NotNull final User dataOwner, @NotNull final HuskSync plugin) {
        return new DataSnapshotOverview(snapshot, snapshotSize, dataOwner, plugin);
    }
    
    public void show(@NotNull final CommandUser user) {
        final Locales locales = this.plugin.getLocales();
        final Optional<MineDown> locale = locales.getLocale("data_manager_title", this.snapshot.getShortId(), this.snapshot.getId().toString(), this.dataOwner.getUsername(), this.dataOwner.getUuid().toString());
        Objects.requireNonNull(user);
        locale.ifPresent(user::sendMessage);
        final Optional<MineDown> locale2 = locales.getLocale("data_manager_timestamp", this.snapshot.getTimestamp().format(DateTimeFormatter.ofPattern("MMM dd yyyy, HH:mm:ss.SSS")), this.snapshot.getTimestamp().toString());
        Objects.requireNonNull(user);
        locale2.ifPresent(user::sendMessage);
        if (this.snapshot.isPinned()) {
            final Optional<MineDown> locale3 = locales.getLocale("data_manager_pinned");
            Objects.requireNonNull(user);
            locale3.ifPresent(user::sendMessage);
        }
        final Optional<MineDown> locale4 = locales.getLocale("data_manager_cause", this.snapshot.getSaveCause().getLocale(this.plugin));
        Objects.requireNonNull(user);
        locale4.ifPresent(user::sendMessage);
        final Optional<MineDown> locale5 = locales.getLocale("data_manager_server", this.snapshot.getServerName());
        Objects.requireNonNull(user);
        locale5.ifPresent(user::sendMessage);
        final Optional<Data.Health> health = this.snapshot.getHealth();
        final Optional<Data.Hunger> food = this.snapshot.getHunger();
        final Optional<Data.Experience> experience = this.snapshot.getExperience();
        final Optional<Data.GameMode> gameMode = this.snapshot.getGameMode();
        if (health.isPresent() && food.isPresent() && experience.isPresent() && gameMode.isPresent()) {
            final Optional<MineDown> locale6 = locales.getLocale("data_manager_status", Integer.toString((int)health.get().getHealth()), Integer.toString((int)health.get().getMaxHealth()), Integer.toString(food.get().getFoodLevel()), Integer.toString(experience.get().getExpLevel()), gameMode.get().getGameMode().toLowerCase(Locale.ENGLISH));
            Objects.requireNonNull(user);
            locale6.ifPresent(user::sendMessage);
        }
        final Optional<MineDown> locale7 = locales.getLocale("data_manager_size", String.format("%.2fKiB", this.snapshotSize / 1024.0f));
        Objects.requireNonNull(user);
        locale7.ifPresent(user::sendMessage);
        final Optional<Object> flatMap = this.snapshot.getAdvancements().flatMap(advancementData -> this.snapshot.getStatistics().flatMap(statisticsData -> locales.getLocale("data_manager_advancements_statistics", Integer.toString(advancementData.getCompletedExcludingRecipes().size()), this.generateAdvancementPreview(advancementData.getCompletedExcludingRecipes(), locales), String.format("%.2f", statisticsData.getGenericStatistics().getOrDefault("minecraft:play_one_minute", 0) / 20.0 / 60.0 / 60.0))));
        Objects.requireNonNull(user);
        flatMap.ifPresent((Consumer<? super Object>)user::sendMessage);
        if (user.hasPermission("husksync.command.inventory.edit") && user.hasPermission("husksync.command.enderchest.edit")) {
            final Optional<MineDown> locale8 = locales.getLocale("data_manager_item_buttons", this.dataOwner.getUsername(), this.snapshot.getId().toString());
            Objects.requireNonNull(user);
            locale8.ifPresent(user::sendMessage);
        }
        final Optional<MineDown> locale9 = locales.getLocale("data_manager_management_buttons", this.dataOwner.getUsername(), this.snapshot.getId().toString());
        Objects.requireNonNull(user);
        locale9.ifPresent(user::sendMessage);
        if (user.hasPermission("husksync.command.userdata.dump")) {
            final Optional<MineDown> locale10 = locales.getLocale("data_manager_system_buttons", this.dataOwner.getUsername(), this.snapshot.getId().toString());
            Objects.requireNonNull(user);
            locale10.ifPresent(user::sendMessage);
        }
    }
    
    @NotNull
    private String generateAdvancementPreview(@NotNull final List<Data.Advancements.Advancement> advancementData, @NotNull final Locales locales) {
        final StringJoiner joiner = new StringJoiner("\n");
        final int PREVIEW_SIZE = 8;
        for (int i = 0; i < advancementData.size(); ++i) {
            joiner.add(advancementData.get(i).getKey());
            if (i >= 8) {
                break;
            }
        }
        final int remaining = advancementData.size() - 8;
        if (remaining > 0) {
            joiner.add(locales.getRawLocale("data_manager_advancements_preview_remaining", Integer.toString(remaining)).orElse(String.format("+%s\u2026", remaining)));
        }
        return joiner.toString();
    }
}
