// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import org.bukkit.Bukkit;
import org.apache.commons.lang.StringUtils;
import org.bukkit.entity.Player;
import java.util.Random;
import net.minelink.ctplus.compat.api.NpcNameGenerator;

public final class NpcNameGeneratorImpl implements NpcNameGenerator
{
    private static final Random random;
    private final CombatTagPlus plugin;
    
    NpcNameGeneratorImpl(final CombatTagPlus plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public String generate(final Player player) {
        if (!this.plugin.getSettings().generateRandomName()) {
            return player.getName();
        }
        String prefix;
        int max;
        String name;
        for (prefix = this.plugin.getSettings().getRandomNamePrefix(), prefix = ((prefix.length() > 12) ? prefix.substring(0, 12) : prefix), max = Integer.valueOf("1" + StringUtils.repeat("0", Math.min(4, 16 - prefix.length() - 1))), name = null; name == null || Bukkit.getPlayerExact(name) != null; name = prefix + NpcNameGeneratorImpl.random.nextInt(max)) {}
        return name;
    }
    
    static {
        random = new Random();
    }
}
