// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.spectate;

import kotlin.jvm.functions.Function1;
import me.lucko.helper.Schedulers;
import kotlin.Unit;
import com.comphenix.protocol.wrappers.PlayerInfoData;
import java.util.List;
import com.comphenix.protocol.events.PacketContainer;
import java.util.Iterator;
import java.util.Collection;
import com.comphenix.protocol.wrappers.EnumWrappers;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.paper.spectate.events.PlayerStartedSpectatingEvent;
import me.lucko.helper.Events;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerEvent;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000Z
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u0006\u0010\u000f\u001a\u00020\u0010J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J2\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0002J2\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0002J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001c\u0010
                                                   \u001a
                                                    \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u000e¨\u0006"""" }, d2 = { "Lru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook;", "", "server", "Lorg/bukkit/Server;", "spectateService", "Lru/elementcraft/commons/paper/spectate/SpectateService;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lorg/bukkit/Server;Lru/elementcraft/commons/paper/spectate/SpectateService;Lorg/slf4j/Logger;)V", "protocolManager", "Lcom/comphenix/protocol/ProtocolManager;", "kotlin.jvm.PlatformType", "getProtocolManager", "()Lcom/comphenix/protocol/ProtocolManager;", "setup", "", "hideSpectatorsFor", "player", "Lorg/bukkit/entity/Player;", "sendPacket", "receiver", "action", "Lcom/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction;", "gameMode", "Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;", "players", "", "createPacket", "Lcom/comphenix/protocol/events/PacketContainer;", "ignoredPlayer", "getData", "", "Lcom/comphenix/protocol/wrappers/PlayerInfoData;", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        SpectateServiceProtocolLibHook.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SpectateServiceProtocolLibHook.kt
                        ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,106:1
                        774#2:107
                        865#2,2:108
                        1557#2:110
                        1628#2,3:111
                        774#2:114
                        865#2,2:115
                        *S KotlinDebug
                        *F
                        + 1 SpectateServiceProtocolLibHook.kt
                        ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook
                        *L
                        85#1:107
                        85#1:108,2
                        94#1:110
                        94#1:111,3
                        52#1:114
                        52#1:115,2
                        *E
                        """ })
public final class SpectateServiceProtocolLibHook
{
    @NotNull
    private final Server server;
    @NotNull
    private final SpectateService spectateService;
    @NotNull
    private final Logger logger;
    
    public SpectateServiceProtocolLibHook(@NotNull final Server server, @NotNull final SpectateService spectateService, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(spectateService, "spectateService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.server = server;
        this.spectateService = spectateService;
        this.logger = logger;
    }
    
    private final ProtocolManager getProtocolManager() {
        return ProtocolLibrary.getProtocolManager();
    }
    
    public final void setup() {
        if (!this.server.getPluginManager().isPluginEnabled("ProtocolLib")) {
            this.logger.warn("ProtocolLib isn't installed. The spectators cannot be hidden.");
            return;
        }
        Events.merge((Class)PlayerEvent.class, new Class[] { PlayerJoinEvent.class, PlayerRespawnEvent.class, PlayerTeleportEvent.class }).handler(SpectateServiceProtocolLibHook::setup$lambda$2);
        Events.subscribe((Class)PlayerStartedSpectatingEvent.class).handler(SpectateServiceProtocolLibHook::setup$lambda$4);
    }
    
    private final void hideSpectatorsFor(final Player player) {
        if (player != null && !player.isOnline()) {
            return;
        }
        ExtensionsKt.runAsync((Function0<?>)SpectateServiceProtocolLibHook::hideSpectatorsFor$lambda$6);
    }
    
    private final void sendPacket(final Player receiver, final EnumWrappers.PlayerInfoAction action, final EnumWrappers.NativeGameMode gameMode, final Collection<? extends Player> players) {
        if (receiver != null) {
            this.getProtocolManager().sendServerPacket(receiver, this.createPacket(action, gameMode, players, receiver));
        }
        else {
            for (final Player onlinePlayer : this.server.getOnlinePlayers()) {
                this.getProtocolManager().sendServerPacket(onlinePlayer, this.createPacket(action, gameMode, players, onlinePlayer));
            }
        }
    }
    
    private final PacketContainer createPacket(final EnumWrappers.PlayerInfoAction action, final EnumWrappers.NativeGameMode gameMode, final Collection<? extends Player> players, final Player ignoredPlayer) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook.getProtocolManager:()Lcom/comphenix/protocol/ProtocolManager;
        //     4: getstatic       com/comphenix/protocol/PacketType$Play$Server.PLAYER_INFO:Lcom/comphenix/protocol/PacketType;
        //     7: invokeinterface com/comphenix/protocol/ProtocolManager.createPacket:(Lcom/comphenix/protocol/PacketType;)Lcom/comphenix/protocol/events/PacketContainer;
        //    12: astore          packet
        //    14: aload_3         /* players */
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore          $this$filter$iv
        //    20: iconst_0       
        //    21: istore          $i$f$filter
        //    23: aload           $this$filter$iv
        //    25: astore          9
        //    27: new             Ljava/util/ArrayList;
        //    30: dup            
        //    31: invokespecial   java/util/ArrayList.<init>:()V
        //    34: checkcast       Ljava/util/Collection;
        //    37: astore          destination$iv$iv
        //    39: iconst_0       
        //    40: istore          $i$f$filterTo
        //    42: aload           $this$filterTo$iv$iv
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          12
        //    51: aload           12
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            108
        //    61: aload           12
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv$iv
        //    70: aload           element$iv$iv
        //    72: checkcast       Lorg/bukkit/entity/Player;
        //    75: astore          it
        //    77: iconst_0       
        //    78: istore          $i$a$-filter-SpectateServiceProtocolLibHook$createPacket$newPlayers$1
        //    80: aload           it
        //    82: aload           ignoredPlayer
        //    84: if_acmpeq       91
        //    87: iconst_1       
        //    88: goto            92
        //    91: iconst_0       
        //    92: ifeq            51
        //    95: aload           destination$iv$iv
        //    97: aload           element$iv$iv
        //    99: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   104: pop            
        //   105: goto            51
        //   108: aload           destination$iv$iv
        //   110: checkcast       Ljava/util/List;
        //   113: nop            
        //   114: astore          newPlayers
        //   116: aload           packet
        //   118: invokevirtual   com/comphenix/protocol/events/PacketContainer.getPlayerInfoAction:()Lcom/comphenix/protocol/reflect/StructureModifier;
        //   121: iconst_0       
        //   122: aload_1         /* action */
        //   123: invokevirtual   com/comphenix/protocol/reflect/StructureModifier.write:(ILjava/lang/Object;)Lcom/comphenix/protocol/reflect/StructureModifier;
        //   126: pop            
        //   127: aload           packet
        //   129: invokevirtual   com/comphenix/protocol/events/PacketContainer.getPlayerInfoDataLists:()Lcom/comphenix/protocol/reflect/StructureModifier;
        //   132: iconst_0       
        //   133: aload_0         /* this */
        //   134: aload_2         /* gameMode */
        //   135: aload           newPlayers
        //   137: checkcast       Ljava/util/Collection;
        //   140: invokespecial   ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook.getData:(Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;Ljava/util/Collection;)Ljava/util/List;
        //   143: invokevirtual   com/comphenix/protocol/reflect/StructureModifier.write:(ILjava/lang/Object;)Lcom/comphenix/protocol/reflect/StructureModifier;
        //   146: pop            
        //   147: aload           packet
        //   149: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   152: aload           packet
        //   154: areturn        
        //    Signature:
        //  (Lcom/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction;Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;Ljava/util/Collection<+Lorg/bukkit/entity/Player;>;Lorg/bukkit/entity/Player;)Lcom/comphenix/protocol/events/PacketContainer;
        //    MethodParameters:
        //  Name           Flags  
        //  -------------  -----
        //  action         
        //  gameMode       
        //  players        
        //  ignoredPlayer  
        //    StackMapTable: 00 04 FF 00 33 00 0D 07 00 02 07 00 42 07 00 3D 07 00 F6 07 00 CE 07 01 14 00 07 01 0E 01 07 01 0E 07 00 F6 01 07 00 FC 00 00 FE 00 27 07 00 04 07 00 CE 01 40 01 F8 00 0F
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
    
    private final List<PlayerInfoData> getData(final EnumWrappers.NativeGameMode gameMode, final Collection<? extends Player> players) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore_3        /* $this$map$iv */
        //     5: iconst_0       
        //     6: istore          $i$f$map
        //     8: aload_3         /* $this$map$iv */
        //     9: astore          5
        //    11: new             Ljava/util/ArrayList;
        //    14: dup            
        //    15: aload_3         /* $this$map$iv */
        //    16: bipush          10
        //    18: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    21: invokespecial   java/util/ArrayList.<init>:(I)V
        //    24: checkcast       Ljava/util/Collection;
        //    27: astore          destination$iv$iv
        //    29: iconst_0       
        //    30: istore          $i$f$mapTo
        //    32: aload           $this$mapTo$iv$iv
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          8
        //    41: aload           8
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            134
        //    51: aload           8
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          item$iv$iv
        //    60: aload           destination$iv$iv
        //    62: aload           item$iv$iv
        //    64: checkcast       Lorg/bukkit/entity/Player;
        //    67: astore          10
        //    69: astore          14
        //    71: iconst_0       
        //    72: istore          $i$a$-map-SpectateServiceProtocolLibHook$getData$1
        //    74: aload           player
        //    76: invokestatic    com/comphenix/protocol/wrappers/WrappedGameProfile.fromPlayer:(Lorg/bukkit/entity/Player;)Lcom/comphenix/protocol/wrappers/WrappedGameProfile;
        //    79: astore          profile
        //    81: aload           player
        //    83: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //    88: invokestatic    com/comphenix/protocol/wrappers/WrappedChatComponent.fromText:(Ljava/lang/String;)Lcom/comphenix/protocol/wrappers/WrappedChatComponent;
        //    91: astore          name
        //    93: new             Lcom/comphenix/protocol/wrappers/PlayerInfoData;
        //    96: dup            
        //    97: aload           profile
        //    99: iconst_0       
        //   100: aload_1         /* gameMode */
        //   101: dup            
        //   102: ifnonnull       116
        //   105: pop            
        //   106: aload           player
        //   108: invokeinterface org/bukkit/entity/Player.getGameMode:()Lorg/bukkit/GameMode;
        //   113: invokestatic    com/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode.fromBukkit:(Lorg/bukkit/GameMode;)Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;
        //   116: aload           name
        //   118: invokespecial   com/comphenix/protocol/wrappers/PlayerInfoData.<init>:(Lcom/comphenix/protocol/wrappers/WrappedGameProfile;ILcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;Lcom/comphenix/protocol/wrappers/WrappedChatComponent;)V
        //   121: nop            
        //   122: aload           14
        //   124: swap           
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            41
        //   134: aload           destination$iv$iv
        //   136: checkcast       Ljava/util/List;
        //   139: nop            
        //   140: areturn        
        //    Signature:
        //  (Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;Ljava/util/Collection<+Lorg/bukkit/entity/Player;>;)Ljava/util/List<Lcom/comphenix/protocol/wrappers/PlayerInfoData;>;
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  gameMode  
        //  players   
        //    StackMapTable: 00 03 FF 00 29 00 09 07 00 02 07 00 3D 07 00 F6 07 01 0E 01 07 01 0E 07 00 F6 01 07 00 FC 00 00 FF 00 4A 00 0F 07 00 02 07 00 3D 07 00 F6 07 01 0E 01 07 01 0E 07 00 F6 01 07 00 FC 07 00 04 07 00 CE 01 07 01 47 07 01 51 07 00 F6 00 05 08 00 5D 08 00 5D 07 01 47 01 07 00 3D FF 00 11 00 09 07 00 02 07 00 3D 07 00 F6 07 01 0E 01 07 01 0E 07 00 F6 01 07 00 FC 00 00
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
    
    private static final void setup$lambda$1$lambda$0(final SpectateServiceProtocolLibHook this$0, final PlayerEvent $it) {
        this$0.hideSpectatorsFor($it.getPlayer());
    }
    
    private static final Unit setup$lambda$1(final SpectateServiceProtocolLibHook this$0, final PlayerEvent it) {
        Schedulers.builder().async().after(5L).run(SpectateServiceProtocolLibHook::setup$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$2(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$3(final SpectateServiceProtocolLibHook this$0, final PlayerStartedSpectatingEvent it) {
        this$0.hideSpectatorsFor(null);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$4(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit hideSpectatorsFor$lambda$6(final SpectateServiceProtocolLibHook this$0, final Player $player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook.server:Lorg/bukkit/Server;
        //     4: invokeinterface org/bukkit/Server.getOnlinePlayers:()Ljava/util/Collection;
        //     9: dup            
        //    10: ldc_w           "getOnlinePlayers(...)"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$filter$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$filter
        //    23: aload_3         /* $this$filter$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$filterTo
        //    41: aload           $this$filterTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            124
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: checkcast       Lorg/bukkit/entity/Player;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-filter-SpectateServiceProtocolLibHook$hideSpectatorsFor$1$spectators$1
        //    79: aload_0         /* this$0 */
        //    80: getfield        ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook.spectateService:Lru/elementcraft/commons/paper/spectate/SpectateService;
        //    83: aload           it
        //    85: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    90: dup            
        //    91: ldc_w           "getUniqueId(...)"
        //    94: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    97: invokevirtual   ru/elementcraft/commons/paper/spectate/SpectateService.isSpectating:(Ljava/util/UUID;)Lru/elementcraft/commons/paper/spectate/SpectateService$SpectateOwner;
        //   100: ifnull          107
        //   103: iconst_1       
        //   104: goto            108
        //   107: iconst_0       
        //   108: ifeq            50
        //   111: aload           destination$iv$iv
        //   113: aload           element$iv$iv
        //   115: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   120: pop            
        //   121: goto            50
        //   124: aload           destination$iv$iv
        //   126: checkcast       Ljava/util/List;
        //   129: nop            
        //   130: astore_2        /* spectators */
        //   131: aload_2         /* spectators */
        //   132: checkcast       Ljava/util/Collection;
        //   135: invokeinterface java/util/Collection.isEmpty:()Z
        //   140: ifne            147
        //   143: iconst_1       
        //   144: goto            148
        //   147: iconst_0       
        //   148: ifeq            179
        //   151: aload_0         /* this$0 */
        //   152: aload_1         /* $player */
        //   153: getstatic       com/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction.REMOVE_PLAYER:Lcom/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction;
        //   156: aconst_null    
        //   157: aload_2         /* spectators */
        //   158: checkcast       Ljava/util/Collection;
        //   161: invokespecial   ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook.sendPacket:(Lorg/bukkit/entity/Player;Lcom/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction;Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;Ljava/util/Collection;)V
        //   164: aload_0         /* this$0 */
        //   165: aload_1         /* $player */
        //   166: getstatic       com/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction.ADD_PLAYER:Lcom/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction;
        //   169: getstatic       com/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode.ADVENTURE:Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;
        //   172: aload_2         /* spectators */
        //   173: checkcast       Ljava/util/Collection;
        //   176: invokespecial   ru/elementcraft/commons/paper/spectate/SpectateServiceProtocolLibHook.sendPacket:(Lorg/bukkit/entity/Player;Lcom/comphenix/protocol/wrappers/EnumWrappers$PlayerInfoAction;Lcom/comphenix/protocol/wrappers/EnumWrappers$NativeGameMode;Ljava/util/Collection;)V
        //   179: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   182: areturn        
        //    MethodParameters:
        //  Name     Flags      
        //  -------  ---------
        //  this$0   SYNTHETIC
        //  $player  SYNTHETIC
        //    StackMapTable: 00 07 FF 00 32 00 09 07 00 02 07 00 CE 00 07 01 0E 01 07 01 0E 07 00 F6 01 07 00 FC 00 00 FE 00 38 07 00 04 07 00 CE 01 40 01 F8 00 0F FF 00 16 00 09 07 00 02 07 00 CE 07 01 1A 07 01 0E 01 07 01 0E 07 00 F6 01 07 00 FC 00 00 40 01 1E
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
}
