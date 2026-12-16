// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.database.hibernate;

import java.util.Iterator;
import kotlin.jvm.JvmClassMappingKt;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.spi.CaffeineCachingProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.jcache.internal.JCacheRegionFactory;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import kotlin.Deprecated;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Reflection;
import ru.elementcraft.commons.__libraries__.org.hibernate.hikaricp.internal.HikariCPConnectionProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Configuration;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.jcache.MissingCacheStrategy;
import ru.elementcraft.commons.__libraries__.javax.cache.spi.CachingProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.RegionFactory;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import java.sql.Driver;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0088\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010#
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b7
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0011
                                                   \u0002\b\u0007\u0018\u0000 j2\u00020\u0001:\u0001jB\u00f4\u0001\u0012
                                                   \b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012
                                                   \b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010	\u001a\f\u0012\u0006\b\u0001\u0012\u00020
                                                   \u0018\u00010\u0007\u0012
                                                   \b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0012\b\u0002\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000e\u0012
                                                   \b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0012\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\u0007\u0012
                                                   \b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012
                                                   \b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012
                                                   \b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012
                                                   \b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u001b\b\u0002\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001d¢\u0006\u0002\b ¢\u0006\u0004\b!\u0010"J\u0006\u0010W\u001a\u00020XJ"\u0010Y\u001a\u00020\u001f2\u0006\u0010Z\u001a\u00020[2\b\b\u0002\u0010\\u001a\u00020\u00182\b\b\u0002\u0010]\u001a\u00020\u0010J\u000e\u0010^\u001a\u00020\u001f2\u0006\u0010_\u001a\u00020`J\u0006\u0010a\u001a\u00020\u001fJ'\u0010b\u001a\u00020\u001f2\u001a\u0010c\u001a\u000e\u0012
                                                   \b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00070d"\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0002\u0010eJ\u0011\u0010f\u001a\u00020\u001f"\u0006\b\u0000\u0010g\u0018\u0001H\u0086\bJ\u0010\u0010h\u001a\u00020\u00182\u0006\u0010\\u001a\u00020\u0018H\u0002J\b\u0010i\u001a\u00020XH\u0002R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b#\u0010$"\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b'\u0010$"\u0004\b(\u0010&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b)\u0010$"\u0004\b*\u0010&R$\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b+\u0010,"\u0004\b-\u0010.R$\u0010	\u001a\f\u0012\u0006\b\u0001\u0012\u00020
                                                   \u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b/\u0010,"\u0004\b0\u0010.R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b1\u00102"\u0004\b3\u00104R$\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000eX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b5\u00106"\u0004\b7\u00108R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010
                                                   \u0002\u0010=\u001a\u0004\b9\u0010:"\u0004\b;\u0010<R$\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0012\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b>\u0010,"\u0004\b?\u0010.R$\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b@\u0010,"\u0004\bA\u0010.R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\bB\u0010C"\u0004\bD\u0010ER\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u0010
                                                   \u0002\u0010J\u001a\u0004\bF\u0010G"\u0004\bH\u0010IR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010
                                                   \u0002\u0010=\u001a\u0004\bK\u0010:"\u0004\bL\u0010<R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\bM\u0010N"\u0004\bO\u0010PR7\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001d¢\u0006\u0002\b 8\u0006@\u0006X\u0087\u000e¢\u0006\u0014
                                                   \u0000\u0012\u0004\bQ\u0010R\u001a\u0004\bS\u0010T"\u0004\bU\u0010V¨\u0006k""" }, d2 = { "Lru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder;", "", "user", "", "password", "url", "driver", "Lkotlin/reflect/KClass;", "Ljava/sql/Driver;", "connectionProvider", "Lru/elementcraft/commons/__libraries__/org/hibernate/engine/jdbc/connections/spi/ConnectionProvider;", "hmd2ddlAuto", "Lru/elementcraft/commons/__libraries__/org/hibernate/tool/schema/Action;", "annotatedClasses", "", "useQueryCache", "", "cacheRegionFactory", "Lru/elementcraft/commons/__libraries__/org/hibernate/cache/spi/RegionFactory;", "jCacheProvider", "Lru/elementcraft/commons/__libraries__/javax/cache/spi/CachingProvider;", "jCacheMissingCacheStrategy", "Lru/elementcraft/commons/__libraries__/org/hibernate/cache/jcache/MissingCacheStrategy;", "hikariMaximumPoolSize", "", "enableSqlLogging", "classLoader", "Ljava/lang/ClassLoader;", "modifier", "Lkotlin/Function1;", "Lru/elementcraft/commons/__libraries__/org/hibernate/cfg/Configuration;", "", "Lkotlin/ExtensionFunctionType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lorg/hibernate/tool/schema/Action;Ljava/util/Set;Ljava/lang/Boolean;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lorg/hibernate/cache/jcache/MissingCacheStrategy;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/ClassLoader;Lkotlin/jvm/functions/Function1;)V", "getUser", "()Ljava/lang/String;", "setUser", "(Ljava/lang/String;)V", "getPassword", "setPassword", "getUrl", "setUrl", "getDriver", "()Lkotlin/reflect/KClass;", "setDriver", "(Lkotlin/reflect/KClass;)V", "getConnectionProvider", "setConnectionProvider", "getHmd2ddlAuto", "()Lorg/hibernate/tool/schema/Action;", "setHmd2ddlAuto", "(Lorg/hibernate/tool/schema/Action;)V", "getAnnotatedClasses", "()Ljava/util/Set;", "setAnnotatedClasses", "(Ljava/util/Set;)V", "getUseQueryCache", "()Ljava/lang/Boolean;", "setUseQueryCache", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCacheRegionFactory", "setCacheRegionFactory", "getJCacheProvider", "setJCacheProvider", "getJCacheMissingCacheStrategy", "()Lorg/hibernate/cache/jcache/MissingCacheStrategy;", "setJCacheMissingCacheStrategy", "(Lorg/hibernate/cache/jcache/MissingCacheStrategy;)V", "getHikariMaximumPoolSize", "()Ljava/lang/Integer;", "setHikariMaximumPoolSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getEnableSqlLogging", "setEnableSqlLogging", "getClassLoader", "()Ljava/lang/ClassLoader;", "setClassLoader", "(Ljava/lang/ClassLoader;)V", "getModifier$annotations", "()V", "getModifier", "()Lkotlin/jvm/functions/Function1;", "setModifier", "(Lkotlin/jvm/functions/Function1;)V", "build", "Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;", "h2", "path", "Ljava/nio/file/Path;", "simultaneousConnectionsCount", "caseInsensitiveIdentifiers", "import", "config", "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "enableCache", "registerClasses", "classes", "", "([Lkotlin/reflect/KClass;)V", "addAnnotatedClass", "T", "calculatePoolSize", "build0", "Companion", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        SessionFactoryBuilder.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SessionFactoryBuilder.kt
                        ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,162:1
                        1#2:163
                        1863#3,2:164
                        *S KotlinDebug
                        *F
                        + 1 SessionFactoryBuilder.kt
                        ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder
                        *L
                        139#1:164,2
                        *E
                        """ })
public final class SessionFactoryBuilder
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private String user;
    @Nullable
    private String password;
    @Nullable
    private String url;
    @Nullable
    private KClass<? extends Driver> driver;
    @Nullable
    private KClass<? extends ConnectionProvider> connectionProvider;
    @Nullable
    private Action hmd2ddlAuto;
    @NotNull
    private Set<KClass<?>> annotatedClasses;
    @Nullable
    private Boolean useQueryCache;
    @Nullable
    private KClass<? extends RegionFactory> cacheRegionFactory;
    @Nullable
    private KClass<? extends CachingProvider> jCacheProvider;
    @Nullable
    private MissingCacheStrategy jCacheMissingCacheStrategy;
    @Nullable
    private Integer hikariMaximumPoolSize;
    @Nullable
    private Boolean enableSqlLogging;
    @Nullable
    private ClassLoader classLoader;
    @Nullable
    @java.lang.Deprecated
    private Function1<? super Configuration, Unit> modifier;
    
    public SessionFactoryBuilder(@Nullable final String user, @Nullable final String password, @Nullable final String url, @Nullable final KClass<? extends Driver> driver, @Nullable final KClass<? extends ConnectionProvider> connectionProvider, @Nullable final Action hmd2ddlAuto, @NotNull final Set<KClass<?>> annotatedClasses, @Nullable final Boolean useQueryCache, @Nullable final KClass<? extends RegionFactory> cacheRegionFactory, @Nullable final KClass<? extends CachingProvider> jCacheProvider, @Nullable final MissingCacheStrategy jCacheMissingCacheStrategy, @Nullable final Integer hikariMaximumPoolSize, @Nullable final Boolean enableSqlLogging, @Nullable final ClassLoader classLoader, @Nullable final Function1<? super Configuration, Unit> modifier) {
        Intrinsics.checkNotNullParameter(annotatedClasses, "annotatedClasses");
        this.user = user;
        this.password = password;
        this.url = url;
        this.driver = driver;
        this.connectionProvider = connectionProvider;
        this.hmd2ddlAuto = hmd2ddlAuto;
        this.annotatedClasses = annotatedClasses;
        this.useQueryCache = useQueryCache;
        this.cacheRegionFactory = cacheRegionFactory;
        this.jCacheProvider = jCacheProvider;
        this.jCacheMissingCacheStrategy = jCacheMissingCacheStrategy;
        this.hikariMaximumPoolSize = hikariMaximumPoolSize;
        this.enableSqlLogging = enableSqlLogging;
        this.classLoader = classLoader;
        this.modifier = modifier;
    }
    
    @Nullable
    public final String getUser() {
        return this.user;
    }
    
    public final void setUser(@Nullable final String <set-?>) {
        this.user = <set-?>;
    }
    
    @Nullable
    public final String getPassword() {
        return this.password;
    }
    
    public final void setPassword(@Nullable final String <set-?>) {
        this.password = <set-?>;
    }
    
    @Nullable
    public final String getUrl() {
        return this.url;
    }
    
    public final void setUrl(@Nullable final String <set-?>) {
        this.url = <set-?>;
    }
    
    @Nullable
    public final KClass<? extends Driver> getDriver() {
        return this.driver;
    }
    
    public final void setDriver(@Nullable final KClass<? extends Driver> <set-?>) {
        this.driver = <set-?>;
    }
    
    @Nullable
    public final KClass<? extends ConnectionProvider> getConnectionProvider() {
        return this.connectionProvider;
    }
    
    public final void setConnectionProvider(@Nullable final KClass<? extends ConnectionProvider> <set-?>) {
        this.connectionProvider = <set-?>;
    }
    
    @Nullable
    public final Action getHmd2ddlAuto() {
        return this.hmd2ddlAuto;
    }
    
    public final void setHmd2ddlAuto(@Nullable final Action <set-?>) {
        this.hmd2ddlAuto = <set-?>;
    }
    
    @NotNull
    public final Set<KClass<?>> getAnnotatedClasses() {
        return this.annotatedClasses;
    }
    
    public final void setAnnotatedClasses(@NotNull final Set<KClass<?>> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.annotatedClasses = <set-?>;
    }
    
    @Nullable
    public final Boolean getUseQueryCache() {
        return this.useQueryCache;
    }
    
    public final void setUseQueryCache(@Nullable final Boolean <set-?>) {
        this.useQueryCache = <set-?>;
    }
    
    @Nullable
    public final KClass<? extends RegionFactory> getCacheRegionFactory() {
        return this.cacheRegionFactory;
    }
    
    public final void setCacheRegionFactory(@Nullable final KClass<? extends RegionFactory> <set-?>) {
        this.cacheRegionFactory = <set-?>;
    }
    
    @Nullable
    public final KClass<? extends CachingProvider> getJCacheProvider() {
        return this.jCacheProvider;
    }
    
    public final void setJCacheProvider(@Nullable final KClass<? extends CachingProvider> <set-?>) {
        this.jCacheProvider = <set-?>;
    }
    
    @Nullable
    public final MissingCacheStrategy getJCacheMissingCacheStrategy() {
        return this.jCacheMissingCacheStrategy;
    }
    
    public final void setJCacheMissingCacheStrategy(@Nullable final MissingCacheStrategy <set-?>) {
        this.jCacheMissingCacheStrategy = <set-?>;
    }
    
    @Nullable
    public final Integer getHikariMaximumPoolSize() {
        return this.hikariMaximumPoolSize;
    }
    
    public final void setHikariMaximumPoolSize(@Nullable final Integer <set-?>) {
        this.hikariMaximumPoolSize = <set-?>;
    }
    
    @Nullable
    public final Boolean getEnableSqlLogging() {
        return this.enableSqlLogging;
    }
    
    public final void setEnableSqlLogging(@Nullable final Boolean <set-?>) {
        this.enableSqlLogging = <set-?>;
    }
    
    @Nullable
    public final ClassLoader getClassLoader() {
        return this.classLoader;
    }
    
    public final void setClassLoader(@Nullable final ClassLoader <set-?>) {
        this.classLoader = <set-?>;
    }
    
    @Nullable
    @java.lang.Deprecated
    public final Function1<Configuration, Unit> getModifier() {
        return (Function1<Configuration, Unit>)this.modifier;
    }
    
    @java.lang.Deprecated
    public final void setModifier(@Nullable final Function1<? super Configuration, Unit> <set-?>) {
        this.modifier = <set-?>;
    }
    
    @NotNull
    public final SessionFactory build() {
        final CompletableFuture future = new CompletableFuture();
        final Thread thread = new Thread(SessionFactoryBuilder::build$lambda$0);
        final ClassLoader classLoader = this.classLoader;
        if (classLoader != null) {
            final ClassLoader it = classLoader;
            final int n = 0;
            thread.setContextClassLoader(it);
        }
        thread.start();
        final SessionFactory join = future.join();
        Intrinsics.checkNotNullExpressionValue(join, "join(...)");
        return join;
    }
    
    public final void h2(@NotNull final Path path, final int simultaneousConnectionsCount, final boolean caseInsensitiveIdentifiers) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.user = "sa";
        this.password = "";
        this.driver = Reflection.getOrCreateKotlinClass(ru.elementcraft.commons.__libraries__.h2.Driver.class);
        this.url = "jdbc:h2:" + path.toAbsolutePath().toString();
        this.hikariMaximumPoolSize = this.calculatePoolSize(simultaneousConnectionsCount);
        if (caseInsensitiveIdentifiers) {
            this.url += ";CASE_INSENSITIVE_IDENTIFIERS=TRUE;IGNORECASE=TRUE";
        }
    }
    
    public final void import(@NotNull final MariaDBConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.user = config.getUser();
        this.password = config.getPassword();
        this.driver = Reflection.getOrCreateKotlinClass(ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver.class);
        this.hikariMaximumPoolSize = this.calculatePoolSize(config.getSimultaneousConnectionsCount());
        final String parameters = CollectionsKt___CollectionsKt.joinToString$default(config.getParameters(), "&", "?", null, 0, null, null, 60, null);
        final int n = 0;
        this.url = "jdbc:mariadb://" + config.getAddress() + ":" + config.getPort() + "/" + config.getDatabase() + parameters;
    }
    
    public final void enableCache() {
        this.useQueryCache = true;
        this.cacheRegionFactory = Reflection.getOrCreateKotlinClass(JCacheRegionFactory.class);
        this.jCacheProvider = Reflection.getOrCreateKotlinClass(CaffeineCachingProvider.class);
        this.jCacheMissingCacheStrategy = MissingCacheStrategy.CREATE;
    }
    
    public final void registerClasses(@NotNull final KClass<?>... classes) {
        Intrinsics.checkNotNullParameter(classes, "classes");
        CollectionsKt__MutableCollectionsKt.addAll(this.annotatedClasses, classes);
    }
    
    private final int calculatePoolSize(final int simultaneousConnectionsCount) {
        return Runtime.getRuntime().availableProcessors() * (simultaneousConnectionsCount - 1) + 1;
    }
    
    private final SessionFactory build0() {
        final Configuration configuration = new Configuration();
        final String user = this.user;
        if (user != null) {
            final String it = user;
            final int n = 0;
            configuration.setProperty("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user", it);
        }
        final String password = this.password;
        if (password != null) {
            final String it = password;
            final int n2 = 0;
            configuration.setProperty("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password", it);
        }
        final String url = this.url;
        if (url != null) {
            final String it = url;
            final int n3 = 0;
            configuration.setProperty("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url", it);
        }
        final KClass<? extends Driver> driver = this.driver;
        if (driver != null) {
            final KClass it2 = driver;
            final int n4 = 0;
            configuration.setProperty("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", it2.getQualifiedName());
        }
        final KClass<? extends ConnectionProvider> connectionProvider = this.connectionProvider;
        if (connectionProvider != null) {
            final KClass it2 = connectionProvider;
            final int n5 = 0;
            configuration.setProperty("hibernate.connection.provider_class", it2.getQualifiedName());
        }
        final Action hmd2ddlAuto = this.hmd2ddlAuto;
        if (hmd2ddlAuto != null) {
            final Action it3 = hmd2ddlAuto;
            final int n6 = 0;
            configuration.setProperty("hibernate.hbm2ddl.auto", it3.getExternalHbm2ddlName());
        }
        final Boolean useQueryCache = this.useQueryCache;
        if (useQueryCache != null) {
            final boolean it4 = useQueryCache;
            final int n7 = 0;
            configuration.setProperty("hibernate.cache.use_query_cache", String.valueOf(it4));
        }
        final KClass<? extends RegionFactory> cacheRegionFactory = this.cacheRegionFactory;
        if (cacheRegionFactory != null) {
            final KClass it2 = cacheRegionFactory;
            final int n8 = 0;
            configuration.setProperty("hibernate.cache.region.factory_class", it2.getQualifiedName());
        }
        final KClass<? extends CachingProvider> jCacheProvider = this.jCacheProvider;
        if (jCacheProvider != null) {
            final KClass it2 = jCacheProvider;
            final int n9 = 0;
            configuration.setProperty("hibernate.javax.cache.provider", it2.getQualifiedName());
        }
        final MissingCacheStrategy jCacheMissingCacheStrategy = this.jCacheMissingCacheStrategy;
        if (jCacheMissingCacheStrategy != null) {
            final MissingCacheStrategy it5 = jCacheMissingCacheStrategy;
            final int n10 = 0;
            configuration.setProperty("hibernate.javax.cache.missing_cache_strategy", it5.getExternalRepresentation());
        }
        final Integer hikariMaximumPoolSize = this.hikariMaximumPoolSize;
        if (hikariMaximumPoolSize != null) {
            final int it6 = hikariMaximumPoolSize.intValue();
            final int n11 = 0;
            configuration.setProperty("hibernate.hikari.maximumPoolSize", String.valueOf(this.hikariMaximumPoolSize));
        }
        final Boolean enableSqlLogging = this.enableSqlLogging;
        if (enableSqlLogging != null) {
            final boolean it4 = enableSqlLogging;
            final int n12 = 0;
            configuration.setProperty("hibernate.show_sql", String.valueOf(it4));
            configuration.setProperty("hibernate.highlight_sql", String.valueOf(it4));
        }
        final Iterable $this$forEach$iv = this.annotatedClasses;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final KClass it7 = (KClass)element$iv;
            final int n13 = 0;
            configuration.addAnnotatedClass(JvmClassMappingKt.getJavaClass((KClass<Object>)it7));
        }
        final Function1<? super Configuration, Unit> modifier = this.modifier;
        if (modifier != null) {
            final Function1 it8 = modifier;
            final int n14 = 0;
            it8.invoke(configuration);
        }
        configuration.setProperty("hibernate.hikari.leakDetectionThreshold", 10000);
        final SessionFactory buildSessionFactory = configuration.buildSessionFactory();
        Intrinsics.checkNotNullExpressionValue(buildSessionFactory, "buildSessionFactory(...)");
        return buildSessionFactory;
    }
    
    private static final void build$lambda$0(final CompletableFuture $future, final SessionFactoryBuilder this$0) {
        try {
            $future.complete(this$0.build0());
        }
        catch (final Throwable e) {
            $future.completeExceptionally(e);
        }
    }
    
    public SessionFactoryBuilder() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\u0002\b
                                                       H\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007
                                                       \u0005\b\u009920\u0001¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder$Companion;", "", "<init>", "()V", "build", "Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;", "builder", "Lkotlin/Function1;", "Lru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder;", "", "Lkotlin/ExtensionFunctionType;", "universal" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final SessionFactory build(@NotNull final Function1<? super SessionFactoryBuilder, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            final int $i$f$build = 0;
            final SessionFactoryBuilder sessionFactoryBuilder = new SessionFactoryBuilder(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
            builder.invoke(sessionFactoryBuilder);
            return sessionFactoryBuilder.build();
        }
    }
}
