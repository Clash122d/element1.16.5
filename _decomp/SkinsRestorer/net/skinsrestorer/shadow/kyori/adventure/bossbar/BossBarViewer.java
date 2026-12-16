// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.bossbar;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface BossBarViewer
{
    @NotNull
    Iterable<? extends BossBar> activeBossBars();
}
