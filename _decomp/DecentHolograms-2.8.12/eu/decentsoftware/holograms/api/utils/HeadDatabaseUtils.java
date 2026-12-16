// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils;

import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;
import me.arcaniax.hdb.api.HeadDatabaseAPI;

public final class HeadDatabaseUtils
{
    public static final HeadDatabaseAPI API;
    
    @Nullable
    public static ItemStack getHeadItemStackById(final String id) {
        return HeadDatabaseUtils.API.getItemHead(id);
    }
    
    @Generated
    private HeadDatabaseUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        API = new HeadDatabaseAPI();
    }
}
