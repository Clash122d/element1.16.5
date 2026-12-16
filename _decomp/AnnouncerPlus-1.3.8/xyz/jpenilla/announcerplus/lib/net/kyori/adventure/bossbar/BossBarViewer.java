// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar;

import org.jetbrains.annotations.NotNull;

public interface BossBarViewer
{
    @NotNull
    Iterable<? extends BossBar> activeBossBars();
}
