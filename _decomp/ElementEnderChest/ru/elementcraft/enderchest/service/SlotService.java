// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.service;

import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.internal.IntArraySerializer;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableUtils;
import kotlin.jvm.internal.Intrinsics;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.enderchest.data.PlayerSlots;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000N
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0015
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010	\u001a\u00020
                                                   H\u0016J\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010J \u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0013R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/enderchest/service/SlotService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "connection", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;", "dao", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;", "Lru/elementcraft/enderchest/data/PlayerSlots;", "", "reset", "getSlots", "", "username", "giveSlot", "slot", "", "callEvent", "", "saveSlots", "slots", "element-ender-chest" })
@SourceDebugExtension({ """
                        SMAP
                        SlotService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SlotService.kt
                        ru/elementcraft/enderchest/service/SlotService
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        + 4 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,65:1
                        147#2:66
                        3856#3:67
                        4374#3,2:68
                        113#4:70
                        *S KotlinDebug
                        *F
                        + 1 SlotService.kt
                        ru/elementcraft/enderchest/service/SlotService
                        *L
                        44#1:66
                        52#1:67
                        52#1:68,2
                        60#1:70
                        *E
                        """ })
public final class SlotService implements TerminableModule
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ConnectionSource connection;
    @NotNull
    private final Dao<PlayerSlots, String> dao;
    
    @Inject
    public SlotService(@NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "configurationProvider"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* configurationProvider */
        //    12: putfield        ru/elementcraft/enderchest/service/SlotService.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    15: aload_0         /* this */
        //    16: getstatic       ru/elementcraft/commons/universal/database/DatabaseHelper.Companion:Lru/elementcraft/commons/universal/database/DatabaseHelper$Companion;
        //    19: aload_0         /* this */
        //    20: getfield        ru/elementcraft/enderchest/service/SlotService.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    23: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //    28: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //    31: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getMariadb:()Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;
        //    34: invokevirtual   ru/elementcraft/commons/universal/database/DatabaseHelper$Companion.mariadbConnectionSource:(Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;)Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;
        //    37: astore_2       
        //    38: aload_2        
        //    39: astore_3       
        //    40: astore          5
        //    42: iconst_0       
        //    43: istore          $i$a$-apply-SlotService$connection$1
        //    45: aload_3         /* $this$connection_u24lambda_u240 */
        //    46: ldc             Lru/elementcraft/enderchest/data/PlayerSlots;.class
        //    48: invokestatic    ru/elementcraft/commons/__libraries__/com/j256/ormlite/table/TableUtils.createTableIfNotExists:(Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;Ljava/lang/Class;)I
        //    51: pop            
        //    52: nop            
        //    53: aload           5
        //    55: aload_2        
        //    56: putfield        ru/elementcraft/enderchest/service/SlotService.connection:Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;
        //    59: aload_0         /* this */
        //    60: aload_0         /* this */
        //    61: getfield        ru/elementcraft/enderchest/service/SlotService.connection:Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;
        //    64: ldc             Lru/elementcraft/enderchest/data/PlayerSlots;.class
        //    66: invokestatic    ru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/DaoManager.createDao:(Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;
        //    69: dup            
        //    70: ldc             "createDao(...)"
        //    72: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    75: putfield        ru/elementcraft/enderchest/service/SlotService.dao:Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;
        //    78: return         
        //    Signature:
        //  (Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider<Lru/elementcraft/enderchest/configuration/Configuration;>;)V
        //    MethodParameters:
        //  Name                   Flags  
        //  ---------------------  -----
        //  configurationProvider  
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
    }
    
    public final void reset() {
        TableUtils.clearTable(this.connection, (Class)PlayerSlots.class);
        TableUtils.createTableIfNotExists(this.connection, (Class)PlayerSlots.class);
    }
    
    @NotNull
    public final int[] getSlots(@NotNull final String username) {
        Intrinsics.checkNotNullParameter((Object)username, "username");
        final int[] default1 = CollectionsKt.toIntArray((Collection)CollectionsKt.toList((Iterable)new IntRange(27, 53)));
        final PlayerSlots playerSlots = (PlayerSlots)this.dao.queryForId((Object)username);
        if (playerSlots != null) {
            final String rows = playerSlots.getRows();
            if (rows != null) {
                final String slots = rows;
                final Json this_$iv = (Json)Json.Default;
                final int $i$f$decodeFromString = 0;
                final Json json = this_$iv;
                this_$iv.getSerializersModule();
                return (int[])json.decodeFromString((DeserializationStrategy)IntArraySerializer.INSTANCE, slots);
            }
        }
        return default1;
    }
    
    public final void giveSlot(@NotNull final String username, final int slot, final boolean callEvent) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "username"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iload_3         /* callEvent */
        //     7: ifeq            30
        //    10: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //    13: new             Lru/elementcraft/enderchest/event/EnderChestSlotAddEvent;
        //    16: dup            
        //    17: aload_1         /* username */
        //    18: iload_2         /* slot */
        //    19: invokespecial   ru/elementcraft/enderchest/event/EnderChestSlotAddEvent.<init>:(Ljava/lang/String;I)V
        //    22: checkcast       Lorg/bukkit/event/Event;
        //    25: invokeinterface org/bukkit/plugin/PluginManager.callEvent:(Lorg/bukkit/event/Event;)V
        //    30: aload_0         /* this */
        //    31: aload_1         /* username */
        //    32: aload_0         /* this */
        //    33: aload_1         /* username */
        //    34: invokevirtual   ru/elementcraft/enderchest/service/SlotService.getSlots:(Ljava/lang/String;)[I
        //    37: astore          4
        //    39: astore          15
        //    41: astore          14
        //    43: iconst_0       
        //    44: istore          $i$f$filter
        //    46: aload           $this$filter$iv
        //    48: astore          6
        //    50: new             Ljava/util/ArrayList;
        //    53: dup            
        //    54: invokespecial   java/util/ArrayList.<init>:()V
        //    57: checkcast       Ljava/util/Collection;
        //    60: astore          destination$iv$iv
        //    62: iconst_0       
        //    63: istore          $i$f$filterTo
        //    65: iconst_0       
        //    66: istore          9
        //    68: aload           $this$filterTo$iv$iv
        //    70: arraylength    
        //    71: istore          10
        //    73: iload           9
        //    75: iload           10
        //    77: if_icmpge       127
        //    80: aload           $this$filterTo$iv$iv
        //    82: iload           9
        //    84: iaload         
        //    85: istore          element$iv$iv
        //    87: iload           element$iv$iv
        //    89: istore          it
        //    91: iconst_0       
        //    92: istore          $i$a$-filter-SlotService$giveSlot$1
        //    94: iload           it
        //    96: iload_2         /* slot */
        //    97: if_icmpeq       104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            121
        //   108: aload           destination$iv$iv
        //   110: iload           element$iv$iv
        //   112: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   115: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   120: pop            
        //   121: iinc            9, 1
        //   124: goto            73
        //   127: aload           destination$iv$iv
        //   129: checkcast       Ljava/util/List;
        //   132: nop            
        //   133: astore          16
        //   135: aload           14
        //   137: aload           15
        //   139: aload           16
        //   141: checkcast       Ljava/util/Collection;
        //   144: invokestatic    kotlin/collections/CollectionsKt.toIntArray:(Ljava/util/Collection;)[I
        //   147: invokevirtual   ru/elementcraft/enderchest/service/SlotService.saveSlots:(Ljava/lang/String;[I)V
        //   150: return         
        //    MethodParameters:
        //  Name       Flags  
        //  ---------  -----
        //  username   
        //  slot       
        //  callEvent  
        //    StackMapTable: 00 06 1E FF 00 2A 00 10 07 00 02 07 00 A1 01 01 07 00 A3 01 07 00 A3 07 00 93 01 01 01 00 00 00 07 00 02 07 00 A1 00 00 FF 00 1E 00 10 07 00 02 07 00 A1 01 01 07 00 A3 01 07 00 A3 07 00 93 01 01 01 01 01 01 07 00 02 07 00 A1 00 00 40 01 0F FF 00 05 00 10 07 00 02 07 00 A1 01 01 07 00 A3 01 07 00 A3 07 00 93 01 01 01 00 00 00 07 00 02 07 00 A1 00 00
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
    
    public final void saveSlots(@NotNull final String username, @NotNull final int[] slots) {
        Intrinsics.checkNotNullParameter((Object)username, "username");
        Intrinsics.checkNotNullParameter((Object)slots, "slots");
        final Dao<PlayerSlots, String> dao = this.dao;
        final StringFormat $this$encodeToString$iv = (StringFormat)Json.Default;
        final int $i$f$encodeToString = 0;
        final StringFormat stringFormat = $this$encodeToString$iv;
        $this$encodeToString$iv.getSerializersModule();
        dao.createOrUpdate((Object)new PlayerSlots(username, stringFormat.encodeToString((SerializationStrategy)IntArraySerializer.INSTANCE, (Object)slots)));
    }
}
