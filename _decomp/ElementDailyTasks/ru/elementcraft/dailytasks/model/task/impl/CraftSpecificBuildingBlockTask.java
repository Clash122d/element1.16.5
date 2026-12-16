// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

import ru.elementcraft.dailytasks.model.task.TaskType;
import kotlin.jvm.functions.Function1;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import kotlin.Unit;
import java.util.Iterator;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import org.bukkit.event.inventory.CraftItemEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.slf4j.Logger;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import org.bukkit.Material;
import kotlin.Lazy;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.dailytasks.model.task.SerializedTaskData;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.SerializationService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.dailytasks.model.task.base.MapBackedTask;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000`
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
                                                   \u0002\u0010\u0001
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012
                                                   \b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010!\u001a\u00020"H\u0016J\b\u0010#\u001a\u00020"H\u0016J\b\u0010$\u001a\u00020%H\u0016R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096D¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f
                                                   \u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006&""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask;", "Lru/elementcraft/dailytasks/model/task/base/MapBackedTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "type", "", "getType", "()Ljava/lang/Void;", "goal", "", "getGoal", "()J", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "blockType", "Lorg/bukkit/Material;", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "setup", "", "destroy", "serializeData", "", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        CraftSpecificBuildingBlockTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CraftSpecificBuildingBlockTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        + 4 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,67:1
                        147#2:68
                        113#3:69
                        1755#4,3:70
                        *S KotlinDebug
                        *F
                        + 1 CraftSpecificBuildingBlockTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask
                        *L
                        48#1:68
                        65#1:69
                        56#1:70,3
                        *E
                        """ })
public final class CraftSpecificBuildingBlockTask extends MapBackedTask
{
    @NotNull
    private final SerializationService serializationService;
    @Nullable
    private final SerializedTaskData serializedData;
    @NotNull
    private final Void type;
    private final long goal;
    @NotNull
    private final Lazy description$delegate;
    private Material blockType;
    @NotNull
    private final SmartLifoCompositeTerminable compositeTerminable;
    
    @Inject
    public CraftSpecificBuildingBlockTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @NotNull final SerializationService serializationService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        super(configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.serializedData = serializedData;
        throw new NotImplementedError((String)null, 1, (DefaultConstructorMarker)null);
    }
    
    @NotNull
    public Void getType() {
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
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //     4: ifnull          82
        //     7: aload_0         /* this */
        //     8: invokevirtual   ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.getProgressMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;
        //    11: checkcast       Ljava/util/Map;
        //    14: aload_0         /* this */
        //    15: getfield        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //    18: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getProgress:()Ljava/util/Map;
        //    21: invokeinterface java/util/Map.putAll:(Ljava/util/Map;)V
        //    26: aload_0         /* this */
        //    27: aload_0         /* this */
        //    28: getfield        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //    31: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //    34: astore_1       
        //    35: aload_0         /* this */
        //    36: getfield        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.serializedData:Lru/elementcraft/dailytasks/model/task/SerializedTaskData;
        //    39: invokevirtual   ru/elementcraft/dailytasks/model/task/SerializedTaskData.getInternalData:()Ljava/lang/String;
        //    42: astore_2        /* string$iv */
        //    43: iconst_0       
        //    44: istore_3        /* $i$f$decodeFromString */
        //    45: aload_1         /* this_$iv */
        //    46: aload_1         /* this_$iv */
        //    47: invokevirtual   kotlinx/serialization/json/Json.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    50: pop            
        //    51: new             Lkotlinx/serialization/internal/EnumSerializer;
        //    54: dup            
        //    55: ldc             "org.bukkit.Material"
        //    57: invokestatic    org/bukkit/Material.values:()[Lorg/bukkit/Material;
        //    60: checkcast       [Ljava/lang/Enum;
        //    63: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;)V
        //    66: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //    69: aload_2         /* string$iv */
        //    70: invokevirtual   kotlinx/serialization/json/Json.decodeFromString:(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
        //    73: checkcast       Lorg/bukkit/Material;
        //    76: putfield        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.blockType:Lorg/bukkit/Material;
        //    79: goto            93
        //    82: new             Lkotlin/NotImplementedError;
        //    85: dup            
        //    86: aconst_null    
        //    87: iconst_1       
        //    88: aconst_null    
        //    89: invokespecial   kotlin/NotImplementedError.<init>:(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    92: athrow         
        //    93: ldc             Lorg/bukkit/event/inventory/CraftItemEvent;.class
        //    95: getstatic       org/bukkit/event/EventPriority.MONITOR:Lorg/bukkit/event/EventPriority;
        //    98: invokestatic    me/lucko/helper/Events.subscribe:(Ljava/lang/Class;Lorg/bukkit/event/EventPriority;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   101: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handleSubclasses:()Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   106: invokestatic    me/lucko/helper/event/filter/EventFilters.ignoreCancelled:()Ljava/util/function/Predicate;
        //   109: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.filter:(Ljava/util/function/Predicate;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   114: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   119: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.filter:(Ljava/util/function/Predicate;)Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;
        //   124: aload_0         /* this */
        //   125: invokedynamic   BootstrapMethod #1, invoke:(Lru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask;)Lkotlin/jvm/functions/Function1;
        //   130: invokedynamic   BootstrapMethod #2, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   135: invokeinterface me/lucko/helper/event/functional/single/SingleSubscriptionBuilder.handler:(Ljava/util/function/Consumer;)Lme/lucko/helper/event/SingleSubscription;
        //   140: aload_0         /* this */
        //   141: getfield        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.compositeTerminable:Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;
        //   144: checkcast       Lme/lucko/helper/terminable/TerminableConsumer;
        //   147: invokeinterface me/lucko/helper/event/SingleSubscription.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   152: return         
        //    StackMapTable: 00 02 FB 00 52 FE 00 0A 07 00 8B 07 00 A8 01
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
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/CraftSpecificBuildingBlockTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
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
    
    private static final TextComponent description_delegate$lambda$0(final CraftSpecificBuildingBlockTask this$0) {
        return (TextComponent)((TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u0421\u043a\u0440\u0430\u0444\u0442\u0438\u0442\u044c " + this$0.getGoal() + " \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u0432 \u0442\u0438\u043f\u0430 ."))).build();
    }
    
    private static final boolean setup$lambda$2(final CraftItemEvent event) {
        final CraftingInventory inventory = event.getInventory();
        Intrinsics.checkNotNullExpressionValue((Object)inventory, "getInventory(...)");
        final Iterable $this$any$iv = (Iterable)inventory;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final ItemStack it = (ItemStack)element$iv;
                final int n = 0;
                if (it.getType() == Material.BLACK_DYE) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private static final Unit setup$lambda$3(final CraftSpecificBuildingBlockTask this$0, final CraftItemEvent it) {
        final HumanEntity whoClicked = it.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = (Player)whoClicked;
        final ItemStack currentItem = it.getCurrentItem();
        this$0.increaseProgress(player, (currentItem != null) ? ((long)currentItem.getAmount()) : 1L);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$4(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
