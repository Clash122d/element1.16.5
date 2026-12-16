// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import java.util.HashMap;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.EventHandler;
import it.emmerrei.mycommand.utilities.MerchantShop;
import it.emmerrei.mycommand.utilities.IconMenuEffects;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.ArrayList;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class InventoryListener implements Listener
{
    static Main plugin;
    static Logger log;
    public static ArrayList<String> blockSwap;
    
    static {
        InventoryListener.log = Logger.getLogger("Minecraft");
        InventoryListener.blockSwap = new ArrayList<String>();
    }
    
    public InventoryListener(final Main plugin) {
        InventoryListener.plugin = plugin;
    }
    
    @EventHandler
    public void invClose(final InventoryCloseEvent event) {
        final String player_name = event.getPlayer().getName();
        if (IconMenuEffects.tasks_id_dynEffects.containsKey(player_name)) {
            Main.instance.getServer().getScheduler().cancelTask((int)IconMenuEffects.tasks_id_dynEffects.get(player_name));
            IconMenuEffects.tasks_id_dynEffects.remove(player_name);
        }
        if (!MerchantShop.menu_content_and_commands.isEmpty() && MerchantShop.menu_content_and_commands.containsKey(event.getPlayer().getName())) {
            MerchantShop.menu_content_and_commands.remove(event.getPlayer().getName());
        }
    }
    
    @EventHandler
    public void onVillagerTrade(final InventoryClickEvent event) {
        if (event.getAction() == InventoryAction.NOTHING) {
            return;
        }
        if (event.getInventory().getType() != InventoryType.MERCHANT) {
            return;
        }
        if (event.getSlotType() != InventoryType.SlotType.RESULT) {
            return;
        }
        if (MerchantShop.menu_content_and_commands.containsKey(event.getWhoClicked().getName())) {
            for (final ItemStack im : MerchantShop.menu_content_and_commands.get(event.getWhoClicked().getName()).keySet()) {
                if (event.getCurrentItem().equals((Object)im)) {
                    final Player p = (Player)event.getWhoClicked();
                    final ArrayList<String> commands = new ArrayList<String>();
                    String[] split;
                    for (int length = (split = ((String)MerchantShop.menu_content_and_commands.get(event.getWhoClicked().getName()).get(im)).split(";")).length, i = 0; i < length; ++i) {
                        final String cmd = split[i];
                        commands.add(cmd);
                    }
                    EventCommandExecuter.Execute(p, commands, ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.OTHER);
                }
            }
        }
    }
}
