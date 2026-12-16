// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import a4.papers.chatfilter.chatfilter.shared.Result;
import java.util.Iterator;
import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Material;
import java.util.Collection;
import java.util.Arrays;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import a4.papers.chatfilter.chatfilter.shared.Types;
import java.util.ArrayList;
import org.bukkit.event.EventException;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class BooksListener implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public BooksListener(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onBookEvent((PlayerEditBookEvent)event);
    }
    
    public void onBookEvent(final PlayerEditBookEvent event) {
        final Player p = event.getPlayer();
        if (event.getPlayer().hasPermission("chatfilter.bypass") || event.getPlayer().hasPermission("chatfilter.bypass.book")) {
            return;
        }
        final List<String> catchMatch = new ArrayList<String>();
        final List<String> bookPageMatch = new ArrayList<String>();
        final List<String> bookPagesList = event.getNewBookMeta().getPages();
        String prefix = "Error";
        String warnPlayerMessage = "Error";
        FilterWrapper filterWrapper = null;
        Types type = Types.NOTYPE;
        boolean resulted = false;
        int nom = 0;
        for (final String pageFilter : bookPagesList) {
            final Result result = this.chatFilter.getChatFilters().validResult(pageFilter, p);
            type = result.getType();
            final String[] stringArray = result.getStringArray();
            filterWrapper = result.getFilterWrapper();
            this.chatFilter.commandHandler.runCommand(p, stringArray, filterWrapper);
            nom = bookPagesList.indexOf(pageFilter) + 1;
            if (result.getResult()) {
                resulted = true;
                switch (type) {
                    case SWEAR: {
                        bookPageMatch.add(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.bookPage.s)).replace("%num%", nom + "") + pageFilter);
                        warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                        prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixBookSwear.s).replace("%player%", p.getName());
                        break;
                    }
                    case IP_DNS: {
                        bookPageMatch.add(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.bookPage.s)).replace("%num%", nom + "") + pageFilter);
                        warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                        prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixBookIP.s).replace("%player%", p.getName());
                        break;
                    }
                    case IP_SWEAR: {
                        bookPageMatch.add(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.bookPage.s)).replace("%num%", nom + "") + pageFilter);
                        warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearAndIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                        prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixBookIPandSwear.s).replace("%player%", p.getName());
                        break;
                    }
                    case FONT: {
                        bookPageMatch.add(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.bookPage.s)).replace("%num%", nom + "") + pageFilter);
                        warnPlayerMessage = this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.warnFontMessage.s));
                        prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixBookFont.s).replace("%player%", p.getName());
                        break;
                    }
                    default: {
                        throw new IllegalStateException("Unexpected value: " + type);
                    }
                }
                catchMatch.addAll(Arrays.asList(stringArray));
            }
        }
        if (resulted) {
            if (event.getPlayer().getInventory().getItemInMainHand().getType().equals((Object)Material.WRITABLE_BOOK)) {
                event.getPlayer().getInventory().getItemInMainHand().setAmount(event.getPlayer().getInventory().getItemInMainHand().getAmount() - 1);
                new BukkitRunnable() {
                    public void run() {
                        event.getPlayer().getInventory().setItemInMainHand(new ItemStack(Material.WRITABLE_BOOK, 1));
                    }
                }.runTaskLater((Plugin)this.chatFilter, 1L);
            }
            if (filterWrapper.getLogToConsole()) {
                this.chatFilter.sendConsole(type, bookPagesList.get(nom - 1), p, filterWrapper.getRegex(), "Book");
            }
            if (filterWrapper.getWarnPlayer()) {
                p.sendMessage(this.chatFilter.colour(warnPlayerMessage));
            }
            if (filterWrapper.getSendStaff()) {
                this.chatFilter.sendStaffMessage(this.chatFilter.colour(prefix));
                for (String page : bookPageMatch) {
                    for (final String oneWord : catchMatch) {
                        page = page.replace(oneWord, this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord)));
                    }
                    this.chatFilter.sendStaffMessage(page);
                }
            }
            bookPageMatch.clear();
            catchMatch.clear();
        }
    }
}
