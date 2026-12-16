// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.database;

import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.spi.CaffeineCachingProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.jcache.internal.JCacheRegionFactory;
import kotlin.Deprecated;
import java.nio.file.Path;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.jcache.MissingCacheStrategy;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import ru.elementcraft.commons.universal.database.hibernate.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import kotlin.reflect.KClass;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Configuration;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db.H2DatabaseType;
import java.io.File;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.DataSourceConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db.MariaDbDatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
import kotlin.jvm.internal.Reflection;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/universal/database/DatabaseHelper;", "", "<init>", "()V", "Companion", "universal" })
public final class DatabaseHelper
{
    @NotNull
    public static final Companion Companion;
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000^
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0011
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u001e
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010	\u001a\u00020
                                                       2\u0006\u0010\u000b\u001a\u00020\fJT\u0010\r\u001a\u00020\u000e2\u0006\u0010	\u001a\u00020
                                                       2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u00152\u001a\u0010\u0016\u001a\u000e\u0012
                                                       \b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017"\u0006\u0012\u0002\b\u00030\u0018H\u0007¢\u0006\u0002\u0010\u0019JT\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u00152\u001a\u0010\u0016\u001a\u000e\u0012
                                                       \b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017"\u0006\u0012\u0002\b\u00030\u0018H\u0007¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0007J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010!\u001a\u00020 2\f\u0010"\u001a\b\u0012\u0004\u0012\u00020 0#H\u0002¨\u0006$""" }, d2 = { "Lru/elementcraft/commons/universal/database/DatabaseHelper$Companion;", "", "<init>", "()V", "mariadbConnectionSource", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;", "config", "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "h2FileConnectionSource", "file", "Ljava/io/File;", "simultaneousConnectionsCount", "", "h2HibernateSessionFactory", "Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;", "classLoader", "Ljava/lang/ClassLoader;", "modifier", "Lkotlin/Function1;", "Lru/elementcraft/commons/__libraries__/org/hibernate/cfg/Configuration;", "", "Lkotlin/ExtensionFunctionType;", "entities", "", "Lkotlin/reflect/KClass;", "(Ljava/io/File;Ljava/lang/ClassLoader;Lkotlin/jvm/functions/Function1;[Lkotlin/reflect/KClass;)Lorg/hibernate/SessionFactory;", "mariadbHibernateSessionFactory", "(Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;Ljava/lang/ClassLoader;Lkotlin/jvm/functions/Function1;[Lkotlin/reflect/KClass;)Lorg/hibernate/SessionFactory;", "applyCache", "sessionFactoryConfiguration", "calculatePoolSize", "generateUrl", "", "parametersToString", "parameters", "", "universal" })
    @SourceDebugExtension({ """
                            SMAP
                            DatabaseHelper.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 DatabaseHelper.kt
                            ru/elementcraft/commons/universal/database/DatabaseHelper$Companion
                            + 2 SessionFactoryBuilder.kt
                            ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder$Companion
                            *L
                            1#1,108:1
                            156#2,3:109
                            156#2,3:112
                            *S KotlinDebug
                            *F
                            + 1 DatabaseHelper.kt
                            ru/elementcraft/commons/universal/database/DatabaseHelper$Companion
                            *L
                            61#1:109,3
                            76#1:112,3
                            *E
                            """ })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final ConnectionSource mariadbConnectionSource(@NotNull final MariaDBConfiguration config) {
            Intrinsics.checkNotNullParameter(config, "config");
            final HikariConfig hikariConfig = new HikariConfig();
            hikariConfig.setJdbcUrl(this.generateUrl(config));
            hikariConfig.setUsername(config.getUser());
            hikariConfig.setPassword(config.getPassword());
            hikariConfig.setDriverClassName(Reflection.getOrCreateKotlinClass(Driver.class).getQualifiedName());
            hikariConfig.setMaximumPoolSize(this.calculatePoolSize(config.getSimultaneousConnectionsCount()));
            return new DataSourceConnectionSource(new HikariDataSource(hikariConfig), new MariaDbDatabaseType());
        }
        
        @NotNull
        public final ConnectionSource h2FileConnectionSource(@NotNull final File file, final int simultaneousConnectionsCount) {
            Intrinsics.checkNotNullParameter(file, "file");
            final HikariConfig hikariConfig = new HikariConfig();
            hikariConfig.setJdbcUrl("jdbc:h2:file:" + file.getAbsolutePath());
            hikariConfig.setDriverClassName(Reflection.getOrCreateKotlinClass(ru.elementcraft.commons.__libraries__.h2.Driver.class).getQualifiedName());
            hikariConfig.setMaximumPoolSize(this.calculatePoolSize(simultaneousConnectionsCount));
            hikariConfig.setUsername("sa");
            hikariConfig.setPassword("");
            return new DataSourceConnectionSource(new HikariDataSource(hikariConfig), new H2DatabaseType());
        }
        
        @Deprecated(message = "use SessionFactoryBuilder")
        @NotNull
        @java.lang.Deprecated
        public final SessionFactory h2HibernateSessionFactory(@NotNull final File file, @Nullable final ClassLoader classLoader, @NotNull final Function1<? super Configuration, Unit> modifier, @NotNull final KClass<?>... entities) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(entities, "entities");
            final SessionFactoryBuilder.Companion this_$iv = SessionFactoryBuilder.Companion;
            final int $i$f$build = 0;
            final SessionFactoryBuilder $this$h2HibernateSessionFactory_u24lambda_u240;
            final SessionFactoryBuilder sessionFactoryBuilder = $this$h2HibernateSessionFactory_u24lambda_u240 = new SessionFactoryBuilder(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
            final int n = 0;
            final SessionFactoryBuilder sessionFactoryBuilder2 = $this$h2HibernateSessionFactory_u24lambda_u240;
            final Path path = file.toPath();
            Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
            SessionFactoryBuilder.h2$default(sessionFactoryBuilder2, path, 0, false, 6, null);
            $this$h2HibernateSessionFactory_u24lambda_u240.setClassLoader(classLoader);
            $this$h2HibernateSessionFactory_u24lambda_u240.setModifier(modifier);
            CollectionsKt__MutableCollectionsKt.addAll($this$h2HibernateSessionFactory_u24lambda_u240.getAnnotatedClasses(), entities);
            return sessionFactoryBuilder.build();
        }
        
        @Deprecated(message = "use SessionFactoryBuilder")
        @NotNull
        @java.lang.Deprecated
        public final SessionFactory mariadbHibernateSessionFactory(@NotNull final MariaDBConfiguration config, @Nullable final ClassLoader classLoader, @NotNull final Function1<? super Configuration, Unit> modifier, @NotNull final KClass<?>... entities) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(entities, "entities");
            final SessionFactoryBuilder.Companion this_$iv = SessionFactoryBuilder.Companion;
            final int $i$f$build = 0;
            final SessionFactoryBuilder $this$mariadbHibernateSessionFactory_u24lambda_u241;
            final SessionFactoryBuilder sessionFactoryBuilder = $this$mariadbHibernateSessionFactory_u24lambda_u241 = new SessionFactoryBuilder(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
            final int n = 0;
            $this$mariadbHibernateSessionFactory_u24lambda_u241.import(config);
            $this$mariadbHibernateSessionFactory_u24lambda_u241.setClassLoader(classLoader);
            $this$mariadbHibernateSessionFactory_u24lambda_u241.setModifier(modifier);
            CollectionsKt__MutableCollectionsKt.addAll($this$mariadbHibernateSessionFactory_u24lambda_u241.getAnnotatedClasses(), entities);
            return sessionFactoryBuilder.build();
        }
        
        @Deprecated(message = "use SessionFactoryBuilder")
        @NotNull
        @java.lang.Deprecated
        public final Configuration applyCache(@NotNull final Configuration sessionFactoryConfiguration) {
            Intrinsics.checkNotNullParameter(sessionFactoryConfiguration, "sessionFactoryConfiguration");
            final Configuration setProperty = sessionFactoryConfiguration.setProperty("hibernate.cache.use_query_cache", "true").setProperty("hibernate.cache.region.factory_class", Reflection.getOrCreateKotlinClass(JCacheRegionFactory.class).getQualifiedName()).setProperty("hibernate.javax.cache.provider", Reflection.getOrCreateKotlinClass(CaffeineCachingProvider.class).getQualifiedName()).setProperty("hibernate.javax.cache.missing_cache_strategy", MissingCacheStrategy.CREATE.getExternalRepresentation());
            Intrinsics.checkNotNullExpressionValue(setProperty, "setProperty(...)");
            return setProperty;
        }
        
        private final int calculatePoolSize(final int simultaneousConnectionsCount) {
            return Runtime.getRuntime().availableProcessors() * (simultaneousConnectionsCount - 1) + 1;
        }
        
        private final String generateUrl(final MariaDBConfiguration config) {
            return "jdbc:mariadb://" + config.getAddress() + ":" + config.getPort() + "/" + config.getDatabase() + this.parametersToString(config.getParameters());
        }
        
        private final String parametersToString(final Collection<String> parameters) {
            return CollectionsKt___CollectionsKt.joinToString$default(parameters, "&", "?", null, 0, null, null, 60, null);
        }
    }
}
