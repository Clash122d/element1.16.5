// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.repository;

import java.nio.ByteBuffer;
import java.util.Set;
import java.util.logging.Level;
import java.util.Locale;
import kotlin.jdk7.AutoCloseableKt;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.UUID;
import java.sql.Connection;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000F
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0012
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010	\u001a\u0004\u0018\u00010
                                                   X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/wgaddons/repository/TransferRepository;", "", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "hikariDataSource", "Lru/elementcraft/commons/__libraries__/com/zaxxer/hikari/HikariDataSource;", "load", "", "unload", "getConnection", "Ljava/sql/Connection;", "isBannedByBanManager", "", "target", "Ljava/util/UUID;", "isMutedByBanManager", "isPlayerExistsInBanManager", "uuidToBytes", "", "uuid", "element-wg-addons" })
public final class TransferRepository
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @Nullable
    private HikariDataSource hikariDataSource;
    
    @Inject
    public TransferRepository(@NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.plugin = plugin;
        this.configurationProvider = configurationProvider;
    }
    
    public final void load() {
        if (this.hikariDataSource != null) {
            return;
        }
        final MariaDBConfiguration mariaDBConfiguration = ((Configuration)this.configurationProvider.get()).getPersonalTransfer().getMariaDBConfiguration();
        final HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mariadb://" + mariaDBConfiguration.getAddress() + ":" + mariaDBConfiguration.getPort() + "/" + mariaDBConfiguration.getDatabase());
        config.setDriverClassName(Driver.class.getName());
        config.setUsername(mariaDBConfiguration.getUser());
        config.setPassword(mariaDBConfiguration.getPassword());
        config.setMaximumPoolSize(1);
        config.setMinimumIdle(1);
        config.setLeakDetectionThreshold(5000L);
        config.setConnectionTimeout(20000L);
        this.hikariDataSource = new HikariDataSource(config);
    }
    
    public final void unload() {
        final HikariDataSource hikariDataSource = this.hikariDataSource;
        if (hikariDataSource == null) {
            return;
        }
        final HikariDataSource tmp = hikariDataSource;
        tmp.close();
        this.hikariDataSource = null;
    }
    
    private final Connection getConnection() {
        final HikariDataSource hikariDataSource = this.hikariDataSource;
        if (hikariDataSource == null) {
            throw new IllegalStateException("Connection is not initialized!");
        }
        final HikariDataSource tmp = hikariDataSource;
        final Connection connection = tmp.getConnection();
        Intrinsics.checkNotNullExpressionValue((Object)connection, "getConnection(...)");
        return connection;
    }
    
    public final boolean isBannedByBanManager(@NotNull final UUID target) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        try {
            final String table = ((Configuration)this.configurationProvider.get()).getPersonalTransfer().getBanManagerBanTableName();
            final AutoCloseable autoCloseable = this.getConnection();
            Throwable t = null;
            try {
                final Connection connection = (Connection)autoCloseable;
                final int n = 0;
                final AutoCloseable autoCloseable2 = connection.prepareStatement("SELECT * FROM " + table + " WHERE player_id = ?");
                Throwable t2 = null;
                try {
                    final PreparedStatement preparedStatement = (PreparedStatement)autoCloseable2;
                    final int n2 = 0;
                    preparedStatement.setBytes(1, this.uuidToBytes(target));
                    final AutoCloseable autoCloseable3 = preparedStatement.executeQuery();
                    Throwable t3 = null;
                    try {
                        final ResultSet resultSet = (ResultSet)autoCloseable3;
                        final int n3 = 0;
                        if (!resultSet.next()) {
                            final boolean b = false;
                            AutoCloseableKt.closeFinally(autoCloseable3, t3);
                            final boolean b2 = b;
                            AutoCloseableKt.closeFinally(autoCloseable2, t2);
                            return b2;
                        }
                        final String string = resultSet.getString("reason");
                        if (string == null) {
                            final boolean b3 = true;
                            AutoCloseableKt.closeFinally(autoCloseable3, t3);
                            final boolean b4 = b3;
                            AutoCloseableKt.closeFinally(autoCloseable2, t2);
                            return b4;
                        }
                        final String reason = string;
                        final Set<String> ignoredBanReason = ((Configuration)this.configurationProvider.get()).getPersonalTransfer().getIgnoredBanReason();
                        final String lowerCase = reason.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
                        final boolean b5 = !ignoredBanReason.contains(lowerCase);
                        AutoCloseableKt.closeFinally(autoCloseable3, t3);
                        final boolean b6 = b5;
                        AutoCloseableKt.closeFinally(autoCloseable2, t2);
                        return b6;
                    }
                    catch (final Throwable t4) {
                        t3 = t4;
                        throw t4;
                    }
                    finally {
                        AutoCloseableKt.closeFinally(autoCloseable3, t3);
                    }
                }
                catch (final Throwable t5) {
                    t2 = t5;
                    throw t5;
                }
                finally {
                    AutoCloseableKt.closeFinally(autoCloseable2, t2);
                }
            }
            catch (final Throwable t6) {
                t = t6;
                throw t6;
            }
            finally {
                AutoCloseableKt.closeFinally(autoCloseable, t);
            }
        }
        catch (final Exception e) {
            this.plugin.getLogger().log(Level.SEVERE, "Failed to check player for ban in ban manager table", e);
            return false;
        }
    }
    
    public final boolean isMutedByBanManager(@NotNull final UUID target) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        try {
            final String table = ((Configuration)this.configurationProvider.get()).getPersonalTransfer().getBanManagerMuteTableName();
            final AutoCloseable autoCloseable = this.getConnection();
            Throwable t = null;
            try {
                final Connection connection = (Connection)autoCloseable;
                final int n = 0;
                final AutoCloseable autoCloseable2 = connection.prepareStatement("SELECT * FROM " + table + " WHERE player_id = ?");
                Throwable t2 = null;
                try {
                    final PreparedStatement preparedStatement = (PreparedStatement)autoCloseable2;
                    final int n2 = 0;
                    preparedStatement.setBytes(1, this.uuidToBytes(target));
                    final AutoCloseable autoCloseable3 = preparedStatement.executeQuery();
                    Throwable t3 = null;
                    try {
                        final ResultSet resultSet = (ResultSet)autoCloseable3;
                        final int n3 = 0;
                        if (!resultSet.next()) {
                            final boolean b = false;
                            AutoCloseableKt.closeFinally(autoCloseable3, t3);
                            final boolean b2 = b;
                            AutoCloseableKt.closeFinally(autoCloseable2, t2);
                            return b2;
                        }
                        final String string = resultSet.getString("reason");
                        if (string == null) {
                            final boolean b3 = true;
                            AutoCloseableKt.closeFinally(autoCloseable3, t3);
                            final boolean b4 = b3;
                            AutoCloseableKt.closeFinally(autoCloseable2, t2);
                            return b4;
                        }
                        final String reason = string;
                        final Set<String> ignoredBanReason = ((Configuration)this.configurationProvider.get()).getPersonalTransfer().getIgnoredBanReason();
                        final String lowerCase = reason.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
                        final boolean b5 = !ignoredBanReason.contains(lowerCase);
                        AutoCloseableKt.closeFinally(autoCloseable3, t3);
                        final boolean b6 = b5;
                        AutoCloseableKt.closeFinally(autoCloseable2, t2);
                        return b6;
                    }
                    catch (final Throwable t4) {
                        t3 = t4;
                        throw t4;
                    }
                    finally {
                        AutoCloseableKt.closeFinally(autoCloseable3, t3);
                    }
                }
                catch (final Throwable t5) {
                    t2 = t5;
                    throw t5;
                }
                finally {
                    AutoCloseableKt.closeFinally(autoCloseable2, t2);
                }
            }
            catch (final Throwable t6) {
                t = t6;
                throw t6;
            }
            finally {
                AutoCloseableKt.closeFinally(autoCloseable, t);
            }
        }
        catch (final Exception e) {
            this.plugin.getLogger().log(Level.SEVERE, "Failed to check player for mute in ban manager table", e);
            return false;
        }
    }
    
    public final boolean isPlayerExistsInBanManager(@NotNull final UUID target) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        try {
            final String table = ((Configuration)this.configurationProvider.get()).getPersonalTransfer().getBanManagerPlayersTableName();
            final AutoCloseable autoCloseable = this.getConnection();
            Throwable t = null;
            try {
                final Connection connection = (Connection)autoCloseable;
                final int n = 0;
                final AutoCloseable autoCloseable2 = connection.prepareStatement("SELECT * FROM " + table + " WHERE id = ?");
                Throwable t2 = null;
                try {
                    final PreparedStatement preparedStatement = (PreparedStatement)autoCloseable2;
                    final int n2 = 0;
                    preparedStatement.setBytes(1, this.uuidToBytes(target));
                    final AutoCloseable autoCloseable3 = preparedStatement.executeQuery();
                    Throwable t3 = null;
                    try {
                        final ResultSet resultSet = (ResultSet)autoCloseable3;
                        final int n3 = 0;
                        final boolean next = resultSet.next();
                        AutoCloseableKt.closeFinally(autoCloseable3, t3);
                        final boolean b = next;
                        AutoCloseableKt.closeFinally(autoCloseable2, t2);
                        return b;
                    }
                    catch (final Throwable t4) {
                        t3 = t4;
                        throw t4;
                    }
                    finally {
                        AutoCloseableKt.closeFinally(autoCloseable3, t3);
                    }
                }
                catch (final Throwable t5) {
                    t2 = t5;
                    throw t5;
                }
                finally {
                    AutoCloseableKt.closeFinally(autoCloseable2, t2);
                }
            }
            catch (final Throwable t6) {
                t = t6;
                throw t6;
            }
            finally {
                AutoCloseableKt.closeFinally(autoCloseable, t);
            }
        }
        catch (final Exception e) {
            this.plugin.getLogger().log(Level.SEVERE, "Failed to check player in ban manager table", e);
            return true;
        }
    }
    
    private final byte[] uuidToBytes(final UUID uuid) {
        final ByteBuffer byteBuffer = ByteBuffer.wrap(new byte[16]);
        byteBuffer.putLong(uuid.getMostSignificantBits());
        byteBuffer.putLong(uuid.getLeastSignificantBits());
        final byte[] array = byteBuffer.array();
        Intrinsics.checkNotNullExpressionValue((Object)array, "array(...)");
        return array;
    }
}
