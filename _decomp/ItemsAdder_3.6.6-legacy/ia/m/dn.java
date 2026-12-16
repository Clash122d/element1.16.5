// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.Material;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dN extends ei
{
    public final int st;
    
    public dN(final int st) {
        this.st = st;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        itemStack.setAmount(itemStack.getAmount() + this.st);
        player.updateInventory();
        return ep.gv();
    }
    
    @Override
    public ep a(final ProjectileLaunchEvent projectileLaunchEvent, final eL el, final ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR || itemStack.getAmount() <= 0) {
            return ep.gu();
        }
        if (MinecraftVersion.getVersion().getVersionId() < MinecraftVersion.MC1_16_R1.getVersionId()) {
            final Player player = (Player)projectileLaunchEvent.getEntity().getShooter();
            itemStack.setAmount(itemStack.getAmount() + this.st);
            player.updateInventory();
            return ep.gv();
        }
        return ep.gu();
    }
}
