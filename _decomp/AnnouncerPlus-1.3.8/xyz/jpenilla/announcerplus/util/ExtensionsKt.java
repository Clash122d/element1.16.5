// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.HSVLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.ChatCentering;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.flattener.FlattenerListener;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.flattener.ComponentFlattener;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.random.Random;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import xyz.jpenilla.announcerplus.AnnouncerPlus;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.bukkit.entity.Entity;
import org.bukkit.scheduler.BukkitTask;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000v\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\t\u001a\u0006\u0012\u0002\b\u00030\n*\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a(\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\n*\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a \u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\n*\u00020\u00132\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a&\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\n*\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a \u0010\u0016\u001a\u00020\u0017*\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u0001\u001a\u0014\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!\u001a\n\u0010\"\u001a\u00020\u001f*\u00020\u001f\u001a(\u0010#\u001a\u00020$*\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020&\u001a\u001a\u0010)\u001a\u00020&*\u00020&2\u0006\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020&\u001a\r\u0010,\u001a\u00020&*\u00020-H\u0086\u0002\u001a\r\u0010.\u001a\u00020&*\u00020-H\u0086\u0002\u001a\r\u0010/\u001a\u00020&*\u00020-H\u0086\u0002\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u00060" }, d2 = { "folia", "", "getFolia", "()Z", "dataPath", "Ljava/nio/file/Path;", "Lorg/bukkit/plugin/Plugin;", "getDataPath", "(Lorg/bukkit/plugin/Plugin;)Ljava/nio/file/Path;", "scheduleGlobal", "Lxyz/jpenilla/announcerplus/util/TaskHandle;", "delay", "", "runnable", "Ljava/lang/Runnable;", "schedule", "entity", "Lorg/bukkit/entity/Entity;", "scheduleAsync", "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "asyncTimer", "interval", "playSounds", "", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/audience/Audience;", "sounds", "", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound;", "randomize", "measurePlain", "", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;", "flattener", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/flattener/ComponentFlattener;", "center", "modifyHSV", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;", "hRatio", "", "sRatio", "vRatio", "clamp", "min", "max", "component1", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/util/HSVLike;", "component2", "component3", "AnnouncerPlus" })
public final class ExtensionsKt
{
    private static final boolean folia;
    
    public static final boolean getFolia() {
        return ExtensionsKt.folia;
    }
    
    @NotNull
    public static final Path getDataPath(@NotNull final Plugin $this$dataPath) {
        Intrinsics.checkNotNullParameter($this$dataPath, "<this>");
        final Path path = $this$dataPath.getDataFolder().toPath();
        Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
        return path;
    }
    
    @NotNull
    public static final TaskHandle<?> scheduleGlobal(@NotNull final Plugin $this$scheduleGlobal, final long delay, @NotNull final Runnable runnable) {
        Intrinsics.checkNotNullParameter($this$scheduleGlobal, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Object o;
        if (ExtensionsKt.folia) {
            if (delay < 1L) {
                final TaskHandle.Companion companion = TaskHandle.Companion;
                final ScheduledTask run = $this$scheduleGlobal.getServer().getGlobalRegionScheduler().run($this$scheduleGlobal, ExtensionsKt::scheduleGlobal$lambda$0);
                Intrinsics.checkNotNullExpressionValue(run, "run(...)");
                o = companion.folia(run);
            }
            else {
                final TaskHandle.Companion companion2 = TaskHandle.Companion;
                final ScheduledTask runDelayed = $this$scheduleGlobal.getServer().getGlobalRegionScheduler().runDelayed($this$scheduleGlobal, ExtensionsKt::scheduleGlobal$lambda$1, delay);
                Intrinsics.checkNotNullExpressionValue(runDelayed, "runDelayed(...)");
                o = companion2.folia(runDelayed);
            }
        }
        else {
            final TaskHandle.Companion companion3 = TaskHandle.Companion;
            final BukkitTask runTaskLater = $this$scheduleGlobal.getServer().getScheduler().runTaskLater($this$scheduleGlobal, runnable, delay);
            Intrinsics.checkNotNullExpressionValue(runTaskLater, "runTaskLater(...)");
            o = companion3.bukkit(runTaskLater);
        }
        return (TaskHandle<?>)o;
    }
    
    @NotNull
    public static final TaskHandle<?> schedule(@NotNull final Plugin $this$schedule, @NotNull final Entity entity, final long delay, @NotNull final Runnable runnable) {
        Intrinsics.checkNotNullParameter($this$schedule, "<this>");
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Object bukkit;
        if (ExtensionsKt.folia) {
            final ScheduledTask trySchedule = (delay < 1L) ? entity.getScheduler().run($this$schedule, ExtensionsKt::schedule$lambda$2, (Runnable)null) : entity.getScheduler().runDelayed($this$schedule, ExtensionsKt::schedule$lambda$3, (Runnable)null, delay);
            bukkit = ((trySchedule == null) ? new TaskHandle<ScheduledTask>(null, (Function1<? super ScheduledTask, Unit>)ExtensionsKt$schedule.ExtensionsKt$schedule$1.INSTANCE) : TaskHandle.Companion.folia(trySchedule));
        }
        else {
            final TaskHandle.Companion companion = TaskHandle.Companion;
            final BukkitTask runTaskLater = $this$schedule.getServer().getScheduler().runTaskLater($this$schedule, runnable, delay);
            Intrinsics.checkNotNullExpressionValue(runTaskLater, "runTaskLater(...)");
            bukkit = companion.bukkit(runTaskLater);
        }
        return (TaskHandle<?>)bukkit;
    }
    
    @NotNull
    public static final TaskHandle<?> scheduleAsync(@NotNull final AnnouncerPlus $this$scheduleAsync, final long delay, @NotNull final Runnable runnable) {
        Intrinsics.checkNotNullParameter($this$scheduleAsync, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TaskHandle<ScheduledFuture<?>> taskHandle;
        if (delay < 1L) {
            $this$scheduleAsync.asyncExecutor().execute(runnable);
            taskHandle = TaskHandle.Companion.singleShot();
        }
        else {
            final TaskHandle.Companion companion = TaskHandle.Companion;
            final ScheduledFuture<?> schedule = $this$scheduleAsync.asyncExecutor().schedule(runnable, delay * 50, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(schedule, "schedule(...)");
            taskHandle = companion.java(schedule);
        }
        return taskHandle;
    }
    
    @NotNull
    public static final TaskHandle<?> asyncTimer(@NotNull final AnnouncerPlus $this$asyncTimer, final long delay, final long interval, @NotNull final Runnable runnable) {
        Intrinsics.checkNotNullParameter($this$asyncTimer, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        final TaskHandle.Companion companion = TaskHandle.Companion;
        final ScheduledFuture<?> scheduleAtFixedRate = $this$asyncTimer.asyncExecutor().scheduleAtFixedRate(runnable, delay * 50, interval * 50, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(scheduleAtFixedRate, "scheduleAtFixedRate(...)");
        return companion.java(scheduleAtFixedRate);
    }
    
    public static final void playSounds(@NotNull final Audience $this$playSounds, @NotNull final List<? extends Sound> sounds, final boolean randomize) {
        Intrinsics.checkNotNullParameter($this$playSounds, "<this>");
        Intrinsics.checkNotNullParameter(sounds, "sounds");
        if (sounds.isEmpty()) {
            return;
        }
        if (randomize) {
            $this$playSounds.playSound((Sound)CollectionsKt___CollectionsKt.random((Collection<?>)sounds, (Random)Random.Default));
        }
        else {
            for (final Sound sound : sounds) {
                $this$playSounds.playSound(sound);
            }
        }
    }
    
    public static final int measurePlain(@NotNull final Component $this$measurePlain, @NotNull final ComponentFlattener flattener) {
        Intrinsics.checkNotNullParameter($this$measurePlain, "<this>");
        Intrinsics.checkNotNullParameter(flattener, "flattener");
        final ExtensionsKt$measurePlain$listener.ExtensionsKt$measurePlain$listener$1 listener = new ExtensionsKt$measurePlain$listener.ExtensionsKt$measurePlain$listener$1();
        flattener.flatten($this$measurePlain, (FlattenerListener)listener);
        return listener.getLength();
    }
    
    @NotNull
    public static final Component center(@NotNull final Component $this$center) {
        Intrinsics.checkNotNullParameter($this$center, "<this>");
        return FunctionsKt.ofChildren(Component.text(ChatCentering.spacePrefix($this$center)), $this$center);
    }
    
    @NotNull
    public static final TextColor modifyHSV(@NotNull final TextColor $this$modifyHSV, final float hRatio, final float sRatio, final float vRatio) {
        Intrinsics.checkNotNullParameter($this$modifyHSV, "<this>");
        final HSVLike hsv = $this$modifyHSV.asHSV();
        Intrinsics.checkNotNullExpressionValue(hsv, "asHSV(...)");
        final HSVLike $this$component3 = hsv;
        final float h = component1($this$component3);
        final float s = component2($this$component3);
        final float v = component3($this$component3);
        final TextColor color = TextColor.color(HSVLike.hsvLike(clamp(h * hRatio, 0.0f, 1.0f), clamp(s * sRatio, 0.0f, 1.0f), clamp(v * vRatio, 0.0f, 1.0f)));
        Intrinsics.checkNotNullExpressionValue(color, "color(...)");
        return color;
    }
    
    public static final float clamp(final float $this$clamp, final float min, final float max) {
        return Math.min(max, Math.max($this$clamp, min));
    }
    
    public static final float component1(@NotNull final HSVLike $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        return $this$component1.h();
    }
    
    public static final float component2(@NotNull final HSVLike $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        return $this$component2.s();
    }
    
    public static final float component3(@NotNull final HSVLike $this$component3) {
        Intrinsics.checkNotNullParameter($this$component3, "<this>");
        return $this$component3.v();
    }
    
    private static final void scheduleGlobal$lambda$0(final Runnable $runnable, final ScheduledTask it) {
        Intrinsics.checkNotNullParameter($runnable, "$runnable");
        $runnable.run();
    }
    
    private static final void scheduleGlobal$lambda$1(final Runnable $runnable, final ScheduledTask it) {
        Intrinsics.checkNotNullParameter($runnable, "$runnable");
        $runnable.run();
    }
    
    private static final void schedule$lambda$2(final Runnable $runnable, final ScheduledTask it) {
        Intrinsics.checkNotNullParameter($runnable, "$runnable");
        $runnable.run();
    }
    
    private static final void schedule$lambda$3(final Runnable $runnable, final ScheduledTask it) {
        Intrinsics.checkNotNullParameter($runnable, "$runnable");
        $runnable.run();
    }
    
    static {
        boolean folia2;
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            folia2 = true;
        }
        catch (final Exception ex) {
            folia2 = false;
        }
        folia = folia2;
    }
}
