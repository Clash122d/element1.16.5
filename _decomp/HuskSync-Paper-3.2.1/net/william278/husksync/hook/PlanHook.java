// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.hook;

import net.william278.husksync.user.User;
import com.djrapitops.plan.extension.annotation.TableProvider;
import com.djrapitops.plan.extension.table.TableColumnFormat;
import com.djrapitops.plan.extension.icon.Icon;
import com.djrapitops.plan.extension.table.Table;
import net.william278.husksync.data.Data;
import net.william278.husksync.data.DataHolder;
import com.djrapitops.plan.extension.annotation.StringProvider;
import com.djrapitops.plan.extension.FormatType;
import com.djrapitops.plan.extension.annotation.NumberProvider;
import com.djrapitops.plan.extension.annotation.Conditional;
import java.util.function.Function;
import java.time.OffsetDateTime;
import com.djrapitops.plan.extension.annotation.Tab;
import com.djrapitops.plan.extension.annotation.BooleanProvider;
import net.william278.husksync.data.DataSnapshot;
import java.util.Optional;
import java.util.UUID;
import com.djrapitops.plan.extension.CallEvents;
import com.djrapitops.plan.extension.icon.Color;
import com.djrapitops.plan.extension.annotation.PluginInfo;
import com.djrapitops.plan.extension.annotation.TabOrder;
import com.djrapitops.plan.extension.ElementOrder;
import com.djrapitops.plan.extension.icon.Family;
import com.djrapitops.plan.extension.annotation.TabInfo;
import java.util.logging.Level;
import com.djrapitops.plan.extension.DataExtension;
import com.djrapitops.plan.extension.ExtensionService;
import com.djrapitops.plan.capability.CapabilityService;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class PlanHook
{
    private final HuskSync plugin;
    
    public PlanHook(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    public void hookIntoPlan() {
        if (!this.areAllCapabilitiesAvailable()) {
            return;
        }
        this.registerDataExtension();
        this.handlePlanReload();
    }
    
    private boolean areAllCapabilitiesAvailable() {
        final CapabilityService capabilities = CapabilityService.getInstance();
        return capabilities.hasCapability("DATA_EXTENSION_VALUES");
    }
    
    private void registerDataExtension() {
        try {
            ExtensionService.getInstance().register((DataExtension)new PlanDataExtension(this.plugin));
            this.plugin.log(Level.INFO, "Registered HuskSync Plan data extension", new Throwable[0]);
        }
        catch (final IllegalStateException | IllegalArgumentException e) {
            this.plugin.log(Level.WARNING, "Failed to register Plan data extension: " + e.getMessage(), e);
        }
    }
    
    private void handlePlanReload() {
        CapabilityService.getInstance().registerEnableListener(isPlanEnabled -> {
            if (isPlanEnabled) {
                this.registerDataExtension();
            }
        });
    }
    
    @TabInfo.Multiple({ @TabInfo(tab = "Current Status", iconName = "id-card", iconFamily = Family.SOLID, elementOrder = { ElementOrder.VALUES, ElementOrder.TABLE, ElementOrder.GRAPH }), @TabInfo(tab = "Data Snapshots", iconName = "clipboard-list", iconFamily = Family.SOLID, elementOrder = { ElementOrder.VALUES, ElementOrder.TABLE, ElementOrder.GRAPH }) })
    @TabOrder({ "Current Status", "Data Snapshots" })
    @PluginInfo(name = "HuskSync", iconName = "exchange-alt", iconFamily = Family.SOLID, color = Color.LIGHT_BLUE)
    public static class PlanDataExtension implements DataExtension
    {
        private HuskSync plugin;
        private static final String UNKNOWN_STRING = "N/A";
        private static final String PINNED_HTML_STRING = "&#128205;&nbsp;";
        
        protected PlanDataExtension(@NotNull final HuskSync plugin) {
            this.plugin = plugin;
        }
        
        protected PlanDataExtension() {
        }
        
        public CallEvents[] callExtensionMethodsOn() {
            return new CallEvents[] { CallEvents.PLAYER_JOIN, CallEvents.PLAYER_LEAVE };
        }
        
        private Optional<DataSnapshot.Unpacked> getLatestSnapshot(@NotNull final UUID uuid) {
            return this.plugin.getDatabase().getUser(uuid).flatMap(user -> this.plugin.getDatabase().getLatestSnapshot(user)).map(snapshot -> snapshot.unpack(this.plugin));
        }
        
        @BooleanProvider(text = "Has Synced", description = "Whether this user has saved, synchronized data.", iconName = "exchange-alt", iconFamily = Family.SOLID, conditionName = "hasSynced", hidden = true)
        @Tab("Current Status")
        public boolean getUserHasSynced(@NotNull final UUID uuid) {
            return this.getLatestSnapshot(uuid).isPresent();
        }
        
        @Conditional("hasSynced")
        @NumberProvider(text = "Sync Time", description = "The last time the user had their data synced with the server.", iconName = "clock", iconFamily = Family.SOLID, format = FormatType.DATE_SECOND, priority = 6)
        @Tab("Current Status")
        public long getCurrentDataTimestamp(@NotNull final UUID uuid) {
            return this.getLatestSnapshot(uuid).map((Function<? super DataSnapshot.Unpacked, ? extends OffsetDateTime>)DataSnapshot::getTimestamp).orElse(OffsetDateTime.now()).toEpochSecond();
        }
        
        @Conditional("hasSynced")
        @StringProvider(text = "Version ID", description = "ID of the data version that the user is currently using.", iconName = "bolt", iconFamily = Family.SOLID, priority = 5)
        @Tab("Current Status")
        public String getCurrentDataId(@NotNull final UUID uuid) {
            return this.getLatestSnapshot(uuid).map((Function<? super DataSnapshot.Unpacked, ? extends String>)DataSnapshot::getShortId).orElse("N/A");
        }
        
        @Conditional("hasSynced")
        @StringProvider(text = "Health", description = "The number of health points out of the max health points this player currently has.", iconName = "heart", iconFamily = Family.SOLID, priority = 4)
        @Tab("Current Status")
        public String getHealth(@NotNull final UUID uuid) {
            return this.getLatestSnapshot(uuid).flatMap((Function<? super DataSnapshot.Unpacked, ? extends Optional<?>>)DataHolder::getHealth).map(health -> String.format("%s / %s", health.getHealth(), health.getMaxHealth())).orElse("N/A");
        }
        
        @Conditional("hasSynced")
        @NumberProvider(text = "Hunger", description = "The number of hunger points this player currently has.", iconName = "drumstick-bite", iconFamily = Family.SOLID, priority = 3)
        @Tab("Current Status")
        public long getHunger(@NotNull final UUID uuid) {
            return this.getLatestSnapshot(uuid).flatMap((Function<? super DataSnapshot.Unpacked, ? extends Optional<?>>)DataHolder::getHunger).map((Function<? super Object, ? extends Integer>)Data.Hunger::getFoodLevel).orElse(20);
        }
        
        @Conditional("hasSynced")
        @NumberProvider(text = "Experience Level", description = "The number of experience levels this player currently has.", iconName = "hat-wizard", iconFamily = Family.SOLID, priority = 2)
        @Tab("Current Status")
        public long getExperienceLevel(@NotNull final UUID uuid) {
            return this.getLatestSnapshot(uuid).flatMap((Function<? super DataSnapshot.Unpacked, ? extends Optional<?>>)DataHolder::getExperience).map((Function<? super Object, ? extends Integer>)Data.Experience::getExpLevel).orElse(0);
        }
        
        @Conditional("hasSynced")
        @StringProvider(text = "Game Mode", description = "The game mode this player is currently in.", iconName = "gamepad", iconFamily = Family.SOLID, priority = 1)
        @Tab("Current Status")
        public String getGameMode(@NotNull final UUID uuid) {
            return this.getLatestSnapshot(uuid).flatMap((Function<? super DataSnapshot.Unpacked, ? extends Optional<?>>)DataHolder::getGameMode).map((Function<? super Object, ? extends String>)Data.GameMode::getGameMode).orElse("N/A");
        }
        
        @Conditional("hasSynced")
        @NumberProvider(text = "Advancements", description = "The number of advancements & recipes the player has progressed in.", iconName = "award", iconFamily = Family.SOLID)
        @Tab("Current Status")
        public long getAdvancementsCompleted(@NotNull final UUID playerUUID) {
            return this.getLatestSnapshot(playerUUID).flatMap((Function<? super DataSnapshot.Unpacked, ? extends Optional<?>>)DataHolder::getAdvancements).map((Function<? super Object, ?>)Data.Advancements::getCompleted).stream().count();
        }
        
        @Conditional("hasSynced")
        @TableProvider(tableColor = Color.LIGHT_BLUE)
        @Tab("Data Snapshots")
        public Table getDataSnapshots(@NotNull final UUID playerUUID) {
            final Table.Factory dataSnapshotsTable = Table.builder().columnOne("Time", new Icon(Family.SOLID, "clock", Color.NONE)).columnOneFormat(TableColumnFormat.DATE_SECOND).columnTwo("ID", new Icon(Family.SOLID, "bolt", Color.NONE)).columnThree("Cause", new Icon(Family.SOLID, "flag", Color.NONE)).columnFour("Pinned", new Icon(Family.SOLID, "thumbtack", Color.NONE));
            this.plugin.getDatabase().getUser(playerUUID).ifPresent(user -> this.plugin.getDatabase().getAllSnapshots(user).forEach(snapshot -> dataSnapshotsTable.addRow(new Object[] { snapshot.getTimestamp().toEpochSecond(), snapshot.getShortId(), snapshot.getSaveCause().getDisplayName(), snapshot.isPinned() ? "&#128205;&nbsp;Pinned" : "Unpinned" })));
            return dataSnapshotsTable.build();
        }
    }
}
