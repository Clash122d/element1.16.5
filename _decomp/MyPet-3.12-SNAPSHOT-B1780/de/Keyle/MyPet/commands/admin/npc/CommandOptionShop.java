// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin.npc;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.citizensnpcs.api.npc.NPC;
import de.Keyle.MyPet.api.util.service.types.ShopService;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.hooks.citizens.ShopTrait;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionShop implements CommandOptionTabCompleter
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length < 1) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] Please enter a shopname!");
            return false;
        }
        final NPC selectedNPC = CitizensAPI.getDefaultNPCSelector().getSelected(sender);
        if (selectedNPC == null) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] No NPC seleced!");
            return true;
        }
        if (!selectedNPC.hasTrait((Class)ShopTrait.class)) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] This NPC doesn't has the " + ChatColor.GOLD + "mypet-shop" + ChatColor.RESET + " trait!");
            return true;
        }
        final String shop = args[0];
        final List<ShopService> shopServiceList = MyPetApi.getServiceManager().getServices((Class<? extends ShopService>)ShopService.class);
        if (shopServiceList.size() > 0) {
            boolean shopFound = false;
            for (final ShopService shopService : shopServiceList) {
                if (shopService.getShopNames().contains(shop)) {
                    shopFound = true;
                    break;
                }
            }
            if (!shopFound) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] No shop with this name found: " + shop);
                return true;
            }
        }
        final ShopTrait trait = (ShopTrait)selectedNPC.getTrait((Class)ShopTrait.class);
        trait.setShop(shop);
        sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] Shop trait updated.");
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 3) {
            final List<ShopService> shopServiceList = MyPetApi.getServiceManager().getServices((Class<? extends ShopService>)ShopService.class);
            if (shopServiceList.size() > 0) {
                return new ArrayList<String>(shopServiceList.get(0).getShopNames());
            }
        }
        return Collections.emptyList();
    }
}
