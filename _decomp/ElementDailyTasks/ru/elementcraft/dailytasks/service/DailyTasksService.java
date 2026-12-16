// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.service;

import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.ContextualSerializer;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import kotlin.Lazy;
import java.util.Map;
import kotlinx.serialization.Serializable;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSet;
import kotlin.jvm.functions.Function1;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import me.lucko.helper.Schedulers;
import org.bukkit.event.player.PlayerJoinEvent;
import kotlin.NoWhenBranchMatchedException;
import ru.elementcraft.dailytasks.model.task.base.MapBackedTask;
import ru.elementcraft.dailytasks.model.task.SerializedTaskData;
import ru.elementcraft.dailytasks.model.task.TaskType;
import kotlin.Unit;
import java.nio.charset.Charset;
import kotlin.io.path.PathsKt;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.StringFormat;
import ru.elementcraft.dailytasks.model.events.DailyTaskRewardClaimedEvent;
import kotlin.text.StringsKt;
import org.bukkit.command.CommandSender;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import ru.elementcraft.dailytasks.model.events.DailyTaskMoneyRewardEvent;
import ru.elementcraft.dailytasks.model.exception.RewardAlreadyClaimedException;
import java.util.Collection;
import java.util.Iterator;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.paper.ExtensionsKt;
import me.lucko.helper.terminable.TerminableConsumer;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.dailytasks.model.task.Task;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.nio.file.Path;
import net.milkbowl.vault.economy.Economy;
import ru.elementcraft.dailytasks.model.task.TaskFactories;
import org.slf4j.Logger;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000¦\u0001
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010#
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000b
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001EBG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016J\u0006\u0010/\u001a\u00020,J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001cJ\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u00020"2\u0006\u00104\u001a\u00020\u001cJ\u000e\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020'J\b\u0010:\u001a\u00020,H\u0002J\u0010\u0010;\u001a\u00020,2\u0006\u0010<\u001a\u00020\u001cH\u0002J\u0010\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020?H\u0002J\u0012\u0010@\u001a\u00020,2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u001a\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020C2\b\u0010>\u001a\u0004\u0018\u00010DH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0013\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a
                                                    \u0018*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002
                                                   \u0000R;\u0010 \u001a/\u0012\f\u0012
                                                    \u0018*\u0004\u0018\u00010"0"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001c \u0018*
                                                   \u0012\u0004\u0012\u00020\u001c\u0018\u00010#0#0!¢\u0006\u0002\b$X\u0082\u0004¢\u0006\u0002
                                                   \u0000R*\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&@BX\u0086.¢\u0006\b
                                                   \u0000\u001a\u0004\b)\u0010*¨\u0006F""" }, d2 = { "Lru/elementcraft/dailytasks/service/DailyTasksService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "logger", "Lorg/slf4j/Logger;", "taskFactories", "Lru/elementcraft/dailytasks/model/task/TaskFactories;", "economy", "Lnet/milkbowl/vault/economy/Economy;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/SerializationService;Lorg/slf4j/Logger;Lru/elementcraft/dailytasks/model/task/TaskFactories;Lnet/milkbowl/vault/economy/Economy;)V", "config", "getConfig", "()Lru/elementcraft/dailytasks/configuration/Configuration;", "dataFile", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "dataFileLock", "", "currentDayOfYear", "", "getCurrentDayOfYear", "()I", "dayOfYearOnLastTick", "tasksClaimed", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;", "Ljava/util/UUID;", "", "Lorg/jetbrains/annotations/NotNull;", "value", "", "Lru/elementcraft/dailytasks/model/task/Task;", "tasks", "getTasks", "()Ljava/util/List;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "resetTasks", "claimReward", "", "player", "Lorg/bukkit/entity/Player;", "taskIndex", "hasClaimedReward", "", "playerUuid", "getTaskId", "task", "tick", "save", "dayOfYear", "doSave", "data", "Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;", "initTasks", "createTask", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "TasksData", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        DailyTasksService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 DailyTasksService.kt
                        ru/elementcraft/dailytasks/service/DailyTasksService
                        + 2 SerializationService.kt
                        ru/elementcraft/dailytasks/service/SerializationService
                        + 3 Json.kt
                        kotlinx/serialization/json/Json
                        + 4 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 5 Maps.kt
                        kotlin/collections/MapsKt__MapsKt
                        + 6 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        *L
                        1#1,247:1
                        32#2:248
                        147#3:249
                        1863#4,2:250
                        1863#4,2:252
                        1246#4,4:256
                        1557#4:260
                        1628#4,3:261
                        1557#4:265
                        1628#4,3:266
                        1557#4:269
                        1628#4,3:270
                        1863#4,2:273
                        1755#4,3:275
                        462#5:254
                        412#5:255
                        113#6:264
                        *S KotlinDebug
                        *F
                        + 1 DailyTasksService.kt
                        ru/elementcraft/dailytasks/service/DailyTasksService
                        *L
                        69#1:248
                        69#1:249
                        108#1:250,2
                        111#1:252,2
                        180#1:256,4
                        181#1:260
                        181#1:261,3
                        212#1:265
                        212#1:266,3
                        215#1:269
                        215#1:270,3
                        83#1:273,2
                        95#1:275,3
                        180#1:254
                        180#1:255
                        200#1:264
                        *E
                        """ })
public final class DailyTasksService implements TerminableModule
{
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final SerializationService serializationService;
    @NotNull
    private final Logger logger;
    @NotNull
    private final TaskFactories taskFactories;
    @NotNull
    private final Economy economy;
    private final Path dataFile;
    @NotNull
    private final Object dataFileLock;
    private int dayOfYearOnLastTick;
    @NotNull
    private final Object2ObjectMap<UUID, Set<Integer>> tasksClaimed;
    private List<? extends Task> tasks;
    
    @Inject
    public DailyTasksService(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final SerializationService serializationService, @NotNull final Logger logger, @NotNull final TaskFactories taskFactories, @NotNull final Economy economy) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)taskFactories, "taskFactories");
        Intrinsics.checkNotNullParameter((Object)economy, "economy");
        this.server = server;
        this.configurationProvider = configurationProvider;
        this.serializationService = serializationService;
        this.logger = logger;
        this.taskFactories = taskFactories;
        this.economy = economy;
        this.dataFile = plugin.getDataFolder().toPath().resolve("data.json");
        this.dataFileLock = new Object();
        this.dayOfYearOnLastTick = this.getCurrentDayOfYear();
        final Object2ObjectMap map = FastMap.newMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, "newMap(...)");
        this.tasksClaimed = (Object2ObjectMap<UUID, Set<Integer>>)map;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    private final int getCurrentDayOfYear() {
        return Calendar.getInstance().get(6);
    }
    
    @NotNull
    public final List<Task> getTasks() {
        final List<? extends Task> tasks = this.tasks;
        if (tasks != null) {
            return (List<Task>)tasks;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tasks");
        return null;
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "consumer"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.dataFile:Ljava/nio/file/Path;
        //    10: dup            
        //    11: ldc             "dataFile"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: astore_2       
        //    17: iconst_0       
        //    18: anewarray       Ljava/nio/file/LinkOption;
        //    21: astore_3       
        //    22: aload_2        
        //    23: aload_3        
        //    24: aload_3        
        //    25: arraylength    
        //    26: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    29: checkcast       [Ljava/nio/file/LinkOption;
        //    32: invokestatic    java/nio/file/Files.exists:(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
        //    35: ifeq            166
        //    38: aload_0         /* this */
        //    39: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.logger:Lorg/slf4j/Logger;
        //    42: ldc             "Reading saved task data..."
        //    44: invokeinterface org/slf4j/Logger.info:(Ljava/lang/String;)V
        //    49: aload_0         /* this */
        //    50: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //    53: astore_3       
        //    54: aload_0         /* this */
        //    55: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.dataFile:Ljava/nio/file/Path;
        //    58: dup            
        //    59: ldc             "dataFile"
        //    61: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    64: astore          source$iv
        //    66: iconst_0       
        //    67: istore          $i$f$decode
        //    69: aload_3         /* this_$iv */
        //    70: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //    73: astore          6
        //    75: aload           source$iv
        //    77: aconst_null    
        //    78: iconst_1       
        //    79: aconst_null    
        //    80: invokestatic    kotlin/io/path/PathsKt.readText$default:(Ljava/nio/file/Path;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
        //    83: astore          string$iv$iv
        //    85: iconst_0       
        //    86: istore          $i$f$decodeFromString
        //    88: aload           this_$iv$iv
        //    90: aload           this_$iv$iv
        //    92: invokevirtual   kotlinx/serialization/json/Json.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    95: pop            
        //    96: getstatic       ru/elementcraft/dailytasks/service/DailyTasksService$TasksData.Companion:Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData$Companion;
        //    99: invokevirtual   ru/elementcraft/dailytasks/service/DailyTasksService$TasksData$Companion.serializer:()Lkotlinx/serialization/KSerializer;
        //   102: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //   105: aload           string$iv$iv
        //   107: invokevirtual   kotlinx/serialization/json/Json.decodeFromString:(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
        //   110: nop            
        //   111: checkcast       Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;
        //   114: astore_2        /* data */
        //   115: aload_2         /* data */
        //   116: invokevirtual   ru/elementcraft/dailytasks/service/DailyTasksService$TasksData.getDayOfYear:()I
        //   119: aload_0         /* this */
        //   120: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService.getCurrentDayOfYear:()I
        //   123: if_icmpeq       146
        //   126: aload_0         /* this */
        //   127: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.logger:Lorg/slf4j/Logger;
        //   130: ldc_w           "Saved task data is outdated"
        //   133: invokeinterface org/slf4j/Logger.info:(Ljava/lang/String;)V
        //   138: aload_0         /* this */
        //   139: aconst_null    
        //   140: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService.initTasks:(Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;)V
        //   143: goto            171
        //   146: aload_0         /* this */
        //   147: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.logger:Lorg/slf4j/Logger;
        //   150: ldc_w           "Saved task data is actual. Reusing it..."
        //   153: invokeinterface org/slf4j/Logger.info:(Ljava/lang/String;)V
        //   158: aload_0         /* this */
        //   159: aload_2         /* data */
        //   160: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService.initTasks:(Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;)V
        //   163: goto            171
        //   166: aload_0         /* this */
        //   167: aconst_null    
        //   168: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService.initTasks:(Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;)V
        //   171: aload_1         /* consumer */
        //   172: aload_0         /* this */
        //   173: invokedynamic   BootstrapMethod #0, close:(Lru/elementcraft/dailytasks/service/DailyTasksService;)Ljava/lang/AutoCloseable;
        //   178: invokeinterface me/lucko/helper/terminable/TerminableConsumer.bind:(Ljava/lang/AutoCloseable;)Ljava/lang/AutoCloseable;
        //   183: pop            
        //   184: invokestatic    me/lucko/helper/Schedulers.builder:()Lme/lucko/helper/scheduler/builder/TaskBuilder;
        //   187: invokeinterface me/lucko/helper/scheduler/builder/TaskBuilder.sync:()Lme/lucko/helper/scheduler/builder/TaskBuilder$ThreadContextual;
        //   192: dup            
        //   193: ldc_w           "sync(...)"
        //   196: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   199: ldc2_w          30
        //   202: invokestatic    java/time/Duration.ofSeconds:(J)Ljava/time/Duration;
        //   205: dup            
        //   206: ldc_w           "ofSeconds(...)"
        //   209: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   212: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.every:(Lme/lucko/helper/scheduler/builder/TaskBuilder$ThreadContextual;Ljava/time/Duration;)Lme/lucko/helper/scheduler/builder/ContextualTaskBuilder;
        //   215: aload_0         /* this */
        //   216: invokedynamic   BootstrapMethod #1, run:(Lru/elementcraft/dailytasks/service/DailyTasksService;)Ljava/lang/Runnable;
        //   221: invokeinterface me/lucko/helper/scheduler/builder/ContextualTaskBuilder.run:(Ljava/lang/Runnable;)Lme/lucko/helper/scheduler/Task;
        //   226: aload_1         /* consumer */
        //   227: invokeinterface me/lucko/helper/scheduler/Task.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   232: ldc_w           Lorg/bukkit/event/player/PlayerJoinEvent;.class
        //   235: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   238: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handleSubclasses:()Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   243: aload_0         /* this */
        //   244: invokedynamic   BootstrapMethod #2, invoke:(Lru/elementcraft/dailytasks/service/DailyTasksService;)Lkotlin/jvm/functions/Function1;
        //   249: invokedynamic   BootstrapMethod #3, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   254: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //   259: aload_1         /* consumer */
        //   260: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   265: return         
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  consumer  
        //    StackMapTable: 00 03 FF 00 92 00 09 07 00 02 07 01 1B 07 00 6A 07 00 F2 07 00 A1 01 07 00 FE 07 01 1D 01 00 00 FF 00 13 00 04 07 00 02 07 01 1B 07 00 A1 07 00 E3 00 00 FF 00 04 00 04 07 00 02 07 01 1B 07 00 04 07 00 04 00 00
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
    
    public final void resetTasks() {
        ExtensionsKt.syncOnly();
        this.logger.info("Resetting tasks...");
        Iterable $this$forEach$iv = this.getTasks();
        int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Task it = (Task)element$iv;
            final int n = 0;
            it.destroy();
        }
        this.initTasks(null);
        final Collection onlinePlayers = this.server.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        $this$forEach$iv = onlinePlayers;
        $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player it2 = (Player)element$iv;
            final int n2 = 0;
            it2.sendMessage((ComponentLike)this.getConfig().getMessages().getTasksWereReset());
        }
    }
    
    public final long claimReward(@NotNull final Player player, final int taskIndex) throws RewardAlreadyClaimedException {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.syncOnly();
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final UUID playerUuid = uniqueId;
        if (this.hasClaimedReward(playerUuid, taskIndex)) {
            throw new RewardAlreadyClaimedException();
        }
        final Object computeIfAbsent = this.tasksClaimed.computeIfAbsent((Object)playerUuid, DailyTasksService::claimReward$lambda$9);
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        ((Collection<Integer>)computeIfAbsent).add(taskIndex);
        final boolean bonusTask = taskIndex == Integer.MIN_VALUE;
        final DailyTaskMoneyRewardEvent moneyRewardEvent = new DailyTaskMoneyRewardEvent(player, taskIndex, bonusTask ? this.getConfig().getBonusTaskReward() : this.getConfig().getDefaultTaskReward());
        Bukkit.getPluginManager().callEvent((Event)moneyRewardEvent);
        final long reward = moneyRewardEvent.getReward();
        this.economy.depositPlayer((OfflinePlayer)player, (double)reward);
        if (bonusTask) {
            for (final String command : this.getConfig().getBonusTaskCommands()) {
                final CommandSender commandSender = (CommandSender)Bukkit.getConsoleSender();
                final String s = command;
                final String s2 = "{PLAYER}";
                final String name = player.getName();
                Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
                Bukkit.dispatchCommand(commandSender, StringsKt.replace$default(s, s2, name, false, 4, (Object)null));
            }
        }
        Bukkit.getPluginManager().callEvent((Event)new DailyTaskRewardClaimedEvent(player, taskIndex));
        return reward;
    }
    
    public final boolean hasClaimedReward(@NotNull final UUID playerUuid, final int taskIndex) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        final Set set = (Set)this.tasksClaimed.get((Object)playerUuid);
        return set != null && set.contains(taskIndex);
    }
    
    public final int getTaskId(@NotNull final Task task) {
        Intrinsics.checkNotNullParameter((Object)task, "task");
        return this.getTasks().indexOf(task);
    }
    
    private final void tick() {
        ExtensionsKt.syncOnly();
        final int dayOfYear = this.getCurrentDayOfYear();
        if (this.dayOfYearOnLastTick != dayOfYear) {
            this.logger.info("A new day started!");
            this.resetTasks();
        }
        this.save(this.dayOfYearOnLastTick = dayOfYear);
    }
    
    private final void save(final int dayOfYear) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: iload_1         /* dayOfYear */
        //     4: aload_0         /* this */
        //     5: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.tasksClaimed:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;
        //     8: checkcast       Ljava/util/Map;
        //    11: astore_3       
        //    12: istore          18
        //    14: iconst_0       
        //    15: istore          $i$f$mapValues
        //    17: aload_3         /* $this$mapValues$iv */
        //    18: astore          5
        //    20: new             Ljava/util/LinkedHashMap;
        //    23: dup            
        //    24: aload_3         /* $this$mapValues$iv */
        //    25: invokeinterface java/util/Map.size:()I
        //    30: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    33: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    36: checkcast       Ljava/util/Map;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapValuesTo
        //    44: aload           $this$mapValuesTo$iv$iv
        //    46: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    51: checkcast       Ljava/lang/Iterable;
        //    54: astore          $this$associateByTo$iv$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$associateByTo
        //    59: aload           $this$associateByTo$iv$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          10
        //    68: aload           10
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            165
        //    78: aload           10
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv$iv
        //    87: aload           destination$iv$iv
        //    89: aload           element$iv$iv$iv
        //    91: checkcast       Ljava/util/Map$Entry;
        //    94: astore          12
        //    96: astore          13
        //    98: iconst_0       
        //    99: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //   101: aload           it$iv$iv
        //   103: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   108: aload           13
        //   110: swap           
        //   111: aload           element$iv$iv$iv
        //   113: checkcast       Ljava/util/Map$Entry;
        //   116: astore          15
        //   118: astore          20
        //   120: astore          19
        //   122: iconst_0       
        //   123: istore          $i$a$-mapValues-DailyTasksService$save$tasksData$1
        //   125: aload           15
        //   127: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   132: checkcast       Ljava/util/Set;
        //   135: astore          set
        //   137: getstatic       ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/FastSet.ints:Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/factory/primitive/impl/IntSetFactory;
        //   140: aload           set
        //   142: checkcast       Ljava/util/Collection;
        //   145: invokevirtual   ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/factory/primitive/impl/IntSetFactory.of:(Ljava/util/Collection;)Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntSet;
        //   148: astore          21
        //   150: aload           19
        //   152: aload           20
        //   154: aload           21
        //   156: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   161: pop            
        //   162: goto            68
        //   165: aload           destination$iv$iv
        //   167: nop            
        //   168: nop            
        //   169: astore          19
        //   171: iload           18
        //   173: aload           19
        //   175: aload_0         /* this */
        //   176: invokevirtual   ru/elementcraft/dailytasks/service/DailyTasksService.getTasks:()Ljava/util/List;
        //   179: checkcast       Ljava/lang/Iterable;
        //   182: astore_3       
        //   183: astore          19
        //   185: istore          18
        //   187: iconst_0       
        //   188: istore          $i$f$map
        //   190: aload_3         /* $this$map$iv */
        //   191: astore          5
        //   193: new             Ljava/util/ArrayList;
        //   196: dup            
        //   197: aload_3         /* $this$map$iv */
        //   198: bipush          10
        //   200: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   203: invokespecial   java/util/ArrayList.<init>:(I)V
        //   206: checkcast       Ljava/util/Collection;
        //   209: astore          destination$iv$iv
        //   211: iconst_0       
        //   212: istore          $i$f$mapTo
        //   214: aload           $this$mapTo$iv$iv
        //   216: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   221: astore          8
        //   223: aload           8
        //   225: invokeinterface java/util/Iterator.hasNext:()Z
        //   230: ifeq            297
        //   233: aload           8
        //   235: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   240: astore          item$iv$iv
        //   242: aload           destination$iv$iv
        //   244: aload           item$iv$iv
        //   246: checkcast       Lru/elementcraft/dailytasks/model/task/Task;
        //   249: astore          10
        //   251: astore          20
        //   253: iconst_0       
        //   254: istore          $i$a$-map-DailyTasksService$save$tasksData$2
        //   256: new             Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   259: dup            
        //   260: aload           it
        //   262: invokeinterface ru/elementcraft/dailytasks/model/task/Task.getType:()Lru/elementcraft/dailytasks/model/task/TaskType;
        //   267: aload           it
        //   269: invokeinterface ru/elementcraft/dailytasks/model/task/Task.copyProgress:()Ljava/util/Map;
        //   274: aload           it
        //   276: invokeinterface ru/elementcraft/dailytasks/model/task/Task.serializeData:()Ljava/lang/String;
        //   281: invokespecial   ru/elementcraft/dailytasks/model/task/SerializedTaskData.<init>:(Lru/elementcraft/dailytasks/model/task/TaskType;Ljava/util/Map;Ljava/lang/String;)V
        //   284: nop            
        //   285: aload           20
        //   287: swap           
        //   288: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   293: pop            
        //   294: goto            223
        //   297: aload           destination$iv$iv
        //   299: checkcast       Ljava/util/List;
        //   302: nop            
        //   303: astore          20
        //   305: iload           18
        //   307: aload           19
        //   309: aload           20
        //   311: astore          22
        //   313: astore          23
        //   315: istore          24
        //   317: new             Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;
        //   320: dup            
        //   321: iload           24
        //   323: aload           23
        //   325: aload           22
        //   327: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService$TasksData.<init>:(ILjava/util/Map;Ljava/util/List;)V
        //   330: astore_2        /* tasksData */
        //   331: aload_0         /* this */
        //   332: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.server:Lorg/bukkit/Server;
        //   335: invokeinterface org/bukkit/Server.isStopping:()Z
        //   340: ifeq            351
        //   343: aload_0         /* this */
        //   344: aload_2         /* tasksData */
        //   345: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService.doSave:(Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;)V
        //   348: goto            362
        //   351: aload_0         /* this */
        //   352: aload_2         /* tasksData */
        //   353: invokedynamic   BootstrapMethod #5, invoke:(Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;)Lkotlin/jvm/functions/Function0;
        //   358: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runAsync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //   361: pop            
        //   362: return         
        //    MethodParameters:
        //  Name       Flags  
        //  ---------  -----
        //  dayOfYear  
        //    StackMapTable: 00 06 FF 00 44 00 13 07 00 02 01 00 07 00 5A 01 07 00 5A 07 00 5A 01 07 01 A0 01 07 01 A6 00 00 00 00 00 00 00 01 00 00 FB 00 60 FF 00 39 00 14 07 00 02 01 00 07 01 A0 01 07 01 A0 07 01 F8 01 07 01 A6 00 07 00 04 00 00 00 00 00 00 00 01 07 00 5A 00 00 FB 00 49 FF 00 35 00 19 07 00 02 01 07 00 6A 07 01 A0 01 07 01 A0 07 01 F8 01 07 01 A6 00 07 00 04 00 00 00 00 00 00 00 01 07 00 5A 07 00 D1 00 07 00 D1 07 00 5A 01 00 00 0A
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
    
    private final void doSave(final TasksData data) {
        synchronized (this.dataFileLock) {
            final int n = 0;
            final Path dataFile = this.dataFile;
            Intrinsics.checkNotNullExpressionValue((Object)dataFile, "dataFile");
            final StringFormat $this$encodeToString$iv = (StringFormat)this.serializationService.getProcessor();
            final int $i$f$encodeToString = 0;
            final StringFormat stringFormat = $this$encodeToString$iv;
            $this$encodeToString$iv.getSerializersModule();
            PathsKt.writeText$default(dataFile, (CharSequence)stringFormat.encodeToString((SerializationStrategy)TasksData.Companion.serializer(), (Object)data), (Charset)null, new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING }, 2, (Object)null);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    private final void initTasks(final TasksData data) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: invokevirtual   ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/list/factory/ObjectListFactory.create:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList;
        //     6: dup            
        //     7: ldc_w           "create(...)"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: astore_2        /* tasks */
        //    14: aload_0         /* this */
        //    15: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.tasksClaimed:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;
        //    18: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap.clear:()V
        //    23: aload_1         /* data */
        //    24: ifnonnull       157
        //    27: invokestatic    ru/elementcraft/dailytasks/model/task/TaskType.getEntries:()Lkotlin/enums/EnumEntries;
        //    30: checkcast       Ljava/lang/Iterable;
        //    33: invokestatic    kotlin/collections/CollectionsKt.shuffled:(Ljava/lang/Iterable;)Ljava/util/List;
        //    36: checkcast       Ljava/lang/Iterable;
        //    39: iconst_3       
        //    40: invokestatic    kotlin/collections/CollectionsKt.take:(Ljava/lang/Iterable;I)Ljava/util/List;
        //    43: checkcast       Ljava/lang/Iterable;
        //    46: astore_3        /* $this$map$iv */
        //    47: iconst_0       
        //    48: istore          $i$f$map
        //    50: aload_3         /* $this$map$iv */
        //    51: astore          5
        //    53: new             Ljava/util/ArrayList;
        //    56: dup            
        //    57: aload_3         /* $this$map$iv */
        //    58: bipush          10
        //    60: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    63: invokespecial   java/util/ArrayList.<init>:(I)V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapTo
        //    74: aload           $this$mapTo$iv$iv
        //    76: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    81: astore          8
        //    83: aload           8
        //    85: invokeinterface java/util/Iterator.hasNext:()Z
        //    90: ifeq            135
        //    93: aload           8
        //    95: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   100: astore          item$iv$iv
        //   102: aload           destination$iv$iv
        //   104: aload           item$iv$iv
        //   106: checkcast       Lru/elementcraft/dailytasks/model/task/TaskType;
        //   109: astore          10
        //   111: astore          12
        //   113: iconst_0       
        //   114: istore          $i$a$-map-DailyTasksService$initTasks$1
        //   116: aload_0         /* this */
        //   117: aload           it
        //   119: aconst_null    
        //   120: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService.createTask:(Lru/elementcraft/dailytasks/model/task/TaskType;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)Lru/elementcraft/dailytasks/model/task/Task;
        //   123: aload           12
        //   125: swap           
        //   126: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   131: pop            
        //   132: goto            83
        //   135: aload           destination$iv$iv
        //   137: checkcast       Ljava/util/List;
        //   140: nop            
        //   141: checkcast       Ljava/lang/Iterable;
        //   144: aload_2         /* tasks */
        //   145: checkcast       Ljava/util/Collection;
        //   148: invokestatic    kotlin/collections/CollectionsKt.toCollection:(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;
        //   151: checkcast       Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList;
        //   154: goto            299
        //   157: aload_0         /* this */
        //   158: getfield        ru/elementcraft/dailytasks/service/DailyTasksService.tasksClaimed:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;
        //   161: checkcast       Ljava/util/Map;
        //   164: aload_1         /* data */
        //   165: invokevirtual   ru/elementcraft/dailytasks/service/DailyTasksService$TasksData.getTasksClaimed:()Ljava/util/Map;
        //   168: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //   173: aload_1         /* data */
        //   174: invokevirtual   ru/elementcraft/dailytasks/service/DailyTasksService$TasksData.getTasks:()Ljava/util/List;
        //   177: checkcast       Ljava/lang/Iterable;
        //   180: iconst_3       
        //   181: invokestatic    kotlin/collections/CollectionsKt.take:(Ljava/lang/Iterable;I)Ljava/util/List;
        //   184: checkcast       Ljava/lang/Iterable;
        //   187: astore_3        /* $this$map$iv */
        //   188: iconst_0       
        //   189: istore          $i$f$map
        //   191: aload_3         /* $this$map$iv */
        //   192: astore          5
        //   194: new             Ljava/util/ArrayList;
        //   197: dup            
        //   198: aload_3         /* $this$map$iv */
        //   199: bipush          10
        //   201: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   204: invokespecial   java/util/ArrayList.<init>:(I)V
        //   207: checkcast       Ljava/util/Collection;
        //   210: astore          destination$iv$iv
        //   212: iconst_0       
        //   213: istore          $i$f$mapTo
        //   215: aload           $this$mapTo$iv$iv
        //   217: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   222: astore          8
        //   224: aload           8
        //   226: invokeinterface java/util/Iterator.hasNext:()Z
        //   231: ifeq            280
        //   234: aload           8
        //   236: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   241: astore          item$iv$iv
        //   243: aload           destination$iv$iv
        //   245: aload           item$iv$iv
        //   247: checkcast       Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //   250: astore          10
        //   252: astore          12
        //   254: iconst_0       
        //   255: istore          $i$a$-map-DailyTasksService$initTasks$2
        //   257: aload_0         /* this */
        //   258: aload           it
        //   260: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getType:()Lru/elementcraft/dailytasks/model/task/TaskType;
        //   263: aload           it
        //   265: invokespecial   ru/elementcraft/dailytasks/service/DailyTasksService.createTask:(Lru/elementcraft/dailytasks/model/task/TaskType;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)Lru/elementcraft/dailytasks/model/task/Task;
        //   268: aload           12
        //   270: swap           
        //   271: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   276: pop            
        //   277: goto            224
        //   280: aload           destination$iv$iv
        //   282: checkcast       Ljava/util/List;
        //   285: nop            
        //   286: checkcast       Ljava/lang/Iterable;
        //   289: aload_2         /* tasks */
        //   290: checkcast       Ljava/util/Collection;
        //   293: invokestatic    kotlin/collections/CollectionsKt.toCollection:(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;
        //   296: checkcast       Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList;
        //   299: pop            
        //   300: aload_0         /* this */
        //   301: aload_2         /* tasks */
        //   302: checkcast       Ljava/util/List;
        //   305: putfield        ru/elementcraft/dailytasks/service/DailyTasksService.tasks:Ljava/util/List;
        //   308: return         
        //    MethodParameters:
        //  Name  Flags  
        //  ----  -----
        //  data  
        //    StackMapTable: 00 06 FF 00 53 00 09 07 00 02 07 00 6A 07 03 1B 07 01 A0 01 07 01 A0 07 01 F8 01 07 01 A6 00 00 33 FF 00 15 00 03 07 00 02 07 00 6A 07 03 1B 00 00 FF 00 42 00 09 07 00 02 07 00 6A 07 03 1B 07 01 A0 01 07 01 A0 07 01 F8 01 07 01 A6 00 00 37 52 07 03 1B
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
    
    private final Task createTask(final TaskType type, final SerializedTaskData data) {
        final MapBackedTask task = switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1 -> this.taskFactories.createKillSpecificMobTask(data);
            case 2 -> this.taskFactories.createKillSpecificMobInSpecificBiome(data);
            case 3 -> this.taskFactories.createKillPlayerTask(data);
            case 4 -> this.taskFactories.createChopWoodTask(data);
            case 5 -> this.taskFactories.createHarvestCropTask(data);
            case 6 -> this.taskFactories.createMineOreTask(data);
            case 7 -> this.taskFactories.createBreakAnyBlockTask(data);
            case 8 -> this.taskFactories.createTameAnyAnimalTask(data);
            case 9 -> this.taskFactories.createUseDyeTask(data);
            case 10 -> this.taskFactories.createCatchFishTask(data);
            case 11 -> this.taskFactories.createEnchantItemTask(data);
            default -> throw new NoWhenBranchMatchedException();
        };
        task.setup();
        return task;
    }
    
    private static final void setup$lambda$1(final DailyTasksService this$0) {
        this$0.save(this$0.dayOfYearOnLastTick);
        final Iterable $this$forEach$iv = this$0.getTasks();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Task it = (Task)element$iv;
            final int n = 0;
            it.destroy();
        }
    }
    
    private static final void setup$lambda$2(final DailyTasksService this$0) {
        this$0.tick();
    }
    
    private static final void setup$lambda$5$lambda$4(final Player $player, final DailyTasksService this$0) {
        if (!$player.isOnline()) {
            return;
        }
        $player.sendMessage((ComponentLike)this$0.getConfig().getMessages().getTasksWereReset());
    }
    
    private static final Unit setup$lambda$5(final DailyTasksService this$0, final PlayerJoinEvent event) {
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final Iterable $this$any$iv = this$0.getTasks();
        final int $i$f$any = 0;
        boolean b = false;
        Label_0119: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final Task it = (Task)element$iv;
                    final int n = 0;
                    final Task task = it;
                    final UUID uniqueId = player.getUniqueId();
                    Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
                    if (!task.isCompleted(uniqueId)) {
                        b = true;
                        break Label_0119;
                    }
                }
                b = false;
            }
        }
        if (b) {
            final TaskBuilder.ThreadContextual sync = Schedulers.builder().sync();
            final Duration.Companion companion = Duration.Companion;
            sync.after(ExtensionsKt.toTicks-LRDsOJo(DurationKt.toDuration(10, DurationUnit.SECONDS))).run(DailyTasksService::setup$lambda$5$lambda$4);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$6(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final IntSet claimReward$lambda$9(final Object <unused var>) {
        return (IntSet)FastSet.ints.create();
    }
    
    private static final Unit save$lambda$12(final DailyTasksService this$0, final TasksData $tasksData) {
        this$0.doSave($tasksData);
        return Unit.INSTANCE;
    }
    
    @Serializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000Z
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010#
                                                       \u0000
                                                       \u0002\u0010 
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004
                                                       \u0002\u0018\u0002
                                                       \u0002\b\f
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004\b\u0083\b\u0018\u0000 +2\u00020\u0001:\u0002*+B<\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001d\u0010\u0004\u001a\u0019\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012
                                                       \u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0005\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                       ¢\u0006\u0004\b\f\u0010\rBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012
                                                       \u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0005\u0012\u000e\u0010	\u001a
                                                       \u0012\u0004\u0012\u00020\u000b\u0018\u00010
                                                       \u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J \u0010\u0019\u001a\u0019\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012
                                                       \u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0005H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                       H\u00c6\u0003JD\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001f\b\u0002\u0010\u0004\u001a\u0019\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012
                                                       \u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00052\u000e\b\u0002\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                       H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001J	\u0010 \u001a\u00020!H\u00d6\u0001J%\u0010"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\u0019\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012
                                                       \u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                       ¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,""" }, d2 = { "Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;", "", "dayOfYear", "", "tasksClaimed", "", "Ljava/util/UUID;", "Lkotlinx/serialization/Contextual;", "", "tasks", "", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(ILjava/util/Map;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/Map;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDayOfYear", "()I", "getTasksClaimed", "()Ljava/util/Map;", "getTasks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$element_daily_tasks", "$serializer", "Companion", "element-daily-tasks" })
    private static final class TasksData
    {
        @NotNull
        public static final Companion Companion;
        private final int dayOfYear = dayOfYear;
        @NotNull
        private final Map<UUID, Set<Integer>> tasksClaimed = tasksClaimed;
        @NotNull
        private final List<SerializedTaskData> tasks = tasks;
        @JvmField
        @NotNull
        private static final Lazy<KSerializer<Object>>[] $childSerializers;
        
        public TasksData(final int dayOfYear, @NotNull final Map<UUID, ? extends Set<Integer>> tasksClaimed, @NotNull final List<SerializedTaskData> tasks) {
            Intrinsics.checkNotNullParameter((Object)tasksClaimed, "tasksClaimed");
            Intrinsics.checkNotNullParameter((Object)tasks, "tasks");
            this.dayOfYear = dayOfYear;
            this.tasksClaimed = (Map<UUID, Set<Integer>>)tasksClaimed;
            this.tasks = tasks;
        }
        
        public final int getDayOfYear() {
            return this.dayOfYear;
        }
        
        @NotNull
        public final Map<UUID, Set<Integer>> getTasksClaimed() {
            return this.tasksClaimed;
        }
        
        @NotNull
        public final List<SerializedTaskData> getTasks() {
            return this.tasks;
        }
        
        public final int component1() {
            return this.dayOfYear;
        }
        
        @NotNull
        public final Map<UUID, Set<Integer>> component2() {
            return this.tasksClaimed;
        }
        
        @NotNull
        public final List<SerializedTaskData> component3() {
            return this.tasks;
        }
        
        @NotNull
        public final TasksData copy(final int dayOfYear, @NotNull final Map<UUID, ? extends Set<Integer>> tasksClaimed, @NotNull final List<SerializedTaskData> tasks) {
            Intrinsics.checkNotNullParameter((Object)tasksClaimed, "tasksClaimed");
            Intrinsics.checkNotNullParameter((Object)tasks, "tasks");
            return new TasksData(dayOfYear, tasksClaimed, tasks);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "TasksData(dayOfYear=" + this.dayOfYear + ", tasksClaimed=" + this.tasksClaimed + ", tasks=" + this.tasks;
        }
        
        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.dayOfYear);
            result = result * 31 + this.tasksClaimed.hashCode();
            result = result * 31 + this.tasks.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TasksData)) {
                return false;
            }
            final TasksData tasksData = (TasksData)other;
            return this.dayOfYear == tasksData.dayOfYear && Intrinsics.areEqual((Object)this.tasksClaimed, (Object)tasksData.tasksClaimed) && Intrinsics.areEqual((Object)this.tasks, (Object)tasksData.tasks);
        }
        
        static {
            Companion = new Companion(null);
            $childSerializers = new Lazy[] { null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new LinkedHashMapSerializer((KSerializer)new ContextualSerializer(Reflection.getOrCreateKotlinClass((Class)UUID.class), (KSerializer)null, new KSerializer[0]), (KSerializer)new LinkedHashSetSerializer((KSerializer)IntSerializer.INSTANCE))), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)SerializedTaskData.$serializer.INSTANCE)) };
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000\u0016
                                                           \u0002\u0018\u0002
                                                           \u0002\u0010\u0000
                                                           \u0002\b\u0003
                                                           \u0002\u0018\u0002
                                                           \u0002\u0018\u0002
                                                           \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lru/elementcraft/dailytasks/service/DailyTasksService$TasksData;", "element-daily-tasks" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @NotNull
            public final KSerializer<TasksData> serializer() {
                return (KSerializer<TasksData>)$serializer.INSTANCE;
            }
        }
    }
}
