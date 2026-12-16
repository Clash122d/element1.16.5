// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.nms.nms19;

import org.bukkit.block.BlockState;
import org.bukkit.block.Skull;
import org.bukkit.block.Block;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;
import us.ajg0702.leaderboards.nms.legacy.VersionedHeadUtils;

public class HeadUtils19 implements VersionedHeadUtils
{
    @Override
    public ItemStack getHeadItem(final UUID uuid, final String name) {
        final ItemStack stack = new ItemStack(Material.PLAYER_HEAD);
        final ItemMeta itemMeta = stack.getItemMeta();
        if (!(itemMeta instanceof SkullMeta)) {
            throw new IllegalStateException("Head isnt a skull!");
        }
        final SkullMeta meta = (SkullMeta)itemMeta;
        meta.setOwnerProfile(Bukkit.createPlayerProfile(uuid, name));
        stack.setItemMeta((ItemMeta)meta);
        return stack;
    }
    
    @Override
    public void setHeadBlock(final Block block, final UUID uuid, final String name) {
        final BlockState blockState = block.getState();
        if (!(blockState instanceof Skull)) {
            throw new IllegalArgumentException("Block is not a skull!");
        }
        final Skull skull = (Skull)blockState;
        skull.setOwnerProfile(Bukkit.createPlayerProfile(uuid, name));
        skull.update();
    }
}
