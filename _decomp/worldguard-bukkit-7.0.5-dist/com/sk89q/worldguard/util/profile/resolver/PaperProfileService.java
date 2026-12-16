// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.resolver;

import javax.annotation.Nullable;
import com.destroystokyo.paper.profile.PlayerProfile;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.util.profile.Profile;
import com.sk89q.worldguard.bukkit.paperlib.PaperLib;

public final class PaperProfileService extends SingleRequestService
{
    private static final PaperProfileService INSTANCE;
    
    private PaperProfileService() {
        if (!PaperLib.isPaper()) {
            throw new IllegalStateException("Attempt to access PaperProfileService on non-Paper server.");
        }
    }
    
    @Override
    public int getIdealRequestLimit() {
        return Integer.MAX_VALUE;
    }
    
    @Nullable
    @Override
    public Profile findByName(final String name) {
        final PlayerProfile profile = Bukkit.createProfile(name);
        if (profile.completeFromCache()) {
            return new Profile(profile.getId(), profile.getName());
        }
        return null;
    }
    
    public static PaperProfileService getInstance() {
        return PaperProfileService.INSTANCE;
    }
    
    static {
        INSTANCE = new PaperProfileService();
    }
}
