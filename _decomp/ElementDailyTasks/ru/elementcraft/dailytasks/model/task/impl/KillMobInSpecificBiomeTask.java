// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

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
import org.bukkit.Location;
import kotlin.text.StringsKt;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.entity.LivingEntity;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import ru.elementcraft.commons.paper.BukkitTranslations;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.LazyKt;
import kotlin.collections.MapsKt;
import net.kyori.adventure.text.Component;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import org.slf4j.Logger;
import kotlin.Lazy;
import net.kyori.adventure.text.ComponentLike;
import java.util.Map;
import org.bukkit.block.Biome;
import org.bukkit.entity.EntityType;
import ru.elementcraft.dailytasks.model.task.TaskType;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.dailytasks.model.task.SerializedTaskData;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.SerializationService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.dailytasks.model.task.base.KillEntitiesTask;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000l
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
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001,B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012
                                                   \b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020+H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096D¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f
                                                   \u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006-""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask;", "Lru/elementcraft/dailytasks/model/task/base/KillEntitiesTask;", "logger", "Lorg/slf4j/Logger;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "config", "getConfig", "()Lru/elementcraft/dailytasks/configuration/Configuration;", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "entityType", "Lorg/bukkit/entity/EntityType;", "biome", "Lorg/bukkit/block/Biome;", "translatedItems", "", "Lnet/kyori/adventure/text/ComponentLike;", "translatedBiomes", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "setup", "", "serializeData", "", "Data", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        KillMobInSpecificBiomeTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 KillMobInSpecificBiomeTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,111:1
                        147#2:112
                        113#3:113
                        *S KotlinDebug
                        *F
                        + 1 KillMobInSpecificBiomeTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask
                        *L
                        93#1:112
                        103#1:113
                        *E
                        """ })
public final class KillMobInSpecificBiomeTask extends KillEntitiesTask
{
    @NotNull
    private final SerializationService serializationService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final DailyTasksService dailyTasksService;
    @Nullable
    private final SerializedTaskData serializedData;
    @NotNull
    private final TaskType type;
    private final long goal;
    private EntityType entityType;
    private Biome biome;
    @NotNull
    private final Map<EntityType, ComponentLike> translatedItems;
    @NotNull
    private final Map<Biome, ComponentLike> translatedBiomes;
    @NotNull
    private final Lazy description$delegate;
    
    @Inject
    public KillMobInSpecificBiomeTask(@NotNull final Logger logger, @NotNull final SerializationService serializationService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        super(logger, configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.configurationProvider = configurationProvider;
        this.dailyTasksService = dailyTasksService;
        this.serializedData = serializedData;
        this.type = TaskType.KILL_SPECIFIC_MOB_IN_SPECIFIC_BIOME;
        this.goal = 5L;
        this.translatedItems = MapsKt.mapOf(new Pair[] { new Pair((Object)EntityType.RABBIT, (Object)Component.text("\u043a\u0440\u043e\u043b\u0438\u043a\u043e\u0432")), new Pair((Object)EntityType.SHEEP, (Object)Component.text("\u043e\u0432\u0435\u0446")), new Pair((Object)EntityType.PIG, (Object)Component.text("\u0441\u0432\u0438\u043d\u0435\u0439")), new Pair((Object)EntityType.COW, (Object)Component.text("\u043a\u043e\u0440\u043e\u0432")), new Pair((Object)EntityType.CHICKEN, (Object)Component.text("\u043a\u0443\u0440\u0438\u0446")), new Pair((Object)EntityType.LLAMA, (Object)Component.text("\u043b\u0430\u043c")), new Pair((Object)EntityType.IRON_GOLEM, (Object)Component.text("\u0436\u0435\u043b\u0435\u0437\u043d\u044b\u0445 \u0433\u043e\u043b\u0435\u043c\u043e\u0432")) });
        this.translatedBiomes = MapsKt.mapOf(new Pair[] { new Pair((Object)Biome.PLAINS, (Object)Component.text("\u043d\u0430 \u0440\u0430\u0432\u043d\u0438\u043d\u0430\u0445")), new Pair((Object)Biome.SWAMP, (Object)Component.text("\u043d\u0430 \u0431\u043e\u043b\u043e\u0442\u0430\u0445")), new Pair((Object)Biome.JUNGLE, (Object)Component.text("\u0432 \u0434\u0436\u0443\u043d\u0433\u043b\u044f\u0445")), new Pair((Object)Biome.FOREST, (Object)Component.text("\u0432 \u043b\u0435\u0441\u0443")), new Pair((Object)Biome.DESERT, (Object)Component.text("\u0432 \u043f\u0443\u0441\u0442\u044b\u043d\u0435")), new Pair((Object)Biome.OCEAN, (Object)Component.text("\u0432 \u043e\u043a\u0435\u0430\u043d\u0435")), new Pair((Object)Biome.SAVANNA, (Object)Component.text("\u0432 \u0441\u0430\u0432\u0430\u043d\u043d\u0435")), new Pair((Object)Biome.TAIGA, (Object)Component.text("\u0432 \u0442\u0430\u0439\u043d\u0435")), new Pair((Object)Biome.NETHER_WASTES, (Object)Component.text("\u0432 \u0430\u0434\u0443")), new Pair((Object)Biome.MOUNTAINS, (Object)Component.text("\u0432 \u0433\u043e\u0440\u0430\u0445")) });
        this.description$delegate = LazyKt.lazy(KillMobInSpecificBiomeTask::description_delegate$lambda$0);
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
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
        //     5: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //     8: ifnonnull       112
        //    11: aload_0         /* this */
        //    12: bipush          7
        //    14: anewarray       Lorg/bukkit/entity/EntityType;
        //    17: astore_1       
        //    18: aload_1        
        //    19: iconst_0       
        //    20: getstatic       org/bukkit/entity/EntityType.RABBIT:Lorg/bukkit/entity/EntityType;
        //    23: aastore        
        //    24: aload_1        
        //    25: iconst_1       
        //    26: getstatic       org/bukkit/entity/EntityType.SHEEP:Lorg/bukkit/entity/EntityType;
        //    29: aastore        
        //    30: aload_1        
        //    31: iconst_2       
        //    32: getstatic       org/bukkit/entity/EntityType.PIG:Lorg/bukkit/entity/EntityType;
        //    35: aastore        
        //    36: aload_1        
        //    37: iconst_3       
        //    38: getstatic       org/bukkit/entity/EntityType.COW:Lorg/bukkit/entity/EntityType;
        //    41: aastore        
        //    42: aload_1        
        //    43: iconst_4       
        //    44: getstatic       org/bukkit/entity/EntityType.CHICKEN:Lorg/bukkit/entity/EntityType;
        //    47: aastore        
        //    48: aload_1        
        //    49: iconst_5       
        //    50: getstatic       org/bukkit/entity/EntityType.LLAMA:Lorg/bukkit/entity/EntityType;
        //    53: aastore        
        //    54: aload_1        
        //    55: bipush          6
        //    57: getstatic       org/bukkit/entity/EntityType.IRON_GOLEM:Lorg/bukkit/entity/EntityType;
        //    60: aastore        
        //    61: aload_1        
        //    62: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //    65: checkcast       Ljava/util/Collection;
        //    68: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //    71: checkcast       Lkotlin/random/Random;
        //    74: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //    77: checkcast       Lorg/bukkit/entity/EntityType;
        //    80: putfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.entityType:Lorg/bukkit/entity/EntityType;
        //    83: aload_0         /* this */
        //    84: aload_0         /* this */
        //    85: invokespecial   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.getConfig:()Lru/elementcraft/dailytasks/configuration/Configuration;
        //    88: invokevirtual   ru/elementcraft/dailytasks/configuration/Configuration.getAcceptedBiomes:()Ljava/util/Set;
        //    91: checkcast       Ljava/util/Collection;
        //    94: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //    97: checkcast       Lkotlin/random/Random;
        //   100: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //   103: checkcast       Lorg/bukkit/block/Biome;
        //   106: putfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.biome:Lorg/bukkit/block/Biome;
        //   109: goto            194
        //   112: aload_0         /* this */
        //   113: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //   116: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //   119: astore_1       
        //   120: aload_0         /* this */
        //   121: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   124: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getInternalData:()Ljava/lang/String;
        //   127: astore_2        /* string$iv */
        //   128: iconst_0       
        //   129: istore_3        /* $i$f$decodeFromString */
        //   130: aload_1         /* this_$iv */
        //   131: aload_1         /* this_$iv */
        //   132: invokevirtual   kotlinx/serialization/json/Json.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //   135: pop            
        //   136: getstatic       ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data.Companion:Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data$Companion;
        //   139: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data$Companion.serializer:()Lkotlinx/serialization/KSerializer;
        //   142: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //   145: aload_2         /* string$iv */
        //   146: invokevirtual   kotlinx/serialization/json/Json.decodeFromString:(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
        //   149: astore_1        /* this_$iv */
        //   150: aload_1        
        //   151: checkcast       Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data;
        //   154: astore_2        /* it */
        //   155: iconst_0       
        //   156: istore_3        /* $i$a$-also-KillMobInSpecificBiomeTask$setup$1 */
        //   157: aload_0         /* this */
        //   158: aload_2         /* it */
        //   159: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data.getEntityType:()Lorg/bukkit/entity/EntityType;
        //   162: putfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.entityType:Lorg/bukkit/entity/EntityType;
        //   165: aload_0         /* this */
        //   166: aload_2         /* it */
        //   167: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data.getBiome:()Lorg/bukkit/block/Biome;
        //   170: putfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.biome:Lorg/bukkit/block/Biome;
        //   173: nop            
        //   174: nop            
        //   175: aload_0         /* this */
        //   176: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.getProgressMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;
        //   179: checkcast       Ljava/util/Map;
        //   182: aload_0         /* this */
        //   183: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   186: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getProgress:()Ljava/util/Map;
        //   189: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   194: aload_0         /* this */
        //   195: aload_0         /* this */
        //   196: invokedynamic   BootstrapMethod #1, invoke:(Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask;)Lkotlin/jvm/functions/Function1;
        //   201: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.setEntityFilter:(Lkotlin/jvm/functions/Function1;)V
        //   204: return         
        //    StackMapTable: 00 02 FB 00 70 FC 00 51 07 01 6B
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
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //     4: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //     7: checkcast       Lkotlinx/serialization/StringFormat;
        //    10: astore_1       
        //    11: new             Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.entityType:Lorg/bukkit/entity/EntityType;
        //    19: dup            
        //    20: ifnonnull       31
        //    23: pop            
        //    24: ldc_w           "entityType"
        //    27: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    30: aconst_null    
        //    31: aload_0         /* this */
        //    32: getfield        ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask.biome:Lorg/bukkit/block/Biome;
        //    35: dup            
        //    36: ifnonnull       47
        //    39: pop            
        //    40: ldc_w           "biome"
        //    43: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    46: aconst_null    
        //    47: invokespecial   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data.<init>:(Lorg/bukkit/entity/EntityType;Lorg/bukkit/block/Biome;)V
        //    50: astore_2        /* value$iv */
        //    51: iconst_0       
        //    52: istore_3        /* $i$f$encodeToString */
        //    53: aload_1         /* $this$encodeToString$iv */
        //    54: aload_1         /* $this$encodeToString$iv */
        //    55: invokeinterface kotlinx/serialization/StringFormat.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    60: pop            
        //    61: getstatic       ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data.Companion:Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data$Companion;
        //    64: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data$Companion.serializer:()Lkotlinx/serialization/KSerializer;
        //    67: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    70: aload_2         /* value$iv */
        //    71: invokeinterface kotlinx/serialization/StringFormat.encodeToString:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
        //    76: areturn        
        //    StackMapTable: 00 02 FF 00 1F 00 02 07 00 02 07 01 86 00 03 08 00 0B 08 00 0B 07 00 79 FF 00 0F 00 02 07 00 02 07 01 86 00 04 08 00 0B 08 00 0B 07 00 79 07 00 AF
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
    
    private static final TextComponent description_delegate$lambda$0(final KillMobInSpecificBiomeTask this$0) {
        final Map<Biome, ComponentLike> translatedBiomes = this$0.translatedBiomes;
        Biome biome;
        if ((biome = this$0.biome) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("biome");
            biome = null;
        }
        ComponentLike translatedBiome = translatedBiomes.get(biome);
        if (translatedBiome == null) {
            final BukkitTranslations.Companion companion = BukkitTranslations.Companion;
            Biome biome2;
            if ((biome2 = this$0.biome) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("biome");
                biome2 = null;
            }
            translatedBiome = (ComponentLike)Component.text(companion.translate(biome2));
        }
        final TextComponent.Builder builder = (TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u0418\u0437\u0431\u0430\u0432\u0438\u0442\u044c\u0441\u044f \u043e\u0442 " + this$0.getGoal()));
        final Map<EntityType, ComponentLike> translatedItems = this$0.translatedItems;
        EntityType entityType;
        if ((entityType = this$0.entityType) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entityType");
            entityType = null;
        }
        final ComponentLike value = translatedItems.get(entityType);
        Intrinsics.checkNotNull((Object)value);
        return (TextComponent)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)builder.append((ComponentLike)value)).append((Component)Component.space())).append(translatedBiome)).build();
    }
    
    private static final boolean setup$lambda$2(final KillMobInSpecificBiomeTask this$0, final LivingEntity it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final EntityType type = it.getType();
        EntityType entityType;
        if ((entityType = this$0.entityType) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entityType");
            entityType = null;
        }
        if (type == entityType) {
            final Location location = it.getLocation();
            Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
            final String name = ExtensionsKt.getBiome(location).name();
            Biome biome;
            if ((biome = this$0.biome) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("biome");
                biome = null;
            }
            if (StringsKt.startsWith$default(name, biome.name(), false, 2, (Object)null)) {
                return true;
            }
        }
        return false;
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
                                                       \u0002\b\u0004\b\u0083\b\u0018\u0000 #2\u00020\u0001:\u0002"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020	\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010
                                                       \u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ	\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0017\u001a\u00020	H\u00d6\u0001J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data;", "", "entityType", "Lorg/bukkit/entity/EntityType;", "biome", "Lorg/bukkit/block/Biome;", "<init>", "(Lorg/bukkit/entity/EntityType;Lorg/bukkit/block/Biome;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILorg/bukkit/entity/EntityType;Lorg/bukkit/block/Biome;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEntityType", "()Lorg/bukkit/entity/EntityType;", "getBiome", "()Lorg/bukkit/block/Biome;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$element_daily_tasks", "$serializer", "Companion", "element-daily-tasks" })
    private static final class Data
    {
        @NotNull
        public static final Companion Companion;
        @NotNull
        private final EntityType entityType = entityType;
        @NotNull
        private final Biome biome = biome;
        @JvmField
        @NotNull
        private static final Lazy<KSerializer<Object>>[] $childSerializers;
        
        public Data(@NotNull final EntityType entityType, @NotNull final Biome biome) {
            Intrinsics.checkNotNullParameter((Object)entityType, "entityType");
            Intrinsics.checkNotNullParameter((Object)biome, "biome");
            this.entityType = entityType;
            this.biome = biome;
        }
        
        @NotNull
        public final EntityType getEntityType() {
            return this.entityType;
        }
        
        @NotNull
        public final Biome getBiome() {
            return this.biome;
        }
        
        @NotNull
        public final EntityType component1() {
            return this.entityType;
        }
        
        @NotNull
        public final Biome component2() {
            return this.biome;
        }
        
        @NotNull
        public final Data copy(@NotNull final EntityType entityType, @NotNull final Biome biome) {
            Intrinsics.checkNotNullParameter((Object)entityType, "entityType");
            Intrinsics.checkNotNullParameter((Object)biome, "biome");
            return new Data(entityType, biome);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Data(entityType=" + this.entityType + ", biome=" + this.biome;
        }
        
        @Override
        public int hashCode() {
            int result = this.entityType.hashCode();
            result = result * 31 + this.biome.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            final Data data = (Data)other;
            return this.entityType == data.entityType && this.biome == data.biome;
        }
        
        static {
            Companion = new Companion(null);
            $childSerializers = new Lazy[] { LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("org.bukkit.entity.EntityType", (Enum[])EntityType.values())), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("org.bukkit.block.Biome", (Enum[])Biome.values())) };
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000\u0016
                                                           \u0002\u0018\u0002
                                                           \u0002\u0010\u0000
                                                           \u0002\b\u0003
                                                           \u0002\u0018\u0002
                                                           \u0002\u0018\u0002
                                                           \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lru/elementcraft/dailytasks/model/task/impl/KillMobInSpecificBiomeTask$Data;", "element-daily-tasks" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @NotNull
            public final KSerializer<Data> serializer() {
                return (KSerializer<Data>)$serializer.INSTANCE;
            }
        }
    }
}
