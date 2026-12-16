// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

import kotlin.jvm.functions.Function1;
import org.bukkit.entity.Player;
import kotlin.Unit;
import org.bukkit.event.player.PlayerFishEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.slf4j.Logger;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import kotlin.Lazy;
import ru.elementcraft.dailytasks.model.task.TaskType;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.dailytasks.model.task.SerializedTaskData;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.SerializationService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.dailytasks.model.task.base.MapBackedTask;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000Z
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012
                                                   \b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0016J\b\u0010"\u001a\u00020#H\u0016R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096D¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f
                                                   \u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006$""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/CatchFishTask;", "Lru/elementcraft/dailytasks/model/task/base/MapBackedTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "setup", "", "destroy", "serializeData", "", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        CatchFishTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CatchFishTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/CatchFishTask
                        + 2 Extensions.kt
                        ru/elementcraft/commons/paper/ExtensionsKt
                        + 3 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,70:1
                        90#2:71
                        94#2,10:72
                        113#3:82
                        *S KotlinDebug
                        *F
                        + 1 CatchFishTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/CatchFishTask
                        *L
                        50#1:71
                        57#1:72,10
                        68#1:82
                        *E
                        """ })
public final class CatchFishTask extends MapBackedTask
{
    @NotNull
    private final SerializationService serializationService;
    @Nullable
    private final SerializedTaskData serializedData;
    @NotNull
    private final TaskType type;
    private final long goal;
    @NotNull
    private final Lazy description$delegate;
    @NotNull
    private final SmartLifoCompositeTerminable compositeTerminable;
    
    @Inject
    public CatchFishTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @NotNull final SerializationService serializationService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        super(configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.serializedData = serializedData;
        this.type = TaskType.CATCH_FISH;
        this.goal = 15L;
        this.description$delegate = LazyKt.lazy(CatchFishTask::description_delegate$lambda$0);
        this.compositeTerminable = new SmartLifoCompositeTerminable(logger, (Duration)null, 2, (DefaultConstructorMarker)null);
    }
    
    @NotNull
    @Override
    public TaskType getType() {
        return this.type;
    }
    
    @Override
    public long getGoal() {
        return this.goal;
    }
    
    @NotNull
    @Override
    public Component getDescription() {
        final Object value = this.description$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Component)value;
    }
    
    @Override
    public void setup() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/CatchFishTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //     4: ifnull          26
        //     7: aload_0         /* this */
        //     8: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/CatchFishTask.getProgressMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;
        //    11: checkcast       Ljava/util/Map;
        //    14: aload_0         /* this */
        //    15: getfield        ru/elementcraft/dailytasks/model/task/impl/CatchFishTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //    18: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getProgress:()Ljava/util/Map;
        //    21: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //    26: getstatic       org/bukkit/event/EventPriority.MONITOR:Lorg/bukkit/event/EventPriority;
        //    29: astore_2        /* priority$iv */
        //    30: iconst_0       
        //    31: istore_3        /* $i$f$eventListener */
        //    32: ldc             Lorg/bukkit/event/player/PlayerFishEvent;.class
        //    34: aload_2         /* priority$iv */
        //    35: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;Lorg/bukkit/event/EventPriority;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    38: dup            
        //    39: ldc             "subscribe(...)"
        //    41: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    44: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handleSubclasses:()Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    49: dup            
        //    50: ldc             "handleSubclasses(...)"
        //    52: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    55: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.ignoreCancelled:(Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    58: invokedynamic   BootstrapMethod #1, test:()Ljava/util/function/Predicate;
        //    63: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.filter:(Ljava/util/function/Predicate;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //    68: aload_0         /* this */
        //    69: invokedynamic   BootstrapMethod #2, invoke:(Lru/elementcraft/dailytasks/model/task/impl/CatchFishTask;)Lkotlin/jvm/functions/Function1;
        //    74: invokedynamic   BootstrapMethod #3, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //    79: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //    84: aload_0         /* this */
        //    85: getfield        ru/elementcraft/dailytasks/model/task/impl/CatchFishTask.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //    88: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //    91: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //    96: iconst_0       
        //    97: istore_1        /* $i$f$ignoreMissingClasses */
        //    98: new             Lru/elementcraft/dailytasks/model/task/impl/CatchFishTask$setup$$inlined$ignoreMissingClasses$1;
        //   101: dup            
        //   102: aload_0         /* this */
        //   103: invokespecial   ru/elementcraft/dailytasks/model/task/impl/CatchFishTask$setup$$inlined$ignoreMissingClasses$1.<init>:(Lru/elementcraft/dailytasks/model/task/impl/CatchFishTask;)V
        //   106: checkcast       Lkotlin/jvm/functions/Function0;
        //   109: astore_2       
        //   110: iconst_2       
        //   111: anewarray       Lkotlin/reflect/KClass;
        //   114: astore_3       
        //   115: aload_3        
        //   116: iconst_0       
        //   117: ldc_w           Ljava/lang/NoClassDefFoundError;.class
        //   120: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   123: aastore        
        //   124: aload_3        
        //   125: iconst_1       
        //   126: ldc_w           Ljava/lang/ClassNotFoundException;.class
        //   129: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   132: aastore        
        //   133: aload_3        
        //   134: astore_3        /* exceptions$iv$iv */
        //   135: iconst_0       
        //   136: istore          $i$f$catch
        //   138: nop            
        //   139: aload_2         /* $this$catch$iv$iv */
        //   140: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //   145: pop            
        //   146: goto            180
        //   149: astore          e$iv$iv
        //   151: aload_3         /* exceptions$iv$iv */
        //   152: aload           e$iv$iv
        //   154: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   157: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   160: invokestatic    kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
        //   163: ifeq            177
        //   166: aload           e$iv$iv
        //   168: astore          it$iv
        //   170: iconst_0       
        //   171: istore          $i$a$-catch-ExtensionsKt$ignoreMissingClasses$2$iv
        //   173: nop            
        //   174: goto            180
        //   177: aload           e$iv$iv
        //   179: athrow         
        //   180: nop            
        //   181: nop            
        //   182: return         
        //    StackMapTable: 00 04 1A FF 00 7A 00 05 07 00 02 01 07 01 05 07 01 15 01 00 01 07 00 9F FC 00 1B 07 00 9F FA 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  138    146    149    180    Ljava/lang/Throwable;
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
    
    @NotNull
    @Override
    public String serializeData() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/CatchFishTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //     4: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //     7: checkcast       Lkotlinx/serialization/StringFormat;
        //    10: astore_1       
        //    11: ldc_w           ""
        //    14: astore_2        /* value$iv */
        //    15: iconst_0       
        //    16: istore_3        /* $i$f$encodeToString */
        //    17: aload_1         /* $this$encodeToString$iv */
        //    18: aload_1         /* $this$encodeToString$iv */
        //    19: invokeinterface kotlinx/serialization/StringFormat.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    24: pop            
        //    25: getstatic       kotlinx/serialization/internal/StringSerializer.INSTANCE:Lkotlinx/serialization/internal/StringSerializer;
        //    28: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    31: aload_2         /* value$iv */
        //    32: invokeinterface kotlinx/serialization/StringFormat.encodeToString:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
        //    37: areturn        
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
    
    private static final TextComponent description_delegate$lambda$0(final CatchFishTask this$0) {
        return (TextComponent)((TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u041f\u043e\u0439\u043c\u0430\u0442\u044c " + this$0.getGoal() + " \u0440\u044b\u0431"))).build();
    }
    
    private static final boolean setup$lambda$1(final PlayerFishEvent it) {
        return it.getState() == PlayerFishEvent.State.CAUGHT_FISH;
    }
    
    private static final Unit setup$lambda$2(final CatchFishTask this$0, final PlayerFishEvent it) {
        final Player player = it.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        this$0.increaseProgress(player, 1L);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
