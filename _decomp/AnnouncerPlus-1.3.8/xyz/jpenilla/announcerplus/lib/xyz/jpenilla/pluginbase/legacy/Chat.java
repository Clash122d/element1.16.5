// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import org.bukkit.scheduler.BukkitScheduler;
import java.util.Objects;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import java.time.temporal.TemporalUnit;
import java.time.Duration;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.title.Title;
import java.time.temporal.ChronoUnit;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import java.util.Map;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.compatability.PlaceholderAPIHook;
import org.bukkit.entity.Player;

public class Chat
{
    private final PluginBase plugin;
    
    public Chat(final PluginBase plugin) {
        this.plugin = plugin;
    }
    
    public String papiParse(final Player player, final String message) {
        final PlaceholderAPIHook hook = this.plugin.placeholderApi();
        if (player != null && hook != null) {
            return hook.replacePlaceholders(player, message);
        }
        return message;
    }
    
    public List<String> papiParse(final Player player, final List<String> messages) {
        if (player != null && this.plugin.placeholderApi() != null) {
            final ArrayList<String> l = new ArrayList<String>();
            for (final String m : messages) {
                l.add(this.papiParse(player, m));
            }
            return l;
        }
        return messages;
    }
    
    public void playSounds(final Player player, final boolean randomize, final String... sounds) {
        if (randomize) {
            this.playSound(player, sounds[ThreadLocalRandom.current().nextInt(sounds.length)]);
        }
        else {
            for (final String sound : sounds) {
                this.playSound(player, sound);
            }
        }
    }
    
    public void playSounds(final Player player, final boolean randomize, final String sounds) {
        final String[] s = sounds.split(",");
        this.playSounds(player, randomize, s);
    }
    
    public void playSound(final Player player, final String sound) {
        this.plugin.audiences().player(player).playSound(Sound.sound(Key.key(sound), Sound.Source.MASTER, 1.0f, 1.0f));
    }
    
    public void sendParsed(final CommandSender sender, final List<String> messages) {
        this.sendParsed(sender, messages, null);
    }
    
    public void sendParsed(final CommandSender sender, final List<String> messages, final Map<String, String> placeholders) {
        for (final String message : messages) {
            this.sendParsed(sender, message, placeholders);
        }
    }
    
    public void broadcast(final String message) {
        this.plugin.audiences().players().sendMessage(((ComponentSerializer<I, Component, String>)this.plugin.miniMessage()).deserialize(message));
    }
    
    public void broadcast(final List<String> messages) {
        for (final String message : messages) {
            this.broadcast(message);
        }
    }
    
    public void send(final CommandSender sender, final ComponentLike component) {
        if (sender instanceof Player) {
            this.plugin.audiences().player((Player)sender).sendMessage(component);
        }
        else {
            this.plugin.audiences().sender(sender).sendMessage(component);
        }
    }
    
    public void send(final CommandSender sender, final List<?> messages) {
        if (!messages.isEmpty()) {
            if (messages.get(0) instanceof String) {
                for (final Object message : messages) {
                    this.send(sender, (String)message);
                }
            }
            else {
                for (final Object message : messages) {
                    this.send(sender, (ComponentLike)message);
                }
            }
        }
    }
    
    public void sendParsed(final CommandSender sender, final String message, final Map<String, String> placeholders) {
        String msg;
        if (sender instanceof Player) {
            msg = this.parse((Player)sender, message, placeholders);
        }
        else {
            msg = this.parse(null, message, placeholders);
        }
        this.send(sender, msg);
    }
    
    public void sendParsed(final CommandSender sender, final String message) {
        this.sendParsed(sender, message, null);
    }
    
    public void send(final CommandSender sender, final String message) {
        this.send(sender, ((ComponentSerializer<I, ComponentLike, String>)this.plugin.miniMessage()).deserialize(message));
    }
    
    public Title getTitle(final String title, final String subTitle, final ChronoUnit fadeInTimeUnit, final int fadeInTime, final ChronoUnit stayTimeUnit, final int stayTime, final ChronoUnit fadeOutTimeUnit, final int fadeOutTime) {
        final Component titleComponent = ((ComponentSerializer<I, Component, String>)this.plugin.miniMessage()).deserialize(title);
        final Component subTitleComponent = ((ComponentSerializer<I, Component, String>)this.plugin.miniMessage()).deserialize(subTitle);
        return Title.title(titleComponent, subTitleComponent, Title.Times.times(Duration.of(fadeInTime, fadeInTimeUnit), Duration.of(stayTime, stayTimeUnit), Duration.of(fadeOutTime, fadeOutTimeUnit)));
    }
    
    public Title getTitleSeconds(final String title, final String subTitle, final int fadeInTime, final int stayTime, final int fadeOutTime) {
        return this.getTitle(title, subTitle, ChronoUnit.SECONDS, fadeInTime, ChronoUnit.SECONDS, stayTime, ChronoUnit.SECONDS, fadeOutTime);
    }
    
    public void showTitle(final Player player, final String title, final String subTitle, final ChronoUnit fadeInTimeUnit, final int fadeInTime, final ChronoUnit stayTimeUnit, final int stayTime, final ChronoUnit fadeOutTimeUnit, final int fadeOutTime) {
        this.showTitle(player, this.getTitle(title, subTitle, fadeInTimeUnit, fadeInTime, stayTimeUnit, stayTime, fadeOutTimeUnit, fadeOutTime));
    }
    
    public void showTitle(final Player player, final Title title) {
        this.plugin.audiences().player(player).showTitle(title);
    }
    
    public void sendActionBar(final Player player, final String text) {
        this.plugin.audiences().player(player).sendActionBar(((ComponentSerializer<I, Component, String>)this.plugin.miniMessage()).deserialize(text));
    }
    
    @Deprecated
    public BukkitTask sendActionBar(final Player player, final int durationSeconds, final String text) {
        final BukkitTask task = Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this.plugin, () -> this.sendActionBar(player, text), 0L, 40L);
        final BukkitScheduler scheduler = Bukkit.getScheduler();
        final PluginBase plugin = this.plugin;
        final BukkitTask obj = task;
        Objects.requireNonNull(obj);
        scheduler.runTaskLaterAsynchronously((Plugin)plugin, obj::cancel, 20L * durationSeconds);
        return task;
    }
    
    public static String getCenteredSpacePrefix(final String message) {
        return ChatCentering.spacePrefix(((ComponentSerializer<I, Component, String>)PluginBase.instance().miniMessage()).deserialize(message));
    }
    
    public static String getCenteredMessage(final String message) {
        return getCenteredSpacePrefix(message) + message;
    }
    
    public static List<String> getCenteredMessage(final List<String> messages) {
        final ArrayList<String> l = new ArrayList<String>();
        for (final String message : messages) {
            l.add(getCenteredMessage(message));
        }
        return l;
    }
    
    public String parse(final Player player, final String message, final Map<String, String> placeholders) {
        return this.papiParse(player, TextUtil.replacePlaceholders(message, placeholders));
    }
    
    public List<String> parse(final Player player, final List<String> messages, final Map<String, String> placeholders) {
        final ArrayList<String> l = new ArrayList<String>();
        for (final String m : messages) {
            l.add(this.parse(player, m, placeholders));
        }
        return l;
    }
}
