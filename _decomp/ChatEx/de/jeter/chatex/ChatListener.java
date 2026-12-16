// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import de.jeter.chatex.utils.ChatLogger;
import java.util.UnknownFormatConversionException;
import java.util.regex.Matcher;
import de.jeter.chatex.api.events.PlayerUsesRangeModeEvent;
import java.util.Collection;
import de.jeter.chatex.utils.Utils;
import de.jeter.chatex.api.events.PlayerUsesGlobalChatEvent;
import java.util.regex.Pattern;
import de.jeter.chatex.api.events.MessageContainsBlockedWordEvent;
import de.jeter.chatex.api.events.MessageBlockedByAdManagerEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.jeter.chatex.api.events.MessageBlockedBySpamManagerEvent;
import de.jeter.chatex.utils.AntiSpamManager;
import de.jeter.chatex.plugins.PluginManager;
import de.jeter.chatex.utils.Locales;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import de.jeter.chatex.utils.adManager.SimpleAdManager;
import de.jeter.chatex.utils.adManager.SmartAdManager;
import de.jeter.chatex.utils.Config;
import de.jeter.chatex.utils.blockedWords.BlockedWords;
import de.jeter.chatex.utils.adManager.AdManager;
import org.bukkit.event.Listener;

public class ChatListener implements Listener
{
    private final AdManager adManager;
    private final BlockedWords blockedWords;
    
    public ChatListener() {
        this.adManager = (Config.ADS_SMART_MANAGER.getBoolean() ? new SmartAdManager() : new SimpleAdManager());
        this.blockedWords = new BlockedWords();
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onChat(final AsyncPlayerChatEvent event) {
        final Player player = event.getPlayer();
        if (!player.hasPermission("chatex.allowchat")) {
            final String msg = Locales.COMMAND_RESULT_NO_PERM.getString(player).replaceAll("%perm", "chatex.allowchat");
            player.sendMessage(msg);
            event.setCancelled(true);
            return;
        }
        String format = PluginManager.getInstance().getMessageFormat(event.getPlayer());
        String chatMessage = event.getMessage();
        if (Config.ALLOWED_CHARS_STATE.getBoolean() && !chatMessage.replaceAll(Config.ALLOWED_CHARS.getString(), "").equals("")) {
            player.sendMessage(Config.WRONG_CHAR_ERROR.getString());
            event.setCancelled(true);
            return;
        }
        if (!AntiSpamManager.getInstance().isAllowed(event.getPlayer())) {
            final long remainingTime = AntiSpamManager.getInstance().getRemainingSeconds(event.getPlayer());
            final String message = Locales.ANTI_SPAM_DENIED.getString(event.getPlayer()).replaceAll("%time%", String.valueOf(remainingTime));
            final MessageBlockedBySpamManagerEvent messageBlockedBySpamManagerEvent = new MessageBlockedBySpamManagerEvent(event.getPlayer(), chatMessage, message, remainingTime);
            Bukkit.getPluginManager().callEvent((Event)messageBlockedBySpamManagerEvent);
            event.setCancelled(!messageBlockedBySpamManagerEvent.isCancelled());
            if (!messageBlockedBySpamManagerEvent.isCancelled()) {
                event.getPlayer().sendMessage(messageBlockedBySpamManagerEvent.getPluginMessage());
                return;
            }
            chatMessage = messageBlockedBySpamManagerEvent.getMessage();
        }
        AntiSpamManager.getInstance().put(player);
        if (this.adManager.checkForAds(chatMessage, player)) {
            final String message2 = Locales.MESSAGES_AD.getString(null).replaceAll("%perm", "chatex.bypassads");
            final MessageBlockedByAdManagerEvent messageBlockedByAdManagerEvent = new MessageBlockedByAdManagerEvent(player, chatMessage, message2);
            Bukkit.getPluginManager().callEvent((Event)messageBlockedByAdManagerEvent);
            chatMessage = messageBlockedByAdManagerEvent.getMessage();
            event.setCancelled(!messageBlockedByAdManagerEvent.isCancelled());
            if (!messageBlockedByAdManagerEvent.isCancelled()) {
                event.getPlayer().sendMessage(messageBlockedByAdManagerEvent.getPluginMessage());
                return;
            }
        }
        if (this.blockedWords.isBlocked(chatMessage)) {
            final String message2 = Locales.MESSAGES_BLOCKED.getString(null);
            final MessageContainsBlockedWordEvent messageContainsBlockedWordEvent = new MessageContainsBlockedWordEvent(player, chatMessage, message2);
            Bukkit.getPluginManager().callEvent((Event)messageContainsBlockedWordEvent);
            event.setCancelled(!messageContainsBlockedWordEvent.isCancelled());
            chatMessage = messageContainsBlockedWordEvent.getMessage();
            if (!messageContainsBlockedWordEvent.isCancelled()) {
                event.getPlayer().sendMessage(messageContainsBlockedWordEvent.getPluginMessage());
                return;
            }
        }
        boolean global = false;
        if (Config.RANGEMODE.getBoolean() || Config.BUNGEECORD.getBoolean()) {
            if (chatMessage.startsWith(Config.RANGEPREFIX.getString())) {
                if (!player.hasPermission("chatex.chat.global")) {
                    player.sendMessage(Locales.COMMAND_RESULT_NO_PERM.getString(player).replaceAll("%perm", "chatex.chat.global"));
                    event.setCancelled(true);
                    return;
                }
                chatMessage = chatMessage.replaceFirst(Pattern.quote(Config.RANGEPREFIX.getString()), "");
                format = PluginManager.getInstance().getGlobalMessageFormat(player);
                global = true;
                final PlayerUsesGlobalChatEvent playerUsesGlobalChatEvent = new PlayerUsesGlobalChatEvent(player, chatMessage);
                Bukkit.getPluginManager().callEvent((Event)playerUsesGlobalChatEvent);
                chatMessage = playerUsesGlobalChatEvent.getMessage();
                if (playerUsesGlobalChatEvent.isCancelled()) {
                    event.setCancelled(true);
                    return;
                }
            }
            else if (Config.RANGEMODE.getBoolean()) {
                event.getRecipients().clear();
                if (Utils.getLocalRecipients(player).size() == 1 && Config.SHOW_NO_RECEIVER_MSG.getBoolean()) {
                    player.sendMessage(Locales.NO_LISTENING_PLAYERS.getString(player));
                    event.setCancelled(true);
                    return;
                }
                event.getRecipients().addAll(Utils.getLocalRecipients(player));
                final PlayerUsesRangeModeEvent playerUsesRangeModeEvent = new PlayerUsesRangeModeEvent(player, chatMessage);
                Bukkit.getPluginManager().callEvent((Event)playerUsesRangeModeEvent);
                chatMessage = playerUsesRangeModeEvent.getMessage();
                if (playerUsesRangeModeEvent.isCancelled()) {
                    event.setCancelled(true);
                    return;
                }
            }
        }
        if (global && Config.BUNGEECORD.getBoolean()) {
            final String msgToSend = Utils.replacePlayerPlaceholders(player, format.replaceAll("%message", Matcher.quoteReplacement(chatMessage)));
            ChannelHandler.getInstance().sendMessage(player, msgToSend);
        }
        format = Utils.replacePlayerPlaceholders(player, format);
        format = Utils.escape(format);
        format = format.replace("%%message", "%2$s");
        try {
            event.setFormat(format);
        }
        catch (final UnknownFormatConversionException ex) {
            System.out.println(format);
            ChatEx.getInstance().getLogger().severe("Placeholder in format is not allowed!");
            format = format.replaceAll("%\\\\?.*?%", "");
            event.setFormat(format);
        }
        event.setMessage(Utils.translateColorCodes(chatMessage, player));
        ChatLogger.writeToFile(player, chatMessage);
    }
}
