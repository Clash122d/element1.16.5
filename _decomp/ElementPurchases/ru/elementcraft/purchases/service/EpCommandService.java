// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.purchases.service;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseField;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTable;
import kotlin.text.StringsKt;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.purchases.events.PlayerPurchaseEvent;
import org.bukkit.event.Event;
import java.util.Arrays;
import org.bukkit.ChatColor;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.UpdateBuilder;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.List;
import java.time.Duration;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Set;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationSerializer;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.litecommands.argument.joiner.Joiner;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import java.io.IOException;
import java.sql.SQLException;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.DaoManager;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitOnlyPlayerContextual;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import java.time.format.DateTimeFormatter;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import ru.elementcraft.purchases.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Permission({ "ep.admin" })
@Route(name = "ep")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000V
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u001c
                                                   \u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001*B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\u001c\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\u00152\b\b\u0001\u0010\u001a\u001a\u00020\u0015H\u0007J\u0014\u0010\u001b\u001a\u00020\u00172
                                                   \b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0007J\u0014\u0010\u001d\u001a\u00020\u00172
                                                   \b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0007J(\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2
                                                   \b\u0001\u0010!\u001a\u0004\u0018\u00010\u00152
                                                   \b\u0001\u0010"\u001a\u0004\u0018\u00010\u0015H\u0007J\u0016\u0010#\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150%H\u0002J\u0018\u0010&\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\u0018\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\r\u001a
                                                    \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\u0010\u001a
                                                    \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\u0011\u001a
                                                    \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082.¢\u0006\u0002
                                                   \u0000¨\u0006+""" }, d2 = { "Lru/elementcraft/purchases/service/EpCommandService;", "", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/purchases/Configuration;", "logger", "Lorg/slf4j/Logger;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;Lorg/bukkit/plugin/Plugin;)V", "fileNameFormat", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "timeFormat", "reportNameFormat", "dao", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;", "Lru/elementcraft/purchases/service/EpCommandService$Purchase;", "", "setup", "", "add", "buyer", "item", "statsItem", "duration", "statsPlayer", "renameItem", "sender", "Lorg/bukkit/command/CommandSender;", "oldItem", "newItem", "createReport", "contents", "", "writeLog", "writeToFile", "localFilePath", "content", "Purchase", "element-purchases" })
@SourceDebugExtension({ """
                        SMAP
                        EpCommandService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 EpCommandService.kt
                        ru/elementcraft/purchases/service/EpCommandService
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        *L
                        1#1,228:1
                        1611#2,9:229
                        1863#2:238
                        1864#2:240
                        1620#2:241
                        1557#2:242
                        1628#2,3:243
                        774#2:246
                        865#2,2:247
                        1782#2,4:249
                        739#2,9:253
                        1#3:239
                        37#4:262
                        36#4,3:263
                        *S KotlinDebug
                        *F
                        + 1 EpCommandService.kt
                        ru/elementcraft/purchases/service/EpCommandService
                        *L
                        110#1:229,9
                        110#1:238
                        110#1:240
                        110#1:241
                        111#1:242
                        111#1:243,3
                        112#1:246
                        112#1:247,2
                        118#1:249,4
                        203#1:253,9
                        110#1:239
                        203#1:262
                        203#1:263,3
                        *E
                        """ })
public final class EpCommandService
{
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Logger logger;
    @NotNull
    private final Plugin plugin;
    private final DateTimeFormatter fileNameFormat;
    private final DateTimeFormatter timeFormat;
    private final DateTimeFormatter reportNameFormat;
    private Dao<Purchase, String> dao;
    
    @Inject
    public EpCommandService(@NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Logger logger, @NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.server = server;
        this.configurationProvider = configurationProvider;
        this.logger = logger;
        this.plugin = plugin;
        this.fileNameFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy", new Locale("ru", "RU"));
        this.timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss", new Locale("ru", "RU"));
        this.reportNameFormat = DateTimeFormatter.ofPattern("HH:mm:ss dd.MM.yyyy", new Locale("ru", "RU"));
    }
    
    public final void setup() {
        LiteBukkitFactory.builder(this.server, "ElementPurchases").contextualBind((Class)Player.class, (Contextual)new BukkitOnlyPlayerContextual((Object)"&c\u042d\u0442\u0430 \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u043e\u0432!")).commandInstance(new Object[] { this }).register();
        final ConnectionSource connectionSource = DatabaseHelper.Companion.mariadbConnectionSource(((Configuration)this.configurationProvider.get()).getMariadb());
        this.dao = (Dao<Purchase, String>)DaoManager.createDao(connectionSource, (Class)Purchase.class);
        try {
            Dao<Purchase, String> dao;
            if ((dao = this.dao) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dao");
                dao = null;
            }
            dao.queryForId((Object)"dkjk");
        }
        catch (final Throwable e) {
            TableUtils.createTableIfNotExists(connectionSource, (Class)Purchase.class);
        }
    }
    
    @Async
    @Execute(route = "add")
    public final void add(@Arg @NotNull final String buyer, @Arg @NotNull final String item) {
        Intrinsics.checkNotNullParameter((Object)buyer, "buyer");
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Bukkit.getScheduler().runTask(this.plugin, EpCommandService::add$lambda$0);
        final Purchase purchase = new Purchase();
        purchase.setBuyerNickname(buyer);
        purchase.setItem(item);
        purchase.setDate(System.currentTimeMillis());
        try {
            Dao<Purchase, String> dao;
            if ((dao = this.dao) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dao");
                dao = null;
            }
            dao.create((Object)purchase);
        }
        catch (final SQLException e) {
            this.logger.error("Failed to save purchase to database", (Throwable)e);
            return;
        }
        try {
            this.writeLog(buyer, item);
        }
        catch (final IOException e2) {
            this.logger.error("Failed to write purchase log", (Throwable)e2);
        }
    }
    
    @Async
    @Execute(route = "stats items")
    public final void statsItem(@Joiner @Nullable final String duration) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* duration */
        //     2: dup            
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //     6: invokestatic    ru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/DurationSerializer.deserialize:(Ljava/lang/String;)Ljava/time/Duration;
        //     9: dup            
        //    10: ldc_w           "deserialize(...)"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: astore_2        /* deserializedDuration */
        //    17: invokestatic    java/lang/System.currentTimeMillis:()J
        //    20: lstore_3        /* now */
        //    21: aload_0         /* this */
        //    22: getfield        ru/elementcraft/purchases/service/EpCommandService.dao:Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;
        //    25: dup            
        //    26: ifnonnull       36
        //    29: pop            
        //    30: ldc             "dao"
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    35: aconst_null    
        //    36: invokeinterface ru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao.queryBuilder:()Lru/elementcraft/commons/__libraries__/com/j256/ormlite/stmt/QueryBuilder;
        //    41: invokevirtual   ru/elementcraft/commons/__libraries__/com/j256/ormlite/stmt/QueryBuilder.where:()Lru/elementcraft/commons/__libraries__/com/j256/ormlite/stmt/Where;
        //    44: ldc_w           "date"
        //    47: lload_3         /* now */
        //    48: aload_2         /* deserializedDuration */
        //    49: invokevirtual   java/time/Duration.toMillis:()J
        //    52: lsub           
        //    53: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    56: lload_3         /* now */
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: invokevirtual   ru/elementcraft/commons/__libraries__/com/j256/ormlite/stmt/Where.between:(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/com/j256/ormlite/stmt/Where;
        //    63: invokevirtual   ru/elementcraft/commons/__libraries__/com/j256/ormlite/stmt/Where.query:()Ljava/util/List;
        //    66: astore          purchases
        //    68: aload           purchases
        //    70: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    73: aload           purchases
        //    75: checkcast       Ljava/lang/Iterable;
        //    78: astore          $this$mapNotNull$iv
        //    80: iconst_0       
        //    81: istore          $i$f$mapNotNull
        //    83: aload           $this$mapNotNull$iv
        //    85: astore          9
        //    87: new             Ljava/util/ArrayList;
        //    90: dup            
        //    91: invokespecial   java/util/ArrayList.<init>:()V
        //    94: checkcast       Ljava/util/Collection;
        //    97: astore          destination$iv$iv
        //    99: iconst_0       
        //   100: istore          $i$f$mapNotNullTo
        //   102: aload           $this$mapNotNullTo$iv$iv
        //   104: astore          $this$forEach$iv$iv$iv
        //   106: iconst_0       
        //   107: istore          $i$f$forEach
        //   109: aload           $this$forEach$iv$iv$iv
        //   111: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   116: astore          14
        //   118: aload           14
        //   120: invokeinterface java/util/Iterator.hasNext:()Z
        //   125: ifeq            186
        //   128: aload           14
        //   130: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   135: astore          element$iv$iv$iv
        //   137: aload           element$iv$iv$iv
        //   139: astore          element$iv$iv
        //   141: iconst_0       
        //   142: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   144: aload           element$iv$iv
        //   146: checkcast       Lru/elementcraft/purchases/service/EpCommandService$Purchase;
        //   149: astore          it
        //   151: iconst_0       
        //   152: istore          $i$a$-mapNotNull-EpCommandService$statsItem$uniqueItems$1
        //   154: aload           it
        //   156: invokevirtual   ru/elementcraft/purchases/service/EpCommandService$Purchase.getItem:()Ljava/lang/String;
        //   159: dup            
        //   160: ifnull          181
        //   163: astore          it$iv$iv
        //   165: iconst_0       
        //   166: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   168: aload           destination$iv$iv
        //   170: aload           it$iv$iv
        //   172: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   177: pop            
        //   178: goto            182
        //   181: pop            
        //   182: nop            
        //   183: goto            118
        //   186: nop            
        //   187: aload           destination$iv$iv
        //   189: checkcast       Ljava/util/List;
        //   192: nop            
        //   193: checkcast       Ljava/lang/Iterable;
        //   196: astore          7
        //   198: nop            
        //   199: iconst_0       
        //   200: istore          $i$f$map
        //   202: aload           $this$map$iv
        //   204: astore          9
        //   206: new             Ljava/util/ArrayList;
        //   209: dup            
        //   210: aload           $this$map$iv
        //   212: bipush          10
        //   214: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   217: invokespecial   java/util/ArrayList.<init>:(I)V
        //   220: checkcast       Ljava/util/Collection;
        //   223: astore          destination$iv$iv
        //   225: iconst_0       
        //   226: istore          $i$f$mapTo
        //   228: aload           $this$mapTo$iv$iv
        //   230: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   235: astore          12
        //   237: aload           12
        //   239: invokeinterface java/util/Iterator.hasNext:()Z
        //   244: ifeq            294
        //   247: aload           12
        //   249: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   254: astore          item$iv$iv
        //   256: aload           destination$iv$iv
        //   258: aload           item$iv$iv
        //   260: checkcast       Ljava/lang/String;
        //   263: astore          14
        //   265: astore          22
        //   267: iconst_0       
        //   268: istore          $i$a$-map-EpCommandService$statsItem$uniqueItems$2
        //   270: aload           it
        //   272: checkcast       Ljava/lang/CharSequence;
        //   275: invokestatic    kotlin/text/StringsKt.trim:(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
        //   278: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   281: nop            
        //   282: aload           22
        //   284: swap           
        //   285: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   290: pop            
        //   291: goto            237
        //   294: aload           destination$iv$iv
        //   296: checkcast       Ljava/util/List;
        //   299: nop            
        //   300: checkcast       Ljava/lang/Iterable;
        //   303: astore          7
        //   305: nop            
        //   306: iconst_0       
        //   307: istore          $i$f$filter
        //   309: aload           $this$filter$iv
        //   311: astore          9
        //   313: new             Ljava/util/ArrayList;
        //   316: dup            
        //   317: invokespecial   java/util/ArrayList.<init>:()V
        //   320: checkcast       Ljava/util/Collection;
        //   323: astore          destination$iv$iv
        //   325: iconst_0       
        //   326: istore          $i$f$filterTo
        //   328: aload           $this$filterTo$iv$iv
        //   330: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   335: astore          12
        //   337: aload           12
        //   339: invokeinterface java/util/Iterator.hasNext:()Z
        //   344: ifeq            401
        //   347: aload           12
        //   349: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   354: astore          element$iv$iv
        //   356: aload           element$iv$iv
        //   358: checkcast       Ljava/lang/String;
        //   361: astore          it
        //   363: iconst_0       
        //   364: istore          $i$a$-filter-EpCommandService$statsItem$uniqueItems$3
        //   366: aload           it
        //   368: checkcast       Ljava/lang/CharSequence;
        //   371: invokeinterface java/lang/CharSequence.length:()I
        //   376: ifle            383
        //   379: iconst_1       
        //   380: goto            384
        //   383: iconst_0       
        //   384: nop            
        //   385: ifeq            337
        //   388: aload           destination$iv$iv
        //   390: aload           element$iv$iv
        //   392: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   397: pop            
        //   398: goto            337
        //   401: aload           destination$iv$iv
        //   403: checkcast       Ljava/util/List;
        //   406: nop            
        //   407: checkcast       Ljava/lang/Iterable;
        //   410: invokestatic    kotlin/collections/CollectionsKt.distinct:(Ljava/lang/Iterable;)Ljava/util/List;
        //   413: astore          uniqueItems
        //   415: new             Ljava/util/ArrayList;
        //   418: dup            
        //   419: aload           uniqueItems
        //   421: invokeinterface java/util/List.size:()I
        //   426: invokespecial   java/util/ArrayList.<init>:(I)V
        //   429: astore          reportContents
        //   431: aload           uniqueItems
        //   433: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   438: astore          8
        //   440: aload           8
        //   442: invokeinterface java/util/Iterator.hasNext:()Z
        //   447: ifeq            588
        //   450: aload           8
        //   452: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   457: checkcast       Ljava/lang/String;
        //   460: astore          item
        //   462: aload           purchases
        //   464: checkcast       Ljava/lang/Iterable;
        //   467: astore          $this$count$iv
        //   469: iconst_0       
        //   470: istore          $i$f$count
        //   472: aload           $this$count$iv
        //   474: instanceof      Ljava/util/Collection;
        //   477: ifeq            497
        //   480: aload           $this$count$iv
        //   482: checkcast       Ljava/util/Collection;
        //   485: invokeinterface java/util/Collection.isEmpty:()Z
        //   490: ifeq            497
        //   493: iconst_0       
        //   494: goto            568
        //   497: iconst_0       
        //   498: istore          count$iv
        //   500: aload           $this$count$iv
        //   502: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   507: astore          14
        //   509: aload           14
        //   511: invokeinterface java/util/Iterator.hasNext:()Z
        //   516: ifeq            566
        //   519: aload           14
        //   521: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   526: astore          element$iv
        //   528: aload           element$iv
        //   530: checkcast       Lru/elementcraft/purchases/service/EpCommandService$Purchase;
        //   533: astore          purchase
        //   535: iconst_0       
        //   536: istore          $i$a$-count-EpCommandService$statsItem$count$1
        //   538: aload           purchase
        //   540: invokevirtual   ru/elementcraft/purchases/service/EpCommandService$Purchase.getItem:()Ljava/lang/String;
        //   543: aload           item
        //   545: iconst_1       
        //   546: invokestatic    kotlin/text/StringsKt.equals:(Ljava/lang/String;Ljava/lang/String;Z)Z
        //   549: ifeq            509
        //   552: iinc            count$iv, 1
        //   555: iload           count$iv
        //   557: ifge            509
        //   560: invokestatic    kotlin/collections/CollectionsKt.throwCountOverflow:()V
        //   563: goto            509
        //   566: iload           count$iv
        //   568: istore          count
        //   570: aload           reportContents
        //   572: aload           item
        //   574: iload           count
        //   576: invokedynamic   BootstrapMethod #1, makeConcatWithConstants:(Ljava/lang/String;I)Ljava/lang/String;
        //   581: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   584: pop            
        //   585: goto            440
        //   588: aload_0         /* this */
        //   589: aload           reportContents
        //   591: checkcast       Ljava/lang/Iterable;
        //   594: invokespecial   ru/elementcraft/purchases/service/EpCommandService.createReport:(Ljava/lang/Iterable;)V
        //   597: goto            605
        //   600: astore_2        /* e */
        //   601: aload_2         /* e */
        //   602: invokevirtual   java/lang/Throwable.printStackTrace:()V
        //   605: return         
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  duration  
        //    StackMapTable: 00 13 FF 00 24 00 04 07 00 02 07 01 0F 07 01 36 04 00 01 07 00 C6 FF 00 51 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 00 07 01 57 01 07 01 57 07 01 5C 01 07 01 57 01 07 01 64 00 00 FF 00 3E 00 13 07 00 02 07 01 0F 07 01 36 04 07 01 62 00 07 01 57 01 07 01 57 07 01 5C 01 07 01 57 01 07 01 64 07 00 04 07 00 04 01 07 00 49 01 00 01 07 01 0F 00 FF 00 03 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 00 07 01 57 01 07 01 57 07 01 5C 01 07 01 57 01 07 01 64 00 00 FF 00 32 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 00 07 01 57 01 07 01 57 07 01 5C 01 07 01 64 00 07 00 04 00 00 38 2A FF 00 2D 00 0F 07 00 02 07 01 0F 07 01 36 04 07 01 62 00 07 01 57 01 07 01 57 07 01 5C 01 07 01 64 07 00 04 07 01 0F 01 00 00 40 01 FF 00 10 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 00 07 01 57 01 07 01 57 07 01 5C 01 07 01 64 00 07 00 04 00 00 FF 00 26 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 07 01 62 07 01 59 07 01 64 07 00 04 00 00 00 00 07 00 04 00 00 FF 00 38 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 07 01 62 07 01 59 07 01 64 07 01 0F 00 07 01 57 01 00 07 00 04 00 00 FF 00 0B 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 07 01 62 07 01 59 07 01 64 07 01 0F 00 07 01 57 01 01 07 01 64 00 00 38 FF 00 01 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 07 01 62 07 01 59 07 01 64 07 01 0F 00 07 01 57 01 00 07 00 04 00 01 01 FF 00 13 00 0E 07 00 02 07 01 0F 07 01 36 04 07 01 62 07 01 62 07 01 59 07 01 64 07 00 04 00 00 00 00 07 00 04 00 00 FF 00 0B 00 02 07 00 02 07 01 0F 00 01 07 00 81 FC 00 04 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  0      597    600    605    Ljava/lang/Throwable;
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
    
    @Async
    @Execute(route = "stats players")
    public final void statsPlayer(@Joiner @Nullable final String duration) {
        try {
            Intrinsics.checkNotNull((Object)duration);
            final Duration deserialize = DurationSerializer.deserialize(duration);
            Intrinsics.checkNotNullExpressionValue((Object)deserialize, "deserialize(...)");
            final Duration deserializedDuration = deserialize;
            final long now = System.currentTimeMillis();
            Dao<Purchase, String> dao;
            if ((dao = this.dao) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dao");
                dao = null;
            }
            final List purchases = dao.queryBuilder().where().between("date", (Object)(now - deserializedDuration.toMillis()), (Object)now).query();
            final ArrayList reportContents = new ArrayList(purchases.size());
            int index = 0;
            for (String player : (Set)purchases.stream().map(EpCommandService::statsPlayer$lambda$6).collect(Collectors.toUnmodifiableSet())) {
                ++index;
                reportContents.add(index + ". " + player);
                reportContents.add("\u0412\u0441\u0435\u0433\u043e \u043f\u043e\u043a\u0443\u043f\u043e\u043a: " + purchases.stream().filter(EpCommandService::statsPlayer$lambda$8).count());
                for (String item : ((Configuration)this.configurationProvider.get()).getItems()) {
                    final long count = purchases.stream().filter(EpCommandService::statsPlayer$lambda$10).filter(EpCommandService::statsPlayer$lambda$12).count();
                    if (count > 0L) {
                        reportContents.add(item + " - \u0445" + count);
                    }
                }
                reportContents.add("");
            }
            this.createReport(reportContents);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Async
    @Execute(route = "renameitem")
    public final void renameItem(@NotNull final CommandSender sender, @Arg @Nullable final String oldItem, @Arg @Nullable final String newItem) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        try {
            Dao<Purchase, String> dao;
            if ((dao = this.dao) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dao");
                dao = null;
            }
            final UpdateBuilder updateBuilder = dao.updateBuilder();
            updateBuilder.updateColumnValue("item", (Object)newItem);
            updateBuilder.where().eq("item", (Object)oldItem);
            final int update = updateBuilder.update();
            sender.sendMessage("\u041e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u043e " + update + " \u0437\u0430\u043f\u0438\u0441\u0435\u0439");
            sender.sendMessage("\u041d\u0435 \u0437\u0430\u0431\u0443\u0434\u044c \u0442\u0430\u043a\u0436\u0435 \u043e\u0431\u043d\u043e\u0432\u0438\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442 \u0432 \u043a\u043e\u043c\u0430\u043d\u0434\u0430\u0445 \u0438 \u0432 \u043a\u043e\u043d\u0444\u0438\u0433\u0435 EP");
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    private final void createReport(final Iterable<String> contents) {
        final String reportName = this.reportNameFormat.format(LocalDateTime.now(ZoneId.of(((Configuration)this.configurationProvider.get()).getTimezone())));
        for (String line : contents) {
            this.writeToFile("reports/" + reportName + ".txt", line);
        }
        this.logger.info(ChatColor.GREEN + "\u0421\u043e\u0445\u0440\u0430\u043d\u0435\u043d \u043e\u0442\u0447\u0451\u0442 " + ChatColor.YELLOW + reportName);
    }
    
    private final synchronized void writeLog(final String buyer, final String item) {
        final LocalDateTime currentTime = LocalDateTime.now(ZoneId.of(((Configuration)this.configurationProvider.get()).getTimezone()));
        final String localFilePath = "logs/" + this.fileNameFormat.format(currentTime) + ".txt";
        final String format = "[%s] \u0418\u0433\u0440\u043e\u043a %s \u043a\u0443\u043f\u0438\u043b \u043f\u0440\u0435\u0434\u043c\u0435\u0442 %s";
        final Object[] original = { this.timeFormat.format(currentTime), buyer, item };
        final String format2 = String.format(format, Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue((Object)format2, "format(...)");
        this.writeToFile(localFilePath, format2);
    }
    
    private final void writeToFile(final String localFilePath, final String content) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/purchases/service/EpCommandService.plugin:Lorg/bukkit/plugin/Plugin;
        //     4: invokeinterface org/bukkit/plugin/Plugin.getDataFolder:()Ljava/io/File;
        //     9: invokevirtual   java/io/File.getAbsolutePath:()Ljava/lang/String;
        //    12: aload_1         /* localFilePath */
        //    13: checkcast       Ljava/lang/CharSequence;
        //    16: astore          5
        //    18: new             Lkotlin/text/Regex;
        //    21: dup            
        //    22: ldc_w           "/"
        //    25: invokespecial   kotlin/text/Regex.<init>:(Ljava/lang/String;)V
        //    28: astore          6
        //    30: iconst_0       
        //    31: istore          7
        //    33: aload           6
        //    35: aload           5
        //    37: iload           7
        //    39: invokevirtual   kotlin/text/Regex.split:(Ljava/lang/CharSequence;I)Ljava/util/List;
        //    42: astore          5
        //    44: astore          10
        //    46: iconst_0       
        //    47: istore          $i$f$dropLastWhile
        //    49: aload           $this$dropLastWhile$iv
        //    51: invokeinterface java/util/List.isEmpty:()Z
        //    56: ifne            142
        //    59: aload           $this$dropLastWhile$iv
        //    61: aload           $this$dropLastWhile$iv
        //    63: invokeinterface java/util/List.size:()I
        //    68: invokeinterface java/util/List.listIterator:(I)Ljava/util/ListIterator;
        //    73: astore          iterator$iv
        //    75: aload           iterator$iv
        //    77: invokeinterface java/util/ListIterator.hasPrevious:()Z
        //    82: ifeq            142
        //    85: aload           iterator$iv
        //    87: invokeinterface java/util/ListIterator.previous:()Ljava/lang/Object;
        //    92: checkcast       Ljava/lang/String;
        //    95: astore          it
        //    97: iconst_0       
        //    98: istore          $i$a$-dropLastWhile-EpCommandService$writeToFile$destination$1
        //   100: aload           it
        //   102: checkcast       Ljava/lang/CharSequence;
        //   105: invokeinterface java/lang/CharSequence.length:()I
        //   110: ifne            117
        //   113: iconst_1       
        //   114: goto            118
        //   117: iconst_0       
        //   118: nop            
        //   119: ifne            75
        //   122: aload           $this$dropLastWhile$iv
        //   124: checkcast       Ljava/lang/Iterable;
        //   127: aload           iterator$iv
        //   129: invokeinterface java/util/ListIterator.nextIndex:()I
        //   134: iconst_1       
        //   135: iadd           
        //   136: invokestatic    kotlin/collections/CollectionsKt.take:(Ljava/lang/Iterable;I)Ljava/util/List;
        //   139: goto            145
        //   142: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   145: aload           10
        //   147: swap           
        //   148: checkcast       Ljava/util/Collection;
        //   151: astore          5
        //   153: nop            
        //   154: iconst_0       
        //   155: istore          $i$f$toTypedArray
        //   157: aload           $this$toTypedArray$iv
        //   159: astore          thisCollection$iv
        //   161: aload           thisCollection$iv
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/String;
        //   167: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   172: checkcast       [Ljava/lang/String;
        //   175: astore          4
        //   177: aload           4
        //   179: aload           4
        //   181: arraylength    
        //   182: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   185: checkcast       [Ljava/lang/String;
        //   188: invokestatic    java/nio/file/Path.of:(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
        //   191: astore_3        /* destination */
        //   192: aload_3         /* destination */
        //   193: invokeinterface java/nio/file/Path.getParent:()Ljava/nio/file/Path;
        //   198: iconst_0       
        //   199: anewarray       Ljava/nio/file/attribute/FileAttribute;
        //   202: invokestatic    java/nio/file/Files.createDirectories:(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
        //   205: pop            
        //   206: aload_3         /* destination */
        //   207: aload_2         /* content */
        //   208: invokedynamic   BootstrapMethod #17, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   213: checkcast       Ljava/lang/CharSequence;
        //   216: iconst_2       
        //   217: anewarray       Ljava/nio/file/OpenOption;
        //   220: astore          4
        //   222: aload           4
        //   224: iconst_0       
        //   225: getstatic       java/nio/file/StandardOpenOption.CREATE:Ljava/nio/file/StandardOpenOption;
        //   228: aastore        
        //   229: aload           4
        //   231: iconst_1       
        //   232: getstatic       java/nio/file/StandardOpenOption.APPEND:Ljava/nio/file/StandardOpenOption;
        //   235: aastore        
        //   236: aload           4
        //   238: invokestatic    java/nio/file/Files.writeString:(Ljava/nio/file/Path;Ljava/lang/CharSequence;[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;
        //   241: pop            
        //   242: return         
        //    MethodParameters:
        //  Name           Flags  
        //  -------------  -----
        //  localFilePath  
        //  content        
        //    StackMapTable: 00 05 FF 00 4B 00 0B 07 00 02 07 01 0F 07 01 0F 00 00 07 01 62 01 07 02 CC 00 00 07 01 0F 00 00 FF 00 29 00 0B 07 00 02 07 01 0F 07 01 0F 00 00 07 01 62 01 07 02 CC 07 01 0F 01 07 01 0F 00 00 40 01 FF 00 17 00 0B 07 00 02 07 01 0F 07 01 0F 00 00 07 01 62 01 00 00 00 07 01 0F 00 00 42 07 01 62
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
    
    private static final void add$lambda$0(final String $buyer, final String $item) {
        Bukkit.getPluginManager().callEvent((Event)new PlayerPurchaseEvent($buyer, $item));
    }
    
    private static final String statsPlayer$lambda$5(final Purchase it) {
        return it.getBuyerNickname();
    }
    
    private static final String statsPlayer$lambda$6(final Function1 $tmp0, final Object p0) {
        return (String)$tmp0.invoke(p0);
    }
    
    private static final boolean statsPlayer$lambda$7(final String $player, final Purchase purchase) {
        Intrinsics.checkNotNullParameter((Object)purchase, "purchase");
        return StringsKt.equals(purchase.getBuyerNickname(), $player, true);
    }
    
    private static final boolean statsPlayer$lambda$8(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final boolean statsPlayer$lambda$9(final String $player, final Purchase purchase) {
        Intrinsics.checkNotNullParameter((Object)purchase, "purchase");
        return StringsKt.equals(purchase.getBuyerNickname(), $player, true);
    }
    
    private static final boolean statsPlayer$lambda$10(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final boolean statsPlayer$lambda$11(final String $item, final Purchase purchase) {
        Intrinsics.checkNotNullParameter((Object)purchase, "purchase");
        return StringsKt.equals(purchase.getItem(), $item, true);
    }
    
    private static final boolean statsPlayer$lambda$12(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    @DatabaseTable(tableName = "players_purchases")
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001c
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0010	
                                                       \u0002\b\u0005
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010	R \u0010
                                                       \u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\f\u0010\r"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0011\u0010\r"\u0004\b\u0012\u0010\u000fR\u001e\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0007"\u0004\b\u0015\u0010	¨\u0006\u0016""" }, d2 = { "Lru/elementcraft/purchases/service/EpCommandService$Purchase;", "", "<init>", "()V", "id", "", "getId", "()J", "setId", "(J)V", "buyerNickname", "", "getBuyerNickname", "()Ljava/lang/String;", "setBuyerNickname", "(Ljava/lang/String;)V", "item", "getItem", "setItem", "date", "getDate", "setDate", "element-purchases" })
    private static final class Purchase
    {
        @DatabaseField(generatedId = true)
        private long id;
        @DatabaseField(columnName = "buyer_nickname", canBeNull = false)
        @Nullable
        private String buyerNickname;
        @DatabaseField(columnName = "item", canBeNull = false)
        @Nullable
        private String item;
        @DatabaseField(columnName = "date", canBeNull = false, index = true)
        private long date;
        
        public Purchase() {
        }
        
        public final long getId() {
            return this.id;
        }
        
        public final void setId(final long <set-?>) {
            this.id = <set-?>;
        }
        
        @Nullable
        public final String getBuyerNickname() {
            return this.buyerNickname;
        }
        
        public final void setBuyerNickname(@Nullable final String <set-?>) {
            this.buyerNickname = <set-?>;
        }
        
        @Nullable
        public final String getItem() {
            return this.item;
        }
        
        public final void setItem(@Nullable final String <set-?>) {
            this.item = <set-?>;
        }
        
        public final long getDate() {
            return this.date;
        }
        
        public final void setDate(final long <set-?>) {
            this.date = <set-?>;
        }
    }
}
