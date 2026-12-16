// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.bossbar;

import net.william278.husksync.libraries.annotations.NotNull;

public interface BossBarViewer
{
    @NotNull
    Iterable<? extends BossBar> activeBossBars();
}
