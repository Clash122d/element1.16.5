// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import a4.papers.chatfilter.chatfilter.shared.Types;
import a4.papers.chatfilter.chatfilter.shared.Result;
import org.bukkit.entity.Player;
import a4.papers.chatfilter.chatfilter.shared.LowerCaseReplace;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.ChatColor;
import org.bukkit.event.EventException;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class SwearChatListener implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public SwearChatListener(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onPlayerSwear((AsyncPlayerChatEvent)event);
    }
    
    public void onPlayerSwear(final AsyncPlayerChatEvent event) {
        final Player p = event.getPlayer();
        String chatMessage = ChatColor.stripColor(event.getMessage()).toLowerCase();
        String prefix = "";
        String warnPlayerMessage = "";
        if (p.hasPermission("chatfilter.bypass") || p.hasPermission("chatfilter.bypass.chat")) {
            return;
        }
        if (event.isCancelled()) {
            return;
        }
        if (this.chatFilter.chatPause) {
            return;
        }
        final Result result = this.chatFilter.getChatFilters().validResult(chatMessage, p);
        if (result.getResult()) {
            final Types type = result.getType();
            final String[] stringArray = result.getStringArray();
            final FilterWrapper filterWrapper = result.getFilterWrapper();
            this.chatFilter.commandHandler.runCommand(p, stringArray, filterWrapper);
            switch (type) {
                case SWEAR: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixChatSwear.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                    break;
                }
                case IP_DNS: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixChatIP.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                    break;
                }
                case IP_SWEAR: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixChatIPandSwear.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearAndIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                    break;
                }
                case FONT: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixChatFont.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnFontMessage.s);
                    break;
                }
                case URL: {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixChatIP.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnURLMessage.s);
                    break;
                }
                default: {
                    throw new IllegalStateException("Unexpected value: " + type);
                }
            }
            if (filterWrapper.getLogToConsole()) {
                this.chatFilter.sendConsole(type, chatMessage, p, filterWrapper.getRegex(), "Chat");
            }
            if (filterWrapper.getWarnPlayer()) {
                p.sendMessage(this.chatFilter.colour(warnPlayerMessage));
            }
            if (filterWrapper.getSendStaff()) {
                for (final String oneWord : stringArray) {
                    chatMessage = chatMessage.replace(oneWord, this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord)));
                }
                this.chatFilter.sendStaffMessage(this.chatFilter.colour(prefix + chatMessage));
            }
            if (filterWrapper.getCancelChat()) {
                event.setCancelled(true);
            }
            else {
                String msg = event.getMessage();
                for (final String oneWord2 : stringArray) {
                    if (filterWrapper.getCancelChatReplace()) {
                        msg = LowerCaseReplace.replace(msg, oneWord2, filterWrapper.getReplace());
                    }
                }
                event.setMessage(msg);
            }
        }
    }
}
