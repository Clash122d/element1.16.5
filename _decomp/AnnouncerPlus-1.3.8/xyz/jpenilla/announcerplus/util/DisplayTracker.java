// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.task.UpdateTask;
import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.task.ActionBarUpdateTask;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.task.TitleUpdateTask;
import java.util.UUID;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/util/DisplayTracker;", "", "<init>", "()V", "activeTitles", "", "Ljava/util/UUID;", "Lxyz/jpenilla/announcerplus/task/TitleUpdateTask;", "activeActionBars", "Lxyz/jpenilla/announcerplus/task/ActionBarUpdateTask;", "startAndTrack", "", "player", "task", "Lxyz/jpenilla/announcerplus/task/UpdateTask;", "map", "AnnouncerPlus" })
public final class DisplayTracker
{
    @NotNull
    private final Map<UUID, TitleUpdateTask> activeTitles;
    @NotNull
    private final Map<UUID, ActionBarUpdateTask> activeActionBars;
    
    public DisplayTracker() {
        this.activeTitles = new ConcurrentHashMap<UUID, TitleUpdateTask>();
        this.activeActionBars = new ConcurrentHashMap<UUID, ActionBarUpdateTask>();
    }
    
    public final void startAndTrack(@NotNull final UUID player, @NotNull final UpdateTask task) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(task, "task");
        final Map map = this.map(task);
        if (map == null) {
            task.start();
            return;
        }
        final UpdateTask updateTask = map.get(player);
        if (updateTask != null) {
            updateTask.stop();
        }
        TypeIntrinsics.asMutableMap(map).put(player, task);
        task.setStopCallback(DisplayTracker::startAndTrack$lambda$0);
        task.start();
    }
    
    private final Map<UUID, ? extends UpdateTask> map(final UpdateTask task) {
        return (task instanceof ActionBarUpdateTask) ? this.activeActionBars : ((task instanceof TitleUpdateTask) ? this.activeTitles : null);
    }
    
    private static final Unit startAndTrack$lambda$0(final DisplayTracker this$0, final UUID $player, final UpdateTask it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($player, "$player");
        Intrinsics.checkNotNullParameter(it, "it");
        final Map<UUID, ? extends UpdateTask> map = this$0.map(it);
        Intrinsics.checkNotNull(map);
        map.remove($player);
        return Unit.INSTANCE;
    }
}
