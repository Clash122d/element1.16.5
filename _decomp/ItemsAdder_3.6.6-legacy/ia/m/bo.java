// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class bO extends bS
{
    public static final String nB = "sapling";
    private gH nC;
    
    public bO(final eL el, final gH nc) {
        super(el);
        this.nC = nc;
    }
    
    public gH ey() {
        return this.nC;
    }
    
    public void a(final ItemStack itemStack, final Player player, final Block block) {
        if (this.nC == null) {
            return;
        }
        if (!rs.b(block, player)) {
            return;
        }
        if (jr.aM(block)) {
            block.setType(Material.AIR, false);
        }
        if (this.nC.k(block, false)) {
            rm.av(itemStack);
        }
    }
}
