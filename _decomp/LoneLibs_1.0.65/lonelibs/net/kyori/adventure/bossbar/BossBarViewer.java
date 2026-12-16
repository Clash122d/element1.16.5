// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.bossbar;

import lonelibs.org.jetbrains.annotations.NotNull;

public interface BossBarViewer
{
    @NotNull
    Iterable<? extends BossBar> activeBossBars();
}
