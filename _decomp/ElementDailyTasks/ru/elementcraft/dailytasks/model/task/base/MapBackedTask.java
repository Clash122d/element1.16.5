// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task.base;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import java.util.Collection;
import ru.elementcraft.dailytasks.model.events.DailyTaskProgressCompletedEvent;
import org.bukkit.event.Event;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import ru.elementcraft.commons.paper.ExtensionsKt;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongMap;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.dailytasks.model.task.Task;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\u0002
                                                   \u0002\u0010$
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0004J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R'\u0010	\u001a\u0015\u0012\f\u0012
                                                    \f*\u0004\u0018\u00010\u000b0\u000b0
                                                   ¢\u0006\u0002\b\rX\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/base/MapBackedTask;", "Lru/elementcraft/dailytasks/model/task/Task;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;)V", "progressMap", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2LongMap;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "getProgressMap", "()Lit/unimi/dsi/fastutil/objects/Object2LongMap;", "progressOf", "", "playerUuid", "copyProgress", "", "increaseProgress", "", "player", "Lorg/bukkit/entity/Player;", "value", "setProgress", "progress", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        MapBackedTask.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MapBackedTask.kt
                        ru/elementcraft/dailytasks/model/task/base/MapBackedTask
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,63:1
                        1782#2,4:64
                        *S KotlinDebug
                        *F
                        + 1 MapBackedTask.kt
                        ru/elementcraft/dailytasks/model/task/base/MapBackedTask
                        *L
                        49#1:64,4
                        *E
                        """ })
public abstract class MapBackedTask implements Task
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final DailyTasksService dailyTasksService;
    @NotNull
    private final Object2LongMap<UUID> progressMap;
    
    public MapBackedTask(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final DailyTasksService dailyTasksService) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        this.configurationProvider = configurationProvider;
        this.dailyTasksService = dailyTasksService;
        final Object2LongMap object2LongMap = FastMap.newObject2LongMap();
        Intrinsics.checkNotNullExpressionValue((Object)object2LongMap, "newObject2LongMap(...)");
        this.progressMap = (Object2LongMap<UUID>)object2LongMap;
    }
    
    @NotNull
    protected final Object2LongMap<UUID> getProgressMap() {
        return this.progressMap;
    }
    
    @Override
    public long progressOf(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        return this.progressMap.getLong((Object)playerUuid);
    }
    
    @NotNull
    @Override
    public Map<UUID, Long> copyProgress() {
        ExtensionsKt.syncOnly();
        return (Map<UUID, Long>)new Object2LongOpenHashMap((Object2LongMap)this.progressMap);
    }
    
    protected final void increaseProgress(@NotNull final Player player, final long value) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final UUID playerUuid = uniqueId;
        final long oldProgress = this.progressMap.getLong((Object)playerUuid);
        final long newProgress = oldProgress + value;
        ((Map)this.progressMap).put(playerUuid, newProgress);
        if (oldProgress < this.getGoal() && newProgress >= this.getGoal()) {
            final CommandSender commandSender = (CommandSender)Bukkit.getConsoleSender();
            final String completedToastCommand = ((Configuration)this.configurationProvider.get()).getCompletedToastCommand();
            final String s = "<player>";
            final String name = player.getName();
            Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
            Bukkit.dispatchCommand(commandSender, StringsKt.replace$default(completedToastCommand, s, name, false, 4, (Object)null));
            final int index = this.dailyTasksService.getTaskId(this);
            if (index != -1) {
                Bukkit.getPluginManager().callEvent((Event)new DailyTaskProgressCompletedEvent(player, this, index));
                final Iterable $this$count$iv = this.dailyTasksService.getTasks();
                final int $i$f$count = 0;
                int n;
                if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                    n = 0;
                }
                else {
                    int count$iv = 0;
                    for (final Object element$iv : $this$count$iv) {
                        final Task it = (Task)element$iv;
                        final int n2 = 0;
                        if (it.isCompleted(playerUuid) && ++count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    n = count$iv;
                }
                final int bonusTasksProgress = n;
                final int bonusTaskGoal = this.dailyTasksService.getTasks().size();
                if (bonusTasksProgress >= bonusTaskGoal) {
                    Bukkit.getPluginManager().callEvent((Event)new DailyTaskProgressCompletedEvent(player, this, Integer.MIN_VALUE));
                }
            }
        }
    }
    
    @Override
    public void setProgress(@NotNull final UUID playerUuid, final long progress) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        ((Map)this.progressMap).put(playerUuid, progress);
    }
}
