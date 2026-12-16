// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.inventory.Inventory;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.inventory.InventoryHolder;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandinvsee extends EssentialsCommand
{
    public Commandinvsee() {
        super("invsee");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final User invUser = this.getPlayer(server, user, args, 0);
        if (user == invUser) {
            user.sendTl("invseeNoSelf", new Object[0]);
            throw new NoChargeException();
        }
        Inventory inv;
        if (args.length > 1 && user.isAuthorized("essentials.invsee.equip")) {
            inv = server.createInventory((InventoryHolder)invUser.getBase(), 9, user.playerTl("equipped", new Object[0]));
            inv.setContents(invUser.getBase().getInventory().getArmorContents());
            if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_9_4_R01)) {
                inv.setItem(4, invUser.getBase().getInventory().getItemInOffHand());
            }
        }
        else {
            inv = (Inventory)invUser.getBase().getInventory();
        }
        user.getBase().closeInventory();
        user.getBase().openInventory(inv);
        user.setInvSee(true);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> suggestions = this.getPlayers(server, user);
            suggestions.remove(user.getName());
            return suggestions;
        }
        return Collections.emptyList();
    }
}
