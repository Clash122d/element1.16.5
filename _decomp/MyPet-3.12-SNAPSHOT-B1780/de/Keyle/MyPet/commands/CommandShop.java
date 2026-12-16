// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import de.Keyle.MyPet.api.skill.skilltree.SkilltreeIcon;
import de.Keyle.MyPet.util.shop.PetShop;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import org.bukkit.entity.HumanEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import de.Keyle.MyPet.api.gui.IconMenu;
import org.bukkit.plugin.Plugin;
import java.util.Optional;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.HashMap;
import de.Keyle.MyPet.util.shop.ShopManager;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.ConsoleCommandSender;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandShop implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
            sender.sendMessage(Translation.getString("Message.No.Economy", sender));
            return true;
        }
        Player player = null;
        if (sender instanceof ConsoleCommandSender && args.length < 2) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        if (sender instanceof Player && WorldGroup.getGroupByWorld(((Player)sender).getWorld()).isDisabled()) {
            sender.sendMessage(Translation.getString("Message.No.AllowedHere", sender));
            return true;
        }
        if (args.length > 1 && (!(sender instanceof Player) || Permissions.has((Player)sender, "MyPet.admin"))) {
            player = Bukkit.getPlayer(args[1]);
            if (player == null || !player.isOnline()) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", sender));
                return true;
            }
        }
        if (player == null) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("You can't use this command from server console!");
                return true;
            }
            player = (Player)sender;
        }
        final Optional<ShopManager> shopManager = MyPetApi.getServiceManager().getService((Class<? extends ShopManager>)ShopManager.class);
        if (shopManager.isPresent()) {
            if (args.length > 0) {
                final String shop = args[0];
                if (Permissions.has(player, "MyPet.shop.access." + shop) || Permissions.has(player, "MyPet.admin")) {
                    shopManager.get().open(shop, player);
                }
                else {
                    player.sendMessage(Translation.getString("Message.No.Allowed", player));
                }
            }
            else {
                final String shop = shopManager.get().getDefaultShopName();
                if (shop != null) {
                    if (Permissions.has(player, "MyPet.shop.access." + shop) || Permissions.has(player, "MyPet.admin")) {
                        shopManager.get().open(player);
                        return true;
                    }
                }
                else {
                    final List<String> availableShops = this.getAvailablePetShops(player);
                    if (availableShops != null && availableShops.size() > 0) {
                        final Player finalPlayer = player;
                        final Map<Integer, String> shops = new HashMap<Integer, String>();
                        final IconMenu menu = new IconMenu(Translation.getString("Message.Shop.Available", player), event -> {
                            final String shopname2 = shops.get(event.getPosition());
                            if (shopname2 != null) {
                                final String finalShopname = shopname2;
                                new BukkitRunnable() {
                                    final /* synthetic */ Optional val$shopManager;
                                    final /* synthetic */ String val$finalShopname;
                                    final /* synthetic */ Player val$finalPlayer;
                                    
                                    public void run() {
                                        this.val$shopManager.get().open(this.val$finalShopname, this.val$finalPlayer);
                                    }
                                }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
                                event.setWillClose(true);
                                event.setWillDestroy(true);
                            }
                            return;
                        }, (Plugin)MyPetApi.getPlugin());
                        final ItemDatabase itemDatabase = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
                        for (final String shopname : availableShops) {
                            final PetShop s = shopManager.get().getShop(shopname);
                            final IconMenuItem icon = new IconMenuItem();
                            icon.setTitle(ChatColor.RESET + Colorizer.setColors(s.getDisplayName()));
                            final SkilltreeIcon si = s.getIcon();
                            MaterialHolder material = itemDatabase.getByID(si.getMaterial());
                            if (material == null) {
                                material = itemDatabase.getByID("chest");
                            }
                            icon.setMaterial(material.getMaterial()).setGlowing(si.isGlowing());
                            if (material.isLegacy()) {
                                icon.setData(material.getLegacyId().getData());
                            }
                            if (Util.isBetween(0, 53, s.getPosition())) {
                                menu.setOption(s.getPosition(), icon);
                                shops.put(s.getPosition(), s.getName());
                            }
                            else {
                                shops.put(menu.addOption(icon), s.getName());
                            }
                        }
                        menu.open((HumanEntity)player);
                        return true;
                    }
                }
                player.sendMessage(Translation.getString("Message.No.Allowed", player));
            }
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        final Optional<ShopManager> shopManager = MyPetApi.getServiceManager().getService((Class<? extends ShopManager>)ShopManager.class);
        if (shopManager.isPresent()) {
            if (sender instanceof Player) {
                final Player player = (Player)sender;
                if (strings.length == 1) {
                    return this.filterTabCompletionResults(this.getAvailablePetShops(player), strings[0]);
                }
                if (strings.length == 2 && Permissions.has(player, "MyPet.admin")) {
                    return null;
                }
            }
            else {
                if (strings.length == 1) {
                    return this.filterTabCompletionResults(shopManager.get().getShopNames(), strings[0]);
                }
                if (strings.length == 2) {
                    return null;
                }
            }
        }
        return Collections.emptyList();
    }
    
    public List<String> getAvailablePetShops(final Player player) {
        final Optional<ShopManager> shopManager = MyPetApi.getServiceManager().getService((Class<? extends ShopManager>)ShopManager.class);
        if (!shopManager.isPresent()) {
            return null;
        }
        if (Permissions.has(player, "MyPet.admin")) {
            return new ArrayList<String>(shopManager.get().getShopNames());
        }
        final List<String> shops = new ArrayList<String>();
        for (final String shop : shopManager.get().getShopNames()) {
            if (Permissions.has(player, "MyPet.shop.access." + shop)) {
                shops.add(shop);
            }
        }
        return shops;
    }
}
