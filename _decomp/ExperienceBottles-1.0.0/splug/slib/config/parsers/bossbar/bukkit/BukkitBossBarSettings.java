// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.bossbar.bukkit;

import org.bukkit.boss.BarFlag;
import java.util.Set;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;

record BukkitBossBarSettings(BarColor barColor, BarStyle barStyle, Set<BarFlag> barFlags) {}
