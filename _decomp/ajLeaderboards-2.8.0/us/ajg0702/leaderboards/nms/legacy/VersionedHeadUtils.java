// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.nms.legacy;

import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;

public interface VersionedHeadUtils
{
    ItemStack getHeadItem(final UUID p0, final String p1);
    
    void setHeadBlock(final Block p0, final UUID p1, final String p2);
}
