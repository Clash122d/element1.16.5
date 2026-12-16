// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import java.util.function.Supplier;
import kotlin.jvm.JvmClassMappingKt;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import net.kyori.adventure.text.Component;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.clans.model.Faction;
import net.luckperms.api.model.user.UserManager;
import java.time.Instant;
import ru.elementcraft.commons.paper.util.MojangUtil;
import net.luckperms.api.LuckPermsProvider;
import kotlin.collections.ArraysKt;
import ru.elementcraft.clans.model.PlayerDataSnapshot;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import java.util.Iterator;
import ru.elementcraft.clans.model.MemberRole;
import kotlin.TuplesKt;
import java.util.Locale;
import kotlin.Pair;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.clans.model.entity.ClanData;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.Reflection;
import ru.elementcraft.clans.model.entity.PlayerData;
import kotlin.text.StringsKt;
import kotlin.Unit;
import kotlin.ExceptionsKt;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;
import kotlin.io.CloseableKt;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref;
import ru.elementcraft.clans.model.result.KillSaveResult;
import ru.elementcraft.clans.model.PlayerKill;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.paper.ExtensionsKt;
import ru.elementcraft.clans.model.BankTransaction;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeys;
import kotlin.sequences.Sequence;
import java.util.stream.Stream;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import kotlin.sequences.SequencesKt;
import kotlin.streams.jdk8.StreamsKt;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.bukkit.Server;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000²\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0003
                                                   \u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003DEFB=\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0006\u0010!\u001a\u00020\u001eJ.\u0010"\u001a\u0002H#"\u0004\b\u0000\u0010#2\u001b\u0010$\u001a\u0017\u0012\b\u0012\u00060&R\u00020\u0000\u0012\u0004\u0012\u0002H#0%¢\u0006\u0002\b'¢\u0006\u0002\u0010(J.\u0010)\u001a\u0002H#"\u0004\b\u0000\u0010#2\u001b\u0010$\u001a\u0017\u0012\b\u0012\u00060*R\u00020\u0000\u0012\u0004\u0012\u0002H#0%¢\u0006\u0002\b'¢\u0006\u0002\u0010(J\u0016\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/J\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020/012\u0006\u0010,\u001a\u00020-J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u000205J\u0014\u00106\u001a\b\u0012\u0004\u0012\u000205012\u0006\u00107\u001a\u000208J\u0014\u00109\u001a\b\u0012\u0004\u0012\u000205012\u0006\u00107\u001a\u000208J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u0002050;2\u0006\u00107\u001a\u000208H\u0002J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u0002050;2\u0006\u00107\u001a\u000208H\u0002J,\u0010=\u001a\u0002H#"\u0004\b\u0000\u0010#2\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u0002H#0%¢\u0006\u0002\b'H\u0002¢\u0006\u0002\u0010(J\u0010\u0010?\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020@H\u0002J\u0018\u0010A\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020@2\u0006\u0010B\u001a\u00020CH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0010\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002
                                                   \u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u0006G""" }, d2 = { "Lru/elementcraft/clans/controller/DataService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/Configuration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "clanController", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/controller/ClanController;", "server", "Lorg/bukkit/Server;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lorg/bukkit/Server;Lorg/slf4j/Logger;)V", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "sessionFactory", "Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;", "redissonClient", "Lru/elementcraft/commons/__libraries__/org/redisson/api/RedissonClient;", "redisKey", "", "getRedisKey", "()Ljava/lang/String;", "redisKey$delegate", "Lkotlin/Lazy;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "wipeRedis", "read", "T", "action", "Lkotlin/Function1;", "Lru/elementcraft/clans/controller/DataService$ReadSession;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "modify", "Lru/elementcraft/clans/controller/DataService$ModifySession;", "saveBankTransaction", "clanId", "", "transaction", "Lru/elementcraft/clans/model/BankTransaction;", "getBankTransactions", "", "saveKill", "Lru/elementcraft/clans/model/result/KillSaveResult;", "playerKill", "Lru/elementcraft/clans/model/PlayerKill;", "getKills", "playerUuid", "Ljava/util/UUID;", "getDeaths", "getKillsSet", "Lru/elementcraft/commons/__libraries__/org/redisson/api/RSetCache;", "getDeathsSet", "openSession", "Lru/elementcraft/clans/controller/DataService$SessionEnvironment;", "commit", "Lru/elementcraft/commons/__libraries__/org/hibernate/Transaction;", "rollback", "exception", "", "ReadSession", "ModifySession", "SessionEnvironment", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        DataService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 DataService.kt
                        ru/elementcraft/clans/controller/DataService
                        + 2 SessionFactoryBuilder.kt
                        ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder$Companion
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        + 5 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        *L
                        1#1,439:1
                        156#2,3:440
                        1#3:443
                        37#4:444
                        36#4,3:445
                        607#5:448
                        *S KotlinDebug
                        *F
                        + 1 DataService.kt
                        ru/elementcraft/clans/controller/DataService
                        *L
                        65#1:440,3
                        86#1:444
                        86#1:445,3
                        113#1:448
                        *E
                        """ })
public final class DataService implements TerminableModule
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Provider<ClanController> clanController;
    @NotNull
    private final Server server;
    @NotNull
    private final Logger logger;
    private SessionFactory sessionFactory;
    private RedissonClient redissonClient;
    @NotNull
    private final Lazy redisKey$delegate;
    
    @Inject
    public DataService(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Plugin plugin, @NotNull final Provider<ClanController> clanController, @NotNull final Server server, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.configurationProvider = configurationProvider;
        this.plugin = plugin;
        this.clanController = clanController;
        this.server = server;
        this.logger = logger;
        this.redisKey$delegate = LazyKt.lazy(DataService::redisKey_delegate$lambda$0);
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    private final String getRedisKey() {
        return (String)this.redisKey$delegate.getValue();
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "consumer"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getstatic       ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder.Companion:Lru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder$Companion;
        //    10: astore_2        /* this_$iv */
        //    11: iconst_0       
        //    12: istore_3        /* $i$f$build */
        //    13: new             Lru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder;
        //    16: dup            
        //    17: aconst_null    
        //    18: aconst_null    
        //    19: aconst_null    
        //    20: aconst_null    
        //    21: aconst_null    
        //    22: aconst_null    
        //    23: aconst_null    
        //    24: aconst_null    
        //    25: aconst_null    
        //    26: aconst_null    
        //    27: aconst_null    
        //    28: aconst_null    
        //    29: aconst_null    
        //    30: aconst_null    
        //    31: aconst_null    
        //    32: sipush          32767
        //    35: aconst_null    
        //    36: invokespecial   ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder.<init>:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lru/elementcraft/commons/__libraries__/org/hibernate/tool/schema/Action;Ljava/util/Set;Ljava/lang/Boolean;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lru/elementcraft/commons/__libraries__/org/hibernate/cache/jcache/MissingCacheStrategy;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/ClassLoader;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    39: astore          4
        //    41: aload           4
        //    43: astore          5
        //    45: astore          8
        //    47: iconst_0       
        //    48: istore          $i$a$-build-DataService$setup$1
        //    50: aload           $this$setup_u24lambda_u241
        //    52: aload_0         /* this */
        //    53: getfield        ru/elementcraft/clans/controller/DataService.plugin:Lorg/bukkit/plugin/Plugin;
        //    56: invokeinterface org/bukkit/plugin/Plugin.getDataFolder:()Ljava/io/File;
        //    61: dup            
        //    62: ldc             "getDataFolder(...)"
        //    64: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    67: ldc             "h2"
        //    69: invokestatic    kotlin/io/FilesKt.resolve:(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;
        //    72: ldc             "database"
        //    74: invokestatic    kotlin/io/FilesKt.resolve:(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;
        //    77: invokevirtual   java/io/File.toPath:()Ljava/nio/file/Path;
        //    80: dup            
        //    81: ldc             "toPath(...)"
        //    83: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    86: iconst_0       
        //    87: iconst_0       
        //    88: bipush          6
        //    90: aconst_null    
        //    91: invokestatic    ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder.h2$default:(Lru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder;Ljava/nio/file/Path;IZILjava/lang/Object;)V
        //    94: aload           $this$setup_u24lambda_u241
        //    96: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder.enableCache:()V
        //    99: aload           $this$setup_u24lambda_u241
        //   101: aload_0         /* this */
        //   102: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   105: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
        //   108: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder.setClassLoader:(Ljava/lang/ClassLoader;)V
        //   111: aload           $this$setup_u24lambda_u241
        //   113: iconst_2       
        //   114: anewarray       Lkotlin/reflect/KClass;
        //   117: astore          7
        //   119: aload           7
        //   121: iconst_0       
        //   122: ldc             Lru/elementcraft/clans/model/entity/ClanData;.class
        //   124: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   127: aastore        
        //   128: aload           7
        //   130: iconst_1       
        //   131: ldc             Lru/elementcraft/clans/model/entity/PlayerData;.class
        //   133: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   136: aastore        
        //   137: aload           7
        //   139: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder.registerClasses:([Lkotlin/reflect/KClass;)V
        //   142: nop            
        //   143: aload           8
        //   145: aload           4
        //   147: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder.build:()Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;
        //   150: nop            
        //   151: astore_2        /* this_$iv */
        //   152: aload_2        
        //   153: astore_3       
        //   154: astore          8
        //   156: iconst_0       
        //   157: istore          $i$a$-also-DataService$setup$2
        //   159: aload_3         /* it */
        //   160: checkcast       Ljava/lang/AutoCloseable;
        //   163: aconst_null    
        //   164: invokedynamic   BootstrapMethod #1, invoke:()Lkotlin/jvm/functions/Function1;
        //   169: iconst_1       
        //   170: aconst_null    
        //   171: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTerminable$default:(Ljava/lang/AutoCloseable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lme/lucko/helper/terminable/Terminable;
        //   174: aload_1         /* consumer */
        //   175: invokeinterface me/lucko/helper/terminable/Terminable.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   180: aload           8
        //   182: aload_2        
        //   183: putfield        ru/elementcraft/clans/controller/DataService.sessionFactory:Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;
        //   186: aload_0         /* this */
        //   187: aload_0         /* this */
        //   188: invokespecial   ru/elementcraft/clans/controller/DataService.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //   191: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getRedis:()Lru/elementcraft/clans/configuration/Configuration$RedisConfig;
        //   194: invokevirtual   ru/elementcraft/clans/configuration/Configuration$RedisConfig.getConnection:()Lru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration;
        //   197: invokevirtual   ru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration.getRedissonConfig:()Lru/elementcraft/commons/__libraries__/org/redisson/config/Config;
        //   200: invokestatic    ru/elementcraft/commons/__libraries__/org/redisson/Redisson.create:(Lru/elementcraft/commons/__libraries__/org/redisson/config/Config;)Lru/elementcraft/commons/__libraries__/org/redisson/api/RedissonClient;
        //   203: astore_2       
        //   204: aload_2        
        //   205: astore_3       
        //   206: astore          8
        //   208: iconst_0       
        //   209: istore          $i$a$-also-DataService$setup$3
        //   211: aload_3         /* it */
        //   212: aload_3         /* it */
        //   213: invokedynamic   BootstrapMethod #2, invoke:(Lru/elementcraft/commons/__libraries__/org/redisson/api/RedissonClient;)Lkotlin/jvm/functions/Function1;
        //   218: aconst_null    
        //   219: iconst_2       
        //   220: aconst_null    
        //   221: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.toTerminable$default:(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lme/lucko/helper/terminable/Terminable;
        //   224: aload_1         /* consumer */
        //   225: invokeinterface me/lucko/helper/terminable/Terminable.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   230: nop            
        //   231: aload           8
        //   233: aload_2        
        //   234: putfield        ru/elementcraft/clans/controller/DataService.redissonClient:Lru/elementcraft/commons/__libraries__/org/redisson/api/RedissonClient;
        //   237: return         
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  consumer  
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void wipeRedis() {
        RedissonClient redissonClient;
        if ((redissonClient = this.redissonClient) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redissonClient");
            redissonClient = null;
        }
        final Stream keysStream = redissonClient.getKeys().getKeysStream(100);
        Intrinsics.checkNotNullExpressionValue((Object)keysStream, "getKeysStream(...)");
        final Sequence filter = SequencesKt.filter(StreamsKt.asSequence(keysStream), DataService::wipeRedis$lambda$6);
        final ObjectSet create = FastSet.objects.create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        final Collection collection = SequencesKt.toCollection(filter, (Collection)create);
        Intrinsics.checkNotNullExpressionValue((Object)collection, "toCollection(...)");
        final ObjectSet keysToRemove = (ObjectSet)collection;
        RedissonClient redissonClient2;
        if ((redissonClient2 = this.redissonClient) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redissonClient");
            redissonClient2 = null;
        }
        final RKeys keys = redissonClient2.getKeys();
        final Collection $this$toTypedArray$iv = (Collection)keysToRemove;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final String[] original = thisCollection$iv.toArray(new String[0]);
        keys.delete((String[])Arrays.copyOf(original, original.length));
        this.logger.warn("Redis wipe | Removed " + keysToRemove.size() + " keys");
    }
    
    public final <T> T read(@NotNull final Function1<? super ReadSession, ? extends T> action) {
        Intrinsics.checkNotNullParameter((Object)action, "action");
        return (T)this.openSession((kotlin.jvm.functions.Function1<? super SessionEnvironment, ?>)DataService::read$lambda$7);
    }
    
    public final <T> T modify(@NotNull final Function1<? super ModifySession, ? extends T> action) {
        Intrinsics.checkNotNullParameter((Object)action, "action");
        return (T)this.openSession((kotlin.jvm.functions.Function1<? super SessionEnvironment, ?>)DataService::modify$lambda$8);
    }
    
    public final void saveBankTransaction(final int clanId, @NotNull final BankTransaction transaction) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "transaction"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.asyncOnly:()V
        //    10: aload_0         /* this */
        //    11: getfield        ru/elementcraft/clans/controller/DataService.redissonClient:Lru/elementcraft/commons/__libraries__/org/redisson/api/RedissonClient;
        //    14: dup            
        //    15: ifnonnull       26
        //    18: pop            
        //    19: ldc_w           "redissonClient"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    25: aconst_null    
        //    26: aload_0         /* this */
        //    27: invokespecial   ru/elementcraft/clans/controller/DataService.getRedisKey:()Ljava/lang/String;
        //    30: iload_1         /* clanId */
        //    31: invokedynamic   BootstrapMethod #7, makeConcatWithConstants:(Ljava/lang/String;I)Ljava/lang/String;
        //    36: invokeinterface ru/elementcraft/commons/__libraries__/org/redisson/api/RedissonClient.getList:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/org/redisson/api/RList;
        //    41: astore_3       
        //    42: aload_3        
        //    43: astore          it
        //    45: iconst_0       
        //    46: istore          $i$a$-also-DataService$saveBankTransaction$1
        //    48: aload           it
        //    50: aload_2         /* transaction */
        //    51: invokeinterface ru/elementcraft/commons/__libraries__/org/redisson/api/RList.add:(Ljava/lang/Object;)Z
        //    56: pop            
        //    57: aload_3        
        //    58: astore_3       
        //    59: aload_3        
        //    60: astore          list
        //    62: iconst_0       
        //    63: istore          $i$a$-also-DataService$saveBankTransaction$2
        //    65: aload           list
        //    67: invokeinterface ru/elementcraft/commons/__libraries__/org/redisson/api/RList.size:()I
        //    72: aload_0         /* this */
        //    73: invokespecial   ru/elementcraft/clans/controller/DataService.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //    76: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getRedis:()Lru/elementcraft/clans/configuration/Configuration$RedisConfig;
        //    79: invokevirtual   ru/elementcraft/clans/configuration/Configuration$RedisConfig.getBankTransactionsToKeep:()I
        //    82: isub           
        //    83: istore          oldEntries
        //    85: iload           oldEntries
        //    87: ifle            143
        //    90: aload           list
        //    92: aload           list
        //    94: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    97: aload           list
        //    99: checkcast       Ljava/lang/Iterable;
        //   102: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   105: astore          7
        //   107: nop            
        //   108: iconst_0       
        //   109: istore          $i$f$sortedBy
        //   111: aload           $this$sortedBy$iv
        //   113: new             Lru/elementcraft/clans/controller/DataService$saveBankTransaction$lambda$11$$inlined$sortedBy$1;
        //   116: dup            
        //   117: invokespecial   ru/elementcraft/clans/controller/DataService$saveBankTransaction$lambda$11$$inlined$sortedBy$1.<init>:()V
        //   120: checkcast       Ljava/util/Comparator;
        //   123: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //   126: iload           oldEntries
        //   128: invokestatic    kotlin/sequences/SequencesKt.take:(Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;
        //   131: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //   134: checkcast       Ljava/util/Collection;
        //   137: invokeinterface ru/elementcraft/commons/__libraries__/org/redisson/api/RList.removeAll:(Ljava/util/Collection;)Z
        //   142: pop            
        //   143: nop            
        //   144: nop            
        //   145: return         
        //    MethodParameters:
        //  Name         Flags  
        //  -----------  -----
        //  clanId       
        //  transaction  
        //    StackMapTable: 00 02 5A 07 01 53 FF 00 74 00 07 07 00 02 01 07 02 08 07 01 DE 07 01 DE 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Collection<BankTransaction> getBankTransactions(final int clanId) {
        ExtensionsKt.asyncOnly();
        RedissonClient redissonClient;
        if ((redissonClient = this.redissonClient) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redissonClient");
            redissonClient = null;
        }
        final RList list = redissonClient.getList(this.getRedisKey() + ".clan." + clanId + ".bank_transactions");
        Intrinsics.checkNotNullExpressionValue((Object)list, "getList(...)");
        final Iterable iterable = (Iterable)list;
        final ObjectSet create = FastSet.objects.create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        final Collection collection = CollectionsKt.toCollection(iterable, (Collection)create);
        Intrinsics.checkNotNullExpressionValue((Object)collection, "toCollection(...)");
        return collection;
    }
    
    @NotNull
    public final KillSaveResult saveKill(@NotNull final PlayerKill playerKill) {
        Intrinsics.checkNotNullParameter((Object)playerKill, "playerKill");
        final Ref.BooleanRef killerHasClan = new Ref.BooleanRef();
        final Ref.BooleanRef victimHasClan = new Ref.BooleanRef();
        this.modify((kotlin.jvm.functions.Function1<? super ModifySession, ?>)DataService::saveKill$lambda$14);
        if (killerHasClan.element) {
            this.getDeathsSet(playerKill.getVictimUuid()).add((Object)playerKill, 24L, TimeUnit.HOURS);
        }
        if (victimHasClan.element) {
            this.getKillsSet(playerKill.getKillerUuid()).add((Object)playerKill, 12L, TimeUnit.HOURS);
        }
        return new KillSaveResult(killerHasClan.element, victimHasClan.element);
    }
    
    @NotNull
    public final Collection<PlayerKill> getKills(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        ExtensionsKt.asyncOnly();
        return CollectionsKt.toSet((Iterable)this.getKillsSet(playerUuid));
    }
    
    @NotNull
    public final Collection<PlayerKill> getDeaths(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        ExtensionsKt.asyncOnly();
        return CollectionsKt.toSet((Iterable)this.getDeathsSet(playerUuid));
    }
    
    private final RSetCache<PlayerKill> getKillsSet(final UUID playerUuid) {
        RedissonClient redissonClient;
        if ((redissonClient = this.redissonClient) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redissonClient");
            redissonClient = null;
        }
        final RSetCache setCache = redissonClient.getSetCache(this.getRedisKey() + ".player." + playerUuid + ".kills");
        Intrinsics.checkNotNullExpressionValue((Object)setCache, "getSetCache(...)");
        return (RSetCache<PlayerKill>)setCache;
    }
    
    private final RSetCache<PlayerKill> getDeathsSet(final UUID playerUuid) {
        RedissonClient redissonClient;
        if ((redissonClient = this.redissonClient) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("redissonClient");
            redissonClient = null;
        }
        final RSetCache setCache = redissonClient.getSetCache(this.getRedisKey() + ".player." + playerUuid + ".deaths");
        Intrinsics.checkNotNullExpressionValue((Object)setCache, "getSetCache(...)");
        return (RSetCache<PlayerKill>)setCache;
    }
    
    private final <T> T openSession(final Function1<? super SessionEnvironment, ? extends T> action) {
        SessionFactory sessionFactory;
        if ((sessionFactory = this.sessionFactory) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionFactory");
            sessionFactory = null;
        }
        final Closeable closeable = (Closeable)sessionFactory.openSession();
        Throwable t = null;
        try {
            final Session it = (Session)closeable;
            final int n = 0;
            final Transaction transaction = it.beginTransaction();
            try {
                Intrinsics.checkNotNull((Object)it);
                final Object result = action.invoke((Object)new SessionEnvironment(it));
                Intrinsics.checkNotNull((Object)transaction);
                this.commit(transaction);
                return (T)result;
            }
            catch (final Throwable error) {
                Intrinsics.checkNotNull((Object)transaction);
                this.rollback(transaction, error);
                throw error;
            }
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            CloseableKt.closeFinally(closeable, t);
        }
    }
    
    private final void commit(final Transaction transaction) {
        if (!transaction.isActive()) {
            throw new TransactionManagementException("Execution of action caused managed transaction to be completed");
        }
        try {
            transaction.commit();
        }
        catch (final ConstraintViolationException e) {
            this.logger.warn("ConstraintViolationException occurred. This usually can be ignored.");
        }
    }
    
    private final void rollback(final Transaction transaction, final Throwable exception) {
        if (transaction.isActive()) {
            try {
                transaction.rollback();
            }
            catch (final RuntimeException e) {
                ExceptionsKt.addSuppressed(exception, (Throwable)e);
            }
        }
    }
    
    private static final String redisKey_delegate$lambda$0(final DataService this$0) {
        return "ElementClans." + this$0.getConfig().getRedis().getInstanceName();
    }
    
    private static final boolean setup$lambda$3$lambda$2(final SessionFactory $this$toTerminable) {
        Intrinsics.checkNotNullParameter((Object)$this$toTerminable, "$this$toTerminable");
        return $this$toTerminable.isClosed();
    }
    
    private static final Unit setup$lambda$5$lambda$4(final RedissonClient $it, final RedissonClient $this$toTerminable) {
        $it.shutdown();
        return Unit.INSTANCE;
    }
    
    private static final boolean wipeRedis$lambda$6(final DataService this$0, final String it) {
        Intrinsics.checkNotNull((Object)it);
        return StringsKt.startsWith$default(it, this$0.getRedisKey(), false, 2, (Object)null);
    }
    
    private static final Object read$lambda$7(final Function1 $action, final DataService this$0, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        $this$openSession.getSession().setDefaultReadOnly(true);
        return $action.invoke((Object)this$0.new ReadSession($this$openSession));
    }
    
    private static final Object modify$lambda$8(final Function1 $action, final DataService this$0, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        return $action.invoke((Object)this$0.new ModifySession($this$openSession));
    }
    
    private static final Unit saveKill$lambda$14$lambda$12(final Ref.BooleanRef $killerHasClan, final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        $killerHasClan.element = (it.getClan() != null);
        it.setTotalKills(it.getTotalKills() + 1);
        return Unit.INSTANCE;
    }
    
    private static final Unit saveKill$lambda$14$lambda$13(final Ref.BooleanRef $victimHasClan, final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        $victimHasClan.element = (it.getClan() != null);
        it.setTotalDeaths(it.getTotalDeaths() + 1);
        return Unit.INSTANCE;
    }
    
    private static final PlayerData saveKill$lambda$14(final PlayerKill $playerKill, final Ref.BooleanRef $killerHasClan, final Ref.BooleanRef $victimHasClan, final ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        $this$modify.player($playerKill.getKillerUuid(), (Function1<? super PlayerData, Unit>)DataService::saveKill$lambda$14$lambda$12);
        return $this$modify.player($playerKill.getVictimUuid(), (Function1<? super PlayerData, Unit>)DataService::saveKill$lambda$14$lambda$13);
    }
    
    public static final /* synthetic */ Provider access$getClanController$p(final DataService $this) {
        return $this.clanController;
    }
    
    public static final /* synthetic */ Server access$getServer$p(final DataService $this) {
        return $this.server;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0080\u0001
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0011
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010	
                                                       \u0000
                                                       \u0002\u0010 
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	J\u0010\u0010
                                                       \u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u000bJ \u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u00170\u00162\u0006\u0010\u0012\u001a\u00020\u000bJ'\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u000b2\u0012\u0010\u001b\u001a
                                                       \u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c"\u00020\u001d¢\u0006\u0002\u0010\u001eJ'\u0010\u0019\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00072\u0012\u0010\u001b\u001a
                                                       \u0012\u0006\b\u0001\u0012\u00020!0\u001c"\u00020!¢\u0006\u0002\u0010"J\u0010\u0010#\u001a\u0004\u0018\u00010\u000b2\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020\u000bJ\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0)2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rJ\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006.""" }, d2 = { "Lru/elementcraft/clans/controller/DataService$ReadSession;", "", "session", "Lru/elementcraft/clans/controller/DataService$SessionEnvironment;", "<init>", "(Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/DataService$SessionEnvironment;)V", "player", "Lru/elementcraft/clans/model/entity/PlayerData;", "playerUuid", "Ljava/util/UUID;", "clanById", "Lru/elementcraft/clans/model/entity/ClanData;", "clanId", "", "clanByName", "name", "", "findLeaderData", "clanData", "findLeaderPlayer", "Lorg/bukkit/OfflinePlayer;", "findOnlineMembers", "Lkotlin/sequences/Sequence;", "Lkotlin/Pair;", "Lorg/bukkit/entity/Player;", "createSnapshot", "Lru/elementcraft/clans/model/ClanDataSnapshot;", "parameters", "", "Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;", "(Lru/elementcraft/clans/model/entity/ClanData;[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;", "Lru/elementcraft/clans/model/PlayerDataSnapshot;", "playerData", "Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;", "(Lru/elementcraft/clans/model/entity/PlayerData;[Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;)Lru/elementcraft/clans/model/PlayerDataSnapshot;", "getFactionLeaderClan", "faction", "Lru/elementcraft/clans/model/Faction;", "getExperienceTopPosition", "", "getClansTopByExperience", "", "skip", "limit", "clans", "Ljava/util/stream/Stream;", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            DataService.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 DataService.kt
                            ru/elementcraft/clans/controller/DataService$ReadSession
                            + 2 fake.kt
                            kotlin/jvm/internal/FakeKt
                            + 3 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,439:1
                            1#2:440
                            1557#3:441
                            1628#3,3:442
                            *S KotlinDebug
                            *F
                            + 1 DataService.kt
                            ru/elementcraft/clans/controller/DataService$ReadSession
                            *L
                            272#1:441
                            272#1:442,3
                            *E
                            """ })
    public class ReadSession
    {
        @NotNull
        private final SessionEnvironment session;
        
        public ReadSession(final SessionEnvironment session) {
            Intrinsics.checkNotNullParameter((Object)session, "session");
            this.session = session;
        }
        
        @NotNull
        public final PlayerData player(@NotNull final UUID playerUuid) {
            Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
            return this.session.getOrCreate((kotlin.reflect.KClass<PlayerData>)Reflection.getOrCreateKotlinClass((Class)PlayerData.class), playerUuid, ReadSession::player$lambda$0);
        }
        
        @Nullable
        public final ClanData clanById(final int clanId) {
            return this.session.get((kotlin.reflect.KClass<ClanData>)Reflection.getOrCreateKotlinClass((Class)ClanData.class), clanId);
        }
        
        @Nullable
        public final ClanData clanByName(@NotNull final String name) {
            Intrinsics.checkNotNullParameter((Object)name, "name");
            final SessionEnvironment session = this.session;
            final String query = "from ClanData where lower(name) = :name";
            final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass((Class)ClanData.class);
            final Pair[] parameters = { null };
            final int n = 0;
            final String s = "name";
            final String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
            parameters[n] = TuplesKt.to((Object)s, (Object)lowerCase);
            return (ClanData)session.createQuery(query, (kotlin.reflect.KClass<Object>)orCreateKotlinClass, (Pair<String, ?>[])parameters).uniqueResult();
        }
        
        @Nullable
        public final PlayerData findLeaderData(@NotNull final ClanData clanData) {
            Intrinsics.checkNotNullParameter((Object)clanData, "clanData");
            for (final Object next : clanData.getPlayers()) {
                final PlayerData it = (PlayerData)next;
                final int n = 0;
                if (it.getRole() == MemberRole.LEADER) {
                    return (PlayerData)next;
                }
            }
            return null;
        }
        
        @Nullable
        public final OfflinePlayer findLeaderPlayer(@NotNull final ClanData clanData) {
            Intrinsics.checkNotNullParameter((Object)clanData, "clanData");
            final PlayerData leaderData = this.findLeaderData(clanData);
            if (leaderData != null) {
                final UUID uuid = leaderData.getUuid();
                if (uuid != null) {
                    final UUID uuid2 = uuid;
                    final DataService this$0 = DataService.this;
                    final UUID it = uuid2;
                    final int n = 0;
                    return DataService.access$getServer$p(this$0).getOfflinePlayer(it);
                }
            }
            return null;
        }
        
        @NotNull
        public final Sequence<Pair<PlayerData, Player>> findOnlineMembers(@NotNull final ClanData clanData) {
            Intrinsics.checkNotNullParameter((Object)clanData, "clanData");
            return (Sequence<Pair<PlayerData, Player>>)SequencesKt.mapNotNull(CollectionsKt.asSequence((Iterable)clanData.getPlayers()), ReadSession::findOnlineMembers$lambda$5);
        }
        
        @NotNull
        public final ClanDataSnapshot createSnapshot(@NotNull final ClanData clanData, @NotNull final ClanDataSnapshot.Parameters... parameters) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "clanData"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* parameters */
            //     7: ldc_w           "parameters"
            //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    13: aload_1         /* clanData */
            //    14: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getName:()Ljava/lang/String;
            //    17: dup            
            //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    21: astore_3       
            //    22: aload_1         /* clanData */
            //    23: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getDisplayName:()Lnet/kyori/adventure/text/Component;
            //    26: dup            
            //    27: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    30: astore          4
            //    32: aload_1         /* clanData */
            //    33: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getFaction:()Lru/elementcraft/clans/model/Faction;
            //    36: dup            
            //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    40: astore          5
            //    42: aload_1         /* clanData */
            //    43: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getExperience:()D
            //    46: dstore          6
            //    48: aload_0         /* this */
            //    49: aload_1         /* clanData */
            //    50: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.getExperienceTopPosition:(Lru/elementcraft/clans/model/entity/ClanData;)J
            //    53: lstore          8
            //    55: aload_0         /* this */
            //    56: getfield        ru/elementcraft/clans/controller/DataService$ReadSession.this$0:Lru/elementcraft/clans/controller/DataService;
            //    59: invokestatic    ru/elementcraft/clans/controller/DataService.access$getClanController$p:(Lru/elementcraft/clans/controller/DataService;)Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;
            //    62: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/inject/Provider.get:()Ljava/lang/Object;
            //    67: checkcast       Lru/elementcraft/clans/controller/ClanController;
            //    70: aload_1         /* clanData */
            //    71: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getId:()Ljava/lang/Integer;
            //    74: dup            
            //    75: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    78: invokevirtual   java/lang/Integer.intValue:()I
            //    81: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanRatingTopPosition:(I)Ljava/lang/Integer;
            //    86: astore          10
            //    88: aload_0         /* this */
            //    89: getfield        ru/elementcraft/clans/controller/DataService$ReadSession.this$0:Lru/elementcraft/clans/controller/DataService;
            //    92: invokestatic    ru/elementcraft/clans/controller/DataService.access$getClanController$p:(Lru/elementcraft/clans/controller/DataService;)Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;
            //    95: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/inject/Provider.get:()Ljava/lang/Object;
            //   100: checkcast       Lru/elementcraft/clans/controller/ClanController;
            //   103: aload_1         /* clanData */
            //   104: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getExperience:()D
            //   107: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanLevel:(D)I
            //   112: istore          11
            //   114: aload_1         /* clanData */
            //   115: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getCreationDate:()Ljava/time/Instant;
            //   118: astore          12
            //   120: aload_1         /* clanData */
            //   121: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getBalance:()J
            //   124: lstore          13
            //   126: aload_1         /* clanData */
            //   127: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getFriendlyFireEnabled:()Z
            //   130: istore          15
            //   132: aload_1         /* clanData */
            //   133: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getExperienceBoostCount:()I
            //   136: istore          16
            //   138: aload_1         /* clanData */
            //   139: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.isFactionLeaderPrefixEnabled:()Ljava/lang/Boolean;
            //   142: astore          17
            //   144: aload_2         /* parameters */
            //   145: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_TOTAL_RATING:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
            //   148: invokestatic    kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
            //   151: ifeq            192
            //   154: aload_0         /* this */
            //   155: getfield        ru/elementcraft/clans/controller/DataService$ReadSession.this$0:Lru/elementcraft/clans/controller/DataService;
            //   158: invokestatic    ru/elementcraft/clans/controller/DataService.access$getClanController$p:(Lru/elementcraft/clans/controller/DataService;)Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;
            //   161: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/inject/Provider.get:()Ljava/lang/Object;
            //   166: checkcast       Lru/elementcraft/clans/controller/ClanController;
            //   169: aload_1         /* clanData */
            //   170: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getId:()Ljava/lang/Integer;
            //   173: dup            
            //   174: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   177: invokevirtual   java/lang/Integer.intValue:()I
            //   180: invokeinterface ru/elementcraft/clans/controller/ClanController.getClanTotalRating:(I)Ljava/lang/Long;
            //   185: dup            
            //   186: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   189: goto            193
            //   192: aconst_null    
            //   193: astore          18
            //   195: aload_2         /* parameters */
            //   196: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_LEADER_DATA:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
            //   199: invokestatic    kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
            //   202: ifeq            213
            //   205: aload_0         /* this */
            //   206: aload_1         /* clanData */
            //   207: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.findLeaderPlayer:(Lru/elementcraft/clans/model/entity/ClanData;)Lorg/bukkit/OfflinePlayer;
            //   210: goto            214
            //   213: aconst_null    
            //   214: astore          19
            //   216: aload_2         /* parameters */
            //   217: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS_COUNT:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
            //   220: invokestatic    kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
            //   223: ifeq            241
            //   226: aload_1         /* clanData */
            //   227: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
            //   230: invokeinterface java/util/Set.size:()I
            //   235: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   238: goto            242
            //   241: aconst_null    
            //   242: astore          20
            //   244: aload_2         /* parameters */
            //   245: getstatic       ru/elementcraft/clans/model/ClanDataSnapshot$Parameters.FETCH_MEMBERS:Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
            //   248: invokestatic    kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
            //   251: ifeq            365
            //   254: aload_1         /* clanData */
            //   255: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
            //   258: checkcast       Ljava/lang/Iterable;
            //   261: astore          $this$map$iv
            //   263: iconst_0       
            //   264: istore          $i$f$map
            //   266: aload           $this$map$iv
            //   268: astore          24
            //   270: new             Ljava/util/ArrayList;
            //   273: dup            
            //   274: aload           $this$map$iv
            //   276: bipush          10
            //   278: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   281: invokespecial   java/util/ArrayList.<init>:(I)V
            //   284: checkcast       Ljava/util/Collection;
            //   287: astore          destination$iv$iv
            //   289: iconst_0       
            //   290: istore          $i$f$mapTo
            //   292: aload           $this$mapTo$iv$iv
            //   294: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   299: astore          27
            //   301: aload           27
            //   303: invokeinterface java/util/Iterator.hasNext:()Z
            //   308: ifeq            356
            //   311: aload           27
            //   313: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   318: astore          item$iv$iv
            //   320: aload           destination$iv$iv
            //   322: aload           item$iv$iv
            //   324: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
            //   327: astore          29
            //   329: astore          31
            //   331: iconst_0       
            //   332: istore          $i$a$-map-DataService$ReadSession$createSnapshot$1
            //   334: aload_0         /* this */
            //   335: aload           it
            //   337: iconst_0       
            //   338: anewarray       Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;
            //   341: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.createSnapshot:(Lru/elementcraft/clans/model/entity/PlayerData;[Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;)Lru/elementcraft/clans/model/PlayerDataSnapshot;
            //   344: aload           31
            //   346: swap           
            //   347: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   352: pop            
            //   353: goto            301
            //   356: aload           destination$iv$iv
            //   358: checkcast       Ljava/util/List;
            //   361: nop            
            //   362: goto            368
            //   365: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //   368: astore          21
            //   370: new             Lru/elementcraft/clans/model/ClanDataSnapshot;
            //   373: dup            
            //   374: aload_3        
            //   375: aload           4
            //   377: aload           5
            //   379: dload           6
            //   381: lload           8
            //   383: aload           18
            //   385: aload           10
            //   387: iload           11
            //   389: aload           21
            //   391: checkcast       Ljava/util/Collection;
            //   394: aload           20
            //   396: aload           19
            //   398: aload           12
            //   400: lload           13
            //   402: iload           15
            //   404: iload           16
            //   406: aload           17
            //   408: invokespecial   ru/elementcraft/clans/model/ClanDataSnapshot.<init>:(Ljava/lang/String;Lnet/kyori/adventure/text/Component;Lru/elementcraft/clans/model/Faction;DJLjava/lang/Long;Ljava/lang/Integer;ILjava/util/Collection;Ljava/lang/Integer;Lorg/bukkit/OfflinePlayer;Ljava/time/Instant;JZILjava/lang/Boolean;)V
            //   411: areturn        
            //    MethodParameters:
            //  Name        Flags  
            //  ----------  -----
            //  clanData    
            //  parameters  
            //    StackMapTable: 00 0A FF 00 C0 00 0F 07 00 02 07 00 89 07 01 5C 07 00 A1 07 01 5E 07 01 60 03 04 07 00 8B 01 07 01 62 04 01 01 07 01 64 00 00 40 07 01 66 FC 00 13 07 01 66 40 07 00 EE FC 00 1A 07 00 EE 40 07 00 8B FF 00 3A 00 19 07 00 02 07 00 89 07 01 5C 07 00 A1 07 01 5E 07 01 60 03 04 07 00 8B 01 07 01 62 04 01 01 07 01 64 07 01 66 07 00 EE 07 00 8B 00 07 00 C2 01 07 00 C2 07 01 81 01 07 00 C8 00 00 36 FF 00 08 00 12 07 00 02 07 00 89 07 01 5C 07 00 A1 07 01 5E 07 01 60 03 04 07 00 8B 01 07 01 62 04 01 01 07 01 64 07 01 66 07 00 EE 07 00 8B 00 00 42 07 01 89
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
            //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        public final PlayerDataSnapshot createSnapshot(@NotNull final PlayerData playerData, @NotNull final PlayerDataSnapshot.Parameters... parameters) {
            Intrinsics.checkNotNullParameter((Object)playerData, "playerData");
            Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
            final UUID uuid = playerData.getUuid();
            Intrinsics.checkNotNull((Object)uuid);
            final UUID uuid2 = uuid;
            final MemberRole role = playerData.getRole();
            final boolean muted = playerData.getMuted();
            final double experienceGainedForCurrentClan = playerData.getExperienceGainedForCurrentClan();
            final Instant clanJoinDate = playerData.getClanJoinDate();
            final int totalDeaths = playerData.getTotalDeaths();
            final int totalKills = playerData.getTotalKills();
            final boolean clanEffectsEnabled = playerData.getClanEffectsEnabled();
            String prefix;
            if (ArraysKt.contains((Object[])parameters, (Object)PlayerDataSnapshot.Parameters.FETCH_LUCK_PERMS_PREFIX)) {
                final UserManager userManager = LuckPermsProvider.get().getUserManager();
                Intrinsics.checkNotNullExpressionValue((Object)userManager, "getUserManager(...)");
                final UUID uuid3 = playerData.getUuid();
                Intrinsics.checkNotNull((Object)uuid3);
                prefix = ExtensionsKt.getPrefix(ExtensionsKt.getOrLoadUser(userManager, uuid3));
            }
            else {
                prefix = null;
            }
            final String luckPermsPrefix = prefix;
            String fetchTextureValueFromOfflineUuid;
            if (ArraysKt.contains((Object[])parameters, (Object)PlayerDataSnapshot.Parameters.FETCH_HEAD_TEXTURE)) {
                final MojangUtil.Companion companion = MojangUtil.Companion;
                final UUID uuid4 = playerData.getUuid();
                Intrinsics.checkNotNull((Object)uuid4);
                fetchTextureValueFromOfflineUuid = companion.fetchTextureValueFromOfflineUuid(uuid4);
            }
            else {
                fetchTextureValueFromOfflineUuid = null;
            }
            final String headTexture = fetchTextureValueFromOfflineUuid;
            Long value;
            if (ArraysKt.contains((Object[])parameters, (Object)PlayerDataSnapshot.Parameters.FETCH_TOTAL_RATING)) {
                final ClanController clanController = (ClanController)DataService.access$getClanController$p(DataService.this).get();
                final UUID uuid5 = playerData.getUuid();
                Intrinsics.checkNotNull((Object)uuid5);
                value = clanController.getPlayerTotalRating(uuid5);
            }
            else {
                value = null;
            }
            final Long totalRating = value;
            Integer clanId;
            if (ArraysKt.contains((Object[])parameters, (Object)PlayerDataSnapshot.Parameters.FETCH_CLAN_ID)) {
                final ClanData clan = playerData.getClan();
                clanId = ((clan != null) ? clan.getId() : null);
            }
            else {
                clanId = null;
            }
            return new PlayerDataSnapshot(uuid2, clanId, role, muted, headTexture, totalRating, experienceGainedForCurrentClan, clanJoinDate, totalKills, totalDeaths, clanEffectsEnabled, luckPermsPrefix);
        }
        
        @Nullable
        public final ClanData getFactionLeaderClan(@NotNull final Faction faction) {
            Intrinsics.checkNotNullParameter((Object)faction, "faction");
            return (ClanData)this.session.createQuery("FROM ClanData WHERE faction = :faction ORDER BY experience DESC", (kotlin.reflect.KClass<Object>)Reflection.getOrCreateKotlinClass((Class)ClanData.class), TuplesKt.to((Object)"faction", (Object)faction)).setMaxResults(1).uniqueResult();
        }
        
        public final long getExperienceTopPosition(@NotNull final ClanData clanData) {
            Intrinsics.checkNotNullParameter((Object)clanData, "clanData");
            final Query it = this.session.createQuery("SELECT COUNT(*) FROM ClanData WHERE experience > :experience", (kotlin.reflect.KClass<Object>)Reflection.getOrCreateKotlinClass((Class)Long.TYPE), TuplesKt.to((Object)"experience", (Object)clanData.getExperience()));
            final int n = 0;
            return ((Number)it.uniqueResult()).longValue() + 1L;
        }
        
        @NotNull
        public final List<ClanData> getClansTopByExperience(final int skip, final int limit) {
            final List resultList = this.session.createQuery("FROM ClanData ORDER BY experience DESC", (kotlin.reflect.KClass<Object>)Reflection.getOrCreateKotlinClass((Class)ClanData.class)).setFirstResult(skip).setMaxResults(limit).getResultList();
            Intrinsics.checkNotNullExpressionValue((Object)resultList, "getResultList(...)");
            return resultList;
        }
        
        @NotNull
        public final Stream<ClanData> clans() {
            return this.session.all((kotlin.reflect.KClass<ClanData>)Reflection.getOrCreateKotlinClass((Class)ClanData.class));
        }
        
        private static final PlayerData player$lambda$0(final UUID $playerUuid) {
            return new PlayerData($playerUuid);
        }
        
        private static final Pair findOnlineMembers$lambda$5(final DataService this$0, final PlayerData playerData) {
            Intrinsics.checkNotNullParameter((Object)playerData, "playerData");
            final UUID uuid2 = playerData.getUuid();
            Pair to;
            if (uuid2 != null) {
                final UUID uuid = uuid2;
                final int n = 0;
                final Player player2 = DataService.access$getServer$p(this$0).getPlayer(uuid);
                if (player2 != null) {
                    final Player player = player2;
                    final int n2 = 0;
                    to = TuplesKt.to((Object)playerData, (Object)player);
                }
                else {
                    to = null;
                }
            }
            else {
                to = null;
            }
            return to;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000X
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0006
                                                       \u0002\b\u0003
                                                       \u0002\u0010\b
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J"\u0010\u0007\u001a\u00020\b2\u0006\u0010	\u001a\u00020
                                                       2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\fJ\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J/\u0010\u0014\u001a\u0002H\u0015"\u0004\b\u0000\u0010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u0002H\u00150\f¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\bJ\u0016\u0010!\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010"\u001a\u00020\u0011J\u000e\u0010#\u001a\u00020\r2\u0006\u0010"\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006$""" }, d2 = { "Lru/elementcraft/clans/controller/DataService$ModifySession;", "Lru/elementcraft/clans/controller/DataService$ReadSession;", "Lru/elementcraft/clans/controller/DataService;", "session", "Lru/elementcraft/clans/controller/DataService$SessionEnvironment;", "<init>", "(Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/controller/DataService$SessionEnvironment;)V", "player", "Lru/elementcraft/clans/model/entity/PlayerData;", "playerUuid", "Ljava/util/UUID;", "action", "Lkotlin/Function1;", "", "earnExperienceForClan", "playerData", "clanData", "Lru/elementcraft/clans/model/entity/ClanData;", "amount", "", "clanById", "T", "clanId", "", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "createClan", "name", "", "displayName", "Lnet/kyori/adventure/text/Component;", "faction", "Lru/elementcraft/clans/model/Faction;", "quitClan", "joinClan", "clan", "removeClan", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            DataService.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 DataService.kt
                            ru/elementcraft/clans/controller/DataService$ModifySession
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,439:1
                            1863#2,2:440
                            *S KotlinDebug
                            *F
                            + 1 DataService.kt
                            ru/elementcraft/clans/controller/DataService$ModifySession
                            *L
                            383#1:440,2
                            *E
                            """ })
    public final class ModifySession extends ReadSession
    {
        @NotNull
        private final SessionEnvironment session;
        
        public ModifySession(final SessionEnvironment session) {
            Intrinsics.checkNotNullParameter((Object)session, "session");
            super(session);
            this.session = session;
        }
        
        @NotNull
        public final PlayerData player(@NotNull final UUID playerUuid, @NotNull final Function1<? super PlayerData, Unit> action) {
            Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
            Intrinsics.checkNotNullParameter((Object)action, "action");
            final PlayerData player = this.player(playerUuid);
            action.invoke((Object)player);
            return player;
        }
        
        public final void earnExperienceForClan(@NotNull final PlayerData playerData, @NotNull final ClanData clanData, final double amount) {
            Intrinsics.checkNotNullParameter((Object)playerData, "playerData");
            Intrinsics.checkNotNullParameter((Object)clanData, "clanData");
            clanData.setExperience(clanData.getExperience() + amount);
            playerData.setExperienceGainedForCurrentClan(playerData.getExperienceGainedForCurrentClan() + amount);
        }
        
        public final <T> T clanById(final int clanId, @NotNull final Function1<? super ClanData, ? extends T> action) {
            Intrinsics.checkNotNullParameter((Object)action, "action");
            return (T)action.invoke((Object)this.clanById(clanId));
        }
        
        @NotNull
        public final ClanData createClan(@NotNull final String name, @NotNull final Component displayName, @NotNull final Faction faction) {
            Intrinsics.checkNotNullParameter((Object)name, "name");
            Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
            Intrinsics.checkNotNullParameter((Object)faction, "faction");
            final ClanData entity = new ClanData(name, displayName, faction);
            this.session.persist(entity);
            return entity;
        }
        
        public final void quitClan(@NotNull final PlayerData playerData) {
            Intrinsics.checkNotNullParameter((Object)playerData, "playerData");
            final ClanData clan = playerData.getClan();
            if (clan != null) {
                final ClanData it = clan;
                final int n = 0;
                it.getPlayers().remove(playerData);
            }
            playerData.setClan(null);
            playerData.setClanJoinDate(null);
            playerData.setExperienceGainedForCurrentClan(0.0);
            playerData.setRole(null);
            playerData.setClanEffectsEnabled(true);
            playerData.setMuted(false);
            playerData.setBoostsBought(0);
            playerData.setLevelsBought(0);
        }
        
        public final void joinClan(@NotNull final PlayerData player, @NotNull final ClanData clan) {
            Intrinsics.checkNotNullParameter((Object)player, "player");
            Intrinsics.checkNotNullParameter((Object)clan, "clan");
            player.setClan(clan);
            player.setRole(MemberRole.PLAYER);
            player.setClanJoinDate(Instant.now());
            clan.getPlayers().add(player);
        }
        
        public final void removeClan(@NotNull final ClanData clan) {
            Intrinsics.checkNotNullParameter((Object)clan, "clan");
            final Iterable $this$forEach$iv = CollectionsKt.toList((Iterable)clan.getPlayers());
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final PlayerData it = (PlayerData)element$iv;
                final int n = 0;
                this.quitClan(it);
            }
            this.session.remove(clan);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000h
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u0011
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\f\u001a\u0002H\r"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u0002H\r¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0001J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0001J)\u0010\u0013\u001a\u0004\u0018\u0001H\r"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00142\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0002\u0010\u0016J-\u0010\u0013\u001a\u0004\u0018\u0001H\r"\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00172\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0002\u0010\u0018J9\u0010\u0019\u001a\u0002H\r"\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00172\u0006\u0010\u0015\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\r0\u001b¢\u0006\u0002\u0010\u001cJ$\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\r0\u001e"\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0017J$\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\r0 "\b\b\u0000\u0010\r*\u00020\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\r0"J,\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\r0 "\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H\r0\u0017J]\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\r0 "\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H\r0\u00172*\u0010&\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010(0'"\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010(¢\u0006\u0002\u0010)J?\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020$2*\u0010&\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010(0'"\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010(¢\u0006\u0002\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020	8F¢\u0006\u0006\u001a\u0004\b
                                                       \u0010\u000b¨\u0006.""" }, d2 = { "Lru/elementcraft/clans/controller/DataService$SessionEnvironment;", "", "session", "Lru/elementcraft/commons/__libraries__/org/hibernate/Session;", "<init>", "(Lorg/hibernate/Session;)V", "getSession", "()Lorg/hibernate/Session;", "criteriaBuilder", "Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaBuilder;", "getCriteriaBuilder", "()Ljakarta/persistence/criteria/CriteriaBuilder;", "merge", "T", "entity", "(Ljava/lang/Object;)Ljava/lang/Object;", "remove", "", "persist", "get", "Ljava/lang/Class;", "id", "(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "getOrCreate", "creator", "Ljava/util/function/Supplier;", "(Lkotlin/reflect/KClass;Ljava/lang/Object;Ljava/util/function/Supplier;)Ljava/lang/Object;", "all", "Ljava/util/stream/Stream;", "createQuery", "Lru/elementcraft/commons/__libraries__/org/hibernate/query/Query;", "criteriaQuery", "Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery;", "query", "", "resultClass", "parameters", "", "Lkotlin/Pair;", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/Pair;)Lorg/hibernate/query/Query;", "createMutationQuery", "Lru/elementcraft/commons/__libraries__/org/hibernate/query/MutationQuery;", "hql", "(Ljava/lang/String;[Lkotlin/Pair;)Lorg/hibernate/query/MutationQuery;", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            DataService.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 DataService.kt
                            ru/elementcraft/clans/controller/DataService$SessionEnvironment
                            + 2 _Arrays.kt
                            kotlin/collections/ArraysKt___ArraysKt
                            *L
                            1#1,439:1
                            13402#2,2:440
                            13402#2,2:442
                            *S KotlinDebug
                            *F
                            + 1 DataService.kt
                            ru/elementcraft/clans/controller/DataService$SessionEnvironment
                            *L
                            428#1:440,2
                            434#1:442,2
                            *E
                            """ })
    public static final class SessionEnvironment
    {
        @NotNull
        private final Session session;
        
        public SessionEnvironment(@NotNull final Session session) {
            Intrinsics.checkNotNullParameter((Object)session, "session");
            this.session = session;
        }
        
        @NotNull
        public final Session getSession() {
            return this.session;
        }
        
        @NotNull
        public final CriteriaBuilder getCriteriaBuilder() {
            final HibernateCriteriaBuilder criteriaBuilder = this.session.getCriteriaBuilder();
            Intrinsics.checkNotNullExpressionValue((Object)criteriaBuilder, "getCriteriaBuilder(...)");
            return (CriteriaBuilder)criteriaBuilder;
        }
        
        public final <T> T merge(final T entity) {
            return (T)this.session.merge((Object)entity);
        }
        
        public final void remove(@NotNull final Object entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            this.session.remove(entity);
        }
        
        public final void persist(@NotNull final Object entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            this.session.persist(entity);
        }
        
        @Nullable
        public final <T> T get(@NotNull final Class<T> entity, @NotNull final Object id) {
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter(id, "id");
            return (T)this.session.get((Class)entity, id);
        }
        
        @Nullable
        public final <T> T get(@NotNull final KClass<T> entity, @NotNull final Object id) {
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter(id, "id");
            return this.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass)entity), id);
        }
        
        @NotNull
        public final <T> T getOrCreate(@NotNull final KClass<T> entity, @NotNull final Object id, @NotNull final Supplier<T> creator) {
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter((Object)creator, "creator");
            T t;
            if ((t = this.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass)entity), id)) == null) {
                t = this.merge(creator.get());
            }
            return t;
        }
        
        @NotNull
        public final <T> Stream<T> all(@NotNull final KClass<T> entity) {
            Intrinsics.checkNotNullParameter((Object)entity, "entity");
            final CriteriaQuery query = this.getCriteriaBuilder().createQuery(JvmClassMappingKt.getJavaClass((KClass)entity));
            final CriteriaQuery select = query.select((Selection)query.from(JvmClassMappingKt.getJavaClass((KClass)entity)));
            Intrinsics.checkNotNullExpressionValue((Object)select, "select(...)");
            final Stream resultStream = this.createQuery((ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery<Object>)select).getResultStream();
            Intrinsics.checkNotNullExpressionValue((Object)resultStream, "getResultStream(...)");
            return resultStream;
        }
        
        @NotNull
        public final <T> Query<T> createQuery(@NotNull final CriteriaQuery<T> criteriaQuery) {
            Intrinsics.checkNotNullParameter((Object)criteriaQuery, "criteriaQuery");
            final Query query = this.session.createQuery((CriteriaQuery)criteriaQuery);
            Intrinsics.checkNotNullExpressionValue((Object)query, "createQuery(...)");
            return (Query<T>)query;
        }
        
        @NotNull
        public final <T> Query<T> createQuery(@NotNull final String query, @NotNull final KClass<T> resultClass) {
            Intrinsics.checkNotNullParameter((Object)query, "query");
            Intrinsics.checkNotNullParameter((Object)resultClass, "resultClass");
            final Query query2 = this.session.createQuery(query, JvmClassMappingKt.getJavaClass((KClass)resultClass));
            Intrinsics.checkNotNullExpressionValue((Object)query2, "createQuery(...)");
            return (Query<T>)query2;
        }
        
        @NotNull
        public final <T> Query<T> createQuery(@NotNull final String query, @NotNull final KClass<T> resultClass, @NotNull final Pair<String, ?>... parameters) {
            Intrinsics.checkNotNullParameter((Object)query, "query");
            Intrinsics.checkNotNullParameter((Object)resultClass, "resultClass");
            Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
            final Query it;
            final Query query2 = it = this.createQuery(query, resultClass);
            final int n = 0;
            final Object[] $this$forEach$iv = parameters;
            final int $i$f$forEach = 0;
            for (int i = 0; i < $this$forEach$iv.length; ++i) {
                final Pair param;
                final Object element$iv = param = (Pair)$this$forEach$iv[i];
                final int n2 = 0;
                it.setParameter((String)param.getFirst(), param.getSecond());
            }
            return (Query<T>)query2;
        }
        
        @NotNull
        public final MutationQuery createMutationQuery(@NotNull final String hql, @NotNull final Pair<String, ?>... parameters) {
            Intrinsics.checkNotNullParameter((Object)hql, "hql");
            Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
            final MutationQuery query = this.session.createMutationQuery(hql);
            final Object[] $this$forEach$iv = parameters;
            final int $i$f$forEach = 0;
            for (int i = 0; i < $this$forEach$iv.length; ++i) {
                final Pair it;
                final Object element$iv = it = (Pair)$this$forEach$iv[i];
                final int n = 0;
                query.setParameter((String)it.getFirst(), it.getSecond());
            }
            Intrinsics.checkNotNull((Object)query);
            return query;
        }
    }
}
