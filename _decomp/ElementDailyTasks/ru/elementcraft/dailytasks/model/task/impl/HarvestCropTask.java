// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import org.bukkit.material.MaterialData;
import org.bukkit.CropState;
import org.bukkit.material.Crops;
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
import org.bukkit.Material;
import java.util.Map;
import ru.elementcraft.dailytasks.model.task.TaskType;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.dailytasks.model.task.SerializedTaskData;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.SerializationService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.dailytasks.model.task.base.BreakBlocksTask;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000h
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
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001'B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012
                                                   \b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020&H\u0016R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f
                                                   \u0004\b!\u0010"\u001a\u0004\b\u001f\u0010 ¨\u0006(""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask;", "Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "plant", "Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;", "translatedItems", "", "Lorg/bukkit/Material;", "Lnet/kyori/adventure/text/ComponentLike;", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "setup", "", "serializeData", "", "PlantVariant", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        HarvestCropTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 HarvestCropTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,87:1
                        147#2:88
                        113#3:89
                        *S KotlinDebug
                        *F
                        + 1 HarvestCropTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask
                        *L
                        57#1:88
                        76#1:89
                        *E
                        """ })
public final class HarvestCropTask extends BreakBlocksTask
{
    @NotNull
    private final SerializationService serializationService;
    @Nullable
    private final SerializedTaskData serializedData;
    @NotNull
    private final TaskType type;
    private PlantVariant plant;
    @NotNull
    private final Map<Material, ComponentLike> translatedItems;
    @NotNull
    private final Lazy description$delegate;
    
    @Inject
    public HarvestCropTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @NotNull final SerializationService serializationService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        super(logger, configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.serializedData = serializedData;
        this.type = TaskType.HARVEST_CROP;
        this.translatedItems = MapsKt.mapOf(new Pair[] { new Pair((Object)Material.POTATO, (Object)Component.text("\u043a\u0430\u0440\u0442\u043e\u0444\u0435\u043b\u044f")), new Pair((Object)Material.CARROT, (Object)Component.text("\u043c\u043e\u0440\u043a\u043e\u0432\u043a\u0438")), new Pair((Object)Material.WHEAT_SEEDS, (Object)Component.text("\u043f\u0448\u0435\u043d\u0438\u0446\u044b")), new Pair((Object)Material.NETHER_WART_BLOCK, (Object)Component.text("\u0430\u0434\u0441\u043a\u0438\u0445 \u043d\u0430\u0440\u043e\u0441\u0442\u043e\u0432")) });
        this.description$delegate = LazyKt.lazy(HarvestCropTask::description_delegate$lambda$0);
    }
    
    @NotNull
    @Override
    public TaskType getType() {
        return this.type;
    }
    
    @Override
    public long getGoal() {
        PlantVariant plant;
        if ((plant = this.plant) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plant");
            plant = null;
        }
        return plant.getGoal();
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
        //     5: getfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //     8: ifnonnull       36
        //    11: aload_0         /* this */
        //    12: invokestatic    ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant.getEntries:()Lkotlin/enums/EnumEntries;
        //    15: checkcast       Ljava/util/Collection;
        //    18: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //    21: checkcast       Lkotlin/random/Random;
        //    24: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //    27: checkcast       Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;
        //    30: putfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.plant:Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;
        //    33: goto            108
        //    36: aload_0         /* this */
        //    37: aload_0         /* this */
        //    38: getfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //    41: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //    44: astore_1       
        //    45: aload_0         /* this */
        //    46: getfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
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
        //    65: ldc             "ru.elementcraft.dailytasks.model.task.impl.HarvestCropTask.PlantVariant"
        //    67: invokestatic    ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant.values:()[Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;
        //    70: checkcast       [Ljava/lang/Enum;
        //    73: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;)V
        //    76: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //    79: aload_2         /* string$iv */
        //    80: invokevirtual   kotlinx/serialization/json/Json.decodeFromString:(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
        //    83: checkcast       Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;
        //    86: putfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.plant:Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;
        //    89: aload_0         /* this */
        //    90: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.getProgressMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;
        //    93: checkcast       Ljava/util/Map;
        //    96: aload_0         /* this */
        //    97: getfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   100: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getProgress:()Ljava/util/Map;
        //   103: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   108: aload_0         /* this */
        //   109: aload_0         /* this */
        //   110: invokedynamic   BootstrapMethod #1, test:(Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask;)Ljava/util/function/Predicate;
        //   115: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.setBlockFilter:(Ljava/util/function/Predicate;)V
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
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //     4: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //     7: checkcast       Lkotlinx/serialization/StringFormat;
        //    10: astore_1       
        //    11: aload_0         /* this */
        //    12: getfield        ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask.plant:Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;
        //    15: dup            
        //    16: ifnonnull       26
        //    19: pop            
        //    20: ldc             "plant"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    25: aconst_null    
        //    26: astore_2        /* value$iv */
        //    27: iconst_0       
        //    28: istore_3        /* $i$f$encodeToString */
        //    29: aload_1         /* $this$encodeToString$iv */
        //    30: aload_1         /* $this$encodeToString$iv */
        //    31: invokeinterface kotlinx/serialization/StringFormat.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    36: pop            
        //    37: new             Lkotlinx/serialization/internal/EnumSerializer;
        //    40: dup            
        //    41: ldc             "ru.elementcraft.dailytasks.model.task.impl.HarvestCropTask.PlantVariant"
        //    43: invokestatic    ru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant.values:()[Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;
        //    46: checkcast       [Ljava/lang/Enum;
        //    49: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;)V
        //    52: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    55: aload_2         /* value$iv */
        //    56: invokeinterface kotlinx/serialization/StringFormat.encodeToString:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
        //    61: areturn        
        //    StackMapTable: 00 01 FF 00 1A 00 02 07 00 02 07 01 1A 00 01 07 00 40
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
    
    private static final TextComponent description_delegate$lambda$0(final HarvestCropTask this$0) {
        final TextComponent.Builder builder = (TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u0421\u043e\u0431\u0440\u0430\u0442\u044c " + this$0.getGoal()));
        final Map<Material, ComponentLike> translatedItems = this$0.translatedItems;
        PlantVariant plant;
        if ((plant = this$0.plant) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plant");
            plant = null;
        }
        final ComponentLike value = translatedItems.get(plant.getType());
        Intrinsics.checkNotNull((Object)value);
        return (TextComponent)((TextComponent.Builder)builder.append((ComponentLike)value)).build();
    }
    
    private static final boolean setup$lambda$1(final HarvestCropTask this$0, final Block block) {
        Intrinsics.checkNotNullParameter((Object)block, "block");
        final Material type = block.getType();
        PlantVariant plant;
        if ((plant = this$0.plant) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plant");
            plant = null;
        }
        if (type == plant.getType()) {
            PlantVariant plant2;
            if ((plant2 = this$0.plant) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("plant");
                plant2 = null;
            }
            if (!plant2.isCrop()) {
                return true;
            }
            final MaterialData data = block.getState().getData();
            Intrinsics.checkNotNullExpressionValue((Object)data, "getData(...)");
            final MaterialData materialData = data;
            if (materialData instanceof Crops && ((Crops)materialData).getState() == CropState.RIPE) {
                return true;
            }
        }
        return false;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001e
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0000
                                                       \u0002\u0010	
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/HarvestCropTask$PlantVariant;", "", "goal", "", "type", "Lorg/bukkit/Material;", "isCrop", "", "<init>", "(Ljava/lang/String;IJLorg/bukkit/Material;Z)V", "getGoal", "()J", "getType", "()Lorg/bukkit/Material;", "()Z", "POTATO", "CARROT", "WHEAT", "NETHER_WART", "element-daily-tasks" })
    public enum PlantVariant
    {
        private final long goal;
        @NotNull
        private final Material type;
        private final boolean isCrop;
        
        POTATO(30L, Material.POTATO, true), 
        CARROT(30L, Material.CARROT, true), 
        WHEAT(30L, Material.WHEAT_SEEDS, true), 
        NETHER_WART(30L, Material.NETHER_WART_BLOCK, true);
        
        private static final /* synthetic */ PlantVariant[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        private PlantVariant(final long goal, final Material type, final boolean isCrop) {
            this.goal = goal;
            this.type = type;
            this.isCrop = isCrop;
        }
        
        public final long getGoal() {
            return this.goal;
        }
        
        @NotNull
        public final Material getType() {
            return this.type;
        }
        
        public final boolean isCrop() {
            return this.isCrop;
        }
        
        @NotNull
        public static EnumEntries<PlantVariant> getEntries() {
            return (EnumEntries<PlantVariant>)PlantVariant.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])PlantVariant.$VALUES);
        }
    }
}
