// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher.handler;

import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.Cancellable;
import kotlin.collections.SetsKt;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.event.TempBlockCreationEvent;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import java.util.Iterator;
import kotlin.text.StringsKt;
import java.util.Locale;
import java.util.Collection;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.HandlerList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import org.bukkit.plugin.Plugin;
import org.bukkit.Server;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.comet.Comet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000p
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
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020 H\u0007J\u001e\u0010!\u001a\u00020\u000e2\f\u0010"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0011\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006&""" }, d2 = { "Lru/elementcraft/comets/watcher/handler/CometPlayerRestrictHandler;", "Lorg/bukkit/event/Listener;", "comet", "Lru/elementcraft/comets/comet/Comet;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lru/elementcraft/comets/comet/Comet;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;)V", "start", "", "stop", "onBlockPlace", "event", "Lorg/bukkit/event/block/BlockPlaceEvent;", "onBlockBreak", "Lorg/bukkit/event/block/BlockBreakEvent;", "onCommand", "Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;", "onAbility", "Lcom/projectkorra/projectkorra/event/AbilityStartEvent;", "onTempBlockCreationEvent", "Lcom/projectkorra/projectkorra/event/TempBlockCreationEvent;", "onEntityExplode", "Lorg/bukkit/event/entity/EntityExplodeEvent;", "onExplosionPrime", "Lorg/bukkit/event/entity/ExplosionPrimeEvent;", "onBlockExplode", "Lorg/bukkit/event/block/BlockExplodeEvent;", "preventExplosion", "blocks", "", "Lorg/bukkit/Location;", "Lorg/bukkit/event/Cancellable;", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometPlayerRestrictHandler.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometPlayerRestrictHandler.kt
                        ru/elementcraft/comets/watcher/handler/CometPlayerRestrictHandler
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,113:1
                        1755#2,3:114
                        1755#2,3:117
                        1557#2:120
                        1628#2,3:121
                        1557#2:124
                        1628#2,3:125
                        1755#2,3:128
                        *S KotlinDebug
                        *F
                        + 1 CometPlayerRestrictHandler.kt
                        ru/elementcraft/comets/watcher/handler/CometPlayerRestrictHandler
                        *L
                        61#1:114,3
                        72#1:117,3
                        94#1:120
                        94#1:121,3
                        104#1:124
                        104#1:125,3
                        108#1:128,3
                        *E
                        """ })
public final class CometPlayerRestrictHandler implements Listener
{
    @NotNull
    private final Comet comet;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    
    @Inject
    public CometPlayerRestrictHandler(@Assisted @NotNull final Comet comet, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server, @NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)comet, "comet");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.comet = comet;
        this.configurationProvider = configurationProvider;
        this.server = server;
        this.plugin = plugin;
    }
    
    public final void start() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    public final void stop() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onBlockPlace(@NotNull final BlockPlaceEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Comet comet = this.comet;
        final Location location = event.getBlock().getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (comet.distance(location) < 70.0) {
            event.getPlayer().sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getOnBlockPlaceBlocked().getComponent());
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onBlockBreak(@NotNull final BlockBreakEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Comet comet = this.comet;
        final Location location = event.getBlock().getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (comet.distance(location) < 70.0) {
            event.getPlayer().sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getOnBlockBreakBlocked().getComponent());
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onCommand(@NotNull final PlayerCommandPreprocessEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Comet comet = this.comet;
        final Location location = event.getPlayer().getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (comet.distance(location) >= 70.0) {
            return;
        }
        final Iterable $this$any$iv = ((Configuration)this.configurationProvider.get()).getBlockedCommands();
        final int $i$f$any = 0;
        boolean b = false;
        Label_0166: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final String it = (String)element$iv;
                    final int n = 0;
                    final String message = event.getMessage();
                    Intrinsics.checkNotNullExpressionValue((Object)message, "getMessage(...)");
                    final String s = message;
                    final Locale default1 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue((Object)default1, "getDefault(...)");
                    final String lowerCase = s.toLowerCase(default1);
                    Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
                    if (StringsKt.startsWith$default(lowerCase, it, false, 2, (Object)null)) {
                        b = true;
                        break Label_0166;
                    }
                }
                b = false;
            }
        }
        if (b) {
            event.getPlayer().sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getOnCommandBlocked().getComponent());
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onAbility(@NotNull final AbilityStartEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Comet comet = this.comet;
        final Location location = event.getAbility().getPlayer().getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (comet.distance(location) < 70.0) {
            final Iterable $this$any$iv = ((Configuration)this.configurationProvider.get()).getBlockedAbilities();
            final int $i$f$any = 0;
            boolean b = false;
            Label_0144: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final String it = (String)element$iv;
                        final int n = 0;
                        if (StringsKt.equals(event.getAbility().getName(), it, true)) {
                            b = true;
                            break Label_0144;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                event.getAbility().getPlayer().sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getOnAbilityBlocked().getComponent());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onTempBlockCreationEvent(@NotNull final TempBlockCreationEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Comet comet = this.comet;
        final Location location = event.getBlock().getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (comet.distance(location) >= 70.0) {
            return;
        }
        if (WaterAbility.isWater(event.getNewType())) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onEntityExplode(@NotNull final EntityExplodeEvent event) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "event"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* event */
        //     8: invokevirtual   org/bukkit/event/entity/EntityExplodeEvent.blockList:()Ljava/util/List;
        //    11: dup            
        //    12: ldc_w           "blockList(...)"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_2       
        //    22: astore          11
        //    24: iconst_0       
        //    25: istore_3        /* $i$f$map */
        //    26: aload_2         /* $this$map$iv */
        //    27: astore          4
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: aload_2         /* $this$map$iv */
        //    34: bipush          10
        //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    39: invokespecial   java/util/ArrayList.<init>:(I)V
        //    42: checkcast       Ljava/util/Collection;
        //    45: astore          destination$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$mapTo
        //    50: aload           $this$mapTo$iv$iv
        //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    57: astore          7
        //    59: aload           7
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            117
        //    69: aload           7
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          item$iv$iv
        //    78: aload           destination$iv$iv
        //    80: aload           item$iv$iv
        //    82: checkcast       Lorg/bukkit/block/Block;
        //    85: astore          9
        //    87: astore          12
        //    89: iconst_0       
        //    90: istore          $i$a$-map-CometPlayerRestrictHandler$onEntityExplode$1
        //    92: aload           it
        //    94: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //    99: dup            
        //   100: ldc             "getLocation(...)"
        //   102: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   105: aload           12
        //   107: swap           
        //   108: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   113: pop            
        //   114: goto            59
        //   117: aload           destination$iv$iv
        //   119: checkcast       Ljava/util/List;
        //   122: nop            
        //   123: aload           11
        //   125: swap           
        //   126: checkcast       Ljava/util/Collection;
        //   129: aload_1         /* event */
        //   130: checkcast       Lorg/bukkit/event/Cancellable;
        //   133: invokespecial   ru/elementcraft/comets/watcher/handler/CometPlayerRestrictHandler.preventExplosion:(Ljava/util/Collection;Lorg/bukkit/event/Cancellable;)V
        //   136: return         
        //    MethodParameters:
        //  Name   Flags  
        //  -----  -----
        //  event  
        //    StackMapTable: 00 02 FF 00 3B 00 0C 07 00 02 07 01 25 07 00 BF 01 07 00 BF 07 00 C1 01 07 00 CB 00 00 00 07 00 02 00 00 39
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
    
    @EventHandler(ignoreCancelled = true)
    public final void onExplosionPrime(@NotNull final ExplosionPrimeEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        this.preventExplosion(SetsKt.setOf((Object)event.getEntity().getLocation()), (Cancellable)event);
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onBlockExplode(@NotNull final BlockExplodeEvent event) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "event"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* event */
        //     8: invokevirtual   org/bukkit/event/block/BlockExplodeEvent.blockList:()Ljava/util/List;
        //    11: dup            
        //    12: ldc_w           "blockList(...)"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_2       
        //    22: astore          11
        //    24: iconst_0       
        //    25: istore_3        /* $i$f$map */
        //    26: aload_2         /* $this$map$iv */
        //    27: astore          4
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: aload_2         /* $this$map$iv */
        //    34: bipush          10
        //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    39: invokespecial   java/util/ArrayList.<init>:(I)V
        //    42: checkcast       Ljava/util/Collection;
        //    45: astore          destination$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$mapTo
        //    50: aload           $this$mapTo$iv$iv
        //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    57: astore          7
        //    59: aload           7
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            117
        //    69: aload           7
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          item$iv$iv
        //    78: aload           destination$iv$iv
        //    80: aload           item$iv$iv
        //    82: checkcast       Lorg/bukkit/block/Block;
        //    85: astore          9
        //    87: astore          12
        //    89: iconst_0       
        //    90: istore          $i$a$-map-CometPlayerRestrictHandler$onBlockExplode$1
        //    92: aload           it
        //    94: invokeinterface org/bukkit/block/Block.getLocation:()Lorg/bukkit/Location;
        //    99: dup            
        //   100: ldc             "getLocation(...)"
        //   102: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   105: aload           12
        //   107: swap           
        //   108: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   113: pop            
        //   114: goto            59
        //   117: aload           destination$iv$iv
        //   119: checkcast       Ljava/util/List;
        //   122: nop            
        //   123: aload           11
        //   125: swap           
        //   126: checkcast       Ljava/util/Collection;
        //   129: aload_1         /* event */
        //   130: checkcast       Lorg/bukkit/event/Cancellable;
        //   133: invokespecial   ru/elementcraft/comets/watcher/handler/CometPlayerRestrictHandler.preventExplosion:(Ljava/util/Collection;Lorg/bukkit/event/Cancellable;)V
        //   136: return         
        //    MethodParameters:
        //  Name   Flags  
        //  -----  -----
        //  event  
        //    StackMapTable: 00 02 FF 00 3B 00 0C 07 00 02 07 01 5D 07 00 BF 01 07 00 BF 07 00 C1 01 07 00 CB 00 00 00 07 00 02 00 00 39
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
    
    private final void preventExplosion(final Collection<? extends Location> blocks, final Cancellable event) {
        final Iterable $this$any$iv = blocks;
        final int $i$f$any = 0;
        boolean b = false;
        Label_0097: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final Location it = (Location)element$iv;
                    final int n = 0;
                    if (this.comet.distance(it) < 70.0) {
                        b = true;
                        break Label_0097;
                    }
                }
                b = false;
            }
        }
        if (b) {
            event.setCancelled(true);
        }
    }
}
