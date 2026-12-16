// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import net.william278.husksync.libraries.minedown.adventure.MineDown;
import net.william278.husksync.config.Locales;
import java.util.Locale;
import java.util.HashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import net.william278.husksync.libraries.gson.annotations.Expose;
import net.william278.husksync.adapter.DataAdapter;
import java.util.function.Consumer;
import net.william278.husksync.adapter.Adaptable;
import java.util.Optional;
import java.util.Objects;
import net.william278.husksync.util.LegacyConverter;
import net.william278.husksync.libraries.annotations.Nullable;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.desertwell.util.Version;
import net.william278.husksync.libraries.annotations.NotNull;
import java.util.Map;
import java.time.OffsetDateTime;
import net.william278.husksync.libraries.gson.annotations.SerializedName;
import java.util.UUID;

public class DataSnapshot
{
    protected static final int CURRENT_FORMAT_VERSION = 5;
    @SerializedName("id")
    protected UUID id;
    @SerializedName("pinned")
    protected boolean pinned;
    @SerializedName("timestamp")
    protected OffsetDateTime timestamp;
    @SerializedName("save_cause")
    protected SaveCause saveCause;
    @SerializedName("server_name")
    protected String serverName;
    @SerializedName("minecraft_version")
    protected String minecraftVersion;
    @SerializedName("platform_type")
    protected String platformType;
    @SerializedName("format_version")
    protected int formatVersion;
    @SerializedName("data")
    protected Map<String, String> data;
    
    private DataSnapshot(@NotNull final UUID id, final boolean pinned, @NotNull final OffsetDateTime timestamp, @NotNull final SaveCause saveCause, @NotNull final String serverName, @NotNull final Map<String, String> data, @NotNull final Version minecraftVersion, @NotNull final String platformType, final int formatVersion) {
        this.id = id;
        this.pinned = pinned;
        this.timestamp = timestamp;
        this.saveCause = saveCause;
        this.serverName = serverName;
        this.data = data;
        this.minecraftVersion = minecraftVersion.toStringWithoutMetadata();
        this.platformType = platformType;
        this.formatVersion = formatVersion;
    }
    
    private DataSnapshot() {
    }
    
    @NotNull
    @ApiStatus.Internal
    public static Builder builder(@NotNull final HuskSync plugin) {
        return new Builder(plugin);
    }
    
    @NotNull
    @ApiStatus.Internal
    public static Packed deserialize(@NotNull final HuskSync plugin, final byte[] data, @Nullable final UUID id, @Nullable final OffsetDateTime timestamp) throws IllegalStateException {
        final Packed snapshot = plugin.getDataAdapter().fromBytes(data, Packed.class);
        if (snapshot.getMinecraftVersion().compareTo(plugin.getMinecraftVersion()) > 0) {
            throw new IllegalStateException(String.format("Cannot set data for user because the Minecraft version of their user data (%s) is newer than the server's Minecraft version (%s).Please ensure each server is running the same version of Minecraft.", snapshot.getMinecraftVersion(), plugin.getMinecraftVersion()));
        }
        if (snapshot.getFormatVersion() > 5) {
            throw new IllegalStateException(String.format("Cannot set data for user because the format version of their user data (%s) is newer than the current format version (%s). Please ensure each server is running the latest version of HuskSync.", snapshot.getFormatVersion(), 5));
        }
        if (snapshot.getFormatVersion() < 4) {
            if (plugin.getLegacyConverter().isPresent()) {
                return plugin.getLegacyConverter().get().convert(data, Objects.requireNonNull(id, "Attempted legacy conversion with null UUID!"), Objects.requireNonNull(timestamp, "Attempted legacy conversion with null timestamp!"));
            }
            throw new IllegalStateException(String.format("No legacy converter to convert format version: %s", snapshot.getFormatVersion()));
        }
        else {
            if (!snapshot.getPlatformType().equalsIgnoreCase(plugin.getPlatformType())) {
                throw new IllegalStateException(String.format("Cannot set data for user because the platform type of their user data (%s) is different to the server platform type (%s). Please ensure each server is running the same platform type.", snapshot.getPlatformType(), plugin.getPlatformType()));
            }
            return snapshot;
        }
    }
    
    @NotNull
    @ApiStatus.Internal
    public static Packed deserialize(@NotNull final HuskSync plugin, final byte[] data) throws IllegalStateException {
        return deserialize(plugin, data, null, null);
    }
    
    @NotNull
    public UUID getId() {
        return this.id;
    }
    
    @NotNull
    public String getShortId() {
        return this.id.toString().substring(0, 8);
    }
    
    public boolean isPinned() {
        return this.pinned;
    }
    
    public void setPinned(final boolean pinned) {
        this.pinned = pinned;
    }
    
    @NotNull
    public SaveCause getSaveCause() {
        return this.saveCause;
    }
    
    @NotNull
    public String getServerName() {
        return Optional.ofNullable(this.serverName).orElse("N/A");
    }
    
    public void setSaveCause(@NotNull final SaveCause saveCause) {
        this.saveCause = saveCause;
    }
    
    @NotNull
    public OffsetDateTime getTimestamp() {
        return this.timestamp;
    }
    
    @NotNull
    public Version getMinecraftVersion() {
        return Version.fromString(this.minecraftVersion);
    }
    
    @NotNull
    public String getPlatformType() {
        return this.platformType;
    }
    
    public int getFormatVersion() {
        return this.formatVersion;
    }
    
    public static class Packed extends DataSnapshot implements Adaptable
    {
        protected Packed(@NotNull final UUID id, final boolean pinned, @NotNull final OffsetDateTime timestamp, @NotNull final SaveCause saveCause, @NotNull final String serverName, @NotNull final Map<String, String> data, @NotNull final Version minecraftVersion, @NotNull final String platformType, final int formatVersion) {
            super(id, pinned, timestamp, saveCause, serverName, data, minecraftVersion, platformType, formatVersion);
        }
        
        private Packed() {
        }
        
        @ApiStatus.Internal
        public void edit(@NotNull final HuskSync plugin, @NotNull final Consumer<Unpacked> editor) {
            final Unpacked data = this.unpack(plugin);
            editor.accept(data);
            this.pinned = data.isPinned();
            this.saveCause = data.getSaveCause();
            this.data = data.serializeData(plugin);
        }
        
        @NotNull
        public Packed copy() {
            return new Packed(UUID.randomUUID(), this.pinned, OffsetDateTime.now(), this.saveCause, this.serverName, this.data, this.getMinecraftVersion(), this.platformType, this.formatVersion);
        }
        
        @NotNull
        @ApiStatus.Internal
        public byte[] asBytes(@NotNull final HuskSync plugin) throws DataAdapter.AdaptionException {
            return plugin.getDataAdapter().toBytes(this);
        }
        
        @NotNull
        @ApiStatus.Internal
        public String asJson(@NotNull final HuskSync plugin) throws DataAdapter.AdaptionException {
            return plugin.getDataAdapter().toJson(this);
        }
        
        @ApiStatus.Internal
        public int getFileSize(@NotNull final HuskSync plugin) {
            return this.asBytes(plugin).length;
        }
        
        @NotNull
        public Unpacked unpack(@NotNull final HuskSync plugin) {
            return new Unpacked(this.id, this.pinned, this.timestamp, this.saveCause, this.serverName, this.data, this.getMinecraftVersion(), this.platformType, this.formatVersion, plugin);
        }
    }
    
    public static class Unpacked extends DataSnapshot implements DataHolder
    {
        @Expose(serialize = false, deserialize = false)
        private final Map<Identifier, Data> deserialized;
        
        private Unpacked(@NotNull final UUID id, final boolean pinned, @NotNull final OffsetDateTime timestamp, @NotNull final SaveCause saveCause, @NotNull final String serverName, @NotNull final Map<String, String> data, @NotNull final Version minecraftVersion, @NotNull final String platformType, final int formatVersion, @NotNull final HuskSync plugin) {
            super(id, pinned, timestamp, saveCause, serverName, data, minecraftVersion, platformType, formatVersion);
            this.deserialized = this.deserializeData(plugin);
        }
        
        private Unpacked(@NotNull final UUID id, final boolean pinned, @NotNull final OffsetDateTime timestamp, @NotNull final SaveCause saveCause, @NotNull final String serverName, @NotNull final Map<Identifier, Data> data, @NotNull final Version minecraftVersion, @NotNull final String platformType, final int formatVersion) {
            super(id, pinned, timestamp, saveCause, serverName, Map.of(), minecraftVersion, platformType, formatVersion);
            this.deserialized = data;
        }
        
        @NotNull
        @ApiStatus.Internal
        private Map<Identifier, Data> deserializeData(@NotNull final HuskSync plugin) {
            return this.data.entrySet().stream().map(entry -> plugin.getIdentifier(entry.getKey()).map(id -> Map.entry(id, plugin.getSerializers().get(id).deserialize(entry.getValue()))).orElse(null)).filter(Objects::nonNull).collect(Collectors.toMap((Function<? super Object, ? extends Identifier>)Map.Entry::getKey, (Function<? super Object, ? extends Data>)Map.Entry::getValue));
        }
        
        @NotNull
        @ApiStatus.Internal
        private Map<String, String> serializeData(@NotNull final HuskSync plugin) {
            return this.deserialized.entrySet().stream().map(entry -> Map.entry(entry.getKey().toString(), Objects.requireNonNull(plugin.getSerializers().get(entry.getKey()), String.format("No serializer found for %s", entry.getKey())).serialize(entry.getValue()))).collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, (Function<? super Object, ? extends String>)Map.Entry::getValue));
        }
        
        @NotNull
        @Override
        public Map<Identifier, Data> getData() {
            return this.deserialized;
        }
        
        @NotNull
        @ApiStatus.Internal
        public Packed pack(@NotNull final HuskSync plugin) {
            return new Packed(this.id, this.pinned, this.timestamp, this.saveCause, this.serverName, this.serializeData(plugin), this.getMinecraftVersion(), this.platformType, this.formatVersion);
        }
    }
    
    public static class Builder
    {
        private final HuskSync plugin;
        private UUID id;
        private SaveCause saveCause;
        private String serverName;
        private boolean pinned;
        private OffsetDateTime timestamp;
        private final Map<Identifier, Data> data;
        
        private Builder(@NotNull final HuskSync plugin) {
            this.plugin = plugin;
            this.pinned = false;
            this.data = new HashMap<Identifier, Data>();
            this.timestamp = OffsetDateTime.now();
            this.id = UUID.randomUUID();
            this.serverName = plugin.getServerName();
        }
        
        @NotNull
        public Builder id(@NotNull final UUID id) {
            this.id = id;
            return this;
        }
        
        @NotNull
        public Builder saveCause(@NotNull final SaveCause saveCause) {
            this.saveCause = saveCause;
            return this;
        }
        
        @NotNull
        public Builder serverName(@NotNull final String serverName) {
            this.serverName = serverName;
            return this;
        }
        
        @NotNull
        public Builder pinned(final boolean pinned) {
            this.pinned = pinned;
            return this;
        }
        
        @NotNull
        public Builder timestamp(@NotNull final OffsetDateTime timestamp) {
            if (timestamp.isAfter(OffsetDateTime.now())) {
                throw new IllegalArgumentException("Data snapshots cannot have a timestamp set in the future! Make sure your database server time matches the server time.\nCurrent game server timestamp: " + String.valueOf(OffsetDateTime.now()) + " / Snapshot timestamp: " + String.valueOf(timestamp));
            }
            this.timestamp = timestamp;
            return this;
        }
        
        @NotNull
        public Builder data(@NotNull final Identifier identifier, @NotNull final Data data) {
            this.data.put(identifier, data);
            return this;
        }
        
        @NotNull
        public Builder data(@NotNull final Map<Identifier, Data> data) {
            this.data.putAll(data);
            return this;
        }
        
        @NotNull
        public Builder inventory(@NotNull final Data.Items.Inventory inventory) {
            return this.data(Identifier.INVENTORY, inventory);
        }
        
        @NotNull
        public Builder enderChest(@NotNull final Data.Items.EnderChest enderChest) {
            return this.data(Identifier.ENDER_CHEST, enderChest);
        }
        
        @NotNull
        public Builder potionEffects(@NotNull final Data.PotionEffects potionEffects) {
            return this.data(Identifier.POTION_EFFECTS, potionEffects);
        }
        
        @NotNull
        public Builder advancements(@NotNull final Data.Advancements advancements) {
            return this.data(Identifier.ADVANCEMENTS, advancements);
        }
        
        @NotNull
        public Builder location(@NotNull final Data.Location location) {
            return this.data(Identifier.LOCATION, location);
        }
        
        @NotNull
        public Builder statistics(@NotNull final Data.Statistics statistics) {
            return this.data(Identifier.STATISTICS, statistics);
        }
        
        @NotNull
        public Builder health(@NotNull final Data.Health health) {
            return this.data(Identifier.HEALTH, health);
        }
        
        @NotNull
        public Builder hunger(@NotNull final Data.Hunger hunger) {
            return this.data(Identifier.HUNGER, hunger);
        }
        
        @NotNull
        public Builder experience(@NotNull final Data.Experience experience) {
            return this.data(Identifier.EXPERIENCE, experience);
        }
        
        @NotNull
        public Builder gameMode(@NotNull final Data.GameMode gameMode) {
            return this.data(Identifier.GAME_MODE, gameMode);
        }
        
        @NotNull
        public Builder persistentData(@NotNull final Data.PersistentData persistentData) {
            return this.data(Identifier.PERSISTENT_DATA, persistentData);
        }
        
        @NotNull
        public Unpacked build() throws IllegalStateException {
            if (this.saveCause == null) {
                throw new IllegalStateException("Cannot build DataSnapshot without a save cause");
            }
            return new Unpacked(this.id, this.pinned || this.plugin.getSettings().doAutoPin(this.saveCause), this.timestamp, this.saveCause, this.serverName, this.data, this.plugin.getMinecraftVersion(), this.plugin.getPlatformType(), 5);
        }
        
        @NotNull
        public Packed buildAndPack() throws IllegalStateException {
            return this.build().pack(this.plugin);
        }
    }
    
    public enum SaveCause
    {
        DISCONNECT, 
        WORLD_SAVE, 
        DEATH, 
        SERVER_SHUTDOWN, 
        INVENTORY_COMMAND, 
        ENDERCHEST_COMMAND, 
        BACKUP_RESTORE, 
        API, 
        MPDB_MIGRATION, 
        LEGACY_MIGRATION, 
        CONVERTED_FROM_V2;
        
        @NotNull
        public String getDisplayName() {
            return Locales.truncate(this.name().toLowerCase(Locale.ENGLISH).replaceAll("_", " "), 18);
        }
        
        @NotNull
        public String getLocale(@NotNull final HuskSync plugin) {
            return plugin.getLocales().getRawLocale("save_cause_" + this.name().toLowerCase()).orElse(this.getDisplayName());
        }
    }
    
    public enum UpdateCause
    {
        SYNCHRONIZED("synchronization_complete", "synchronization_failed"), 
        NEW_USER("user_registration_complete", (String)null), 
        UPDATED("data_update_complete", "data_update_failed");
        
        private final String completedLocale;
        private final String failureLocale;
        
        private UpdateCause(final String completedLocale, final String failureLocale) {
            this.completedLocale = completedLocale;
            this.failureLocale = failureLocale;
        }
        
        public Optional<MineDown> getCompletedLocale(@NotNull final HuskSync plugin) {
            if (this.completedLocale != null) {
                return plugin.getLocales().getLocale(this.completedLocale);
            }
            return Optional.empty();
        }
        
        public Optional<MineDown> getFailedLocale(@NotNull final HuskSync plugin) {
            if (this.failureLocale != null) {
                return plugin.getLocales().getLocale(this.failureLocale);
            }
            return Optional.empty();
        }
    }
}
