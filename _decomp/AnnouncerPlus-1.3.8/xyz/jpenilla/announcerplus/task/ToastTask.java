// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.task;

import java.util.Set;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.ReflectionRemapper;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import com.google.gson.Gson;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.Crafty;
import java.lang.reflect.Modifier;
import com.mojang.serialization.JsonOps;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.CopyOnWriteArrayList;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import com.mojang.serialization.DataResult;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.PaperLib;
import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import java.util.function.Supplier;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Codec;
import xyz.jpenilla.announcerplus.lib.kotlin.random.Random;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.util.ExtensionsKt;
import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.AnnouncerPlus;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import java.lang.reflect.Field;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.util.TaskHandle;
import xyz.jpenilla.announcerplus.config.message.ToastSettings;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.Semaphore;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0016\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0014J\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0018H\u0002J\u001e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001cH\u0002J \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e*\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u0002H%0!\"\u0004\b\u0000\u0010%H\u0002J\u0018\u0010&\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001fH\u0002J\u0018\u0010(\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001fH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010 \u001a\u0006\u0012\u0002\b\u00030!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b\"\u0010#¨\u0006*" }, d2 = { "Lxyz/jpenilla/announcerplus/task/ToastTask;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "<init>", "()V", "announcerPlus", "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "getAnnouncerPlus", "()Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "announcerPlus$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "semaphore", "Ljava/util/concurrent/Semaphore;", "toastQueue", "", "Ljava/util/UUID;", "", "Lxyz/jpenilla/announcerplus/config/message/ToastSettings;", "toastTask", "Lxyz/jpenilla/announcerplus/util/TaskHandle;", "poll", "", "queueToast", "toastSettings", "player", "Lorg/bukkit/entity/Player;", "cancel", "displayToasts", "toasts", "", "buildAdvancement", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "", "registryOps", "Lcom/mojang/serialization/DynamicOps;", "getRegistryOps", "()Lcom/mojang/serialization/DynamicOps;", "registryOps$delegate", "T", "grant", "advancement", "revoke", "Reflect", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nToastTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToastTask.kt\nxyz/jpenilla/announcerplus/task/ToastTask\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n58#2,6:419\n1557#3:425\n1628#3,3:426\n1863#3,2:429\n1863#3,2:431\n1#4:433\n*S KotlinDebug\n*F\n+ 1 ToastTask.kt\nxyz/jpenilla/announcerplus/task/ToastTask\n*L\n55#1:419,6\n94#1:425\n94#1:426,3\n175#1:429,2\n183#1:431,2\n*E\n" })
public final class ToastTask implements KoinComponent
{
    @NotNull
    private static final Reflect Reflect;
    @NotNull
    private final Lazy announcerPlus$delegate;
    @NotNull
    private final Semaphore semaphore;
    @NotNull
    private final Map<UUID, List<ToastSettings>> toastQueue;
    @NotNull
    private final TaskHandle<?> toastTask;
    @NotNull
    private final Lazy registryOps$delegate;
    @NotNull
    private static final Class<?> MinecraftServer_class;
    @NotNull
    private static final Method MinecraftServer_getServer;
    @NotNull
    private static final Class<?> ResourceLocation_class;
    @NotNull
    private static final Constructor<?> ResourceLocation_ctr;
    @NotNull
    private static final Class<?> Advancement_class;
    @Nullable
    private static final Class<?> AdvancementHolder_class;
    @Nullable
    private static final Constructor<?> AdvancementHolder_ctr;
    @NotNull
    private static final Class<?> AdvancementBuilder_class;
    @NotNull
    private static final Lazy<Method> AdvancementBuilder_build$delegate;
    @NotNull
    private static final Class<?> ServerPlayer_class;
    @NotNull
    private static final Class<?> CraftPlayer_class;
    @NotNull
    private static final Method CraftPlayer_getHandle;
    @NotNull
    private static final Class<?> AdvancementProgress_class;
    @NotNull
    private static final Class<?> PlayerAdvancements_class;
    @NotNull
    private static final Method ServerPlayer_getAdvancements;
    @NotNull
    private static final Method PlayerAdvancements_getProgress;
    private static final boolean USE_ADVANCEMENT_HOLDER;
    @NotNull
    private static final Lazy<Method> Advancement_fromJson$delegate;
    @NotNull
    private static final Lazy<Class<?>> ServerAdvancementManager_class$delegate;
    @NotNull
    private static final Lazy<Method> MinecraftServer_getAdvancements$delegate;
    @NotNull
    private static final Lazy<Class<?>> AdvancementTree_class$delegate;
    @NotNull
    private static final Lazy<Method> ServerAdvancementManager_tree$delegate;
    @Nullable
    private static final Method AdvancementTree_addAll;
    @Nullable
    private static final Method AdvancementTree_remove;
    @Nullable
    private static final Field Advancement_CODEC;
    @NotNull
    private static final Method PlayerAdvancements_award;
    @NotNull
    private static final Method PlayerAdvancements_revoke;
    @NotNull
    private static final Method AdvancementProgress_remainingCriteria;
    @NotNull
    private static final Method AdvancementProgress_completedCriteria;
    @NotNull
    private static final Lazy<Class<?>> ChatDeserializer_class$delegate;
    @NotNull
    private static final Lazy<Class<?>> AdvancementDataWorld_class$delegate;
    @NotNull
    private static final Lazy<Method> ChatDeserializer_deserialize$delegate;
    @NotNull
    private static final Lazy<Object> AdvancementDataWorld_DESERIALIZER$delegate;
    @NotNull
    private static final Lazy<Class<?>> PredicateManager_class$delegate;
    @NotNull
    private static final Lazy<Method> MinecraftServer_getPredicateManager$delegate;
    @NotNull
    private static final Lazy<Class<?>> DeserializationContext_class$delegate;
    @NotNull
    private static final Lazy<Constructor<?>> DeserializationContext_ctr$delegate;
    @NotNull
    private static final Lazy<Method> AdvancementBuilder_fromJson$delegate;
    
    public ToastTask() {
        final KoinComponent $this$inject_u24default$iv = this;
        final Qualifier qualifier$iv = null;
        final LazyThreadSafetyMode mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Function0 parameters$iv = null;
        final int $i$f$inject = 0;
        this.announcerPlus$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<AnnouncerPlus>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final AnnouncerPlus invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/task/ToastTask$special$$inlined$inject$default$1.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/task/ToastTask$special$$inlined$inject$default$1.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/task/ToastTask$special$$inlined$inject$default$1.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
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
                //    41: ldc             Lxyz/jpenilla/announcerplus/AnnouncerPlus;.class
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
                //    80: ldc             Lxyz/jpenilla/announcerplus/AnnouncerPlus;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/AnnouncerPlus;
                //    StackMapTable: 00 02 FF 00 36 00 05 07 00 02 07 00 4C 07 00 4E 07 00 07 01 00 00 FF 00 24 00 07 07 00 02 07 00 4C 07 00 4E 07 00 07 01 07 00 5F 01 00 01 07 00 5F
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        });
        this.semaphore = new Semaphore(1);
        this.toastQueue = new ConcurrentHashMap<UUID, List<ToastSettings>>();
        ToastTask.Reflect.ensureInitialized();
        this.toastTask = ExtensionsKt.asyncTimer(this.getAnnouncerPlus(), 0L, 1L, this::poll);
        this.registryOps$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)ToastTask::registryOps_delegate$lambda$7);
    }
    
    private final AnnouncerPlus getAnnouncerPlus() {
        return this.announcerPlus$delegate.getValue();
    }
    
    private final void poll() {
        if (!this.semaphore.tryAcquire()) {
            return;
        }
        try {
            for (final UUID id : CollectionsKt___CollectionsKt.toList((Iterable<? extends UUID>)this.toastQueue.keySet())) {
                final List list = this.toastQueue.remove(id);
                if (list == null) {
                    continue;
                }
                final List toasts = list;
                final Player player2 = this.getAnnouncerPlus().getServer().getPlayer(id);
                if (player2 == null) {
                    continue;
                }
                final Player player = player2;
                this.displayToasts(player, toasts);
            }
        }
        finally {
            this.semaphore.release();
        }
    }
    
    public final void queueToast(@NotNull final ToastSettings toastSettings, @NotNull final Player player) {
        Intrinsics.checkNotNullParameter(toastSettings, "toastSettings");
        Intrinsics.checkNotNullParameter(player, "player");
        this.toastQueue(player).add(toastSettings);
    }
    
    public final void cancel() {
        this.toastTask.cancel();
    }
    
    private final List<ToastSettings> toastQueue(final Player $this$toastQueue) {
        final List<ToastSettings> computeIfAbsent = this.toastQueue.computeIfAbsent($this$toastQueue.getUniqueId(), ToastTask::toastQueue$lambda$1);
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        return computeIfAbsent;
    }
    
    private final void displayToasts(final Player player, final List<ToastSettings> toasts) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface java/util/List.size:()I
        //     6: sipush          999
        //     9: if_icmple       66
        //    12: aload_0         /* this */
        //    13: invokespecial   xyz/jpenilla/announcerplus/task/ToastTask.getAnnouncerPlus:()Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //    16: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //    19: getstatic       java/util/logging/Level.WARNING:Ljava/util/logging/Level;
        //    22: new             Ljava/lang/StringBuilder;
        //    25: dup            
        //    26: invokespecial   java/lang/StringBuilder.<init>:()V
        //    29: ldc_w           "Over 999 toasts queued at once for "
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: aload_1         /* player */
        //    36: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    39: ldc_w           " ("
        //    42: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    45: aload_2         /* toasts */
        //    46: invokeinterface java/util/List.size:()I
        //    51: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    54: ldc_w           ")! Some may not display."
        //    57: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    60: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    63: invokevirtual   java/util/logging/Logger.log:(Ljava/util/logging/Level;Ljava/lang/String;)V
        //    66: aload_2         /* toasts */
        //    67: checkcast       Ljava/lang/Iterable;
        //    70: astore          $this$map$iv
        //    72: iconst_0       
        //    73: istore          $i$f$map
        //    75: aload           $this$map$iv
        //    77: astore          6
        //    79: new             Ljava/util/ArrayList;
        //    82: dup            
        //    83: aload           $this$map$iv
        //    85: bipush          10
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    90: invokespecial   java/util/ArrayList.<init>:(I)V
        //    93: checkcast       Ljava/util/Collection;
        //    96: astore          destination$iv$iv
        //    98: iconst_0       
        //    99: istore          $i$f$mapTo
        //   101: aload           $this$mapTo$iv$iv
        //   103: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   108: astore          9
        //   110: aload           9
        //   112: invokeinterface java/util/Iterator.hasNext:()Z
        //   117: ifeq            162
        //   120: aload           9
        //   122: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   127: astore          item$iv$iv
        //   129: aload           destination$iv$iv
        //   131: aload           item$iv$iv
        //   133: checkcast       Lxyz/jpenilla/announcerplus/config/message/ToastSettings;
        //   136: astore          11
        //   138: astore          13
        //   140: iconst_0       
        //   141: istore          $i$a$-map-ToastTask$displayToasts$advancements$1
        //   143: aload_0         /* this */
        //   144: aload           it
        //   146: aload_1         /* player */
        //   147: invokespecial   xyz/jpenilla/announcerplus/task/ToastTask.buildAdvancement:(Lxyz/jpenilla/announcerplus/config/message/ToastSettings;Lorg/bukkit/entity/Player;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   150: aload           13
        //   152: swap           
        //   153: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   158: pop            
        //   159: goto            110
        //   162: aload           destination$iv$iv
        //   164: checkcast       Ljava/util/List;
        //   167: nop            
        //   168: astore_3        /* advancements */
        //   169: aload_0         /* this */
        //   170: invokespecial   xyz/jpenilla/announcerplus/task/ToastTask.getAnnouncerPlus:()Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   173: checkcast       Lorg/bukkit/plugin/Plugin;
        //   176: aload_1         /* player */
        //   177: checkcast       Lorg/bukkit/entity/Entity;
        //   180: lconst_0       
        //   181: aload_3         /* advancements */
        //   182: aload_0         /* this */
        //   183: aload_1         /* player */
        //   184: invokedynamic   BootstrapMethod #4, run:(Ljava/util/List;Lxyz/jpenilla/announcerplus/task/ToastTask;Lorg/bukkit/entity/Player;)Ljava/lang/Runnable;
        //   189: iconst_2       
        //   190: aconst_null    
        //   191: invokestatic    xyz/jpenilla/announcerplus/util/ExtensionsKt.schedule$default:(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/entity/Entity;JLjava/lang/Runnable;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/util/TaskHandle;
        //   194: pop            
        //   195: return         
        //    Signature:
        //  (Lorg/bukkit/entity/Player;Ljava/util/List<Lxyz/jpenilla/announcerplus/config/message/ToastSettings;>;)V
        //    StackMapTable: 00 03 FB 00 42 FF 00 2B 00 0A 07 00 02 07 01 18 07 00 FA 00 07 00 F2 01 07 00 F2 07 01 8F 01 07 01 00 00 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Pair<Object, Object> buildAdvancement(final ToastSettings $this$buildAdvancement, final Player player) {
        final Constructor<?> resourceLocation_ctr = ToastTask.ResourceLocation_ctr;
        final Object[] array;
        final Object[] initargs = array = new Object[2];
        final int n = 0;
        final String name = this.getAnnouncerPlus().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        array[n] = lowerCase;
        initargs[1] = String.valueOf(Random.Default.nextInt(1000000));
        final Object resourceLocation = resourceLocation_ctr.newInstance(initargs);
        final JsonObject json = $this$buildAdvancement.advancementJson(player);
        if (ToastTask.USE_ADVANCEMENT_HOLDER) {
            Object o;
            if (ToastTask.Advancement_CODEC == null) {
                o = ToastTask.Reflect.getAdvancement_fromJson().invoke(null, json, ToastTask.Reflect.getDeserializationContext_ctr().newInstance(resourceLocation, ToastTask.Reflect.getMinecraftServer_getPredicateManager().invoke(ToastTask.MinecraftServer_getServer.invoke(null, new Object[0]), new Object[0])));
            }
            else {
                final Object value = ToastTask.Advancement_CODEC.get(null);
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.mojang.serialization.Codec<*>");
                final DataResult result = ((Codec)value).parse((DynamicOps)this.registryOps(), (Object)json);
                result.error().ifPresent(ToastTask::buildAdvancement$lambda$5);
                o = result.result().orElseThrow(ToastTask::buildAdvancement$lambda$6);
            }
            final Object advancement = o;
            final Constructor<?> advancementHolder_ctr = ToastTask.AdvancementHolder_ctr;
            Intrinsics.checkNotNull(advancementHolder_ctr);
            return TuplesKt.to(advancementHolder_ctr.newInstance(resourceLocation, advancement), resourceLocation);
        }
        final Object advancementBuilder = (PaperLib.getMinecraftVersion() >= 16) ? ToastTask.Reflect.getAdvancementBuilder_fromJson().invoke(null, json, ToastTask.Reflect.getDeserializationContext_ctr().newInstance(resourceLocation, ToastTask.Reflect.getMinecraftServer_getPredicateManager().invoke(ToastTask.MinecraftServer_getServer.invoke(null, new Object[0]), new Object[0]))) : ToastTask.Reflect.getChatDeserializer_deserialize().invoke(null, ToastTask.Reflect.getAdvancementDataWorld_DESERIALIZER(), this.getAnnouncerPlus().getGson().toJson((JsonElement)json), ToastTask.AdvancementBuilder_class);
        return TuplesKt.to(ToastTask.Reflect.getAdvancementBuilder_build().invoke(advancementBuilder, resourceLocation), resourceLocation);
    }
    
    private final DynamicOps<?> getRegistryOps() {
        return (DynamicOps<?>)this.registryOps$delegate.getValue();
    }
    
    private final <T> DynamicOps<T> registryOps() {
        final DynamicOps<?> registryOps = this.getRegistryOps();
        Intrinsics.checkNotNull(registryOps, "null cannot be cast to non-null type com.mojang.serialization.DynamicOps<T of xyz.jpenilla.announcerplus.task.ToastTask.registryOps>");
        return (DynamicOps<T>)registryOps;
    }
    
    private final void grant(final Player player, final Object advancement) {
        final Object playerAdvancements = ToastTask.ServerPlayer_getAdvancements.invoke(ToastTask.Reflect.getHandle(player), new Object[0]);
        final Object advancementProgress = ToastTask.PlayerAdvancements_getProgress.invoke(playerAdvancements, advancement);
        final Object invoke = ToastTask.AdvancementProgress_remainingCriteria.invoke(advancementProgress, new Object[0]);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.collections.Iterable<*>");
        final Iterable $this$forEach$iv = (Iterable)invoke;
        final int $i$f$forEach = 0;
        for (final Object it : $this$forEach$iv) {
            final Object element$iv = it;
            final int n = 0;
            ToastTask.PlayerAdvancements_award.invoke(playerAdvancements, advancement, it);
        }
    }
    
    private final void revoke(final Player player, final Object advancement) {
        final Object playerAdvancements = ToastTask.ServerPlayer_getAdvancements.invoke(ToastTask.Reflect.getHandle(player), new Object[0]);
        final Object advancementProgress = ToastTask.PlayerAdvancements_getProgress.invoke(playerAdvancements, advancement);
        final Object invoke = ToastTask.AdvancementProgress_completedCriteria.invoke(advancementProgress, new Object[0]);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.collections.Iterable<*>");
        final Iterable $this$forEach$iv = (Iterable)invoke;
        final int $i$f$forEach = 0;
        for (final Object it : $this$forEach$iv) {
            final Object element$iv = it;
            final int n = 0;
            ToastTask.PlayerAdvancements_revoke.invoke(playerAdvancements, advancement, it);
        }
    }
    
    @NotNull
    @Override
    public Koin getKoin() {
        return DefaultImpls.getKoin(this);
    }
    
    private static final List toastQueue$lambda$0(final UUID it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new CopyOnWriteArrayList();
    }
    
    private static final List toastQueue$lambda$1(final Function1 $tmp0, final Object p0) {
        Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
        return $tmp0.invoke(p0);
    }
    
    private static final void displayToasts$lambda$4$lambda$3(final List $advancements, final ToastTask this$0, final Player $player) {
        Intrinsics.checkNotNullParameter($advancements, "$advancements");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($player, "$player");
        for (final Pair pair : $advancements) {
            final Object advancement = pair.component1();
            final Object id = pair.component2();
            this$0.revoke($player, advancement);
            if (ToastTask.USE_ADVANCEMENT_HOLDER) {
                final Method advancementTree_remove = ToastTask.AdvancementTree_remove;
                Intrinsics.checkNotNull(advancementTree_remove);
                advancementTree_remove.invoke(ToastTask.Reflect.getServerAdvancementManager_tree().invoke(ToastTask.Reflect.getMinecraftServer_getAdvancements().invoke(ToastTask.MinecraftServer_getServer.invoke(null, new Object[0]), new Object[0]), new Object[0]), SetsKt__SetsKt.mutableSetOf(id));
            }
        }
    }
    
    private static final void displayToasts$lambda$4(final List $advancements, final ToastTask this$0, final Player $player) {
        Intrinsics.checkNotNullParameter($advancements, "$advancements");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($player, "$player");
        final Iterator iterator = $advancements.iterator();
        while (iterator.hasNext()) {
            final Object advancement = ((Pair<Object, B>)iterator.next()).component1();
            if (ToastTask.USE_ADVANCEMENT_HOLDER) {
                final Method advancementTree_addAll = ToastTask.AdvancementTree_addAll;
                Intrinsics.checkNotNull(advancementTree_addAll);
                advancementTree_addAll.invoke(ToastTask.Reflect.getServerAdvancementManager_tree().invoke(ToastTask.Reflect.getMinecraftServer_getAdvancements().invoke(ToastTask.MinecraftServer_getServer.invoke(null, new Object[0]), new Object[0]), new Object[0]), SetsKt__SetsKt.mutableSetOf(advancement));
            }
            this$0.grant($player, advancement);
        }
        ExtensionsKt.schedule((Plugin)this$0.getAnnouncerPlus(), (Entity)$player, 2L, ToastTask::displayToasts$lambda$4$lambda$3);
    }
    
    private static final void buildAdvancement$lambda$5(final Function1 $tmp0, final Object p0) {
        Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
        $tmp0.invoke(p0);
    }
    
    private static final IllegalStateException buildAdvancement$lambda$6() {
        return new IllegalStateException();
    }
    
    private static final DynamicOps registryOps_delegate$lambda$7() {
        final Object server = ToastTask.MinecraftServer_getServer.invoke(null, new Object[0]);
        final Method regAccessMth = server.getClass().getMethod("registryAccess", (Class<?>[])new Class[0]);
        final Object regAccess = regAccessMth.invoke(server, new Object[0]);
        final JsonOps jsonOps = JsonOps.INSTANCE;
        final Method createContextMth = regAccess.getClass().getMethod("createSerializationContext", DynamicOps.class);
        final Object invoke = createContextMth.invoke(regAccess, jsonOps);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type com.mojang.serialization.DynamicOps<*>");
        return (DynamicOps)invoke;
    }
    
    private static final Method AdvancementBuilder_build_delegate$lambda$13() {
        final Method[] declaredMethods = ToastTask.AdvancementBuilder_class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        final Object[] array = declaredMethods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o = array[i];
                final Method method = (Method)o;
                final int n = 0;
                if (Intrinsics.areEqual(method.getReturnType(), ToastTask.Advancement_class) && method.getParameterCount() == 1 && Intrinsics.areEqual(method.getParameterTypes()[0], ToastTask.ResourceLocation_class) && !Modifier.isStatic(method.getModifiers())) {
                    final Method method2 = (Method)o;
                    final Method method3 = method2;
                    if (method3 == null) {
                        throw new IllegalStateException("Cannot find Advancement$Builder#build".toString());
                    }
                    return method3;
                }
                else {
                    ++i;
                }
            }
            final Method method2 = null;
            continue;
        }
    }
    
    private static final Method Advancement_fromJson_delegate$lambda$17() {
        final Method[] declaredMethods = ToastTask.Advancement_class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        final Object[] array = declaredMethods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o = array[i];
                final Method method = (Method)o;
                final int n = 0;
                boolean b = false;
                Label_0119: {
                    if (Intrinsics.areEqual(method.getReturnType(), ToastTask.Advancement_class) && method.getParameterCount() == 2) {
                        final Class<?>[] parameterTypes = method.getParameterTypes();
                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                        if (ArraysKt___ArraysKt.contains(parameterTypes, (Object)JsonObject.class)) {
                            final Class<?>[] parameterTypes2 = method.getParameterTypes();
                            Intrinsics.checkNotNullExpressionValue(parameterTypes2, "getParameterTypes(...)");
                            if (ArraysKt___ArraysKt.contains(parameterTypes2, (Object)ToastTask.Reflect.getDeserializationContext_class())) {
                                b = true;
                                break Label_0119;
                            }
                        }
                    }
                    b = false;
                }
                if (b) {
                    final Method method2 = (Method)o;
                    final Method method3 = method2;
                    if (method3 == null) {
                        throw new IllegalStateException("Cannot find Advancement#fromJson".toString());
                    }
                    return method3;
                }
                else {
                    ++i;
                }
            }
            final Method method2 = null;
            continue;
        }
    }
    
    private static final Class ServerAdvancementManager_class_delegate$lambda$18() {
        Class<?> clazz;
        if ((clazz = Crafty.findClass("net.minecraft.server.ServerAdvancementManager")) == null && (clazz = Crafty.findClass("net.minecraft.server.AdvancementDataWorld")) == null) {
            throw new IllegalStateException("Could not find ServerAdvancementManager class".toString());
        }
        return clazz;
    }
    
    private static final Method MinecraftServer_getAdvancements_delegate$lambda$20() {
        final Method[] declaredMethods = ToastTask.MinecraftServer_class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        final Object[] array = declaredMethods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o = array[i];
                final Method it = (Method)o;
                final int n = 0;
                if (it.getParameterCount() == 0 && Intrinsics.areEqual(it.getReturnType(), ToastTask.Reflect.getServerAdvancementManager_class())) {
                    final Method method = (Method)o;
                    final Method method2 = method;
                    if (method2 == null) {
                        throw new IllegalStateException("Could not find MinecraftServer#getAdvancements()".toString());
                    }
                    return method2;
                }
                else {
                    ++i;
                }
            }
            final Method method = null;
            continue;
        }
    }
    
    private static final Class AdvancementTree_class_delegate$lambda$21() {
        final Class<?> class1 = Crafty.findClass("net.minecraft.advancements.AdvancementTree");
        if (class1 == null) {
            throw new IllegalStateException("Could not find AdvancementTree class".toString());
        }
        return class1;
    }
    
    private static final Method ServerAdvancementManager_tree_delegate$lambda$23() {
        final Method[] declaredMethods = ToastTask.Reflect.getServerAdvancementManager_class().getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        final Object[] array = declaredMethods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o = array[i];
                final Method it = (Method)o;
                final int n = 0;
                if (it.getParameterCount() == 0 && Intrinsics.areEqual(it.getReturnType(), ToastTask.Reflect.getAdvancementTree_class())) {
                    final Method method = (Method)o;
                    final Method method2 = method;
                    if (method2 == null) {
                        throw new IllegalStateException("Could not find ServerAdvancementManager#tree()".toString());
                    }
                    return method2;
                }
                else {
                    ++i;
                }
            }
            final Method method = null;
            continue;
        }
    }
    
    private static final Class ChatDeserializer_class_delegate$lambda$24() {
        return Crafty.needNmsClass("ChatDeserializer");
    }
    
    private static final Class AdvancementDataWorld_class_delegate$lambda$25() {
        return Crafty.needNmsClass("AdvancementDataWorld");
    }
    
    private static final Method ChatDeserializer_deserialize_delegate$lambda$27() {
        final Method[] methods = ToastTask.Reflect.getChatDeserializer_class().getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        final Object[] array = methods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o = array[i];
                final Method method = (Method)o;
                final int n = 0;
                boolean b = false;
                Label_0129: {
                    if (method.getParameterCount() == 3) {
                        final Class<?>[] parameterTypes = method.getParameterTypes();
                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                        if (ArraysKt___ArraysKt.contains(parameterTypes, (Object)Gson.class)) {
                            final Class<?>[] parameterTypes2 = method.getParameterTypes();
                            Intrinsics.checkNotNullExpressionValue(parameterTypes2, "getParameterTypes(...)");
                            if (ArraysKt___ArraysKt.contains(parameterTypes2, (Object)String.class)) {
                                final Class<?>[] parameterTypes3 = method.getParameterTypes();
                                Intrinsics.checkNotNullExpressionValue(parameterTypes3, "getParameterTypes(...)");
                                if (ArraysKt___ArraysKt.contains(parameterTypes3, (Object)Class.class)) {
                                    b = true;
                                    break Label_0129;
                                }
                            }
                        }
                    }
                    b = false;
                }
                if (b) {
                    final Method method2 = (Method)o;
                    final Method method3 = method2;
                    if (method3 == null) {
                        throw new IllegalStateException("Cannot find ChatDeserializer.deserialize".toString());
                    }
                    return method3;
                }
                else {
                    ++i;
                }
            }
            final Method method2 = null;
            continue;
        }
    }
    
    private static final Object AdvancementDataWorld_DESERIALIZER_delegate$lambda$28() {
        final Object value = ToastTask.Reflect.getAdvancementDataWorld_class().getField("DESERIALIZER").get(null);
        if (value == null) {
            throw new IllegalStateException("Cannot find AdvancementDataWorld.DESERIALIZER".toString());
        }
        return value;
    }
    
    private static final Class PredicateManager_class_delegate$lambda$29() {
        return Crafty.needNMSClassOrElse("LootPredicateManager", "net.minecraft.world.level.storage.loot.LootPredicateManager", "net.minecraft.world.level.storage.loot.PredicateManager", "net.minecraft.world.level.storage.loot.LootDataManager");
    }
    
    private static final Method MinecraftServer_getPredicateManager_delegate$lambda$31() {
        final Method[] declaredMethods = ToastTask.MinecraftServer_class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        final Object[] array = declaredMethods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o = array[i];
                final Method method = (Method)o;
                final int n = 0;
                if (Intrinsics.areEqual(method.getReturnType(), ToastTask.Reflect.getPredicateManager_class()) && method.getParameterCount() == 0) {
                    final Method method2 = (Method)o;
                    final Method method3 = method2;
                    if (method3 == null) {
                        throw new IllegalStateException("Cannot find MinecraftServer#getPredicateManager".toString());
                    }
                    return method3;
                }
                else {
                    ++i;
                }
            }
            final Method method2 = null;
            continue;
        }
    }
    
    private static final Class DeserializationContext_class_delegate$lambda$32() {
        return Crafty.needNMSClassOrElse("LootDeserializationContext", "net.minecraft.advancements.critereon.LootDeserializationContext", "net.minecraft.advancements.critereon.DeserializationContext");
    }
    
    private static final Constructor DeserializationContext_ctr_delegate$lambda$33() {
        return ToastTask.Reflect.getDeserializationContext_class().getDeclaredConstructor(ToastTask.ResourceLocation_class, ToastTask.Reflect.getPredicateManager_class());
    }
    
    private static final Method AdvancementBuilder_fromJson_delegate$lambda$35() {
        final Method[] declaredMethods = ToastTask.AdvancementBuilder_class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        final Object[] array = declaredMethods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o = array[i];
                final Method method = (Method)o;
                final int n = 0;
                boolean b = false;
                Label_0119: {
                    if (Intrinsics.areEqual(method.getReturnType(), ToastTask.AdvancementBuilder_class) && method.getParameterCount() == 2) {
                        final Class<?>[] parameterTypes = method.getParameterTypes();
                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                        if (ArraysKt___ArraysKt.contains(parameterTypes, (Object)JsonObject.class)) {
                            final Class<?>[] parameterTypes2 = method.getParameterTypes();
                            Intrinsics.checkNotNullExpressionValue(parameterTypes2, "getParameterTypes(...)");
                            if (ArraysKt___ArraysKt.contains(parameterTypes2, (Object)ToastTask.Reflect.getDeserializationContext_class())) {
                                b = true;
                                break Label_0119;
                            }
                        }
                    }
                    b = false;
                }
                if (b) {
                    final Method method2 = (Method)o;
                    final Method method3 = method2;
                    if (method3 == null) {
                        throw new IllegalStateException("Cannot find Advancement$Builder#fromJson".toString());
                    }
                    return method3;
                }
                else {
                    ++i;
                }
            }
            final Method method2 = null;
            continue;
        }
    }
    
    public static final /* synthetic */ Class access$getMinecraftServer_class$cp() {
        return ToastTask.MinecraftServer_class;
    }
    
    public static final /* synthetic */ Method access$getMinecraftServer_getServer$cp() {
        return ToastTask.MinecraftServer_getServer;
    }
    
    public static final /* synthetic */ Class access$getResourceLocation_class$cp() {
        return ToastTask.ResourceLocation_class;
    }
    
    public static final /* synthetic */ Constructor access$getResourceLocation_ctr$cp() {
        return ToastTask.ResourceLocation_ctr;
    }
    
    public static final /* synthetic */ Class access$getAdvancement_class$cp() {
        return ToastTask.Advancement_class;
    }
    
    public static final /* synthetic */ Class access$getAdvancementHolder_class$cp() {
        return ToastTask.AdvancementHolder_class;
    }
    
    public static final /* synthetic */ Constructor access$getAdvancementHolder_ctr$cp() {
        return ToastTask.AdvancementHolder_ctr;
    }
    
    public static final /* synthetic */ Class access$getAdvancementBuilder_class$cp() {
        return ToastTask.AdvancementBuilder_class;
    }
    
    public static final /* synthetic */ Lazy access$getAdvancementBuilder_build$delegate$cp() {
        return ToastTask.AdvancementBuilder_build$delegate;
    }
    
    public static final /* synthetic */ Class access$getServerPlayer_class$cp() {
        return ToastTask.ServerPlayer_class;
    }
    
    public static final /* synthetic */ Class access$getCraftPlayer_class$cp() {
        return ToastTask.CraftPlayer_class;
    }
    
    public static final /* synthetic */ Method access$getCraftPlayer_getHandle$cp() {
        return ToastTask.CraftPlayer_getHandle;
    }
    
    public static final /* synthetic */ Class access$getAdvancementProgress_class$cp() {
        return ToastTask.AdvancementProgress_class;
    }
    
    public static final /* synthetic */ Class access$getPlayerAdvancements_class$cp() {
        return ToastTask.PlayerAdvancements_class;
    }
    
    public static final /* synthetic */ Method access$getServerPlayer_getAdvancements$cp() {
        return ToastTask.ServerPlayer_getAdvancements;
    }
    
    public static final /* synthetic */ Method access$getPlayerAdvancements_getProgress$cp() {
        return ToastTask.PlayerAdvancements_getProgress;
    }
    
    public static final /* synthetic */ boolean access$getUSE_ADVANCEMENT_HOLDER$cp() {
        return ToastTask.USE_ADVANCEMENT_HOLDER;
    }
    
    public static final /* synthetic */ Lazy access$getAdvancement_fromJson$delegate$cp() {
        return ToastTask.Advancement_fromJson$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getServerAdvancementManager_class$delegate$cp() {
        return ToastTask.ServerAdvancementManager_class$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getMinecraftServer_getAdvancements$delegate$cp() {
        return ToastTask.MinecraftServer_getAdvancements$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getAdvancementTree_class$delegate$cp() {
        return ToastTask.AdvancementTree_class$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getServerAdvancementManager_tree$delegate$cp() {
        return ToastTask.ServerAdvancementManager_tree$delegate;
    }
    
    public static final /* synthetic */ Method access$getAdvancementTree_addAll$cp() {
        return ToastTask.AdvancementTree_addAll;
    }
    
    public static final /* synthetic */ Method access$getAdvancementTree_remove$cp() {
        return ToastTask.AdvancementTree_remove;
    }
    
    public static final /* synthetic */ Field access$getAdvancement_CODEC$cp() {
        return ToastTask.Advancement_CODEC;
    }
    
    public static final /* synthetic */ Method access$getPlayerAdvancements_award$cp() {
        return ToastTask.PlayerAdvancements_award;
    }
    
    public static final /* synthetic */ Method access$getPlayerAdvancements_revoke$cp() {
        return ToastTask.PlayerAdvancements_revoke;
    }
    
    public static final /* synthetic */ Method access$getAdvancementProgress_remainingCriteria$cp() {
        return ToastTask.AdvancementProgress_remainingCriteria;
    }
    
    public static final /* synthetic */ Method access$getAdvancementProgress_completedCriteria$cp() {
        return ToastTask.AdvancementProgress_completedCriteria;
    }
    
    public static final /* synthetic */ Lazy access$getChatDeserializer_class$delegate$cp() {
        return ToastTask.ChatDeserializer_class$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getAdvancementDataWorld_class$delegate$cp() {
        return ToastTask.AdvancementDataWorld_class$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getChatDeserializer_deserialize$delegate$cp() {
        return ToastTask.ChatDeserializer_deserialize$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getAdvancementDataWorld_DESERIALIZER$delegate$cp() {
        return ToastTask.AdvancementDataWorld_DESERIALIZER$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getPredicateManager_class$delegate$cp() {
        return ToastTask.PredicateManager_class$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getMinecraftServer_getPredicateManager$delegate$cp() {
        return ToastTask.MinecraftServer_getPredicateManager$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getDeserializationContext_class$delegate$cp() {
        return ToastTask.DeserializationContext_class$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getDeserializationContext_ctr$delegate$cp() {
        return ToastTask.DeserializationContext_ctr$delegate;
    }
    
    public static final /* synthetic */ Lazy access$getAdvancementBuilder_fromJson$delegate$cp() {
        return ToastTask.AdvancementBuilder_fromJson$delegate;
    }
    
    static {
        Reflect = new Reflect(null);
        final Class<?> needNMSClassOrElse = Crafty.needNMSClassOrElse("MinecraftServer", "net.minecraft.server.MinecraftServer");
        Intrinsics.checkNotNullExpressionValue(needNMSClassOrElse, "needNMSClassOrElse(...)");
        MinecraftServer_class = needNMSClassOrElse;
        final Method declaredMethod = ToastTask.MinecraftServer_class.getDeclaredMethod("getServer", (Class<?>[])new Class[0]);
        if (declaredMethod == null) {
            throw new IllegalStateException("Cannot find getServer".toString());
        }
        MinecraftServer_getServer = declaredMethod;
        final Class<?> needNMSClassOrElse2 = Crafty.needNMSClassOrElse("MinecraftKey", "net.minecraft.resources.MinecraftKey", "net.minecraft.resources.ResourceLocation");
        Intrinsics.checkNotNullExpressionValue(needNMSClassOrElse2, "needNMSClassOrElse(...)");
        ResourceLocation_class = needNMSClassOrElse2;
        final Constructor<?> declaredConstructor = ToastTask.ResourceLocation_class.getDeclaredConstructor(String.class, String.class);
        if (declaredConstructor == null) {
            throw new IllegalStateException("Cannot find ResourceLocation constructor".toString());
        }
        ResourceLocation_ctr = declaredConstructor;
        final Class<?> needNMSClassOrElse3 = Crafty.needNMSClassOrElse("Advancement", "net.minecraft.advancements.Advancement");
        Intrinsics.checkNotNullExpressionValue(needNMSClassOrElse3, "needNMSClassOrElse(...)");
        Advancement_class = needNMSClassOrElse3;
        AdvancementHolder_class = Crafty.findClass("net.minecraft.advancements.AdvancementHolder");
        final Class<?> advancementHolder_class = ToastTask.AdvancementHolder_class;
        Constructor<?> advancementHolder_ctr;
        if (advancementHolder_class != null) {
            final Class it = advancementHolder_class;
            final int n = 0;
            final Reflect reflect = ToastTask.Reflect;
            Object o;
            try {
                final Result.Companion companion = Result.Companion;
                final Reflect $this$AdvancementHolder_ctr_u24lambda_u2411_u24lambda_u2410 = reflect;
                final int n2 = 0;
                o = Result.constructor-impl(it.getDeclaredConstructor(ToastTask.ResourceLocation_class, ToastTask.Advancement_class));
            }
            catch (final Throwable exception) {
                final Result.Companion companion2 = Result.Companion;
                o = Result.constructor-impl(ResultKt.createFailure(exception));
            }
            final Constructor<?> arg0 = (Constructor<?>)o;
            advancementHolder_ctr = (Result.isFailure-impl(arg0) ? null : arg0);
        }
        else {
            advancementHolder_ctr = null;
        }
        AdvancementHolder_ctr = advancementHolder_ctr;
        final Class<?> needNMSClassOrElse4 = Crafty.needNMSClassOrElse("Advancement$SerializedAdvancement", "net.minecraft.advancements.Advancement$SerializedAdvancement", "net.minecraft.advancements.Advancement$Builder");
        Intrinsics.checkNotNullExpressionValue(needNMSClassOrElse4, "needNMSClassOrElse(...)");
        AdvancementBuilder_class = needNMSClassOrElse4;
        AdvancementBuilder_build$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Method>)ToastTask::AdvancementBuilder_build_delegate$lambda$13);
        final Class<?> needNMSClassOrElse5 = Crafty.needNMSClassOrElse("EntityPlayer", "net.minecraft.server.level.EntityPlayer", "net.minecraft.server.level.ServerPlayer");
        Intrinsics.checkNotNullExpressionValue(needNMSClassOrElse5, "needNMSClassOrElse(...)");
        ServerPlayer_class = needNMSClassOrElse5;
        final Class<?> needCraftClass = Crafty.needCraftClass("entity.CraftPlayer");
        Intrinsics.checkNotNullExpressionValue(needCraftClass, "needCraftClass(...)");
        CraftPlayer_class = needCraftClass;
        final Method method2 = ToastTask.CraftPlayer_class.getMethod("getHandle", (Class<?>[])new Class[0]);
        if (method2 == null) {
            throw new IllegalStateException("Cannot find CraftPlayer#getHandle".toString());
        }
        CraftPlayer_getHandle = method2;
        final Class<?> needNMSClassOrElse6 = Crafty.needNMSClassOrElse("AdvancementProgress", "net.minecraft.advancements.AdvancementProgress");
        Intrinsics.checkNotNullExpressionValue(needNMSClassOrElse6, "needNMSClassOrElse(...)");
        AdvancementProgress_class = needNMSClassOrElse6;
        final Class<?> needNMSClassOrElse7 = Crafty.needNMSClassOrElse("AdvancementDataPlayer", "net.minecraft.server.AdvancementDataPlayer", "net.minecraft.server.PlayerAdvancements");
        Intrinsics.checkNotNullExpressionValue(needNMSClassOrElse7, "needNMSClassOrElse(...)");
        PlayerAdvancements_class = needNMSClassOrElse7;
        final Method[] methods = ToastTask.ServerPlayer_class.getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        final Object[] array = methods;
        int i = 0;
        while (true) {
            while (i < array.length) {
                final Object o2 = array[i];
                Method method = (Method)o2;
                final int n3 = 0;
                if (Intrinsics.areEqual(method.getReturnType(), ToastTask.PlayerAdvancements_class) && method.getParameterCount() == 0) {
                    final Method method3 = (Method)o2;
                    final Method serverPlayer_getAdvancements = method3;
                    if (serverPlayer_getAdvancements == null) {
                        throw new IllegalStateException("Cannot find ServerPlayer#getAdvancements".toString());
                    }
                    ServerPlayer_getAdvancements = serverPlayer_getAdvancements;
                    final Method[] methods2 = ToastTask.PlayerAdvancements_class.getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods2, "getMethods(...)");
                    final Object[] array2 = methods2;
                    int j = 0;
                    while (true) {
                        while (j < array2.length) {
                            final Object o3 = array2[j];
                            method = (Method)o3;
                            final int n4 = 0;
                            if (Intrinsics.areEqual(method.getReturnType(), ToastTask.AdvancementProgress_class) && method.getParameterCount() == 1 && Intrinsics.areEqual(method.getParameterTypes()[0], ToastTask.Reflect.advancementOrHolderCls())) {
                                final Method method4 = (Method)o3;
                                final Method playerAdvancements_getProgress = method4;
                                if (playerAdvancements_getProgress == null) {
                                    throw new IllegalStateException("Cannot find PlayerAdvancements#getProgress".toString());
                                }
                                PlayerAdvancements_getProgress = playerAdvancements_getProgress;
                                USE_ADVANCEMENT_HOLDER = ((PaperLib.getMinecraftVersion() == 20 && PaperLib.getMinecraftPatchVersion() >= 2) || PaperLib.getMinecraftVersion() > 20);
                                Advancement_fromJson$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Method>)ToastTask::Advancement_fromJson_delegate$lambda$17);
                                ServerAdvancementManager_class$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Class<?>>)ToastTask::ServerAdvancementManager_class_delegate$lambda$18);
                                MinecraftServer_getAdvancements$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Method>)ToastTask::MinecraftServer_getAdvancements_delegate$lambda$20);
                                AdvancementTree_class$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Class<?>>)ToastTask::AdvancementTree_class_delegate$lambda$21);
                                ServerAdvancementManager_tree$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Method>)ToastTask::ServerAdvancementManager_tree_delegate$lambda$23);
                                if (PaperLib.getMinecraftVersion() < 17) {
                                    PlayerAdvancements_award = ToastTask.PlayerAdvancements_class.getDeclaredMethod("grantCriteria", ToastTask.Advancement_class, String.class);
                                    Method playerAdvancements_revoke;
                                    try {
                                        playerAdvancements_revoke = ToastTask.PlayerAdvancements_class.getDeclaredMethod("revokeCritera", ToastTask.Advancement_class, String.class);
                                    }
                                    catch (final NoSuchMethodException e) {
                                        playerAdvancements_revoke = ToastTask.PlayerAdvancements_class.getDeclaredMethod("revokeCriteria", ToastTask.Advancement_class, String.class);
                                    }
                                    PlayerAdvancements_revoke = playerAdvancements_revoke;
                                    AdvancementProgress_remainingCriteria = ToastTask.AdvancementProgress_class.getDeclaredMethod("getRemainingCriteria", (Class<?>[])new Class[0]);
                                    AdvancementProgress_completedCriteria = ToastTask.AdvancementProgress_class.getDeclaredMethod("getAwardedCriteria", (Class<?>[])new Class[0]);
                                    AdvancementTree_addAll = null;
                                    AdvancementTree_remove = null;
                                    Advancement_CODEC = null;
                                }
                                else {
                                    final ReflectionRemapper reflectionRemapper = ReflectionRemapper.forReobfMappingsInPaperJar();
                                    if ((PaperLib.getMinecraftVersion() == 20 && PaperLib.getMinecraftPatchVersion() >= 4) || PaperLib.getMinecraftVersion() > 20) {
                                        Advancement_CODEC = ToastTask.Advancement_class.getDeclaredField(reflectionRemapper.remapFieldName(ToastTask.Advancement_class, "CODEC"));
                                    }
                                    else {
                                        Advancement_CODEC = null;
                                    }
                                    PlayerAdvancements_award = ToastTask.PlayerAdvancements_class.getDeclaredMethod(reflectionRemapper.remapMethodName(ToastTask.PlayerAdvancements_class, "award", ToastTask.Reflect.advancementOrHolderCls(), String.class), ToastTask.Reflect.advancementOrHolderCls(), String.class);
                                    PlayerAdvancements_revoke = ToastTask.PlayerAdvancements_class.getDeclaredMethod(reflectionRemapper.remapMethodName(ToastTask.PlayerAdvancements_class, "revoke", ToastTask.Reflect.advancementOrHolderCls(), String.class), ToastTask.Reflect.advancementOrHolderCls(), String.class);
                                    AdvancementProgress_remainingCriteria = ToastTask.AdvancementProgress_class.getDeclaredMethod(reflectionRemapper.remapMethodName(ToastTask.AdvancementProgress_class, "getRemainingCriteria", (Class<?>[])new Class[0]), (Class<?>[])new Class[0]);
                                    AdvancementProgress_completedCriteria = ToastTask.AdvancementProgress_class.getDeclaredMethod(reflectionRemapper.remapMethodName(ToastTask.AdvancementProgress_class, "getCompletedCriteria", (Class<?>[])new Class[0]), (Class<?>[])new Class[0]);
                                    if (ToastTask.USE_ADVANCEMENT_HOLDER) {
                                        AdvancementTree_addAll = ToastTask.Reflect.getAdvancementTree_class().getDeclaredMethod(reflectionRemapper.remapMethodName(ToastTask.Reflect.getAdvancementTree_class(), "addAll", Collection.class), Collection.class);
                                        AdvancementTree_remove = ToastTask.Reflect.getAdvancementTree_class().getDeclaredMethod(reflectionRemapper.remapMethodName(ToastTask.Reflect.getAdvancementTree_class(), "remove", Set.class), Set.class);
                                    }
                                    else {
                                        AdvancementTree_addAll = null;
                                        AdvancementTree_remove = null;
                                    }
                                }
                                ChatDeserializer_class$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Class<?>>)ToastTask::ChatDeserializer_class_delegate$lambda$24);
                                AdvancementDataWorld_class$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Class<?>>)ToastTask::AdvancementDataWorld_class_delegate$lambda$25);
                                ChatDeserializer_deserialize$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Method>)ToastTask::ChatDeserializer_deserialize_delegate$lambda$27);
                                AdvancementDataWorld_DESERIALIZER$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)ToastTask::AdvancementDataWorld_DESERIALIZER_delegate$lambda$28);
                                PredicateManager_class$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Class<?>>)ToastTask::PredicateManager_class_delegate$lambda$29);
                                MinecraftServer_getPredicateManager$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Method>)ToastTask::MinecraftServer_getPredicateManager_delegate$lambda$31);
                                DeserializationContext_class$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Class<?>>)ToastTask::DeserializationContext_class_delegate$lambda$32);
                                DeserializationContext_ctr$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Constructor<?>>)ToastTask::DeserializationContext_ctr_delegate$lambda$33);
                                AdvancementBuilder_fromJson$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends Method>)ToastTask::AdvancementBuilder_fromJson_delegate$lambda$35);
                                return;
                            }
                            else {
                                ++j;
                            }
                        }
                        final Method method4 = null;
                        continue;
                    }
                }
                else {
                    ++i;
                }
            }
            final Method method3 = null;
            continue;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b'\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0007R\u001a\u0010\u0006\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR!\u0010\u0011\u001a\u0012\u0012\u000e\b\u0001\u0012\n \u0013*\u0004\u0018\u00010\u00010\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\nR\u001c\u0010\u0018\u001a\r\u0012\u0002\b\u0003\u0018\u00010\u0007¢\u0006\u0002\b\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\nR#\u0010\u001b\u001a\u0014\u0012\u000e\b\u0001\u0012\n \u0013*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u001e\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\nR\u001b\u0010 \u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u000eR\u001a\u0010$\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\nR\u001a\u0010&\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\nR\u0011\u0010(\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000eR\u0015\u0010*\u001a\u00020\u0001*\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u001a\u0010.\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\nR\u001a\u00100\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\nR\u0011\u00102\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u000eR\u0011\u00104\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000eR\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001b\u0010:\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010#\u001a\u0004\b;\u0010\u000eR#\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010#\u001a\u0004\b>\u0010\nR\u001b\u0010@\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010#\u001a\u0004\bA\u0010\u000eR$\u0010C\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010#\u001a\u0004\bD\u0010\nR\u001b\u0010F\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010#\u001a\u0004\bG\u0010\u000eR\u0013\u0010I\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u000eR\u0013\u0010K\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u000eR\u0013\u0010M\u001a\u0004\u0018\u00010N¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010Q\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\u000eR\u0011\u0010S\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\u000eR\u0011\u0010U\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\u000eR\u0011\u0010W\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u000eR$\u0010Y\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u0010#\u001a\u0004\bZ\u0010\nR$\u0010\\\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010#\u001a\u0004\b]\u0010\nR\u001b\u0010_\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010#\u001a\u0004\b`\u0010\u000eR\u001b\u0010b\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u0010#\u001a\u0004\bc\u0010dR$\u0010f\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bh\u0010#\u001a\u0004\bg\u0010\nR\u001b\u0010i\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010#\u001a\u0004\bj\u0010\u000eR$\u0010l\u001a\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bn\u0010#\u001a\u0004\bm\u0010\nR\u001f\u0010o\u001a\u0006\u0012\u0002\b\u00030\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bq\u0010#\u001a\u0004\bp\u0010\u0015R\u001b\u0010r\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bt\u0010#\u001a\u0004\bs\u0010\u000e¨\u0006u" }, d2 = { "Lxyz/jpenilla/announcerplus/task/ToastTask$Reflect;", "", "<init>", "()V", "ensureInitialized", "", "MinecraftServer_class", "Ljava/lang/Class;", "Lorg/checkerframework/checker/nullness/qual/NonNull;", "getMinecraftServer_class", "()Ljava/lang/Class;", "MinecraftServer_getServer", "Ljava/lang/reflect/Method;", "getMinecraftServer_getServer", "()Ljava/lang/reflect/Method;", "ResourceLocation_class", "getResourceLocation_class", "ResourceLocation_ctr", "Ljava/lang/reflect/Constructor;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "getResourceLocation_ctr", "()Ljava/lang/reflect/Constructor;", "Advancement_class", "getAdvancement_class", "AdvancementHolder_class", "Lorg/checkerframework/checker/nullness/qual/Nullable;", "getAdvancementHolder_class", "AdvancementHolder_ctr", "getAdvancementHolder_ctr", "advancementOrHolderCls", "AdvancementBuilder_class", "getAdvancementBuilder_class", "AdvancementBuilder_build", "getAdvancementBuilder_build", "AdvancementBuilder_build$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "ServerPlayer_class", "getServerPlayer_class", "CraftPlayer_class", "getCraftPlayer_class", "CraftPlayer_getHandle", "getCraftPlayer_getHandle", "handle", "Lorg/bukkit/entity/Player;", "getHandle", "(Lorg/bukkit/entity/Player;)Ljava/lang/Object;", "AdvancementProgress_class", "getAdvancementProgress_class", "PlayerAdvancements_class", "getPlayerAdvancements_class", "ServerPlayer_getAdvancements", "getServerPlayer_getAdvancements", "PlayerAdvancements_getProgress", "getPlayerAdvancements_getProgress", "USE_ADVANCEMENT_HOLDER", "", "getUSE_ADVANCEMENT_HOLDER", "()Z", "Advancement_fromJson", "getAdvancement_fromJson", "Advancement_fromJson$delegate", "ServerAdvancementManager_class", "getServerAdvancementManager_class", "ServerAdvancementManager_class$delegate", "MinecraftServer_getAdvancements", "getMinecraftServer_getAdvancements", "MinecraftServer_getAdvancements$delegate", "AdvancementTree_class", "getAdvancementTree_class", "AdvancementTree_class$delegate", "ServerAdvancementManager_tree", "getServerAdvancementManager_tree", "ServerAdvancementManager_tree$delegate", "AdvancementTree_addAll", "getAdvancementTree_addAll", "AdvancementTree_remove", "getAdvancementTree_remove", "Advancement_CODEC", "Ljava/lang/reflect/Field;", "getAdvancement_CODEC", "()Ljava/lang/reflect/Field;", "PlayerAdvancements_award", "getPlayerAdvancements_award", "PlayerAdvancements_revoke", "getPlayerAdvancements_revoke", "AdvancementProgress_remainingCriteria", "getAdvancementProgress_remainingCriteria", "AdvancementProgress_completedCriteria", "getAdvancementProgress_completedCriteria", "ChatDeserializer_class", "getChatDeserializer_class", "ChatDeserializer_class$delegate", "AdvancementDataWorld_class", "getAdvancementDataWorld_class", "AdvancementDataWorld_class$delegate", "ChatDeserializer_deserialize", "getChatDeserializer_deserialize", "ChatDeserializer_deserialize$delegate", "AdvancementDataWorld_DESERIALIZER", "getAdvancementDataWorld_DESERIALIZER", "()Ljava/lang/Object;", "AdvancementDataWorld_DESERIALIZER$delegate", "PredicateManager_class", "getPredicateManager_class", "PredicateManager_class$delegate", "MinecraftServer_getPredicateManager", "getMinecraftServer_getPredicateManager", "MinecraftServer_getPredicateManager$delegate", "DeserializationContext_class", "getDeserializationContext_class", "DeserializationContext_class$delegate", "DeserializationContext_ctr", "getDeserializationContext_ctr", "DeserializationContext_ctr$delegate", "AdvancementBuilder_fromJson", "getAdvancementBuilder_fromJson", "AdvancementBuilder_fromJson$delegate", "AnnouncerPlus" })
    private static final class Reflect
    {
        public final void ensureInitialized() {
        }
        
        @NotNull
        public final Class<?> getMinecraftServer_class() {
            return ToastTask.access$getMinecraftServer_class$cp();
        }
        
        @NotNull
        public final Method getMinecraftServer_getServer() {
            return ToastTask.access$getMinecraftServer_getServer$cp();
        }
        
        @NotNull
        public final Class<?> getResourceLocation_class() {
            return ToastTask.access$getResourceLocation_class$cp();
        }
        
        @NotNull
        public final Constructor<?> getResourceLocation_ctr() {
            return ToastTask.access$getResourceLocation_ctr$cp();
        }
        
        @NotNull
        public final Class<?> getAdvancement_class() {
            return ToastTask.access$getAdvancement_class$cp();
        }
        
        @Nullable
        public final Class<?> getAdvancementHolder_class() {
            return ToastTask.access$getAdvancementHolder_class$cp();
        }
        
        @Nullable
        public final Constructor<?> getAdvancementHolder_ctr() {
            return ToastTask.access$getAdvancementHolder_ctr$cp();
        }
        
        @NotNull
        public final Class<?> advancementOrHolderCls() {
            Class<?> clazz;
            if ((clazz = this.getAdvancementHolder_class()) == null) {
                clazz = this.getAdvancement_class();
            }
            return clazz;
        }
        
        @NotNull
        public final Class<?> getAdvancementBuilder_class() {
            return ToastTask.access$getAdvancementBuilder_class$cp();
        }
        
        @NotNull
        public final Method getAdvancementBuilder_build() {
            return ToastTask.access$getAdvancementBuilder_build$delegate$cp().getValue();
        }
        
        @NotNull
        public final Class<?> getServerPlayer_class() {
            return ToastTask.access$getServerPlayer_class$cp();
        }
        
        @NotNull
        public final Class<?> getCraftPlayer_class() {
            return ToastTask.access$getCraftPlayer_class$cp();
        }
        
        @NotNull
        public final Method getCraftPlayer_getHandle() {
            return ToastTask.access$getCraftPlayer_getHandle$cp();
        }
        
        @NotNull
        public final Object getHandle(@NotNull final Player $this$handle) {
            Intrinsics.checkNotNullParameter($this$handle, "<this>");
            final Object invoke = this.getCraftPlayer_getHandle().invoke($this$handle, new Object[0]);
            Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
            return invoke;
        }
        
        @NotNull
        public final Class<?> getAdvancementProgress_class() {
            return ToastTask.access$getAdvancementProgress_class$cp();
        }
        
        @NotNull
        public final Class<?> getPlayerAdvancements_class() {
            return ToastTask.access$getPlayerAdvancements_class$cp();
        }
        
        @NotNull
        public final Method getServerPlayer_getAdvancements() {
            return ToastTask.access$getServerPlayer_getAdvancements$cp();
        }
        
        @NotNull
        public final Method getPlayerAdvancements_getProgress() {
            return ToastTask.access$getPlayerAdvancements_getProgress$cp();
        }
        
        public final boolean getUSE_ADVANCEMENT_HOLDER() {
            return ToastTask.access$getUSE_ADVANCEMENT_HOLDER$cp();
        }
        
        @NotNull
        public final Method getAdvancement_fromJson() {
            return ToastTask.access$getAdvancement_fromJson$delegate$cp().getValue();
        }
        
        @NotNull
        public final Class<?> getServerAdvancementManager_class() {
            return ToastTask.access$getServerAdvancementManager_class$delegate$cp().getValue();
        }
        
        @NotNull
        public final Method getMinecraftServer_getAdvancements() {
            return ToastTask.access$getMinecraftServer_getAdvancements$delegate$cp().getValue();
        }
        
        @NotNull
        public final Class<?> getAdvancementTree_class() {
            return ToastTask.access$getAdvancementTree_class$delegate$cp().getValue();
        }
        
        @NotNull
        public final Method getServerAdvancementManager_tree() {
            return ToastTask.access$getServerAdvancementManager_tree$delegate$cp().getValue();
        }
        
        @Nullable
        public final Method getAdvancementTree_addAll() {
            return ToastTask.access$getAdvancementTree_addAll$cp();
        }
        
        @Nullable
        public final Method getAdvancementTree_remove() {
            return ToastTask.access$getAdvancementTree_remove$cp();
        }
        
        @Nullable
        public final Field getAdvancement_CODEC() {
            return ToastTask.access$getAdvancement_CODEC$cp();
        }
        
        @NotNull
        public final Method getPlayerAdvancements_award() {
            return ToastTask.access$getPlayerAdvancements_award$cp();
        }
        
        @NotNull
        public final Method getPlayerAdvancements_revoke() {
            return ToastTask.access$getPlayerAdvancements_revoke$cp();
        }
        
        @NotNull
        public final Method getAdvancementProgress_remainingCriteria() {
            return ToastTask.access$getAdvancementProgress_remainingCriteria$cp();
        }
        
        @NotNull
        public final Method getAdvancementProgress_completedCriteria() {
            return ToastTask.access$getAdvancementProgress_completedCriteria$cp();
        }
        
        @NotNull
        public final Class<?> getChatDeserializer_class() {
            return ToastTask.access$getChatDeserializer_class$delegate$cp().getValue();
        }
        
        @NotNull
        public final Class<?> getAdvancementDataWorld_class() {
            return ToastTask.access$getAdvancementDataWorld_class$delegate$cp().getValue();
        }
        
        @NotNull
        public final Method getChatDeserializer_deserialize() {
            return ToastTask.access$getChatDeserializer_deserialize$delegate$cp().getValue();
        }
        
        @NotNull
        public final Object getAdvancementDataWorld_DESERIALIZER() {
            return ToastTask.access$getAdvancementDataWorld_DESERIALIZER$delegate$cp().getValue();
        }
        
        @NotNull
        public final Class<?> getPredicateManager_class() {
            return ToastTask.access$getPredicateManager_class$delegate$cp().getValue();
        }
        
        @NotNull
        public final Method getMinecraftServer_getPredicateManager() {
            return ToastTask.access$getMinecraftServer_getPredicateManager$delegate$cp().getValue();
        }
        
        @NotNull
        public final Class<?> getDeserializationContext_class() {
            return ToastTask.access$getDeserializationContext_class$delegate$cp().getValue();
        }
        
        @NotNull
        public final Constructor<?> getDeserializationContext_ctr() {
            final Constructor<?> value = ToastTask.access$getDeserializationContext_ctr$delegate$cp().getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
        
        @NotNull
        public final Method getAdvancementBuilder_fromJson() {
            return ToastTask.access$getAdvancementBuilder_fromJson$delegate$cp().getValue();
        }
    }
}
