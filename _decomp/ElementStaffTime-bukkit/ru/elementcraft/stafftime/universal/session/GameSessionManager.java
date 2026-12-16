// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.universal.session;

import java.util.List;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.DaoManager;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.stafftime.universal.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000@
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ,\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020	0\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020	0\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020	\u0012\u0004\u0012\u00020
                                                   0\bX\u0082.¢\u0006\u0002
                                                   \u0000¨\u0006\u0016""" }, d2 = { "Lru/elementcraft/stafftime/universal/session/GameSessionManager;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/stafftime/universal/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "dao", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;", "Lru/elementcraft/stafftime/universal/session/GameSession;", "", "setup", "", "updateSession", "day", "", "player", "server", "modifier", "Ljava/util/function/Consumer;", "getSessionsForDay", "", "universal" })
public final class GameSessionManager
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    private Dao<GameSession, Integer> dao;
    
    @Inject
    public GameSessionManager(@NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.configurationProvider = configurationProvider;
    }
    
    public final void setup() {
        final Configuration configuration = (Configuration)this.configurationProvider.get();
        final ConnectionSource connectionSource = DatabaseHelper.Companion.mariadbConnectionSource(configuration.getMariadb());
        this.dao = (Dao<GameSession, Integer>)DaoManager.createDao(connectionSource, (Class)GameSession.class);
        try {
            Dao<GameSession, Integer> dao;
            if ((dao = this.dao) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dao");
                dao = null;
            }
            dao.queryForId((Object)1);
        }
        catch (final Throwable e) {
            TableUtils.createTableIfNotExists(connectionSource, (Class)GameSession.class);
        }
    }
    
    public final void updateSession(@NotNull final String day, @NotNull final String player, @NotNull final String server, @NotNull final Consumer<GameSession> modifier) {
        Intrinsics.checkNotNullParameter((Object)day, "day");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)modifier, "modifier");
        Dao<GameSession, Integer> dao;
        if ((dao = this.dao) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dao");
            dao = null;
        }
        final GameSession session = (GameSession)dao.queryBuilder().where().eq("day", (Object)day).and().eq("player_name", (Object)player).and().eq("server", (Object)server).queryForFirst();
        if (session == null) {
            final GameSession $this$updateSession_u24lambda_u240;
            final GameSession gameSession = $this$updateSession_u24lambda_u240 = new GameSession();
            final int n = 0;
            $this$updateSession_u24lambda_u240.setPlayerName(player);
            $this$updateSession_u24lambda_u240.setDay(day);
            $this$updateSession_u24lambda_u240.setServer(server);
            final GameSession newSession = gameSession;
            modifier.accept(newSession);
            Dao<GameSession, Integer> dao2;
            if ((dao2 = this.dao) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dao");
                dao2 = null;
            }
            dao2.create((Object)newSession);
            return;
        }
        modifier.accept(session);
        Dao<GameSession, Integer> dao3;
        if ((dao3 = this.dao) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dao");
            dao3 = null;
        }
        dao3.update((Object)session);
    }
    
    @NotNull
    public final Collection<GameSession> getSessionsForDay(@Nullable final String day) {
        Dao<GameSession, Integer> dao;
        if ((dao = this.dao) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dao");
            dao = null;
        }
        final List queryForEq = dao.queryForEq("day", (Object)day);
        Intrinsics.checkNotNullExpressionValue((Object)queryForEq, "queryForEq(...)");
        return queryForEq;
    }
}
