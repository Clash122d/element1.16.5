// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import java.util.Set;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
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
                                                   \u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002'(B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012
                                                   \b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020&H\u0016R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f
                                                   \u0004\b!\u0010"\u001a\u0004\b\u001f\u0010 ¨\u0006)""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask;", "Lru/elementcraft/dailytasks/model/task/base/BreakBlocksTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "currentSelection", "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;", "translatedItems", "", "Lorg/bukkit/Material;", "Lnet/kyori/adventure/text/ComponentLike;", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "setup", "", "serializeData", "", "CurrentSelection", "OreGroup", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        MineOreTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MineOreTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/MineOreTask
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,80:1
                        147#2:81
                        113#3:82
                        *S KotlinDebug
                        *F
                        + 1 MineOreTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/MineOreTask
                        *L
                        59#1:81
                        66#1:82
                        *E
                        """ })
public final class MineOreTask extends BreakBlocksTask
{
    @NotNull
    private final SerializationService serializationService;
    @Nullable
    private final SerializedTaskData serializedData;
    @NotNull
    private final TaskType type;
    private CurrentSelection currentSelection;
    @NotNull
    private final Map<Material, ComponentLike> translatedItems;
    @NotNull
    private final Lazy description$delegate;
    
    @Inject
    public MineOreTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @NotNull final SerializationService serializationService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        super(logger, configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.serializedData = serializedData;
        this.type = TaskType.MINE_ORE;
        this.translatedItems = MapsKt.mapOf(new Pair[] { new Pair((Object)Material.DIAMOND_ORE, (Object)Component.text("\u0430\u043b\u043c\u0430\u0437\u043e\u0432")), new Pair((Object)Material.IRON_ORE, (Object)Component.text("\u0436\u0435\u043b\u0435\u0437\u0430")), new Pair((Object)Material.REDSTONE_ORE, (Object)Component.text("\u0440\u0435\u0434\u0441\u0442\u043e\u0443\u043d\u0430")), new Pair((Object)Material.COAL_ORE, (Object)Component.text("\u0443\u0433\u043b\u044f")), new Pair((Object)Material.GOLD_ORE, (Object)Component.text("\u0437\u043e\u043b\u043e\u0442\u0430")), new Pair((Object)Material.LAPIS_ORE, (Object)Component.text("\u043b\u0430\u0437\u0443\u0440\u0438\u0442\u0430")) });
        this.description$delegate = LazyKt.lazy(MineOreTask::description_delegate$lambda$0);
    }
    
    @NotNull
    @Override
    public TaskType getType() {
        return this.type;
    }
    
    @Override
    public long getGoal() {
        CurrentSelection currentSelection;
        if ((currentSelection = this.currentSelection) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentSelection");
            currentSelection = null;
        }
        return currentSelection.getGroup().getAmount();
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
        //     5: getfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //     8: ifnonnull       64
        //    11: invokestatic    ru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup.getEntries:()Lkotlin/enums/EnumEntries;
        //    14: checkcast       Ljava/util/Collection;
        //    17: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //    20: checkcast       Lkotlin/random/Random;
        //    23: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //    26: checkcast       Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup;
        //    29: astore_1        /* group */
        //    30: aload_0         /* this */
        //    31: new             Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;
        //    34: dup            
        //    35: aload_1         /* group */
        //    36: aload_1         /* group */
        //    37: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup.getTypes:()Ljava/util/Set;
        //    40: checkcast       Ljava/util/Collection;
        //    43: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //    46: checkcast       Lkotlin/random/Random;
        //    49: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //    52: checkcast       Lorg/bukkit/Material;
        //    55: invokespecial   ru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection.<init>:(Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup;Lorg/bukkit/Material;)V
        //    58: putfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.currentSelection:Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;
        //    61: goto            127
        //    64: aload_0         /* this */
        //    65: aload_0         /* this */
        //    66: getfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //    69: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //    72: astore_1       
        //    73: aload_0         /* this */
        //    74: getfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //    77: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getInternalData:()Ljava/lang/String;
        //    80: astore_2        /* string$iv */
        //    81: iconst_0       
        //    82: istore_3        /* $i$f$decodeFromString */
        //    83: aload_1         /* this_$iv */
        //    84: aload_1         /* this_$iv */
        //    85: invokevirtual   kotlinx/serialization/json/Json.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    88: pop            
        //    89: getstatic       ru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection.Companion:Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection$Companion;
        //    92: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection$Companion.serializer:()Lkotlinx/serialization/KSerializer;
        //    95: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //    98: aload_2         /* string$iv */
        //    99: invokevirtual   kotlinx/serialization/json/Json.decodeFromString:(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
        //   102: checkcast       Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;
        //   105: putfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.currentSelection:Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;
        //   108: aload_0         /* this */
        //   109: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/MineOreTask.getProgressMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;
        //   112: checkcast       Ljava/util/Map;
        //   115: aload_0         /* this */
        //   116: getfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   119: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getProgress:()Ljava/util/Map;
        //   122: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   127: aload_0         /* this */
        //   128: aload_0         /* this */
        //   129: invokedynamic   BootstrapMethod #1, test:(Lru/elementcraft/dailytasks/model/task/impl/MineOreTask;)Ljava/util/function/Predicate;
        //   134: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/MineOreTask.setBlockFilter:(Ljava/util/function/Predicate;)V
        //   137: return         
        //    StackMapTable: 00 02 FB 00 40 FC 00 3E 07 01 19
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
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //     4: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //     7: checkcast       Lkotlinx/serialization/StringFormat;
        //    10: astore_1       
        //    11: aload_0         /* this */
        //    12: getfield        ru/elementcraft/dailytasks/model/task/impl/MineOreTask.currentSelection:Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;
        //    15: dup            
        //    16: ifnonnull       26
        //    19: pop            
        //    20: ldc             "currentSelection"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    25: aconst_null    
        //    26: astore_2        /* value$iv */
        //    27: iconst_0       
        //    28: istore_3        /* $i$f$encodeToString */
        //    29: aload_1         /* $this$encodeToString$iv */
        //    30: aload_1         /* $this$encodeToString$iv */
        //    31: invokeinterface kotlinx/serialization/StringFormat.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    36: pop            
        //    37: getstatic       ru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection.Companion:Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection$Companion;
        //    40: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection$Companion.serializer:()Lkotlinx/serialization/KSerializer;
        //    43: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    46: aload_2         /* value$iv */
        //    47: invokeinterface kotlinx/serialization/StringFormat.encodeToString:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
        //    52: areturn        
        //    StackMapTable: 00 01 FF 00 1A 00 02 07 00 02 07 01 34 00 01 07 00 41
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
    
    private static final TextComponent description_delegate$lambda$0(final MineOreTask this$0) {
        final TextComponent.Builder builder = (TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u0414\u043e\u0431\u044b\u0442\u044c " + this$0.getGoal()));
        final Map<Material, ComponentLike> translatedItems = this$0.translatedItems;
        CurrentSelection currentSelection;
        if ((currentSelection = this$0.currentSelection) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentSelection");
            currentSelection = null;
        }
        final ComponentLike value = translatedItems.get(currentSelection.getType());
        Intrinsics.checkNotNull((Object)value);
        return (TextComponent)((TextComponent.Builder)builder.append((ComponentLike)value)).build();
    }
    
    private static final boolean setup$lambda$1(final MineOreTask this$0, final Block block) {
        Intrinsics.checkNotNullParameter((Object)block, "block");
        final Material type = block.getType();
        CurrentSelection currentSelection;
        if ((currentSelection = this$0.currentSelection) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentSelection");
            currentSelection = null;
        }
        return type == currentSelection.getType();
    }
    
    @Serializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000J
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b	
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020	\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010
                                                       \u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ	\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0017\u001a\u00020	H\u00d6\u0001J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;", "", "group", "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup;", "type", "Lorg/bukkit/Material;", "<init>", "(Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup;Lorg/bukkit/Material;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup;Lorg/bukkit/Material;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGroup", "()Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup;", "getType", "()Lorg/bukkit/Material;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$element_daily_tasks", "$serializer", "Companion", "element-daily-tasks" })
    public static final class CurrentSelection
    {
        @NotNull
        public static final Companion Companion;
        @NotNull
        private final OreGroup group = group;
        @NotNull
        private final Material type = type;
        @JvmField
        @NotNull
        private static final Lazy<KSerializer<Object>>[] $childSerializers;
        
        public CurrentSelection(@NotNull final OreGroup group, @NotNull final Material type) {
            Intrinsics.checkNotNullParameter((Object)group, "group");
            Intrinsics.checkNotNullParameter((Object)type, "type");
            this.group = group;
            this.type = type;
        }
        
        @NotNull
        public final OreGroup getGroup() {
            return this.group;
        }
        
        @NotNull
        public final Material getType() {
            return this.type;
        }
        
        @NotNull
        public final OreGroup component1() {
            return this.group;
        }
        
        @NotNull
        public final Material component2() {
            return this.type;
        }
        
        @NotNull
        public final CurrentSelection copy(@NotNull final OreGroup group, @NotNull final Material type) {
            Intrinsics.checkNotNullParameter((Object)group, "group");
            Intrinsics.checkNotNullParameter((Object)type, "type");
            return new CurrentSelection(group, type);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "CurrentSelection(group=" + this.group + ", type=" + this.type;
        }
        
        @Override
        public int hashCode() {
            int result = this.group.hashCode();
            result = result * 31 + this.type.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentSelection)) {
                return false;
            }
            final CurrentSelection currentSelection = (CurrentSelection)other;
            return this.group == currentSelection.group && this.type == currentSelection.type;
        }
        
        static {
            Companion = new Companion(null);
            $childSerializers = new Lazy[] { LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("ru.elementcraft.dailytasks.model.task.impl.MineOreTask.OreGroup", (Enum[])OreGroup.values())), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("org.bukkit.Material", (Enum[])Material.values())) };
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000\u0016
                                                           \u0002\u0018\u0002
                                                           \u0002\u0010\u0000
                                                           \u0002\b\u0003
                                                           \u0002\u0018\u0002
                                                           \u0002\u0018\u0002
                                                           \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$CurrentSelection;", "element-daily-tasks" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @NotNull
            public final KSerializer<CurrentSelection> serializer() {
                return (KSerializer<CurrentSelection>)$serializer.INSTANCE;
            }
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001c
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0000
                                                       \u0002\u0010	
                                                       \u0000
                                                       \u0002\u0010"
                                                       \u0002\u0018\u0002
                                                       \u0002\b
                                                       \b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fj\u0002\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/MineOreTask$OreGroup;", "", "amount", "", "types", "", "Lorg/bukkit/Material;", "<init>", "(Ljava/lang/String;IJLjava/util/Set;)V", "getAmount", "()J", "getTypes", "()Ljava/util/Set;", "FIRST", "SECOND", "THIRD", "element-daily-tasks" })
    public enum OreGroup
    {
        private final long amount;
        @NotNull
        private final Set<Material> types;
        
        FIRST(5L, (Set<? extends Material>)SetsKt.setOf((Object)Material.DIAMOND_ORE)), 
        SECOND(30L, (Set<? extends Material>)SetsKt.setOf((Object[])new Material[] { Material.IRON_ORE, Material.REDSTONE_ORE, Material.COAL_ORE })), 
        THIRD(20L, (Set<? extends Material>)SetsKt.setOf((Object[])new Material[] { Material.GOLD_ORE, Material.LAPIS_ORE }));
        
        private static final /* synthetic */ OreGroup[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        private OreGroup(final long amount, final Set<? extends Material> types) {
            this.amount = amount;
            this.types = (Set<Material>)types;
        }
        
        public final long getAmount() {
            return this.amount;
        }
        
        @NotNull
        public final Set<Material> getTypes() {
            return this.types;
        }
        
        @NotNull
        public static EnumEntries<OreGroup> getEntries() {
            return (EnumEntries<OreGroup>)OreGroup.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])OreGroup.$VALUES);
        }
    }
}
