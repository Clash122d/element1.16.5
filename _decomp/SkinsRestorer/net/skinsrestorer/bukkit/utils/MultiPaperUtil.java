// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import net.skinsrestorer.shadow.multilib.MultiLib;
import org.bukkit.entity.Player;
import java.util.Collection;

public class MultiPaperUtil
{
    public static Collection<? extends Player> getOnlinePlayers() {
        return MultiLib.getAllOnlinePlayers();
    }
}
