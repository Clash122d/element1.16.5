// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import a4.papers.chatfilter.chatfilter.shared.Types;
import a4.papers.chatfilter.chatfilter.shared.Result;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.HumanEntity;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.ChatColor;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventException;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class AnvilListener implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public AnvilListener(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onInventoryClick((InventoryClickEvent)event);
    }
    
    public void onInventoryClick(final InventoryClickEvent event) {
        if (event.getWhoClicked().hasPermission("chatfilter.bypass") || event.getWhoClicked().hasPermission("chatfilter.bypass.anvil")) {
            return;
        }
        if (!event.isCancelled()) {
            final HumanEntity ent = event.getWhoClicked();
            if (ent instanceof Player) {
                final Player p = (Player)ent;
                final Inventory inv = event.getInventory();
                if (inv instanceof AnvilInventory) {
                    final InventoryView view = event.getView();
                    final int rawSlot = event.getRawSlot();
                    if (rawSlot == view.convertSlot(rawSlot) && rawSlot == 2) {
                        final ItemStack item = event.getCurrentItem();
                        if (item != null) {
                            final ItemMeta meta = item.getItemMeta();
                            if (meta != null && meta.hasDisplayName()) {
                                String displayName = ChatColor.stripColor(meta.getDisplayName());
                                String prefix = "";
                                String warnPlayerMessage = "";
                                final Result result = this.chatFilter.getChatFilters().validResult(displayName, p);
                                if (result.getResult()) {
                                    final Types type = result.getType();
                                    final String[] stringArray = result.getStringArray();
                                    final FilterWrapper filterWrapper = result.getFilterWrapper();
                                    this.chatFilter.commandHandler.runCommand(p, stringArray, filterWrapper);
                                    event.setCancelled(true);
                                    switch (type) {
                                        case SWEAR: {
                                            prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixAnvilSwear.s).replace("%player%", p.getName());
                                            warnPlayerMessage = this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.warnSwearMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray)));
                                            break;
                                        }
                                        case IP_DNS: {
                                            prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixAnvilIP.s).replace("%player%", p.getName());
                                            warnPlayerMessage = this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.warnIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray)));
                                            break;
                                        }
                                        case IP_SWEAR: {
                                            prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixAnvilIPandSwear.s).replace("%player%", p.getName());
                                            warnPlayerMessage = this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.warnSwearAndIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray)));
                                            break;
                                        }
                                        case FONT: {
                                            prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixAnvilFont.s).replace("%player%", p.getName());
                                            warnPlayerMessage = this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.warnFontMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray)));
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("Unexpected value: " + type);
                                        }
                                    }
                                    if (filterWrapper.getWarnPlayer()) {
                                        p.sendMessage(this.chatFilter.colour(warnPlayerMessage));
                                    }
                                    if (filterWrapper.getLogToConsole()) {
                                        this.chatFilter.sendConsole(type, displayName, p, filterWrapper.getRegex(), "Anvil");
                                    }
                                    if (filterWrapper.getSendStaff()) {
                                        for (final String oneWord : this.chatFilter.getChatFilters().validResult(displayName, p).getStringArray()) {
                                            displayName = displayName.replace(oneWord, this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord)));
                                        }
                                        this.chatFilter.sendStaffMessage(this.chatFilter.colour(prefix + displayName));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
