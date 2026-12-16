// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import a4.papers.chatfilter.chatfilter.shared.Result;
import org.bukkit.entity.Player;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import a4.papers.chatfilter.chatfilter.shared.Types;
import org.bukkit.ChatColor;
import org.bukkit.event.EventException;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class CommandListener implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public CommandListener(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onPlayerCommand((PlayerCommandPreprocessEvent)event);
    }
    
    public void onPlayerCommand(final PlayerCommandPreprocessEvent event) {
        final Player p = event.getPlayer();
        String cmd = ChatColor.stripColor(event.getMessage().toLowerCase());
        final String[] array = cmd.split(" ");
        if (p.hasPermission("chatfilter.bypass") || p.hasPermission("chatfilter.bypass.command")) {
            return;
        }
        if (event.isCancelled()) {
            return;
        }
        if (!this.chatFilter.cmdCheck) {
            return;
        }
        if (this.chatFilter.getConfig().getConfigurationSection("commands").getKeys(false).contains(array[0].replace("/", ""))) {
            final boolean swearconfig = this.chatFilter.getConfig().getBoolean("commands." + array[0].replace("/", "") + ".swear");
            final boolean dnsconfig = this.chatFilter.getConfig().getBoolean("commands." + array[0].replace("/", "") + ".ip");
            String prefix = "Error";
            String warnPlayerMessage = "Error";
            final Result result = this.chatFilter.getChatFilters().validResult(cmd, p);
            if (result.getResult()) {
                final Types type = result.getType();
                final String[] stringArray = result.getStringArray();
                final FilterWrapper filterWrapper = result.getFilterWrapper();
                if (type == Types.SWEAR && !swearconfig) {
                    return;
                }
                if (type == Types.IP_DNS && !dnsconfig) {
                    return;
                }
                if (type == Types.SWEAR && swearconfig) {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixCmdSwear.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                }
                if (type == Types.IP_DNS && dnsconfig) {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixCmdIP.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                }
                if (type == Types.IP_SWEAR && dnsconfig && !swearconfig) {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixCmdIP.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                }
                if (type == Types.IP_SWEAR && !dnsconfig && swearconfig) {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixCmdSwear.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                }
                if (type == Types.IP_SWEAR && dnsconfig && swearconfig) {
                    prefix = this.chatFilter.getLang().mapToString(EnumStrings.prefixCmdIPandSwear.s).replace("%player%", p.getName());
                    warnPlayerMessage = this.chatFilter.getLang().mapToString(EnumStrings.warnSwearAndIPMessage.s).replace("%placeHolder%", this.chatFilter.getLang().stringArrayToString(stringArray));
                }
                if (filterWrapper.getCancelChat()) {
                    event.setCancelled(true);
                }
                else {
                    String msg = event.getMessage();
                    for (final String oneWord : stringArray) {
                        if (filterWrapper.getCancelChatReplace()) {
                            msg = msg.replace(oneWord, filterWrapper.getReplace());
                        }
                    }
                    event.setMessage(msg);
                }
                this.chatFilter.commandHandler.runCommand(p, stringArray, filterWrapper);
                if (filterWrapper.getLogToConsole()) {
                    this.chatFilter.sendConsole(type, cmd, p, filterWrapper.getRegex(), "Command");
                }
                if (filterWrapper.getWarnPlayer()) {
                    p.sendMessage(this.chatFilter.colour(warnPlayerMessage));
                }
                if (filterWrapper.getSendStaff()) {
                    for (final String oneWord2 : stringArray) {
                        cmd = cmd.replace(oneWord2, this.chatFilter.colour(this.chatFilter.colour(this.chatFilter.settingsSwearHighLight.replace("%catch%", oneWord2))));
                    }
                    this.chatFilter.sendStaffMessage(this.chatFilter.colour(prefix + cmd));
                }
            }
        }
    }
}
