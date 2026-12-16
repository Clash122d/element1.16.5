// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.SoundCategory;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dW extends ei
{
    public final eL sK;
    
    public dW(final eL sk) {
        this.sK = sk;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        final ItemStack clone = player.getInventory().getItemInOffHand().clone();
        player.getInventory().setItemInOffHand((ItemStack)this.sK);
        rJ.b(Sound.ITEM_TOTEM_USE, player, SoundCategory.PLAYERS, 20L, () -> mW.bj(player2));
        player.getInventory().setItemInOffHand(clone);
        return ep.gv();
    }
}
