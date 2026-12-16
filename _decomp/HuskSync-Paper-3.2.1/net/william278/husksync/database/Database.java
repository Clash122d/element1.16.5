// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.database;

import net.william278.husksync.event.DataSaveEvent;
import java.time.OffsetDateTime;
import java.util.List;
import net.william278.husksync.data.DataSnapshot;
import java.util.Optional;
import java.util.UUID;
import net.william278.husksync.user.User;
import net.william278.husksync.libraries.annotations.Blocking;
import net.william278.husksync.config.Settings;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.io.InputStream;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public abstract class Database
{
    protected final HuskSync plugin;
    
    protected Database(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    @NotNull
    protected final String[] getSchemaStatements(@NotNull final String schemaFileName) throws IOException {
        return this.formatStatementTables(new String(Objects.requireNonNull(this.plugin.getResource(schemaFileName)).readAllBytes(), StandardCharsets.UTF_8)).split(";");
    }
    
    @NotNull
    protected final String formatStatementTables(@NotNull final String sql) {
        return sql.replaceAll("%users_table%", this.plugin.getSettings().getTableName(Settings.TableName.USERS)).replaceAll("%user_data_table%", this.plugin.getSettings().getTableName(Settings.TableName.USER_DATA));
    }
    
    @Blocking
    public abstract void initialize() throws IllegalStateException;
    
    @Blocking
    public abstract void ensureUser(@NotNull final User p0);
    
    @Blocking
    public abstract Optional<User> getUser(@NotNull final UUID p0);
    
    @Blocking
    public abstract Optional<User> getUserByName(@NotNull final String p0);
    
    @Blocking
    public abstract Optional<DataSnapshot.Packed> getLatestSnapshot(@NotNull final User p0);
    
    @Blocking
    @NotNull
    public abstract List<DataSnapshot.Packed> getAllSnapshots(@NotNull final User p0);
    
    @Blocking
    public abstract Optional<DataSnapshot.Packed> getSnapshot(@NotNull final User p0, @NotNull final UUID p1);
    
    @Blocking
    protected abstract void rotateSnapshots(@NotNull final User p0);
    
    @Blocking
    public abstract boolean deleteSnapshot(@NotNull final User p0, @NotNull final UUID p1);
    
    @Blocking
    public void addSnapshot(@NotNull final User user, @NotNull final DataSnapshot.Packed snapshot) {
        if (snapshot.getSaveCause() != DataSnapshot.SaveCause.SERVER_SHUTDOWN) {
            this.plugin.fireEvent(this.plugin.getDataSaveEvent(user, snapshot), event -> this.addAndRotateSnapshot(user, snapshot));
            return;
        }
        this.addAndRotateSnapshot(user, snapshot);
    }
    
    @Blocking
    private void addAndRotateSnapshot(@NotNull final User user, @NotNull final DataSnapshot.Packed snapshot) {
        final int backupFrequency = this.plugin.getSettings().getBackupFrequency();
        if (!snapshot.isPinned() && backupFrequency > 0) {
            this.rotateLatestSnapshot(user, snapshot.getTimestamp().minusHours(backupFrequency));
        }
        this.createSnapshot(user, snapshot);
        this.rotateSnapshots(user);
    }
    
    @Blocking
    protected abstract void rotateLatestSnapshot(@NotNull final User p0, @NotNull final OffsetDateTime p1);
    
    @Blocking
    protected abstract void createSnapshot(@NotNull final User p0, @NotNull final DataSnapshot.Packed p1);
    
    @Blocking
    public abstract void updateSnapshot(@NotNull final User p0, @NotNull final DataSnapshot.Packed p1);
    
    @Blocking
    public final void unpinSnapshot(@NotNull final User user, @NotNull final UUID versionUuid) {
        this.getSnapshot(user, versionUuid).ifPresent(data -> {
            data.edit(this.plugin, snapshot -> snapshot.setPinned(false));
            this.updateSnapshot(user, data);
        });
    }
    
    @Blocking
    public final void pinSnapshot(@NotNull final User user, @NotNull final UUID versionUuid) {
        this.getSnapshot(user, versionUuid).ifPresent(data -> {
            data.edit(this.plugin, snapshot -> snapshot.setPinned(true));
            this.updateSnapshot(user, data);
        });
    }
    
    @Blocking
    public abstract void wipeDatabase();
    
    public abstract void terminate();
    
    public enum Type
    {
        MYSQL("MySQL", "mysql"), 
        MARIADB("MariaDB", "mariadb");
        
        private final String displayName;
        private final String protocol;
        
        private Type(final String displayName, final String protocol) {
            this.displayName = displayName;
            this.protocol = protocol;
        }
        
        @NotNull
        public String getDisplayName() {
            return this.displayName;
        }
        
        @NotNull
        public String getProtocol() {
            return this.protocol;
        }
    }
}
