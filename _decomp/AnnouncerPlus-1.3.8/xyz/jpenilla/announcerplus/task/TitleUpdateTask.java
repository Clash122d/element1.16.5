// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.task;

import xyz.jpenilla.announcerplus.util.FunctionsKt;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.title.Title;
import java.time.Duration;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.config.ConfigManager;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinScopeComponent;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.textanimation.AnimationHolder;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0004\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u0007\u001a\u00020\u001bH\u0002J\b\u0010\b\u001a\u00020\u001dH\u0002J\b\u0010\n\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020$H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00070\u000e¢\u0006\u0002\b\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%" }, d2 = { "Lxyz/jpenilla/announcerplus/task/TitleUpdateTask;", "Lxyz/jpenilla/announcerplus/task/UpdateTask;", "player", "Lorg/bukkit/entity/Player;", "fadeIn", "", "duration", "fadeOut", "title", "", "subtitle", "<init>", "(Lorg/bukkit/entity/Player;IIILjava/lang/String;Ljava/lang/String;)V", "audience", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/audience/Audience;", "Lorg/jetbrains/annotations/NotNull;", "configManager", "Lxyz/jpenilla/announcerplus/config/ConfigManager;", "getConfigManager", "()Lxyz/jpenilla/announcerplus/config/ConfigManager;", "configManager$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "titleAnimation", "Lxyz/jpenilla/announcerplus/textanimation/AnimationHolder;", "subTitleAnimation", "times", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/title/Title$Times;", "Ljava/time/Duration;", "stay", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;", "stop", "", "update", "shouldContinue", "", "synchronizationContext", "Lxyz/jpenilla/announcerplus/task/UpdateTask$SynchronizationContext;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nTitleUpdateTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TitleUpdateTask.kt\nxyz/jpenilla/announcerplus/task/TitleUpdateTask\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n+ 3 Scope.kt\norg/koin/core/scope/Scope\n+ 4 Koin.kt\norg/koin/core/Koin\n*L\n1#1,121:1\n41#2,6:122\n48#2:129\n58#2,6:131\n136#3:128\n108#4:130\n*S KotlinDebug\n*F\n+ 1 TitleUpdateTask.kt\nxyz/jpenilla/announcerplus/task/TitleUpdateTask\n*L\n47#1:122,6\n47#1:129\n48#1:131,6\n47#1:128\n47#1:130\n*E\n" })
public final class TitleUpdateTask extends UpdateTask
{
    @NotNull
    private final Player player;
    private final int fadeIn;
    private final int duration;
    private final int fadeOut;
    @NotNull
    private final String title;
    @NotNull
    private final String subtitle;
    @NotNull
    private final Audience audience;
    @NotNull
    private final Lazy configManager$delegate;
    @NotNull
    private final AnimationHolder titleAnimation;
    @NotNull
    private final AnimationHolder subTitleAnimation;
    
    public TitleUpdateTask(@NotNull final Player player, final int fadeIn, final int duration, final int fadeOut, @NotNull final String title, @NotNull final String subtitle) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.player = player;
        this.fadeIn = fadeIn;
        this.duration = duration;
        this.fadeOut = fadeOut;
        this.title = title;
        this.subtitle = subtitle;
        final KoinComponent $this$get_u24default$iv = this;
        final Qualifier qualifier$iv = null;
        Function0 parameters$iv = null;
        final int $i$f$get = 0;
        BukkitAudiences bukkitAudiences;
        if ($this$get_u24default$iv instanceof KoinScopeComponent) {
            final Scope this_$iv$iv = ((KoinScopeComponent)$this$get_u24default$iv).getScope();
            final int $i$f$get2 = 0;
            bukkitAudiences = this_$iv$iv.get(Reflection.getOrCreateKotlinClass(BukkitAudiences.class), qualifier$iv, parameters$iv);
        }
        else {
            final Koin this_$iv$iv2 = $this$get_u24default$iv.getKoin();
            final int $i$f$get2 = 0;
            final Scope this_$iv$iv$iv = this_$iv$iv2.getScopeRegistry().getRootScope();
            final int $i$f$get3 = 0;
            bukkitAudiences = this_$iv$iv$iv.get(Reflection.getOrCreateKotlinClass(BukkitAudiences.class), qualifier$iv, parameters$iv);
        }
        final Audience player2 = bukkitAudiences.player(this.player);
        Intrinsics.checkNotNullExpressionValue(player2, "player(...)");
        this.audience = player2;
        final KoinComponent $this$inject_u24default$iv = this;
        final Qualifier qualifier$iv2 = null;
        final LazyThreadSafetyMode mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        parameters$iv = null;
        final int $i$f$inject = 0;
        this.configManager$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<ConfigManager>($this$inject_u24default$iv, qualifier$iv2, parameters$iv) {
            @NotNull
            @Override
            public final ConfigManager invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/task/TitleUpdateTask$special$$inlined$inject$default$1.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/task/TitleUpdateTask$special$$inlined$inject$default$1.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/task/TitleUpdateTask$special$$inlined$inject$default$1.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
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
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        });
        this.titleAnimation = AnimationHolder.Companion.create((CommandSender)this.player, this.title);
        this.subTitleAnimation = AnimationHolder.Companion.create((CommandSender)this.player, this.subtitle);
    }
    
    private final ConfigManager getConfigManager() {
        return this.configManager$delegate.getValue();
    }
    
    private final Title.Times times(final Duration fadeIn, final Duration stay, final Duration fadeOut) {
        final Title.Times times = Title.Times.times(fadeIn, stay, fadeOut);
        Intrinsics.checkNotNullExpressionValue(times, "times(...)");
        return times;
    }
    
    static /* synthetic */ Title.Times times$default(final TitleUpdateTask titleUpdateTask, Duration zero, Duration zero2, Duration zero3, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            zero = Duration.ZERO;
        }
        if ((n & 0x2) != 0x0) {
            zero2 = Duration.ZERO;
        }
        if ((n & 0x4) != 0x0) {
            zero3 = Duration.ZERO;
        }
        return titleUpdateTask.times(zero, zero2, zero3);
    }
    
    private final Component title() {
        return FunctionsKt.miniMessage(this.getConfigManager().parse((CommandSender)this.player, this.titleAnimation.parseNext(this.title)));
    }
    
    private final Component subtitle() {
        return FunctionsKt.miniMessage(this.getConfigManager().parse((CommandSender)this.player, this.subTitleAnimation.parseNext(this.subtitle)));
    }
    
    @Override
    public void stop() {
        super.stop();
        if (this.fadeOut == 0) {
            return;
        }
        final Audience audience = this.audience;
        final Component title = this.title();
        final Component subtitle = this.subtitle();
        final Duration duration = null;
        final Duration ofMillis = Duration.ofMillis(200L);
        Intrinsics.checkNotNullExpressionValue(ofMillis, "ofMillis(...)");
        final Duration ofSeconds = Duration.ofSeconds(this.fadeOut);
        Intrinsics.checkNotNullExpressionValue(ofSeconds, "ofSeconds(...)");
        audience.showTitle(Title.title(title, subtitle, times$default(this, duration, ofMillis, ofSeconds, 1, null)));
    }
    
    @Override
    public void update() {
        if (this.fadeIn == 0) {
            final Audience audience = this.audience;
            final Component title = this.title();
            final Component subtitle = this.subtitle();
            final Duration duration = null;
            final Duration ofMillis = Duration.ofMillis(200L);
            Intrinsics.checkNotNullExpressionValue(ofMillis, "ofMillis(...)");
            audience.showTitle(Title.title(title, subtitle, times$default(this, duration, ofMillis, null, 5, null)));
            return;
        }
        if (this.getTicksLived() == 0L) {
            final Audience audience2 = this.audience;
            final Component title2 = this.title();
            final Component subtitle2 = this.subtitle();
            final Duration ofSeconds = Duration.ofSeconds(this.fadeIn);
            Intrinsics.checkNotNullExpressionValue(ofSeconds, "ofSeconds(...)");
            final Duration ofMillis2 = Duration.ofMillis(200L);
            Intrinsics.checkNotNullExpressionValue(ofMillis2, "ofMillis(...)");
            audience2.showTitle(Title.title(title2, subtitle2, times$default(this, ofSeconds, ofMillis2, null, 4, null)));
        }
        else if (this.getTicksLived() > this.fadeIn * 20L) {
            final Audience audience3 = this.audience;
            final Component title3 = this.title();
            final Component subtitle3 = this.subtitle();
            final Duration duration2 = null;
            final Duration ofMillis3 = Duration.ofMillis(200L);
            Intrinsics.checkNotNullExpressionValue(ofMillis3, "ofMillis(...)");
            audience3.showTitle(Title.title(title3, subtitle3, times$default(this, duration2, ofMillis3, null, 5, null)));
        }
    }
    
    @Override
    public boolean shouldContinue() {
        return this.getTicksLived() < 20L * (this.fadeIn + this.duration) && this.player.isOnline();
    }
    
    @NotNull
    @Override
    public SynchronizationContext synchronizationContext() {
        return SynchronizationContext.ASYNC;
    }
}
