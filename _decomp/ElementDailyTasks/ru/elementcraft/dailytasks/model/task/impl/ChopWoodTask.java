// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

import org.bukkit.block.Block;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.LazyKt;
import kotlin.collections.MapsKt;
import net.kyori.adventure.text.Component;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.slf4j.Logger;
import kotlin.Lazy;
import net.kyori.adventure.text.ComponentLike;
import java.util.Map;
import ru.elementcraft.commons.paper.WoodType;
import ru.elementcraft.dailytasks.model.task.TaskType;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.dailytasks.model.task.SerializedTaskData;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.SerializationService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.dailytasks.model.task.base.BreakBlocksTask;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000b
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
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012
                                                   \b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0016R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096D¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f
                                                   \u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u0006&""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/ChopWoodTask;", "Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "woodType", "Lru/elementcraft/commons/paper/WoodType;", "translatedItems", "", "Lnet/kyori/adventure/text/ComponentLike;", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "setup", "", "serializeData", "", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        ChopWoodTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ChopWoodTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,66:1
                        147#2:67
                        113#3:68
                        *S KotlinDebug
                        *F
                        + 1 ChopWoodTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask
                        *L
                        57#1:67
                        64#1:68
                        *E
                        """ })
public final class ChopWoodTask extends BreakBlocksTask
{
    @NotNull
    private final SerializationService serializationService;
    @Nullable
    private final SerializedTaskData serializedData;
    @NotNull
    private final TaskType type;
    private final long goal;
    private WoodType woodType;
    @NotNull
    private final Map<WoodType, ComponentLike> translatedItems;
    @NotNull
    private final Lazy description$delegate;
    
    @Inject
    public ChopWoodTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @NotNull final SerializationService serializationService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        super(logger, configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.serializedData = serializedData;
        this.type = TaskType.CHOP_WOOD;
        this.goal = 40L;
        this.translatedItems = MapsKt.mapOf(new Pair[] { new Pair((Object)WoodType.OAK, (Object)Component.text("\u0434\u0443\u0431\u0430")), new Pair((Object)WoodType.DARK_OAK, (Object)Component.text("\u0442\u0451\u043c\u043d\u043e\u0433\u043e \u0434\u0443\u0431\u0430")), new Pair((Object)WoodType.BIRCH, (Object)Component.text("\u0431\u0435\u0440\u0451\u0437\u044b")), new Pair((Object)WoodType.SPRUCE, (Object)Component.text("\u0435\u043b\u0438")), new Pair((Object)WoodType.JUNGLE, (Object)Component.text("\u0442\u0440\u043e\u043f\u0438\u0447\u0435\u0441\u043a\u043e\u0433\u043e \u0434\u0435\u0440\u0435\u0432\u0430")), new Pair((Object)WoodType.ACACIA, (Object)Component.text("\u0430\u043a\u0430\u0446\u0438\u0438")) });
        this.description$delegate = LazyKt.lazy(ChopWoodTask::description_delegate$lambda$0);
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
        //     1: invokespecial   ru/elementcraft/dailytasks/model/task/base/BreakBlocksTask.setup:()V
        //     4: aload_0         /* this */
        //     5: getfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //     8: ifnonnull       36
        //    11: aload_0         /* this */
        //    12: invokestatic    ru/elementcraft/commons/paper/WoodType.getEntries:()Lkotlin/enums/EnumEntries;
        //    15: checkcast       Ljava/util/Collection;
        //    18: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //    21: checkcast       Lkotlin/random/Random;
        //    24: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //    27: checkcast       Lru/elementcraft/commons/paper/WoodType;
        //    30: putfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.woodType:Lru/elementcraft/commons/paper/WoodType;
        //    33: goto            108
        //    36: aload_0         /* this */
        //    37: aload_0         /* this */
        //    38: getfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //    41: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //    44: astore_1       
        //    45: aload_0         /* this */
        //    46: getfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //    49: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getInternalData:()Ljava/lang/String;
        //    52: astore_2        /* string$iv */
        //    53: iconst_0       
        //    54: istore_3        /* $i$f$decodeFromString */
        //    55: aload_1         /* this_$iv */
        //    56: aload_1         /* this_$iv */
        //    57: invokevirtual   kotlinx/serialization/json/Json.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    60: pop            
        //    61: new             Lkotlinx/serialization/internal/EnumSerializer;
        //    64: dup            
        //    65: ldc             "ru.elementcraft.commons.paper.WoodType"
        //    67: invokestatic    ru/elementcraft/commons/paper/WoodType.values:()[Lru/elementcraft/commons/paper/WoodType;
        //    70: checkcast       [Ljava/lang/Enum;
        //    73: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;)V
        //    76: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //    79: aload_2         /* string$iv */
        //    80: invokevirtual   kotlinx/serialization/json/Json.decodeFromString:(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
        //    83: checkcast       Lru/elementcraft/commons/paper/WoodType;
        //    86: putfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.woodType:Lru/elementcraft/commons/paper/WoodType;
        //    89: aload_0         /* this */
        //    90: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.getProgressMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;
        //    93: checkcast       Ljava/util/Map;
        //    96: aload_0         /* this */
        //    97: getfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   100: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getProgress:()Ljava/util/Map;
        //   103: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   108: aload_0         /* this */
        //   109: aload_0         /* this */
        //   110: invokedynamic   BootstrapMethod #1, test:(Lru/elementcraft/dailytasks/model/task/impl/ChopWoodTask;)Ljava/util/function/Predicate;
        //   115: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.setBlockFilter:(Ljava/util/function/Predicate;)V
        //   118: return         
        //    StackMapTable: 00 02 24 FB 00 47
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
    @Override
    public String serializeData() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //     4: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //     7: checkcast       Lkotlinx/serialization/StringFormat;
        //    10: astore_1       
        //    11: aload_0         /* this */
        //    12: getfield        ru/elementcraft/dailytasks/model/task/impl/ChopWoodTask.woodType:Lru/elementcraft/commons/paper/WoodType;
        //    15: dup            
        //    16: ifnonnull       27
        //    19: pop            
        //    20: ldc_w           "woodType"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    26: aconst_null    
        //    27: astore_2        /* value$iv */
        //    28: iconst_0       
        //    29: istore_3        /* $i$f$encodeToString */
        //    30: aload_1         /* $this$encodeToString$iv */
        //    31: aload_1         /* $this$encodeToString$iv */
        //    32: invokeinterface kotlinx/serialization/StringFormat.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    37: pop            
        //    38: new             Lkotlinx/serialization/internal/EnumSerializer;
        //    41: dup            
        //    42: ldc             "ru.elementcraft.commons.paper.WoodType"
        //    44: invokestatic    ru/elementcraft/commons/paper/WoodType.values:()[Lru/elementcraft/commons/paper/WoodType;
        //    47: checkcast       [Ljava/lang/Enum;
        //    50: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;)V
        //    53: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    56: aload_2         /* value$iv */
        //    57: invokeinterface kotlinx/serialization/StringFormat.encodeToString:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
        //    62: areturn        
        //    StackMapTable: 00 01 FF 00 1B 00 02 07 00 02 07 01 1E 00 01 07 00 65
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
    
    private static final TextComponent description_delegate$lambda$0(final ChopWoodTask this$0) {
        final TextComponent.Builder builder = (TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u041d\u0430\u0440\u0443\u0431\u0438\u0442\u044c " + this$0.getGoal()));
        final Map<WoodType, ComponentLike> translatedItems = this$0.translatedItems;
        WoodType woodType;
        if ((woodType = this$0.woodType) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("woodType");
            woodType = null;
        }
        final ComponentLike value = translatedItems.get(woodType);
        Intrinsics.checkNotNull((Object)value);
        return (TextComponent)((TextComponent.Builder)builder.append((ComponentLike)value)).build();
    }
    
    private static final boolean setup$lambda$1(final ChopWoodTask this$0, final Block it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        WoodType woodType;
        if ((woodType = this$0.woodType) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("woodType");
            woodType = null;
        }
        return woodType.isRelated(it);
    }
}
