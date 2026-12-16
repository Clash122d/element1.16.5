// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.listener;

import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.WeightedRandom;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.config.JoinQuitConfig;
import java.util.Collection;
import xyz.jpenilla.announcerplus.config.MainConfig;
import java.util.ArrayList;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.player.PlayerJoinEvent;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.config.ConfigManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u0012*\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015" }, d2 = { "Lxyz/jpenilla/announcerplus/listener/JoinQuitListener;", "Lorg/bukkit/event/Listener;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "<init>", "()V", "configManager", "Lxyz/jpenilla/announcerplus/config/ConfigManager;", "getConfigManager", "()Lxyz/jpenilla/announcerplus/config/ConfigManager;", "configManager$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "onJoin", "", "event", "Lorg/bukkit/event/player/PlayerJoinEvent;", "onQuit", "Lorg/bukkit/event/player/PlayerQuitEvent;", "selectRandomWeighted", "", "", "Lxyz/jpenilla/announcerplus/config/MainConfig$JoinQuitPair;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nJoinQuitListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinQuitListener.kt\nxyz/jpenilla/announcerplus/listener/JoinQuitListener\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n*L\n1#1,85:1\n58#2,6:86\n*S KotlinDebug\n*F\n+ 1 JoinQuitListener.kt\nxyz/jpenilla/announcerplus/listener/JoinQuitListener\n*L\n38#1:86,6\n*E\n" })
public final class JoinQuitListener implements Listener, KoinComponent
{
    @NotNull
    private final Lazy configManager$delegate;
    
    public JoinQuitListener() {
        final KoinComponent $this$inject_u24default$iv = this;
        final Qualifier qualifier$iv = null;
        final LazyThreadSafetyMode mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Function0 parameters$iv = null;
        final int $i$f$inject = 0;
        this.configManager$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<ConfigManager>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final ConfigManager invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/listener/JoinQuitListener$special$$inlined$inject$default$1.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/listener/JoinQuitListener$special$$inlined$inject$default$1.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/listener/JoinQuitListener$special$$inlined$inject$default$1.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
                //    14: astore_3        /* parameters$iv */
                //    15: iconst_0       
                //    16: istore          $i$f$get
                //    18: aload_1         /* $this$get$iv */
                //    19: instanceof      Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    22: ifeq            54
                //    25: aload_1         /* $this$get$iv */
                //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    29: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent.getScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    34: astore          this_$iv$iv
                //    36: iconst_0       
                //    37: istore          $i$f$get
                //    39: aload           this_$iv$iv
                //    41: ldc             Lxyz/jpenilla/announcerplus/config/ConfigManager;.class
                //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    46: aload_2         /* qualifier$iv */
                //    47: aload_3         /* parameters$iv */
                //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    51: goto            91
                //    54: aload_1         /* $this$get$iv */
                //    55: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent.getKoin:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;
                //    60: astore          this_$iv$iv
                //    62: iconst_0       
                //    63: istore          $i$f$get
                //    65: aload           this_$iv$iv
                //    67: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/Koin.getScopeRegistry:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry;
                //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.getRootScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    73: astore          this_$iv$iv$iv
                //    75: iconst_0       
                //    76: istore          $i$f$get
                //    78: aload           this_$iv$iv$iv
                //    80: ldc             Lxyz/jpenilla/announcerplus/config/ConfigManager;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/config/ConfigManager;
                //    StackMapTable: 00 02 FF 00 36 00 05 07 00 02 07 00 4C 07 00 4E 07 00 07 01 00 00 FF 00 24 00 07 07 00 02 07 00 4C 07 00 4E 07 00 07 01 07 00 5F 01 00 01 07 00 5F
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
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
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
        });
    }
    
    private final ConfigManager getConfigManager() {
        return this.configManager$delegate.getValue();
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public final void onJoin(@NotNull final PlayerJoinEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.getConfigManager().getMainConfig().getJoinFeatures()) {
            event.setJoinMessage("");
            if (this.getConfigManager().getMainConfig().getFirstJoinConfigEnabled() && !event.getPlayer().hasPlayedBefore()) {
                final JoinQuitConfig firstJoinConfig = this.getConfigManager().getFirstJoinConfig();
                final Player player = event.getPlayer();
                Intrinsics.checkNotNullExpressionValue(player, "getPlayer(...)");
                firstJoinConfig.onJoin(player);
                return;
            }
            for (final Map.Entry<String, ArrayList<MainConfig.JoinQuitPair>> next : this.getConfigManager().getMainConfig().getRandomJoinConfigs().entrySet()) {
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final Map.Entry entry = next;
                if (!Intrinsics.areEqual(entry.getKey(), "demo") && event.getPlayer().hasPermission("announcerplus.randomjoin." + entry.getKey())) {
                    final Collection<MainConfig.JoinQuitPair> value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    final String randomConfigName = this.selectRandomWeighted(value);
                    final JoinQuitConfig joinQuitConfig = this.getConfigManager().getJoinQuitConfigs().get(randomConfigName);
                    if (joinQuitConfig == null) {
                        continue;
                    }
                    final Player player2 = event.getPlayer();
                    Intrinsics.checkNotNullExpressionValue(player2, "getPlayer(...)");
                    joinQuitConfig.onJoin(player2);
                }
            }
            for (final JoinQuitConfig next2 : this.getConfigManager().getJoinQuitConfigs().values()) {
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                final JoinQuitConfig joinQuitConfig2;
                final JoinQuitConfig config = joinQuitConfig2 = next2;
                final Player player3 = event.getPlayer();
                Intrinsics.checkNotNullExpressionValue(player3, "getPlayer(...)");
                joinQuitConfig2.onJoin(player3);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public final void onQuit(@NotNull final PlayerQuitEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.getConfigManager().getMainConfig().getQuitFeatures()) {
            event.setQuitMessage("");
            for (final Map.Entry<String, ArrayList<MainConfig.JoinQuitPair>> next : this.getConfigManager().getMainConfig().getRandomQuitConfigs().entrySet()) {
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final Map.Entry entry = next;
                if (!Intrinsics.areEqual(entry.getKey(), "demo") && event.getPlayer().hasPermission("announcerplus.randomquit." + entry.getKey())) {
                    final Collection<MainConfig.JoinQuitPair> value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    final String randomConfigName = this.selectRandomWeighted(value);
                    final JoinQuitConfig joinQuitConfig = this.getConfigManager().getJoinQuitConfigs().get(randomConfigName);
                    if (joinQuitConfig == null) {
                        continue;
                    }
                    final Player player = event.getPlayer();
                    Intrinsics.checkNotNullExpressionValue(player, "getPlayer(...)");
                    joinQuitConfig.onQuit(player);
                }
            }
            for (final JoinQuitConfig next2 : this.getConfigManager().getJoinQuitConfigs().values()) {
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                final JoinQuitConfig joinQuitConfig2;
                final JoinQuitConfig config = joinQuitConfig2 = next2;
                final Player player2 = event.getPlayer();
                Intrinsics.checkNotNullExpressionValue(player2, "getPlayer(...)");
                joinQuitConfig2.onQuit(player2);
            }
        }
    }
    
    private final String selectRandomWeighted(final Collection<MainConfig.JoinQuitPair> $this$selectRandomWeighted) {
        if ($this$selectRandomWeighted.isEmpty()) {
            throw new IllegalStateException("Cannot randomly select from an empty collection".toString());
        }
        final WeightedRandom $this$selectRandomWeighted_u24lambda_u240 = new WeightedRandom();
        final int n = 0;
        for (final MainConfig.JoinQuitPair pair : $this$selectRandomWeighted) {
            $this$selectRandomWeighted_u24lambda_u240.add(pair.getWeight(), pair.getConfigName());
        }
        final String next = $this$selectRandomWeighted_u24lambda_u240.next();
        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
        return next;
    }
    
    @NotNull
    public Koin getKoin() {
        return DefaultImpls.getKoin(this);
    }
}
