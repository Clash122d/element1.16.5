// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.boost;

import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.by1337.blib.configuration.YamlContext;
import java.util.List;

public class BoostManager
{
    private final List<Boost> boosts;
    
    public BoostManager(final YamlContext context) {
        this.boosts = context.getList("boosts", (Class)Boost.class);
    }
    
    public User userUpdate(@NotNull final User user) {
        final Player player = Bukkit.getPlayer(user.getUuid());
        if (player == null) {
            return user;
        }
        int slots = 0;
        long sellTime = 0L;
        for (final Boost boost : this.boosts) {
            if (player.hasPermission(boost.getPermission())) {
                slots += boost.getExternalSlots();
                sellTime += boost.getExternalSellTime();
            }
        }
        user.setExternalSlots(slots);
        user.setExternalSellTime(sellTime);
        return user;
    }
}
