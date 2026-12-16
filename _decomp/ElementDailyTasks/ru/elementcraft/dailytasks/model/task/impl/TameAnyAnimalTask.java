// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.impl;

import kotlin.jvm.functions.Function1;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.entity.Player;
import kotlin.Unit;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.event.filter.EventFilters;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityTameEvent;
import java.util.Map;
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
                                                   \u0000\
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
                                                   \u0002\b\u0003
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
                                                   \u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001eX\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010 ¨\u0006&""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/impl/TameAnyAnimalTask;", "Lru/elementcraft/dailytasks/model/task/base/MapBackedTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "serializationService", "Lru/elementcraft/dailytasks/service/SerializationService;", "serializedData", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;Lru/elementcraft/dailytasks/service/SerializationService;Lru/elementcraft/dailytasks/model/task/SerializedTaskData;)V", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "description$delegate", "Lkotlin/Lazy;", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "getCompositeTerminable", "()Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "setup", "", "destroy", "serializeData", "", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        TameAnyAnimalTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 TameAnyAnimalTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/TameAnyAnimalTask
                        + 2 SerialFormat.kt
                        kotlinx/serialization/SerialFormatKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,62:1
                        113#2:63
                        1#3:64
                        *S KotlinDebug
                        *F
                        + 1 TameAnyAnimalTask.kt
                        ru/elementcraft/dailytasks/model/task/impl/TameAnyAnimalTask
                        *L
                        60#1:63
                        *E
                        """ })
public final class TameAnyAnimalTask extends MapBackedTask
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
    public TameAnyAnimalTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService, @NotNull final SerializationService serializationService, @Assisted @ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable @Nullable final SerializedTaskData serializedData) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        Intrinsics.checkNotNullParameter((Object)serializationService, "serializationService");
        super(configurationProvider, dailyTasksService);
        this.serializationService = serializationService;
        this.serializedData = serializedData;
        this.type = TaskType.TAME_ANY_ANIMAL;
        this.goal = 1L;
        this.description$delegate = LazyKt.lazy(TameAnyAnimalTask::description_delegate$lambda$0);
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
    
    @NotNull
    protected final SmartLifoCompositeTerminable getCompositeTerminable() {
        return this.compositeTerminable;
    }
    
    @Override
    public void setup() {
        if (this.serializedData != null) {
            ((Map)this.getProgressMap()).putAll(this.serializedData.getProgress());
        }
        Events.subscribe((Class)EntityTameEvent.class, EventPriority.MONITOR).handleSubclasses().filter(EventFilters.ignoreCancelled()).handler(TameAnyAnimalTask::setup$lambda$3).bindWith((TerminableConsumer)this.compositeTerminable);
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
        //     1: getfield        ru/elementcraft/dailytasks/model/task/impl/TameAnyAnimalTask.serializationService:Lru/elementcraft/dailytasks/service/SerializationService;
        //     4: invokevirtual   ru/elementcraft/dailytasks/service/SerializationService.getProcessor:()Lkotlinx/serialization/json/Json;
        //     7: checkcast       Lkotlinx/serialization/StringFormat;
        //    10: astore_1       
        //    11: ldc             ""
        //    13: astore_2        /* value$iv */
        //    14: iconst_0       
        //    15: istore_3        /* $i$f$encodeToString */
        //    16: aload_1         /* $this$encodeToString$iv */
        //    17: aload_1         /* $this$encodeToString$iv */
        //    18: invokeinterface kotlinx/serialization/StringFormat.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    23: pop            
        //    24: getstatic       kotlinx/serialization/internal/StringSerializer.INSTANCE:Lkotlinx/serialization/internal/StringSerializer;
        //    27: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    30: aload_2         /* value$iv */
        //    31: invokeinterface kotlinx/serialization/StringFormat.encodeToString:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
        //    36: areturn        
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
    
    private static final TextComponent description_delegate$lambda$0() {
        return (TextComponent)((TextComponent.Builder)((TextComponent.Builder)Component.text().color((TextColor)NamedTextColor.WHITE)).append((Component)Component.text("\u041f\u0440\u0438\u0440\u0443\u0447\u0438\u0442\u044c \u043b\u044e\u0431\u043e\u0435 \u0436\u0438\u0432\u043e\u0442\u043d\u043e\u0435"))).build();
    }
    
    private static final Unit setup$lambda$2(final TameAnyAnimalTask this$0, final EntityTameEvent event) {
        final AnimalTamer owner = event.getOwner();
        final Player player = (owner instanceof Player) ? owner : null;
        if (player != null) {
            final Player it = player;
            final int n = 0;
            this$0.increaseProgress(it, 1L);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$3(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
