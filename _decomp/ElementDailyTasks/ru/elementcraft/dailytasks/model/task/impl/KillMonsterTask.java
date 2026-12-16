// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

import org.bukkit.entity.LivingEntity;
import kotlin.collections.CollectionsKt;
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
import org.bukkit.entity.EntityType;
import java.util.Set;
import ru.elementcraft.dailytasks.model.task.TaskType;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.dailytasks.model.task.SerializedTaskData;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.SerializationService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.dailytasks.model.task.base.KillEntitiesTask;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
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
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\u0003
                                                   \u0002\u0010"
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
                                                   \u0000\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012
                                                   \b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020&H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096D¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082.¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f
                                                   \u0004\b!\u0010"\u001a\u0004\b\u001f\u0010 ¨\u0006'""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/KillMonsterTask;", "Lru/elementcraft/dailytasks/model/task/base/KillEntitiesTask;", "logger", "Lorg/slf4j/Logger;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "entityTypes", "", "Lorg/bukkit/entity/EntityType;", "translatedItems", "", "Lnet/kyori/adventure/text/ComponentLike;", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "setup", "", "serializeData", "", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        KillMonsterTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 KillMonsterTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,74:1
                        147#2:75
                        113#3:76
                        *S KotlinDebug
                        *F
                        + 1 KillMonsterTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask
                        *L
                        65#1:75
                        72#1:76
                        *E
                        """ })
public final class KillMonsterTask extends KillEntitiesTask
{
    @NotNull
    private final SerializationService serializationService;
    @Nullable
    private final SerializedTaskData serializedData;
    @NotNull
    private final TaskType type;
    private final long goal;
    private Set<? extends EntityType> entityTypes;
    @NotNull
    private final Map<EntityType, ComponentLike> translatedItems;
    @NotNull
    private final Lazy description$delegate;
    
    @Inject
    public KillMonsterTask(@NotNull final Logger logger, @NotNull final SerializationService serializationService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        super(logger, configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.serializedData = serializedData;
        this.type = TaskType.KILL_SPECIFIC_MOB;
        this.goal = 20L;
        this.translatedItems = MapsKt.mapOf(new Pair[] { new Pair((Object)EntityType.BLAZE, (Object)Component.text("\u0438\u0444\u0440\u0438\u0442\u043e\u0432")), new Pair((Object)EntityType.ZOMBIFIED_PIGLIN, (Object)Component.text("\u0441\u0432\u0438\u043d\u043e\u0437\u043e\u043c\u0431\u0438")), new Pair((Object)EntityType.CREEPER, (Object)Component.text("\u043a\u0440\u0438\u043f\u0435\u0440\u043e\u0432")), new Pair((Object)EntityType.ENDERMAN, (Object)Component.text("\u044d\u043d\u0434\u0435\u0440\u043c\u0435\u043d\u043e\u0432")), new Pair((Object)EntityType.ZOMBIE, (Object)Component.text("\u0437\u043e\u043c\u0431\u0438")), new Pair((Object)EntityType.SKELETON, (Object)Component.text("\u0441\u043a\u0435\u043b\u0435\u0442\u043e\u0432")), new Pair((Object)EntityType.SPIDER, (Object)Component.text("\u043f\u0430\u0443\u043a\u043e\u0432")) });
        this.description$delegate = LazyKt.lazy(KillMonsterTask::description_delegate$lambda$0);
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
        //     1: invokespecial   ru/elementcraft/dailytasks/model/task/base/KillEntitiesTask.setup:()V
        //     4: aload_0         /* this */
        //     5: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //     8: ifnonnull       158
        //    11: aload_0         /* this */
        //    12: bipush          7
        //    14: anewarray       Ljava/util/Set;
        //    17: astore_1       
        //    18: aload_1        
        //    19: iconst_0       
        //    20: getstatic       org/bukkit/entity/EntityType.BLAZE:Lorg/bukkit/entity/EntityType;
        //    23: invokestatic    kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
        //    26: aastore        
        //    27: aload_1        
        //    28: iconst_1       
        //    29: getstatic       org/bukkit/entity/EntityType.ZOMBIFIED_PIGLIN:Lorg/bukkit/entity/EntityType;
        //    32: invokestatic    kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
        //    35: aastore        
        //    36: aload_1        
        //    37: iconst_2       
        //    38: getstatic       org/bukkit/entity/EntityType.CREEPER:Lorg/bukkit/entity/EntityType;
        //    41: invokestatic    kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
        //    44: aastore        
        //    45: aload_1        
        //    46: iconst_3       
        //    47: getstatic       org/bukkit/entity/EntityType.ENDERMAN:Lorg/bukkit/entity/EntityType;
        //    50: invokestatic    kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
        //    53: aastore        
        //    54: aload_1        
        //    55: iconst_4       
        //    56: iconst_3       
        //    57: anewarray       Lorg/bukkit/entity/EntityType;
        //    60: astore_2       
        //    61: aload_2        
        //    62: iconst_0       
        //    63: getstatic       org/bukkit/entity/EntityType.ZOMBIE:Lorg/bukkit/entity/EntityType;
        //    66: aastore        
        //    67: aload_2        
        //    68: iconst_1       
        //    69: getstatic       org/bukkit/entity/EntityType.ZOMBIE_VILLAGER:Lorg/bukkit/entity/EntityType;
        //    72: aastore        
        //    73: aload_2        
        //    74: iconst_2       
        //    75: getstatic       org/bukkit/entity/EntityType.HUSK:Lorg/bukkit/entity/EntityType;
        //    78: aastore        
        //    79: aload_2        
        //    80: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //    83: aastore        
        //    84: aload_1        
        //    85: iconst_5       
        //    86: iconst_2       
        //    87: anewarray       Lorg/bukkit/entity/EntityType;
        //    90: astore_2       
        //    91: aload_2        
        //    92: iconst_0       
        //    93: getstatic       org/bukkit/entity/EntityType.SKELETON:Lorg/bukkit/entity/EntityType;
        //    96: aastore        
        //    97: aload_2        
        //    98: iconst_1       
        //    99: getstatic       org/bukkit/entity/EntityType.STRAY:Lorg/bukkit/entity/EntityType;
        //   102: aastore        
        //   103: aload_2        
        //   104: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   107: aastore        
        //   108: aload_1        
        //   109: bipush          6
        //   111: iconst_2       
        //   112: anewarray       Lorg/bukkit/entity/EntityType;
        //   115: astore_2       
        //   116: aload_2        
        //   117: iconst_0       
        //   118: getstatic       org/bukkit/entity/EntityType.SPIDER:Lorg/bukkit/entity/EntityType;
        //   121: aastore        
        //   122: aload_2        
        //   123: iconst_1       
        //   124: getstatic       org/bukkit/entity/EntityType.CAVE_SPIDER:Lorg/bukkit/entity/EntityType;
        //   127: aastore        
        //   128: aload_2        
        //   129: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   132: aastore        
        //   133: aload_1        
        //   134: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   137: checkcast       Ljava/util/Collection;
        //   140: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //   143: checkcast       Lkotlin/random/Random;
        //   146: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //   149: checkcast       Ljava/util/Set;
        //   152: putfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.entityTypes:Ljava/util/Set;
        //   155: goto            238
        //   158: aload_0         /* this */
        //   159: aload_0         /* this */
        //   160: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //   163: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //   166: astore_1       
        //   167: aload_0         /* this */
        //   168: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   171: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getInternalData:()Ljava/lang/String;
        //   174: astore_2        /* string$iv */
        //   175: iconst_0       
        //   176: istore_3        /* $i$f$decodeFromString */
        //   177: aload_1         /* this_$iv */
        //   178: aload_1         /* this_$iv */
        //   179: invokevirtual   kotlinx/serialization/json/Json.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //   182: pop            
        //   183: new             Lkotlinx/serialization/internal/LinkedHashSetSerializer;
        //   186: dup            
        //   187: new             Lkotlinx/serialization/internal/EnumSerializer;
        //   190: dup            
        //   191: ldc_w           "org.bukkit.entity.EntityType"
        //   194: invokestatic    org/bukkit/entity/EntityType.values:()[Lorg/bukkit/entity/EntityType;
        //   197: checkcast       [Ljava/lang/Enum;
        //   200: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;)V
        //   203: invokespecial   kotlinx/serialization/internal/LinkedHashSetSerializer.<init>:(Lkotlinx/serialization/KSerializer;)V
        //   206: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //   209: aload_2         /* string$iv */
        //   210: invokevirtual   kotlinx/serialization/json/Json.decodeFromString:(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
        //   213: checkcast       Ljava/util/Set;
        //   216: putfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.entityTypes:Ljava/util/Set;
        //   219: aload_0         /* this */
        //   220: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.getProgressMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;
        //   223: checkcast       Ljava/util/Map;
        //   226: aload_0         /* this */
        //   227: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   230: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getProgress:()Ljava/util/Map;
        //   233: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   238: aload_0         /* this */
        //   239: aload_0         /* this */
        //   240: invokedynamic   BootstrapMethod #1, invoke:(Lru/elementcraft/dailytasks/model/task/impl/KillMonsterTask;)Lkotlin/jvm/functions/Function1;
        //   245: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.setEntityFilter:(Lkotlin/jvm/functions/Function1;)V
        //   248: return         
        //    StackMapTable: 00 02 FB 00 9E FD 00 4F 07 01 2A 07 01 2A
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
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //     4: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //     7: checkcast       Lkotlinx/serialization/StringFormat;
        //    10: astore_1       
        //    11: aload_0         /* this */
        //    12: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMonsterTask.entityTypes:Ljava/util/Set;
        //    15: dup            
        //    16: ifnonnull       27
        //    19: pop            
        //    20: ldc_w           "entityTypes"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    26: aconst_null    
        //    27: astore_2        /* value$iv */
        //    28: iconst_0       
        //    29: istore_3        /* $i$f$encodeToString */
        //    30: aload_1         /* $this$encodeToString$iv */
        //    31: aload_1         /* $this$encodeToString$iv */
        //    32: invokeinterface kotlinx/serialization/StringFormat.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    37: pop            
        //    38: new             Lkotlinx/serialization/internal/LinkedHashSetSerializer;
        //    41: dup            
        //    42: new             Lkotlinx/serialization/internal/EnumSerializer;
        //    45: dup            
        //    46: ldc_w           "org.bukkit.entity.EntityType"
        //    49: invokestatic    org/bukkit/entity/EntityType.values:()[Lorg/bukkit/entity/EntityType;
        //    52: checkcast       [Ljava/lang/Enum;
        //    55: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;)V
        //    58: invokespecial   kotlinx/serialization/internal/LinkedHashSetSerializer.<init>:(Lkotlinx/serialization/KSerializer;)V
        //    61: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    64: aload_2         /* value$iv */
        //    65: invokeinterface kotlinx/serialization/StringFormat.encodeToString:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
        //    70: areturn        
        //    StackMapTable: 00 01 FF 00 1B 00 02 07 00 02 07 01 42 00 01 07 00 C7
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
    
    private static final TextComponent description_delegate$lambda$0(final KillMonsterTask this$0) {
        final TextComponent.Builder builder = (TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u0423\u043d\u0438\u0447\u0442\u043e\u0436\u0438\u0442\u044c " + this$0.getGoal()));
        final Map<EntityType, ComponentLike> translatedItems = this$0.translatedItems;
        Set<? extends EntityType> entityTypes;
        if ((entityTypes = this$0.entityTypes) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entityTypes");
            entityTypes = null;
        }
        final ComponentLike value = translatedItems.get(CollectionsKt.first((Iterable)entityTypes));
        Intrinsics.checkNotNull((Object)value);
        return (TextComponent)((TextComponent.Builder)builder.append((ComponentLike)value)).build();
    }
    
    private static final boolean setup$lambda$1(final KillMonsterTask this$0, final LivingEntity it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        Set<? extends EntityType> entityTypes;
        if ((entityTypes = this$0.entityTypes) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entityTypes");
            entityTypes = null;
        }
        return entityTypes.contains(it.getType());
    }
}
