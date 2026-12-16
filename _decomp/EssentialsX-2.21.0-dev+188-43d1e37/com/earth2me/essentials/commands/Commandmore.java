// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.Locale;
import net.ess3.api.TranslatableException;
import org.bukkit.Material;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandmore extends EssentialsCommand
{
    public Commandmore() {
        super("more");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final ItemStack stack = user.getItemInHand();
        if (stack == null || stack.getType() == Material.AIR) {
            throw new TranslatableException("cantSpawnItem", new Object[] { "Air" });
        }
        final boolean canOversized = user.isAuthorized("essentials.oversizedstacks");
        if (stack.getAmount() >= (canOversized ? this.ess.getSettings().getOversizedStackSize() : stack.getMaxStackSize())) {
            throw new TranslatableException("fullStack", new Object[0]);
        }
        final String itemname = stack.getType().toString().toLowerCase(Locale.ENGLISH).replace("_", "");
        if (!user.canSpawnItem(stack.getType())) {
            throw new TranslatableException("cantSpawnItem", new Object[] { itemname });
        }
        int newStackSize = stack.getAmount();
        if (args.length >= 1) {
            if (!NumberUtil.isPositiveInt(args[0])) {
                throw new TranslatableException("nonZeroPosNumber", new Object[0]);
            }
            newStackSize += Integer.parseInt(args[0]);
            if (newStackSize > (canOversized ? this.ess.getSettings().getOversizedStackSize() : stack.getMaxStackSize())) {
                user.sendTl(canOversized ? "fullStackDefaultOversize" : "fullStackDefault", canOversized ? this.ess.getSettings().getOversizedStackSize() : stack.getMaxStackSize());
                newStackSize = (canOversized ? this.ess.getSettings().getOversizedStackSize() : stack.getMaxStackSize());
            }
        }
        else if (canOversized) {
            newStackSize = this.ess.getSettings().getOversizedStackSize();
        }
        else {
            newStackSize = stack.getMaxStackSize();
        }
        stack.setAmount(newStackSize);
        user.getBase().updateInventory();
    }
}
