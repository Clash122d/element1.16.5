// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import a4.papers.chatfilter.chatfilter.shared.Types;
import a4.papers.chatfilter.chatfilter.shared.Result;
import org.bukkit.entity.Player;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.ChatColor;
import org.bukkit.event.EventException;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class SignListener implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public SignListener(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onSignEvent((SignChangeEvent)event);
    }
    
    public void onSignEvent(final SignChangeEvent event) {
        final Player p = event.getPlayer();
        if (p.hasPermission("chatfilter.bypass") || p.hasPermission("chatfilter.bypass.sign")) {
            return;
        }
        boolean broken = false;
        String prefix = "";
        String warnPlayerMessage = "";
        String line0Sign = event.getLine(0);
        String line1Sign = event.getLine(1);
        String line2Sign = event.getLine(2);
        String line3Sign = event.getLine(3);
        String line0 = ChatColor.stripColor(event.getLine(0).toLowerCase());
        String line2 = ChatColor.stripColor(event.getLine(1).toLowerCase());
        String line3 = ChatColor.stripColor(event.getLine(2).toLowerCase());
        String line4 = ChatColor.stripColor(event.getLine(3).toLowerCase());
        final String lines = line0 + " " + line2 + " " + line3 + " " + line4;
        final Result result = this.chatFilter.getChatFilters().validResult(lines, p);
        if (result.getResult()) {
            final Types type = result.getType();
            final String[] stringArray = result.getStringArray();
            final FilterWrapper filterWrapper = result.getFilterWrapper();
            this.chatFilter.commandHandler.runCommand(p, stringArray, filterWrapper);
            switch (type) {
                case SWEAR: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixSignSwear.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                    break;
                }
                case IP_DNS: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixSignIP.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                    break;
                }
                case IP_SWEAR: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixSignIPandSwear.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearAndIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                    break;
                }
                case FONT: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixSignFont.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnFontMessage.s);
                    break;
                }
                default: {
                    throw new IllegalStateException("Unexpected value: " + type);
                }
            }
            if (filterWrapper.getCancelChat()) {
                event.getBlock().breakNaturally();
                broken = true;
            }
            if (filterWrapper.getLogToConsole()) {
                this.chatFilter.sendConsole(type, lines, p, filterWrapper.getRegex(), "Sign");
            }
            if (filterWrapper.getWarnPlayer()) {
                p.sendMessage(this.chatFilter.colour(warnPlayerMessage));
            }
            if (filterWrapper.getSendStaff()) {
                this.chatFilter.sendStaffMessage(this.chatFilter.colour(prefix));
            }
            if (!event.getLine(0).isEmpty()) {
                for (final String oneWord : stringArray) {
                    line0 = line0.replace(oneWord.replace(" ", ""), this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord)));
                    line0Sign = line0Sign.replace(oneWord, filterWrapper.getReplace());
                }
                if (!broken && filterWrapper.getCancelChatReplace()) {
                    event.setLine(0, line0Sign);
                }
                if (filterWrapper.getSendStaff()) {
                    this.chatFilter.sendStaffMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.signLine1.s)) + line0);
                }
            }
            if (!event.getLine(1).isEmpty()) {
                for (final String oneWord : stringArray) {
                    line2 = line2.replace(oneWord.replace(" ", ""), this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord)));
                    line1Sign = line1Sign.replace(oneWord, filterWrapper.getReplace());
                }
                if (!broken && filterWrapper.getCancelChatReplace()) {
                    event.setLine(1, line1Sign);
                }
                if (filterWrapper.getSendStaff()) {
                    this.chatFilter.sendStaffMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.signLine2.s)) + line2);
                }
            }
            if (!event.getLine(2).isEmpty()) {
                for (final String oneWord : stringArray) {
                    line3 = line3.replace(oneWord.replace(" ", ""), this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord)));
                    line2Sign = line2Sign.replace(oneWord, filterWrapper.getReplace());
                }
                if (!broken && filterWrapper.getCancelChatReplace()) {
                    event.setLine(2, line2Sign);
                }
                if (filterWrapper.getSendStaff()) {
                    this.chatFilter.sendStaffMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.signLine3.s)) + line3);
                }
            }
            if (!event.getLine(3).isEmpty()) {
                for (final String oneWord : stringArray) {
                    line4 = line4.replace(oneWord.replace(" ", ""), this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord)));
                    line3Sign = line3Sign.replace(oneWord, filterWrapper.getReplace());
                }
                if (!broken && filterWrapper.getCancelChatReplace()) {
                    event.setLine(3, line3Sign);
                }
                if (filterWrapper.getSendStaff()) {
                    this.chatFilter.sendStaffMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.signLine4.s)) + line4);
                }
            }
        }
    }
}
