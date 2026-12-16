// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import javax.annotation.Nullable;
import java.io.IOException;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.util.profile.Profile;

public class BukkitPlayerService extends SingleRequestService
{
    private static final BukkitPlayerService INSTANCE;
    
    private BukkitPlayerService() {
    }
    
    @Override
    public int getIdealRequestLimit() {
        return Integer.MAX_VALUE;
    }
    
    @Nullable
    @Override
    public Profile findByName(final String name) throws IOException, InterruptedException {
        final Player player = Bukkit.getServer().getPlayerExact(name);
        if (player != null) {
            return new Profile(player.getUniqueId(), player.getName());
        }
        return null;
    }
    
    public static BukkitPlayerService getInstance() {
        return BukkitPlayerService.INSTANCE;
    }
    
    static {
        INSTANCE = new BukkitPlayerService();
    }
}
