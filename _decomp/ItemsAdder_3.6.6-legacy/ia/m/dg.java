// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dG extends ei
{
    public final double sd;
    public final int se;
    public final int sf;
    
    public dG(final double sd, final int se, final int sf) {
        this.sd = sd;
        this.se = se;
        this.sf = sf;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        if (Math.random() * 100.0 > this.sd) {
            return ep.gu();
        }
        ((ExperienceOrb)player.getWorld().spawn(player.getEyeLocation(), (Class)ExperienceOrb.class)).setExperience(rL.a(this.se, this.sf));
        return ep.gv();
    }
    
    @Override
    public ep a(final BlockBreakEvent blockBreakEvent, final eL el, final ItemStack itemStack) {
        return this.b(blockBreakEvent.getPlayer(), blockBreakEvent.getBlock());
    }
    
    @Override
    public ep a(final cu cu, final eL el, final ItemStack itemStack) {
        return this.b(cu.getPlayer(), cu.getBlock());
    }
    
    private ep b(final Player player, final Block block) {
        if (block.getType().getHardness() == 0.0f) {
            return ep.gu();
        }
        if (block.getType() == Material.CHEST || block.getType() == Material.TRAPPED_CHEST || block.getType() == Material.ENDER_CHEST) {
            return ep.gu();
        }
        if (Math.random() * 100.0 > this.sd) {
            return ep.gu();
        }
        ((ExperienceOrb)player.getWorld().spawn(block.getLocation(), (Class)ExperienceOrb.class)).setExperience(rL.a(this.se, this.sf));
        return ep.gv();
    }
}
