// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.base;

import kotlin.jvm.functions.Function1;
import org.bukkit.entity.Player;
import kotlin.Unit;
import org.bukkit.event.block.BlockBreakEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.slf4j.Logger;
import org.bukkit.block.Block;
import java.util.function.Predicate;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000>
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\b&\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0084\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013"\u0004\b\u0014\u0010\u0015¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask;", "Lru/elementcraft/dailytasks/model/task/base/MapBackedTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;)V", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "getCompositeTerminable", "()Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "blockFilter", "Ljava/util/function/Predicate;", "Lorg/bukkit/block/Block;", "getBlockFilter", "()Ljava/util/function/Predicate;", "setBlockFilter", "(Ljava/util/function/Predicate;)V", "setup", "", "destroy", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        BreakBlocksTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 BreakBlocksTask.kt
                        ru/elementcraft/dailytasks/model/task/base/BreakBlocksTask
                        + 2 Extensions.kt
                        ru/elementcraft/commons/paper/ExtensionsKt
                        *L
                        1#1,47:1
                        90#2:48
                        94#2,10:49
                        *S KotlinDebug
                        *F
                        + 1 BreakBlocksTask.kt
                        ru/elementcraft/dailytasks/model/task/base/BreakBlocksTask
                        *L
                        28#1:48
                        35#1:49,10
                        *E
                        """ })
public abstract class BreakBlocksTask extends MapBackedTask
{
    @NotNull
    private final DailyTasksService dailyTasksService;
    @NotNull
    private final SmartLifoCompositeTerminable compositeTerminable;
    @NotNull
    private Predicate<Block> blockFilter;
    
    public BreakBlocksTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        super(configurationProvider, dailyTasksService);
        this.dailyTasksService = dailyTasksService;
        this.compositeTerminable = new SmartLifoCompositeTerminable(logger, (Duration)null, 2, (DefaultConstructorMarker)null);
        this.blockFilter = BreakBlocksTask::blockFilter$lambda$0;
    }
    
    @NotNull
    protected final SmartLifoCompositeTerminable getCompositeTerminable() {
        return this.compositeTerminable;
    }
    
    @NotNull
    protected final Predicate<Block> getBlockFilter() {
        return this.blockFilter;
    }
    
    protected final void setBlockFilter(@NotNull final Predicate<Block> <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.blockFilter = <set-?>;
    }
    
    @Override
    public void setup() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_2        /* priority$iv */
        //     4: iconst_0       
        //     5: istore_3        /* $i$f$eventListener */
        //     6: ldc             Lorg/bukkit/event/block/BlockBreakEvent;.class
        //     8: aload_2         /* priority$iv */
        //     9: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;Lorg/bukkit/event/EventPriority;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    12: dup            
        //    13: ldc             "subscribe(...)"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handleSubclasses:()Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    23: dup            
        //    24: ldc             "handleSubclasses(...)"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.ignoreCancelled:(Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    32: aload_0         /* this */
        //    33: invokedynamic   BootstrapMethod #1, test:(Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask;)Ljava/util/function/Predicate;
        //    38: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.filter:(Ljava/util/function/Predicate;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    43: aload_0         /* this */
        //    44: invokedynamic   BootstrapMethod #2, invoke:(Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask;)Lkotlin/jvm/functions/Function1;
        //    49: invokedynamic   BootstrapMethod #3, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //    54: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //    59: aload_0         /* this */
        //    60: getfield        ru/elementcraft/dailytasks/model/task/base/BreakBlocksTask.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //    63: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //    66: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //    71: iconst_0       
        //    72: istore_1        /* $i$f$ignoreMissingClasses */
        //    73: new             Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask$setup$$inlined$ignoreMissingClasses$1;
        //    76: dup            
        //    77: aload_0         /* this */
        //    78: invokespecial   ru/elementcraft/dailytasks/model/task/base/BreakBlocksTask$setup$$inlined$ignoreMissingClasses$1.<init>:(Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask;)V
        //    81: checkcast       Lkotlin/jvm/functions/Function0;
        //    84: astore_2       
        //    85: iconst_2       
        //    86: anewarray       Lkotlin/reflect/KClass;
        //    89: astore_3       
        //    90: aload_3        
        //    91: iconst_0       
        //    92: ldc             Ljava/lang/NoClassDefFoundError;.class
        //    94: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    97: aastore        
        //    98: aload_3        
        //    99: iconst_1       
        //   100: ldc             Ljava/lang/ClassNotFoundException;.class
        //   102: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   105: aastore        
        //   106: aload_3        
        //   107: astore_3        /* exceptions$iv$iv */
        //   108: iconst_0       
        //   109: istore          $i$f$catch
        //   111: nop            
        //   112: aload_2         /* $this$catch$iv$iv */
        //   113: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //   118: pop            
        //   119: goto            153
        //   122: astore          e$iv$iv
        //   124: aload_3         /* exceptions$iv$iv */
        //   125: aload           e$iv$iv
        //   127: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   130: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   133: invokestatic    kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
        //   136: ifeq            150
        //   139: aload           e$iv$iv
        //   141: astore          it$iv
        //   143: iconst_0       
        //   144: istore          $i$a$-catch-ExtensionsKt$ignoreMissingClasses$2$iv
        //   146: nop            
        //   147: goto            153
        //   150: aload           e$iv$iv
        //   152: athrow         
        //   153: nop            
        //   154: nop            
        //   155: return         
        //    StackMapTable: 00 03 FF 00 7A 00 05 07 00 02 01 07 00 C6 07 00 D7 01 00 01 07 00 6C FC 00 1B 07 00 6C FA 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  111    119    122    153    Ljava/lang/Throwable;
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
    
    @Override
    public void destroy() {
        this.compositeTerminable.closeAndReportException();
    }
    
    private static final boolean blockFilter$lambda$0(final Block it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return false;
    }
    
    private static final boolean setup$lambda$1(final BreakBlocksTask this$0, final BlockBreakEvent it) {
        return this$0.blockFilter.test(it.getBlock());
    }
    
    private static final Unit setup$lambda$2(final BreakBlocksTask this$0, final BlockBreakEvent it) {
        final Player player = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        this$0.increaseProgress(player, 1L);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
