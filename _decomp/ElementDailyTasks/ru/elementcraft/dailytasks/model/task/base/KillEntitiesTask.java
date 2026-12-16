// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.base;

import org.bukkit.entity.Player;
import kotlin.Unit;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.event.filter.EventFilters;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDeathEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.slf4j.Logger;
import org.bukkit.entity.LivingEntity;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000B
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\b&\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0084\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014"\u0004\b\u0015\u0010\u0016¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/base/KillEntitiesTask;", "Lru/elementcraft/dailytasks/model/task/base/MapBackedTask;", "logger", "Lorg/slf4j/Logger;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "<init>", "(Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;)V", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "getCompositeTerminable", "()Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "entityFilter", "Lkotlin/Function1;", "Lorg/bukkit/entity/LivingEntity;", "", "getEntityFilter", "()Lkotlin/jvm/functions/Function1;", "setEntityFilter", "(Lkotlin/jvm/functions/Function1;)V", "setup", "", "destroy", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        KillEntitiesTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 KillEntitiesTask.kt
                        ru/elementcraft/dailytasks/model/task/base/KillEntitiesTask
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,37:1
                        1#2:38
                        *E
                        """ })
public abstract class KillEntitiesTask extends MapBackedTask
{
    @NotNull
    private final DailyTasksService dailyTasksService;
    @NotNull
    private final SmartLifoCompositeTerminable compositeTerminable;
    @NotNull
    private Function1<? super LivingEntity, Boolean> entityFilter;
    
    public KillEntitiesTask(@NotNull final Logger logger, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        super(configurationProvider, dailyTasksService);
        this.dailyTasksService = dailyTasksService;
        this.compositeTerminable = new SmartLifoCompositeTerminable(logger, (Duration)null, 2, (DefaultConstructorMarker)null);
        this.entityFilter = (Function1<? super LivingEntity, Boolean>)KillEntitiesTask::entityFilter$lambda$0;
    }
    
    @NotNull
    protected final SmartLifoCompositeTerminable getCompositeTerminable() {
        return this.compositeTerminable;
    }
    
    @NotNull
    protected final Function1<LivingEntity, Boolean> getEntityFilter() {
        return (Function1<LivingEntity, Boolean>)this.entityFilter;
    }
    
    protected final void setEntityFilter(@NotNull final Function1<? super LivingEntity, Boolean> <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.entityFilter = <set-?>;
    }
    
    @Override
    public void setup() {
        Events.subscribe((Class)EntityDeathEvent.class, EventPriority.MONITOR).handleSubclasses().filter(EventFilters.ignoreCancelled()).filter(KillEntitiesTask::setup$lambda$1).handler(KillEntitiesTask::setup$lambda$4).bindWith((TerminableConsumer)this.compositeTerminable);
    }
    
    @Override
    public void destroy() {
        this.compositeTerminable.closeAndReportException();
    }
    
    private static final boolean entityFilter$lambda$0(final LivingEntity it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return false;
    }
    
    private static final boolean setup$lambda$1(final KillEntitiesTask this$0, final EntityDeathEvent it) {
        final Function1<? super LivingEntity, Boolean> entityFilter = this$0.entityFilter;
        final LivingEntity entity = it.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
        return (boolean)entityFilter.invoke((Object)entity);
    }
    
    private static final Unit setup$lambda$3(final KillEntitiesTask this$0, final EntityDeathEvent event) {
        final Player killer = event.getEntity().getKiller();
        if (killer != null) {
            final Player it = killer;
            final int n = 0;
            this$0.increaseProgress(it, 1L);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$4(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
}
