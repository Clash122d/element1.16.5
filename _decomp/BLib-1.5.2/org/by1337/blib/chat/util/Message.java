// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.util;

import net.kyori.adventure.text.TextComponent;
import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Sound;
import me.clip.placeholderapi.PlaceholderAPI;
import org.by1337.blib.text.LegacyConvertor;
import java.util.Locale;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.util.Ticks;
import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.List;
import java.util.ArrayList;
import org.by1337.blib.text.ComponentToANSI;
import java.util.logging.Level;
import org.by1337.blib.BLib;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.ComponentBuilder;
import org.by1337.blib.text.MessageFormatter;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import java.io.Reader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.translation.Translation;
import java.util.logging.Logger;
import java.util.regex.Pattern;

public class Message
{
    private final Pattern hexPattern;
    private final Logger logger;
    @Deprecated(since = "1.0.7.1")
    private LogLevel logLevel;
    @Nullable
    private Translation translation;
    
    public Message(@NotNull final Logger logger) {
        this.logLevel = LogLevel.NONE;
        this.logger = logger;
        this.hexPattern = Pattern.compile("&(#[a-f0-9]{6})", 2);
    }
    
    public Message(@NotNull final Logger logger, final Reader translationReader) {
        this.logLevel = LogLevel.NONE;
        this.logger = logger;
        this.hexPattern = Pattern.compile("&(#[a-f0-9]{6})", 2);
        this.translation = Translation.fromJson(translationReader, this);
    }
    
    @Deprecated(since = "1.0.7")
    public Message(@NotNull final Pattern hexPattern, @NotNull final Logger logger) {
        this.logLevel = LogLevel.NONE;
        this.hexPattern = hexPattern;
        this.logger = logger;
    }
    
    @Nullable
    public Translation getTranslation() {
        return this.translation;
    }
    
    public void setTranslation(@Nullable final Translation translation) {
        this.translation = translation;
    }
    
    public void sendMsg(@NotNull final CommandSender sender, @NotNull final String msg) {
        OfflinePlayer offlinePlayer;
        if (sender instanceof final OfflinePlayer offlinePlayer2) {
            final OfflinePlayer o = offlinePlayer = offlinePlayer2;
        }
        else {
            offlinePlayer = null;
        }
        final OfflinePlayer player = offlinePlayer;
        sender.sendMessage(this.componentBuilder(msg, player));
    }
    
    public void sendMsg(@NotNull final CommandSender sender, @NotNull final Component msg) {
        OfflinePlayer player;
        if (sender instanceof final OfflinePlayer offlinePlayer2) {
            final OfflinePlayer offlinePlayer = player = offlinePlayer2;
        }
        else {
            player = null;
        }
        sender.sendMessage(this.translate(msg, player));
    }
    
    public void sendMsg(@NotNull final CommandSender sender, @NotNull final TranslatableComponent msg, final Object... objects) {
        OfflinePlayer player;
        if (sender instanceof final OfflinePlayer offlinePlayer2) {
            final OfflinePlayer offlinePlayer = player = offlinePlayer2;
        }
        else {
            player = null;
        }
        sender.sendMessage(this.buildTranslatableAndTranslate(msg, player, objects));
    }
    
    public void sendTranslatable(@NotNull final CommandSender sender, @NotNull final String msg, final Object... objects) {
        final TranslatableComponent translatable = Component.translatable(msg);
        OfflinePlayer player;
        if (sender instanceof final OfflinePlayer offlinePlayer2) {
            final OfflinePlayer offlinePlayer = player = offlinePlayer2;
        }
        else {
            player = null;
        }
        sender.sendMessage(this.buildTranslatableAndTranslate(translatable, player, objects));
    }
    
    public void sendMsg(@NotNull final CommandSender sender, @NotNull final String msg, @NotNull final Object... format) {
        OfflinePlayer offlinePlayer;
        if (sender instanceof final OfflinePlayer offlinePlayer2) {
            final OfflinePlayer o = offlinePlayer = offlinePlayer2;
        }
        else {
            offlinePlayer = null;
        }
        final OfflinePlayer player = offlinePlayer;
        sender.sendMessage(this.componentBuilder(MessageFormatter.apply(msg, format), player));
    }
    
    @Deprecated(since = "1.0.7", forRemoval = true)
    public void sendRawMsg(@NotNull final CommandSender sender, @NotNull final ComponentBuilder msg) {
        if (sender instanceof final Player player) {
            BLib.getCommandUtil().tellRaw(msg.build(), player);
        }
        else {
            this.logger(msg.build());
        }
    }
    
    public void sendRawMsg(@NotNull final CommandSender sender, @NotNull final String msg) {
        if (sender instanceof final Player player) {
            BLib.getCommandUtil().tellRaw(msg, player);
        }
        else {
            this.logger(msg);
        }
    }
    
    public void debug(@Nullable final String msg) {
        this.logger.info("[DEBUG] " + msg);
    }
    
    @Deprecated(since = "1.0.7.1")
    public void debug(@Nullable final String msg, @NotNull final LogLevel level) {
        if (level.getLvl() < this.logLevel.getLvl()) {
            this.logger.info("[DEBUG] " + msg);
        }
    }
    
    @Deprecated(since = "1.0.7.1")
    public void debug(@Nullable final String msg, @NotNull final LogLevel level, final Object... objects) {
        if (level.getLvl() < this.logLevel.getLvl()) {
            this.logger.info(MessageFormatter.apply("[DEBUG] " + msg, objects));
        }
    }
    
    @Deprecated(since = "1.0.7.1")
    public void logger(@NotNull final String msg) {
        this.logger.log(Level.INFO, msg);
    }
    
    @Deprecated(since = "1.0.7.1")
    public void logger(@NotNull final String msg, @NotNull final Object... objects) {
        this.logger.log(Level.INFO, MessageFormatter.apply(msg, objects));
    }
    
    public void error(@Nullable final Throwable t) {
        this.logger.log(Level.SEVERE, "", t);
    }
    
    public void error(@NotNull final String msg) {
        this.logger.log(Level.SEVERE, msg);
    }
    
    public void error(@NotNull final String msg, @Nullable final Throwable t) {
        this.logger.log(Level.SEVERE, msg, t);
    }
    
    public void error(@NotNull final String msg, final Object... objects) {
        this.logger.log(Level.SEVERE, MessageFormatter.apply(msg, objects));
    }
    
    public void error(@NotNull final String msg, @Nullable final Throwable t, final Object... objects) {
        this.logger.log(Level.SEVERE, MessageFormatter.apply(msg, objects), t);
    }
    
    public void error(@NotNull final Component msg) {
        this.logger.log(Level.SEVERE, ComponentToANSI.get().convert(this.translate(msg, null)));
    }
    
    public void error(@NotNull final Component msg, @Nullable final Throwable t) {
        this.logger.log(Level.SEVERE, ComponentToANSI.get().convert(this.translate(msg, null)), t);
    }
    
    public void error(@NotNull final TranslatableComponent msg, @Nullable final Throwable t, final Object... objects) {
        this.error(this.buildTranslatableAndTranslate(msg, objects), t);
    }
    
    public void error(@NotNull final TranslatableComponent msg, final Object... objects) {
        this.error(this.buildTranslatableAndTranslate(msg, objects));
    }
    
    @NotNull
    public Component buildTranslatableAndTranslate(@NotNull final TranslatableComponent msg, final Object... objects) {
        return this.buildTranslatableAndTranslate(msg, null, objects);
    }
    
    public Component buildTranslatableAndTranslate(@NotNull final TranslatableComponent msg, @Nullable final OfflinePlayer player, final Object... objects) {
        final List<Component> components = new ArrayList<Component>();
        for (final Object object : objects) {
            components.add((Component)Component.text(String.valueOf(object)));
        }
        return this.translate((Component)msg.args((List)components), player);
    }
    
    public void log(@Nullable final Throwable t) {
        this.logger.log(Level.INFO, "", t);
    }
    
    public void log(@NotNull final String msg) {
        this.logger.log(Level.INFO, msg);
    }
    
    public void log(@NotNull final String msg, final Object... objects) {
        this.logger.log(Level.INFO, MessageFormatter.apply(msg, objects));
    }
    
    public void log(@NotNull final String msg, @Nullable final Throwable t) {
        this.logger.log(Level.INFO, msg, t);
    }
    
    public void log(@NotNull final String msg, @Nullable final Throwable t, final Object... objects) {
        this.logger.log(Level.INFO, MessageFormatter.apply(msg, objects), t);
    }
    
    public void log(@NotNull final Component msg) {
        this.logger.log(Level.INFO, ComponentToANSI.get().convert(this.translate(msg, null)));
    }
    
    public void log(@NotNull final Component msg, @Nullable final Throwable t) {
        this.logger.log(Level.INFO, ComponentToANSI.get().convert(this.translate(msg, null)), t);
    }
    
    public void log(@NotNull final TranslatableComponent msg, final Object... objects) {
        this.log(this.buildTranslatableAndTranslate(msg, objects));
    }
    
    public void log(@NotNull final TranslatableComponent msg, @Nullable final Throwable t, final Object... objects) {
        this.log(this.buildTranslatableAndTranslate(msg, objects), t);
    }
    
    public void warning(@Nullable final Throwable t) {
        this.logger.log(Level.WARNING, "", t);
    }
    
    public void warning(@NotNull final String msg) {
        this.logger.log(Level.WARNING, msg);
    }
    
    public void warning(@NotNull final String msg, final Object... objects) {
        this.logger.log(Level.WARNING, MessageFormatter.apply(msg, objects));
    }
    
    public void warning(@NotNull final String msg, @Nullable final Throwable t) {
        this.logger.log(Level.WARNING, msg, t);
    }
    
    public void warning(@NotNull final String msg, @Nullable final Throwable t, final Object... objects) {
        this.logger.log(Level.WARNING, MessageFormatter.apply(msg, objects), t);
    }
    
    public void warning(@NotNull final Component msg) {
        this.logger.log(Level.WARNING, ComponentToANSI.get().convert(this.translate(msg, null)));
    }
    
    public void warning(@NotNull final Component msg, @Nullable final Throwable t) {
        this.logger.log(Level.WARNING, ComponentToANSI.get().convert(this.translate(msg, null)), t);
    }
    
    public void warning(@NotNull final TranslatableComponent msg, final Object... objects) {
        this.warning(this.buildTranslatableAndTranslate(msg, objects));
    }
    
    public void warning(@NotNull final TranslatableComponent msg, @Nullable final Throwable t, final Object... objects) {
        this.warning(this.buildTranslatableAndTranslate(msg, objects), t);
    }
    
    public void sendAllOp(@NotNull final String msg) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            if (pl.isOp()) {
                this.sendMsg((CommandSender)pl, this.componentBuilder(msg));
            }
        }
    }
    
    public void sendAllOp(@NotNull final Component msg) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            if (pl.isOp()) {
                this.sendMsg((CommandSender)pl, msg);
            }
        }
    }
    
    public void sendActionBar(@NotNull final Player pl, @NotNull final String msg) {
        pl.sendActionBar(this.componentBuilder(msg, (OfflinePlayer)pl));
    }
    
    public void sendActionBar(@NotNull final Player pl, @NotNull final Component msg) {
        pl.sendActionBar(this.translate(msg, (OfflinePlayer)pl));
    }
    
    public void sendAllActionBar(@NotNull final String msg) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            this.sendActionBar(pl, msg);
        }
    }
    
    public void sendAllActionBar(@NotNull final Component msg) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            this.sendActionBar(pl, msg);
        }
    }
    
    public void sendTitle(@NotNull final Player pl, @NotNull final String title, @NotNull final String subTitle, final int fadeIn, final int stay, final int fadeOut) {
        this.sendTitle(pl, this.componentBuilder(title), this.componentBuilder(subTitle), fadeIn, stay, fadeOut);
    }
    
    public void sendTitle(@NotNull final Player pl, @NotNull final Component title, @NotNull final Component subTitle, final int fadeIn, final int stay, final int fadeOut) {
        pl.showTitle(Title.title(this.translate(title, (OfflinePlayer)pl), this.translate(subTitle, (OfflinePlayer)pl), Title.Times.of(Ticks.duration((long)fadeIn), Ticks.duration((long)stay), Ticks.duration((long)fadeOut))));
    }
    
    public void sendTitle(@NotNull final Player pl, @NotNull final String title, @NotNull final String subTitle) {
        this.sendTitle(pl, title, subTitle, 10, 70, 20);
    }
    
    public void sendTitle(@NotNull final Player pl, @NotNull final Component title, @NotNull final Component subTitle) {
        this.sendTitle(pl, title, subTitle, 10, 70, 20);
    }
    
    public void sendAllTitle(@NotNull final String title, @NotNull final String subTitle) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            this.sendTitle(pl, title, subTitle);
        }
    }
    
    public void sendAllTitle(@NotNull final Component title, @NotNull final Component subTitle) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            this.sendTitle(pl, title, subTitle);
        }
    }
    
    public String messageBuilder(@NotNull final String msg) {
        return this.messageBuilder(msg, null);
    }
    
    public Component componentBuilder(@NotNull final String msg) {
        return this.componentBuilder(msg, null);
    }
    
    public Component componentBuilder(@NotNull final String msg, @Nullable final OfflinePlayer player) {
        return this.translate(this.componentBuilderNoTranslate(msg, player), player);
    }
    
    public Component translate(final Component component, @Nullable final OfflinePlayer player) {
        if (this.translation == null) {
            return component;
        }
        if (player != null && player.isOnline()) {
            return this.translation.translate(component, player.getPlayer().locale(), player);
        }
        return this.translation.translate(component, null, player);
    }
    
    public Component componentBuilderNoTranslate(@NotNull String msg, @Nullable final OfflinePlayer player) {
        msg = this.setPlaceholders(player, msg);
        msg = msg.replace("\\s", " ").replace("\\n", "\n");
        return LegacyConvertor.convert0(msg);
    }
    
    public String messageBuilder(@NotNull String msg, @Nullable final OfflinePlayer player) {
        msg = this.setPlaceholders(player, msg);
        return this.hex(msg);
    }
    
    public void sendAllMsg(@NotNull final String msg) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            this.sendMsg((CommandSender)pl, msg);
        }
    }
    
    public void sendAllMsg(@NotNull final Component msg) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            this.sendMsg((CommandSender)pl, msg);
        }
    }
    
    @NotNull
    public String setPlaceholders(@Nullable final OfflinePlayer player, @NotNull final String string) {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            try {
                return PlaceholderAPI.setPlaceholders(player, string);
            }
            catch (final Exception ex) {}
        }
        return string;
    }
    
    public void sendSound(@NotNull final Player pl, @NotNull final String sound) {
        try {
            pl.playSound(pl.getLocation(), Sound.valueOf(sound), 1.0f, 1.0f);
        }
        catch (final IllegalArgumentException e) {
            this.error(e.getLocalizedMessage());
        }
    }
    
    public void sendSound(@NotNull final Player pl, @NotNull final Sound sound) {
        pl.playSound(pl.getLocation(), sound, 1.0f, 1.0f);
    }
    
    public void sendSound(@NotNull final Player pl, @NotNull final Sound sound, final float volume, final float pitch) {
        pl.playSound(pl.getLocation(), sound, volume, pitch);
    }
    
    public void sendAllSound(@NotNull final String sound) {
        try {
            for (final Player pl : Bukkit.getOnlinePlayers()) {
                pl.playSound(pl.getLocation(), Sound.valueOf(sound), 1.0f, 1.0f);
            }
        }
        catch (final IllegalArgumentException e) {
            this.error(e.getLocalizedMessage());
        }
    }
    
    public void sendAllSound(@NotNull final Sound sound) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            pl.playSound(pl.getLocation(), sound, 1.0f, 1.0f);
        }
    }
    
    public void sendAllSound(@NotNull final Sound sound, final float volume, final float pitch) {
        for (final Player pl : Bukkit.getOnlinePlayers()) {
            pl.playSound(pl.getLocation(), sound, volume, pitch);
        }
    }
    
    @NotNull
    private String hex(@NotNull String message) {
        final Matcher m = this.hexPattern.matcher(message);
        while (m.find()) {
            message = message.replace(m.group(), ChatColor.of(m.group(1)).toString());
        }
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getContent(final Component component) {
        if (component instanceof final TextComponent textComponent) {
            final StringBuilder sb = new StringBuilder();
            sb.append(textComponent.content());
            for (final Component child : textComponent.children()) {
                sb.append(this.getContent(child));
            }
            return sb.toString();
        }
        return "";
    }
    
    @Deprecated(since = "1.0.7.1")
    public LogLevel getLogLevel() {
        return this.logLevel;
    }
    
    @Deprecated(since = "1.0.7.1")
    public void setLogLevel(final LogLevel logLevel) {
        this.logLevel = logLevel;
    }
}
