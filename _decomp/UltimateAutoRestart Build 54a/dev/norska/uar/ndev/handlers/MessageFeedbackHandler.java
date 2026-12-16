// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.handlers;

import dev.norska.uar.messages.ActionBar;
import dev.norska.uar.ndev.objects.MessageObject;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import java.util.Iterator;
import dev.norska.niridiumcolorapi.IridiumColorAPI;
import org.bukkit.Bukkit;
import dev.norska.uar.UltimateAutoRestart;
import java.util.Arrays;
import java.util.Collections;
import net.md_5.bungee.api.chat.TextComponent;
import java.util.List;
import java.util.HashMap;

public class MessageFeedbackHandler
{
    private final HashMap<String, List<String>> consoleMessages;
    private TextComponent uar_now;
    private TextComponent uar_delay;
    private TextComponent uar_time;
    private TextComponent uar_stop;
    private TextComponent uar_debug;
    private TextComponent uar_version;
    private TextComponent uar_reload;
    private TextComponent uar_license;
    private TextComponent wiki_text;
    private TextComponent resourcepages_text;
    private TextComponent resourceaddon_text;
    
    public MessageFeedbackHandler() {
        this.consoleMessages = new HashMap<String, List<String>>();
    }
    
    public void loadConsoleMessages() {
        this.consoleMessages.put("STARTUP_FREE", Collections.singletonList("{0}&r &f{1}, a &afree &fresource by &7Norska &f- Thanks for downloading!"));
        this.consoleMessages.put("STARTUP_PREMIUM", Collections.singletonList("{0}&r &f{1}, a &epremium &fresource by &7Norska &f- Thanks for purchasing!"));
        this.consoleMessages.put("HOOK_START", Collections.singletonList("{0}&r &fAttempting hooks..."));
        this.consoleMessages.put("HOOK_SUCCESS", Collections.singletonList("{0}&r &fHooked into &a{1}&f!"));
        this.consoleMessages.put("HOOK_FAIL", Collections.singletonList("{0}&r &fFound &c{1}&f but the hook is disabled!"));
        this.consoleMessages.put("HOOK_END_SUCCESS", Collections.singletonList("{0}&r &fSuccessfully performed &a{1} hooks&f!"));
        this.consoleMessages.put("HOOK_END_FAIL", Collections.singletonList("{0}&r &fDid not find any plugins to hook into!"));
        this.consoleMessages.put("ERROR_SOUND", Collections.singletonList("{0}&r &cError (Sound). Recheck entry: &f{1}"));
        this.consoleMessages.put("ERROR_RESTART_ENTRY", Collections.singletonList("{0}&r &cError (Restart Entry). Recheck entry: &f{1}"));
        this.consoleMessages.put("UPDATE_AVAILABLE", Arrays.asList(" ", " {0}&r &7New update available!", " &7Current version: &c{1} &7with latest being &a{2}&7!", " ", " &eSpigotMC &f-> &7{3}", " &9Polymart &f-> &7{4}", " "));
        this.consoleMessages.put("UPDATE_UNAVAILABLE", Arrays.asList(" ", " {0}&r &7Running on latest &a{1}&7!", " "));
    }
    
    public void sendConsoleMessage(final String type, final String... placeholders) {
        for (String line : this.consoleMessages.get(type)) {
            int placeholderAmount = 0;
            for (String placeholder : placeholders) {
                if (placeholder.isEmpty()) {
                    break;
                }
                if (placeholderAmount == 0 && UltimateAutoRestart.getInstance().getNHandler().getCacheHandler().getStripConsole()) {
                    if (UltimateAutoRestart.premium) {
                        placeholder = "[UltimateAutoRestart+]";
                    }
                    else {
                        placeholder = "[UltimateAutoRestart]";
                    }
                }
                line = line.replace("{" + placeholderAmount + "}", placeholder);
                if (UltimateAutoRestart.getInstance().getNHandler().getCacheHandler().getStripConsole()) {
                    line = line.replace("&r", "");
                }
                ++placeholderAmount;
            }
            Bukkit.getConsoleSender().sendMessage(((boolean)UltimateAutoRestart.getInstance().getNHandler().getCacheHandler().getStripConsole()) ? IridiumColorAPI.stripColorFormatting(line) : IridiumColorAPI.process(line));
        }
    }
    
    public void loadTextComponents(final UltimateAutoRestart main) {
        (this.uar_now = new TextComponent("  §d§l\u2022§r §7/uar now [interval]")).setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/uar now "));
        this.uar_now.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar now] §7Suggest command...").create()));
        (this.uar_delay = new TextComponent("  §d§l\u2022§r §7/uar delay [interval]")).setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/uar delay "));
        this.uar_delay.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar delay] §7Suggest command...").create()));
        (this.uar_time = new TextComponent("  §d§l\u2022§r §7/uar time")).setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/uar time"));
        this.uar_time.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar time] §7Run command...").create()));
        (this.uar_stop = new TextComponent("  §d§l\u2022§r §7/uar stop")).setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/uar stop"));
        this.uar_stop.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar stop] §7Run command...").create()));
        (this.uar_debug = new TextComponent("  §c§l\u2022§r §7/uar debug [feature]")).setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/uar debug "));
        this.uar_debug.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar debug] §7Suggest command...").create()));
        (this.uar_version = new TextComponent("  §d§l\u2022§r §7/uar version")).setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/uar version"));
        this.uar_version.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar version] §7Run command...").create()));
        (this.uar_reload = new TextComponent("  §d§l\u2022§r §7/uar reload")).setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/uar reload"));
        this.uar_reload.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar reload] §7Run command...").create()));
        (this.uar_license = new TextComponent("  §d§l\u2022§r §7/uar debuginfo")).setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/uar debuginfo"));
        this.uar_license.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§f[/uar debuginfo] §7Run command...").create()));
        this.wiki_text = new TextComponent("  §6§l\u2022§r §7Wiki");
        final TextComponent wiki_buttondocs = new TextComponent(" §f[Docs]");
        wiki_buttondocs.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://norska.dev/docs/free/uar/cmds/"));
        wiki_buttondocs.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§6§l\u2022 §7Go to §fDocs§7...").create()));
        final TextComponent wiki_buttonjavadocs = new TextComponent(" §c[JavaDocs]");
        wiki_buttonjavadocs.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://javadocs.norska.dev/uar/"));
        wiki_buttonjavadocs.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§6§l\u2022 §7Go to §cJavaDocs§7...").create()));
        this.wiki_text.addExtra((BaseComponent)wiki_buttondocs);
        this.wiki_text.addExtra((BaseComponent)wiki_buttonjavadocs);
        this.resourcepages_text = new TextComponent("  §a§l\u2022§r §7Resource Page");
        final TextComponent resourcepages_buttonspigot = new TextComponent(" §e[SpigotMC]");
        if (UltimateAutoRestart.premium) {
            resourcepages_buttonspigot.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, main.getNHandler().getUpdateHandler().getDownloadLinkSpigotPrem()));
        }
        else {
            resourcepages_buttonspigot.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, main.getNHandler().getUpdateHandler().getDownloadLinkSpigot()));
        }
        resourcepages_buttonspigot.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§a§l\u2022 §7Go to §eSpigotMC §7Resource Page...").create()));
        this.resourcepages_text.addExtra((BaseComponent)resourcepages_buttonspigot);
        final TextComponent resourcepages_buttonpolymart = new TextComponent(" §9[Polymart]");
        if (UltimateAutoRestart.premium) {
            resourcepages_buttonpolymart.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, main.getNHandler().getUpdateHandler().getDownloadLinkPolymartPrem()));
        }
        else {
            resourcepages_buttonpolymart.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, main.getNHandler().getUpdateHandler().getDownloadLinkPolymart()));
        }
        resourcepages_buttonpolymart.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§a§l\u2022 §7Go to §9Polymart §7Resource Page...").create()));
        this.resourcepages_text.addExtra((BaseComponent)resourcepages_buttonpolymart);
        this.resourceaddon_text = new TextComponent("  §b§l\u2022§r §7Resource Addon Page");
        final TextComponent resourceaddon_velocity = new TextComponent(" §b[Velocity]");
        resourceaddon_velocity.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, main.getNHandler().getUpdateHandler().getDownloadLinkVelocityAddon()));
        resourceaddon_velocity.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§b§l\u2022 §7Go to §bVelocity §7Resource Addon...").create()));
        this.resourceaddon_text.addExtra((BaseComponent)resourceaddon_velocity);
        final TextComponent resourceaddon_bungee = new TextComponent(" §6[Bungeecord]");
        resourceaddon_bungee.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, main.getNHandler().getUpdateHandler().getDownloadLinkBungeeAddon()));
        resourceaddon_bungee.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("§b§l\u2022 §7Go to §6Bungeecord §7Resource Addon...").create()));
        this.resourceaddon_text.addExtra((BaseComponent)resourceaddon_bungee);
    }
    
    public void sendMenu(final UltimateAutoRestart main, final CommandSender cms) {
        if (cms instanceof Player) {
            final Player p = (Player)cms;
            cms.sendMessage("§8§m----------------------------------------+");
            cms.sendMessage(((boolean)main.getNHandler().getUpdateHandler().getUpdateAvailable()) ? IridiumColorAPI.process(" " + main.prefix + " &f- &7&oRunning on &c" + main.getNHandler().getUpdateHandler().getVersion() + " (Outdated) \u274c") : IridiumColorAPI.process(" " + main.prefix + " &f- &7&oRunning on &a" + main.getNHandler().getUpdateHandler().getVersion() + " (Latest) \u2714"));
            cms.sendMessage("");
            cms.sendMessage("  §f§nAvailable Commands:§r §7[] = Required, <> = Optional");
            cms.sendMessage("");
            p.spigot().sendMessage((BaseComponent)this.uar_now);
            p.spigot().sendMessage((BaseComponent)this.uar_delay);
            p.spigot().sendMessage((BaseComponent)this.uar_time);
            p.spigot().sendMessage((BaseComponent)this.uar_stop);
            p.spigot().sendMessage((BaseComponent)this.uar_reload);
            p.spigot().sendMessage((BaseComponent)this.uar_version);
            if (UltimateAutoRestart.premium) {
                p.spigot().sendMessage((BaseComponent)this.uar_license);
            }
            cms.sendMessage("");
            p.spigot().sendMessage((BaseComponent)this.uar_debug);
            cms.sendMessage("");
            p.spigot().sendMessage((BaseComponent)this.wiki_text);
            p.spigot().sendMessage((BaseComponent)this.resourcepages_text);
            p.spigot().sendMessage((BaseComponent)this.resourceaddon_text);
            cms.sendMessage("");
            cms.sendMessage("§8§m----------------------------------------+");
        }
        else if (main.getNHandler().getCacheHandler().getStripConsole()) {
            final String prefix = UltimateAutoRestart.premium ? "[UltimateAutoRestart+]" : "[UltimateAutoRestart]";
            cms.sendMessage("§8§m----------------------------------------+");
            cms.sendMessage(((boolean)main.getNHandler().getUpdateHandler().getUpdateAvailable()) ? IridiumColorAPI.process(" " + prefix + " - Running on " + main.getNHandler().getUpdateHandler().getVersion() + " (Outdated)") : IridiumColorAPI.process(" " + prefix + " - Running on " + main.getNHandler().getUpdateHandler().getVersion() + " (Latest)"));
            cms.sendMessage("");
            cms.sendMessage("  Available Commands: [] = Required, <> = Optional");
            cms.sendMessage("");
            cms.sendMessage("  \u2022 /uar now [interval]");
            cms.sendMessage("  \u2022 /uar delay [interval]");
            cms.sendMessage("  \u2022 /uar time");
            cms.sendMessage("  \u2022 /uar stop");
            cms.sendMessage("  \u2022 /uar reload");
            cms.sendMessage("  \u2022 /uar version");
            if (UltimateAutoRestart.premium) {
                cms.sendMessage("  \u2022 /uar debuginfo");
            }
            cms.sendMessage("");
            cms.sendMessage("  \u2022 /uar debug [feature]");
            cms.sendMessage("");
            cms.sendMessage("");
            cms.sendMessage("  \u2022 Visit wiki // https://norska.dev/docs/free/uar/cmds/");
            if (UltimateAutoRestart.premium) {
                cms.sendMessage("  \u2022 Visit Resource Page // " + main.getNHandler().getUpdateHandler().getDownloadLinkSpigotPrem() + ", " + main.getNHandler().getUpdateHandler().getDownloadLinkPolymartPrem());
            }
            else {
                cms.sendMessage("  \u2022 Visit Resource Page // " + main.getNHandler().getUpdateHandler().getDownloadLinkSpigot() + ", " + main.getNHandler().getUpdateHandler().getDownloadLinkPolymart());
            }
            cms.sendMessage("  \u2022 Visit Resource Addons // " + main.getNHandler().getUpdateHandler().getDownloadLinkVelocityAddon() + ", " + main.getNHandler().getUpdateHandler().getDownloadLinkBungeeAddon());
            cms.sendMessage("");
            cms.sendMessage("----------------------------------------+");
        }
        else {
            cms.sendMessage("§8§m----------------------------------------+");
            cms.sendMessage(((boolean)main.getNHandler().getUpdateHandler().getUpdateAvailable()) ? IridiumColorAPI.process(" " + main.prefix + " &f- &7&oRunning on &c" + main.getNHandler().getUpdateHandler().getVersion() + " (Outdated") : IridiumColorAPI.process(" " + main.prefix + " &f- &7&oRunning on &a" + main.getNHandler().getUpdateHandler().getVersion() + " (Latest)"));
            cms.sendMessage("");
            cms.sendMessage("  §f§nAvailable Commands:§r §7[] = Required, <> = Optional");
            cms.sendMessage("");
            cms.sendMessage("  §d§l\u2022§r §7/uar now [interval]");
            cms.sendMessage("  §d§l\u2022§r §7/uar delay [interval]");
            cms.sendMessage("  §d§l\u2022§r §7/uar time");
            cms.sendMessage("  §d§l\u2022§r §7/uar stop");
            cms.sendMessage("  §d§l\u2022§r §7/uar reload");
            cms.sendMessage("  §d§l\u2022§r §7/uar version");
            if (UltimateAutoRestart.premium) {
                cms.sendMessage("  §d§l\u2022§r §7/uar debuginfo");
            }
            cms.sendMessage("");
            cms.sendMessage("  §c§l\u2022§r §7/uar debug [feature]");
            cms.sendMessage("");
            cms.sendMessage("");
            cms.sendMessage("  §9§l\u2022§r §7Visit wiki §f// §9https://norska.dev/docs/free/uar/cmds/");
            if (UltimateAutoRestart.premium) {
                cms.sendMessage("  §d§l\u2022§r §7Visit Resource Page §f// §e" + main.getNHandler().getUpdateHandler().getDownloadLinkSpigotPrem() + "§f, §9" + main.getNHandler().getUpdateHandler().getDownloadLinkPolymartPrem());
            }
            else {
                cms.sendMessage("  §d§l\u2022§r §7Visit Resource Page §f// §e" + main.getNHandler().getUpdateHandler().getDownloadLinkSpigot() + "§f, §9" + main.getNHandler().getUpdateHandler().getDownloadLinkPolymart());
            }
            cms.sendMessage("  §b§l\u2022§r §7Visit Resource Addons §f// §e" + main.getNHandler().getUpdateHandler().getDownloadLinkVelocityAddon() + "§f, §e" + main.getNHandler().getUpdateHandler().getDownloadLinkBungeeAddon());
            cms.sendMessage("");
            cms.sendMessage("§8§m----------------------------------------+");
        }
    }
    
    private String sendCenteredMessage(final String message) {
        if (message == null || message.equals("")) {
            return "";
        }
        int messagePxSize = 0;
        boolean previousCode = false;
        boolean isBold = false;
        char[] charArray;
        for (int length = (charArray = message.toCharArray()).length, i = 0; i < length; ++i) {
            final char c = charArray[i];
            if (c == '§') {
                previousCode = true;
            }
            else if (previousCode) {
                previousCode = false;
                isBold = (c == 'l' || c == 'L');
            }
            else {
                final DefaultFontInfo dFI = DefaultFontInfo.getDefaultFontInfo(c);
                messagePxSize += (isBold ? dFI.getBoldLength() : dFI.getLength());
                ++messagePxSize;
            }
        }
        final int CENTER_PX = 154;
        final int halvedMessageSize = messagePxSize / 2;
        final int toCompensate = CENTER_PX - halvedMessageSize;
        final int spaceLength = DefaultFontInfo.SPACE.getLength() + 1;
        int compensated = 0;
        final StringBuilder sb = new StringBuilder();
        while (compensated < toCompensate) {
            sb.append(" ");
            compensated += spaceLength;
        }
        return (Object)sb + message;
    }
    
    public void sendMessage(final UltimateAutoRestart main, final CommandSender cms, final String message, final String... placeholders) {
        try {
            if (main.getNHandler().getCacheHandler().getMessageMap().get(message).getChatMessageEnabled()) {
                for (String messageLine : main.getNHandler().getCacheHandler().getMessageMap().get(message).getChatMessageContent()) {
                    int placeholderAmount = 0;
                    for (final String placeholder : placeholders) {
                        if (placeholder.isEmpty()) {
                            break;
                        }
                        messageLine = messageLine.replace("{" + placeholderAmount + "}", placeholder);
                        ++placeholderAmount;
                    }
                    messageLine = messageLine.replace("{PREFIX}", main.getNHandler().getCacheHandler().getEditablePrefix());
                    if (cms instanceof Player) {
                        messageLine = IridiumColorAPI.process(messageLine);
                        if (main.getNHandler().getHooksHandler().getPlaceholderAPIAvailable()) {
                            messageLine = MessageFeedbackPAPI.replacePlaceholders((Player)cms, messageLine);
                        }
                        if (main.getNHandler().getCacheHandler().getMessageMap().get(message).getChatMessageCentered()) {
                            cms.sendMessage(this.sendCenteredMessage(messageLine));
                        }
                        else {
                            cms.sendMessage(messageLine);
                        }
                    }
                    else {
                        if (main.getNHandler().getCacheHandler().getStripConsole()) {
                            messageLine = IridiumColorAPI.stripColorFormatting(messageLine);
                            messageLine = messageLine.replace("&r", "");
                        }
                        else {
                            messageLine = IridiumColorAPI.process(messageLine);
                        }
                        cms.sendMessage(messageLine);
                    }
                }
            }
            if (main.getNHandler().getCacheHandler().getMessageMap().get(message).getActionbarEnabled() && cms instanceof Player) {
                final Player p = (Player)cms;
                String messageLine2 = main.getNHandler().getCacheHandler().getMessageMap().get(message).getActionbarContent();
                int placeholderAmount = 0;
                for (final String placeholder : placeholders) {
                    if (placeholder.isEmpty()) {
                        break;
                    }
                    messageLine2 = messageLine2.replace("{" + placeholderAmount + "}", placeholder);
                    ++placeholderAmount;
                }
                messageLine2 = messageLine2.replace("{PREFIX}", main.getNHandler().getCacheHandler().getEditablePrefix());
                messageLine2 = IridiumColorAPI.process(messageLine2);
                if (main.getNHandler().getHooksHandler().getPlaceholderAPIAvailable()) {
                    messageLine2 = MessageFeedbackPAPI.replacePlaceholders(p, messageLine2);
                }
                ActionBar.sendActionBar(p, IridiumColorAPI.process(messageLine2));
            }
            if (main.getNHandler().getCacheHandler().getMessageMap().get(message).getTitleEnabled() && cms instanceof Player) {
                final Player p = (Player)cms;
                String titleLine = main.getNHandler().getCacheHandler().getMessageMap().get(message).getTitleContent();
                int placeholderAmount = 0;
                for (final String placeholder : placeholders) {
                    if (placeholder.isEmpty()) {
                        break;
                    }
                    titleLine = titleLine.replace("{" + placeholderAmount + "}", placeholder);
                    ++placeholderAmount;
                }
                titleLine = titleLine.replace("{PREFIX}", main.getNHandler().getCacheHandler().getEditablePrefix());
                titleLine = IridiumColorAPI.process(titleLine);
                if (main.getNHandler().getHooksHandler().getPlaceholderAPIAvailable()) {
                    titleLine = MessageFeedbackPAPI.replacePlaceholders(p, titleLine);
                }
                String subtitleLine = main.getNHandler().getCacheHandler().getMessageMap().get(message).getSubtitleContent();
                int placeholderAmount2 = 0;
                for (final String placeholder2 : placeholders) {
                    if (placeholder2.isEmpty()) {
                        break;
                    }
                    subtitleLine = subtitleLine.replace("{" + placeholderAmount2 + "}", placeholder2);
                    ++placeholderAmount2;
                }
                subtitleLine = subtitleLine.replace("{PREFIX}", main.getNHandler().getCacheHandler().getEditablePrefix());
                subtitleLine = IridiumColorAPI.process(subtitleLine);
                if (main.getNHandler().getHooksHandler().getPlaceholderAPIAvailable()) {
                    subtitleLine = MessageFeedbackPAPI.replacePlaceholders(p, subtitleLine);
                }
                p.sendTitle(IridiumColorAPI.process(titleLine), IridiumColorAPI.process(subtitleLine));
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public HashMap<String, List<String>> getConsoleMessages() {
        return this.consoleMessages;
    }
}
