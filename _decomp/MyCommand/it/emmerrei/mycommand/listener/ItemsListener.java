// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import it.emmerrei.mycommand.utilities.PlayerOptionsFeatures;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.ItemMeta;
import it.emmerrei.mycommand.itemset.ItemSetClass;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.itemset.LoadItems;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class ItemsListener implements Listener
{
    static Main plugin;
    static Logger log;
    
    static {
        ItemsListener.log = Logger.getLogger("Minecraft");
    }
    
    public ItemsListener(final Main plugin) {
        ItemsListener.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (!Main.ITEMSET_ENABLED) {
            return;
        }
        final Player player = event.getPlayer();
        if (!ItemsListener.plugin.checkPermissions(player, "mycommand.item.use")) {
            return;
        }
        if (!Main.FIX_FOR_VERY_OLDS_VERSION && event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        if ((event.getAction() == Action.RIGHT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK) && player.getInventory().getItemInMainHand() != null && LoadItems.CheckIfContainsThisMaterial(player.getInventory().getItemInMainHand().getType())) {
            final ItemSetClass ItemsetItem = LoadItems.ReturnItemSetClassByItem(player.getInventory().getItemInMainHand().getType());
            if (ItemsetItem.getName() != null) {
                if (player.getInventory().getItemInMainHand().getItemMeta().getDisplayName() == null) {
                    return;
                }
                final ItemMeta meta = player.getInventory().getItemInMainHand().getItemMeta();
                if (!meta.getDisplayName().equalsIgnoreCase(ItemsetItem.getName())) {
                    return;
                }
            }
            if (event.getAction() == Action.RIGHT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_AIR) {
                if (ItemsetItem.geton_RightClick() == null) {
                    if (LoadItems.Empty_Message) {
                        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.ITEM_NOSET);
                        event.setCancelled(true);
                    }
                    return;
                }
                if (ItemsetItem.geton_RightClick().contains("$targetentity")) {
                    event.setCancelled(true);
                    return;
                }
                final String s = ItemsetItem.geton_RightClick();
                Execute(player, s);
                event.setCancelled(true);
            }
            else if (event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.LEFT_CLICK_AIR) {
                if (ItemsetItem.geton_LeftClick() == null) {
                    if (LoadItems.Empty_Message) {
                        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.ITEM_NOSET);
                        event.setCancelled(true);
                    }
                    return;
                }
                if (ItemsetItem.geton_LeftClick().contains("$targetentity")) {
                    event.setCancelled(true);
                    return;
                }
                final String s = ItemsetItem.geton_LeftClick();
                Execute(player, s);
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
        if (event.isCancelled() || !Main.ITEMSET_ENABLED) {
            return;
        }
        if (event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        final Player player = event.getPlayer();
        if (player.getInventory().getItemInMainHand() == null || !LoadItems.CheckIfContainsThisMaterial(player.getInventory().getItemInMainHand().getType())) {
            return;
        }
        if (!ItemsListener.plugin.checkPermissions(player, "mycommand.item.use")) {
            return;
        }
        final ItemSetClass ItemsetItem = LoadItems.ReturnItemSetClassByItem(player.getInventory().getItemInMainHand().getType());
        if (ItemsetItem.geton_RightClick() == null) {
            return;
        }
        if (!ItemsetItem.geton_RightClick().contains("$targetentity")) {
            return;
        }
        if (ItemsetItem.geton_RightClick() == null) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.ITEM_NOSET);
            event.setCancelled(true);
            return;
        }
        if (event.getRightClicked() instanceof Player) {
            final String targetname = ((Player)event.getRightClicked()).getName();
            final String comandoitemtp = ItemsetItem.geton_RightClick().replace("$targetentity", targetname);
            Execute(player, comandoitemtp);
            event.setCancelled(true);
        }
        else if (event.getRightClicked() instanceof Entity) {
            final Entity e = event.getRightClicked();
            final String name = e.getType().toString();
            final String comandoitemtp2 = ItemsetItem.geton_RightClick().replace("$targetentity", name);
            Execute(player, comandoitemtp2);
            event.setCancelled(true);
        }
    }
    
    public static void Execute(final Player player, String Command) {
        Command = ReplaceVariables.Replace(player, Command, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
        final String[] SplitedCommands = Command.split(";");
        String[] array;
        for (int length = (array = SplitedCommands).length, i = 0; i < length; ++i) {
            final String s = array[i];
            if (s.startsWith("%PlayerOptions%")) {
                final String Value = s.replace("%PlayerOptions%", "");
                PlayerOptionsFeatures.Edit(player, Value);
            }
            else {
                player.chat(s);
            }
        }
    }
}
