// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.bossbar.paper;

import java.util.Set;
import net.kyori.adventure.bossbar.BossBar;

record PaperBossBarSettings(BossBar.Color color, BossBar.Overlay overlay, Set<BossBar.Flag> flags) {}
