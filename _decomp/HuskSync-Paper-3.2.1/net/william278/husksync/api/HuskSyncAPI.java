// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.api;

import net.william278.husksync.sync.DataSyncer;
import net.william278.husksync.adapter.Adaptable;
import net.william278.husksync.data.Data;
import net.william278.husksync.data.Serializer;
import net.william278.husksync.data.Identifier;
import net.william278.husksync.database.Database;
import java.util.List;
import net.william278.husksync.libraries.desertwell.util.ThrowingConsumer;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.user.User;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public abstract class HuskSyncAPI
{
    protected final HuskSync plugin;
    
    @ApiStatus.Internal
    protected HuskSyncAPI(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    @NotNull
    public CompletableFuture<Optional<User>> getUser(@NotNull final UUID uuid) {
        return this.plugin.supplyAsync(() -> this.plugin.getDatabase().getUser(uuid));
    }
    
    @NotNull
    public CompletableFuture<Optional<User>> getUser(@NotNull final String username) {
        return this.plugin.supplyAsync(() -> this.plugin.getDatabase().getUserByName(username));
    }
    
    @NotNull
    public DataSnapshot.Packed createSnapshot(@NotNull final OnlineUser user) {
        return this.snapshotBuilder().saveCause(DataSnapshot.SaveCause.API).buildAndPack();
    }
    
    public CompletableFuture<Optional<DataSnapshot.Unpacked>> getCurrentData(@NotNull final User user) {
        return this.plugin.getRedisManager().getUserData(UUID.randomUUID(), user).thenApply(data -> data.or(() -> this.plugin.getDatabase().getLatestSnapshot(user))).thenApply(data -> data.map(snapshot -> snapshot.unpack(this.plugin)));
    }
    
    public void setCurrentData(@NotNull final User user, @NotNull final DataSnapshot data) {
        this.plugin.runAsync(() -> {
            DataSnapshot.Packed pack;
            if (data instanceof final DataSnapshot.Unpacked unpacked) {
                pack = unpacked.pack(this.plugin);
            }
            else {
                pack = (DataSnapshot.Packed)data;
            }
            final DataSnapshot.Packed packed = pack;
            this.addSnapshot(user, packed);
            this.plugin.getRedisManager().sendUserDataUpdate(user, packed);
        });
    }
    
    public void editCurrentData(@NotNull final User user, @NotNull final ThrowingConsumer<DataSnapshot.Unpacked> editor) {
        this.getCurrentData(user).thenAccept(optional -> optional.ifPresent(data -> {
            editor.accept(data);
            this.setCurrentData(user, data);
        }));
    }
    
    public CompletableFuture<List<DataSnapshot.Unpacked>> getSnapshots(@NotNull final User user) {
        return this.plugin.supplyAsync(() -> this.plugin.getDatabase().getAllSnapshots(user).stream().map(snapshot -> snapshot.unpack(this.plugin)).toList());
    }
    
    public CompletableFuture<List<DataSnapshot.Unpacked>> getSnapshot(@NotNull final User user, @NotNull final UUID versionId) {
        return this.plugin.supplyAsync(() -> this.plugin.getDatabase().getSnapshot(user, versionId).stream().map(snapshot -> snapshot.unpack(this.plugin)).toList());
    }
    
    public void editSnapshot(@NotNull final User user, @NotNull final UUID versionId, @NotNull final ThrowingConsumer<DataSnapshot.Unpacked> editor) {
        this.plugin.runAsync(() -> this.plugin.getDatabase().getSnapshot(user, versionId).ifPresent(snapshot -> {
            final DataSnapshot.Unpacked unpacked = snapshot.unpack(this.plugin);
            editor.accept(unpacked);
            this.plugin.getDatabase().updateSnapshot(user, unpacked.pack(this.plugin));
        }));
    }
    
    public CompletableFuture<Optional<DataSnapshot.Unpacked>> getLatestSnapshot(@NotNull final User user) {
        return this.plugin.supplyAsync(() -> this.plugin.getDatabase().getLatestSnapshot(user).map(snapshot -> snapshot.unpack(this.plugin)));
    }
    
    public void editLatestSnapshot(@NotNull final User user, @NotNull final ThrowingConsumer<DataSnapshot.Unpacked> editor) {
        this.plugin.runAsync(() -> this.plugin.getDatabase().getLatestSnapshot(user).ifPresent(snapshot -> {
            final DataSnapshot.Unpacked unpacked = snapshot.unpack(this.plugin);
            editor.accept(unpacked);
            this.plugin.getDatabase().updateSnapshot(user, unpacked.pack(this.plugin));
        }));
    }
    
    public void addSnapshot(@NotNull final User user, @NotNull final DataSnapshot snapshot) {
        this.plugin.runAsync(() -> {
            this.plugin.getDatabase();
            DataSnapshot.Packed pack;
            if (snapshot instanceof final DataSnapshot.Unpacked unpacked) {
                pack = unpacked.pack(this.plugin);
            }
            else {
                pack = (DataSnapshot.Packed)snapshot;
            }
            final Database database;
            database.addSnapshot(user, pack);
        });
    }
    
    public void updateSnapshot(@NotNull final User user, @NotNull final DataSnapshot snapshot) {
        this.plugin.runAsync(() -> {
            this.plugin.getDatabase();
            DataSnapshot.Packed pack;
            if (snapshot instanceof final DataSnapshot.Unpacked unpacked) {
                pack = unpacked.pack(this.plugin);
            }
            else {
                pack = (DataSnapshot.Packed)snapshot;
            }
            final Database database;
            database.updateSnapshot(user, pack);
        });
    }
    
    public void pinSnapshot(@NotNull final User user, @NotNull final UUID snapshotVersion) {
        this.plugin.runAsync(() -> this.plugin.getDatabase().pinSnapshot(user, snapshotVersion));
    }
    
    public void unpinSnapshot(@NotNull final User user, @NotNull final UUID snapshotVersion) {
        this.plugin.runAsync(() -> this.plugin.getDatabase().unpinSnapshot(user, snapshotVersion));
    }
    
    public CompletableFuture<Boolean> deleteSnapshot(@NotNull final User user, @NotNull final UUID versionId) {
        return this.plugin.supplyAsync(() -> this.plugin.getDatabase().deleteSnapshot(user, versionId));
    }
    
    public CompletableFuture<Boolean> deleteSnapshot(@NotNull final User user, @NotNull final DataSnapshot snapshot) {
        return this.deleteSnapshot(user, snapshot.getId());
    }
    
    public <T extends Data> void registerDataSerializer(@NotNull final Identifier identifier, @NotNull final Serializer<T> serializer) {
        this.plugin.registerSerializer(identifier, serializer);
    }
    
    @NotNull
    public DataSnapshot.Packed packSnapshot(@NotNull final DataSnapshot.Unpacked unpacked) {
        return unpacked.pack(this.plugin);
    }
    
    @NotNull
    public DataSnapshot.Unpacked unpackSnapshot(@NotNull final DataSnapshot.Packed packed) {
        return packed.unpack(this.plugin);
    }
    
    @NotNull
    public DataSnapshot.Packed editPackedSnapshot(@NotNull final DataSnapshot.Packed packed, @NotNull final ThrowingConsumer<DataSnapshot.Unpacked> editor) {
        final DataSnapshot.Unpacked unpacked = packed.unpack(this.plugin);
        editor.accept(unpacked);
        return unpacked.pack(this.plugin);
    }
    
    public int getSnapshotFileSize(@NotNull final DataSnapshot snapshot) {
        int n;
        if (snapshot instanceof final DataSnapshot.Packed packed) {
            n = packed.getFileSize(this.plugin);
        }
        else {
            n = ((DataSnapshot.Unpacked)snapshot).pack(this.plugin).getFileSize(this.plugin);
        }
        return n;
    }
    
    @NotNull
    public DataSnapshot.Builder snapshotBuilder() {
        return DataSnapshot.builder(this.plugin).saveCause(DataSnapshot.SaveCause.API);
    }
    
    @NotNull
    public <T extends Adaptable> T deserializeData(@NotNull final String serialized, final Class<T> type) throws Serializer.DeserializationException {
        return this.plugin.getDataAdapter().fromJson(serialized, type);
    }
    
    @NotNull
    public <T extends Adaptable> String serializeData(@NotNull final T element) throws Serializer.SerializationException {
        return this.plugin.getDataAdapter().toJson(element);
    }
    
    public void setDataSyncer(@NotNull final DataSyncer syncer) {
        this.plugin.setDataSyncer(syncer);
    }
    
    @ApiStatus.Internal
    public HuskSync getPlugin() {
        return this.plugin;
    }
    
    static final class NotRegisteredException extends IllegalStateException
    {
        private static final String MESSAGE = """
                                              Could not access the HuskSync API as it has not yet been registered. This could be because:
                                              1) HuskSync has failed to enable successfully
                                              2) Your plugin isn't set to load after HuskSync has
                                                 (Check if it set as a (soft)depend in plugin.yml or to load: BEFORE in paper-plugin.yml?)
                                              3) You are attempting to access HuskSync on plugin construction/before your plugin has enabled.
                                              4) You have shaded HuskSync into your plugin jar and need to fix your maven/gradle/build script
                                                 to only include HuskSync as a dependency and not as a shaded dependency.""";
        
        NotRegisteredException() {
            super("""
                  Could not access the HuskSync API as it has not yet been registered. This could be because:
                  1) HuskSync has failed to enable successfully
                  2) Your plugin isn't set to load after HuskSync has
                     (Check if it set as a (soft)depend in plugin.yml or to load: BEFORE in paper-plugin.yml?)
                  3) You are attempting to access HuskSync on plugin construction/before your plugin has enabled.
                  4) You have shaded HuskSync into your plugin jar and need to fix your maven/gradle/build script
                     to only include HuskSync as a dependency and not as a shaded dependency.""");
        }
    }
}
