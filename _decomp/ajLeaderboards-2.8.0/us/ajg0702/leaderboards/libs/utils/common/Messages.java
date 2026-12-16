// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.utils.common;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.ComponentSerializer;
import us.ajg0702.leaderboards.libs.configurate.ScopedConfigurationNode;
import us.ajg0702.leaderboards.libs.configurate.loader.AbstractConfigurationLoader;
import java.util.LinkedHashMap;
import com.google.common.collect.UnmodifiableIterator;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import net.md_5.bungee.api.chat.BaseComponent;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.Iterator;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationNode;
import us.ajg0702.leaderboards.libs.configurate.serialize.SerializationException;
import java.util.logging.Level;
import java.io.IOException;
import us.ajg0702.leaderboards.libs.configurate.yaml.NodeStyle;
import java.util.HashMap;
import com.google.common.collect.ImmutableMap;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.MiniMessage;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.Random;
import java.util.Map;
import java.util.logging.Logger;
import us.ajg0702.leaderboards.libs.configurate.CommentedConfigurationNode;
import us.ajg0702.leaderboards.libs.configurate.yaml.YamlConfigurationLoader;
import java.io.File;

public class Messages
{
    File msgFile;
    File pluginFolder;
    YamlConfigurationLoader loader;
    ConfigFile config;
    CommentedConfigurationNode msgs;
    Logger logger;
    Map<String, Object> defaultValues;
    Map<String, String> moving;
    private final Random random;
    private final LegacyComponentSerializer legacyComponentSerializer;
    private MiniMessage miniMessage;
    private static final ImmutableMap<String, String> colorReplacements;
    
    public Messages(final File pluginFolder, final Logger logger, final Map<String, Object> defaultValues, final Map<String, String> moving) {
        this.random = new Random();
        this.legacyComponentSerializer = LegacyComponentSerializer.legacySection();
        this.logger = logger;
        this.pluginFolder = pluginFolder;
        this.loadMessagesFile(this.defaultValues = defaultValues, this.moving = moving);
    }
    
    public Messages(final File pluginFolder, final Logger logger, final Map<String, Object> defaultValues) {
        this.random = new Random();
        this.legacyComponentSerializer = LegacyComponentSerializer.legacySection();
        this.logger = logger;
        this.pluginFolder = pluginFolder;
        this.loadMessagesFile(this.defaultValues = defaultValues, this.moving = new HashMap<String, String>());
    }
    
    private void loadMessagesFile(final Map<String, Object> defaultMessages, final Map<String, String> moving) {
        this.msgFile = new File(this.pluginFolder, "messages.yml");
        this.loader = ((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)YamlConfigurationLoader.builder()).file(this.msgFile).nodeStyle(NodeStyle.BLOCK).build();
        try {
            this.msgs = this.loader.load();
        }
        catch (final IOException e) {
            this.logger.severe("Unable to load messages file:");
            e.printStackTrace();
            return;
        }
        for (final String rkey : moving.keySet()) {
            final String[] key = rkey.split("\\.");
            if (!this.msgs.hasChild((Object[])key)) {
                continue;
            }
            final ConfigurationNode node = ((ScopedConfigurationNode<ConfigurationNode>)this.msgs).node((Object[])key);
            if (!node.isList()) {
                continue;
            }
            try {
                this.msgs.node(new Object[] { moving.get(rkey) }).set((Object)this.msgs.node((Object[])key).getList(String.class));
            }
            catch (final SerializationException e2) {
                this.logger.log(Level.SEVERE, "Unable to move message:", e2);
            }
        }
        for (final String key2 : defaultMessages.keySet()) {
            if (!this.msgs.hasChild((Object[])key2.split("\\."))) {
                try {
                    this.msgs.node((Object[])key2.split("\\.")).node(new Object[0]).set(defaultMessages.get(key2));
                }
                catch (final SerializationException e3) {
                    this.logger.log(Level.SEVERE, "Unable to set message in file:", e3);
                }
            }
        }
        try {
            this.loader.save(this.msgs);
        }
        catch (final IOException e) {
            this.logger.log(Level.SEVERE, "Unable to save messages file:", e);
        }
    }
    
    @Deprecated
    public String get(final String key) {
        String msg = this.msgs.node((Object[])key.split("\\.")).getString("&cMessage '" + key + "' does not exist!");
        msg = color(msg);
        return msg;
    }
    
    public String getRawString(final String key, final String... placeholders) {
        String msg = this.msgs.node((Object[])key.split("\\.")).getString("&cMessage '" + key + "' does not exist!");
        for (final String sr : placeholders) {
            final String placeholder = sr.split(":")[0];
            final String value = sr.replaceFirst(Matcher.quoteReplacement(placeholder + ":"), "");
            msg = msg.replaceAll("\\{" + Matcher.quoteReplacement(placeholder) + "}", value);
        }
        return msg;
    }
    
    public String getString(final String key, final String... placeholders) {
        String msg = this.msgs.node((Object[])key.split("\\.")).getString("&cMessage '" + key + "' does not exist!");
        msg = color(msg);
        for (final String sr : placeholders) {
            final String placeholder = sr.split(":")[0];
            final String value = sr.replaceFirst(Matcher.quoteReplacement(placeholder + ":"), "");
            msg = msg.replaceAll("\\{" + Matcher.quoteReplacement(placeholder) + "}", value);
        }
        return msg;
    }
    
    public List<String> getStringList(final String key, final String... placeholders) {
        List<String> msgs;
        try {
            if (this.hasMessage(key)) {
                msgs = this.msgs.node((Object[])key.split("\\.")).getList(String.class);
                if (msgs != null) {
                    msgs = new ArrayList<String>(msgs);
                }
            }
            else {
                msgs = new ArrayList<String>();
                msgs.add("&cMessage '" + key + "' does not exist!");
            }
        }
        catch (final SerializationException e) {
            this.logger.log(Level.WARNING, "List '" + key + "' must be all strings!", e);
            return new ArrayList<String>();
        }
        for (int i = 0; i < msgs.size(); ++i) {
            String msg = color(msgs.get(i));
            for (final String sr : placeholders) {
                final String placeholder = sr.split(":")[0];
                final String value = sr.replaceFirst(Matcher.quoteReplacement(placeholder + ":"), "");
                msg = msg.replaceAll("\\{" + Matcher.quoteReplacement(placeholder) + "}", value);
            }
            msgs.set(i, msg);
        }
        return msgs;
    }
    
    public List<String> getMMStringList(final String key, final String... placeholders) {
        final List<String> msgs = this.getStringList(key, placeholders);
        for (int i = 0; i < msgs.size(); ++i) {
            String msg = msgs.get(i);
            final Component component = ((ComponentSerializer<I, Component, String>)this.getMiniMessage()).deserialize(msg);
            msg = this.legacyComponentSerializer.serialize(component);
            msgs.set(i, msg);
        }
        return msgs;
    }
    
    public String getMMString(final String key, final String... placeholders) {
        String msg = this.getString(key, placeholders);
        final Component component = ((ComponentSerializer<I, Component, String>)this.getMiniMessage()).deserialize(msg);
        msg = this.legacyComponentSerializer.serialize(component);
        return msg;
    }
    
    public List<Component> getComponentList(final String key, final String... placeholders) {
        final List<Component> r = new ArrayList<Component>();
        final List<String> msgs = this.getStringList(key, placeholders);
        for (final String s : msgs) {
            r.add(this.toComponent(s));
        }
        return r;
    }
    
    public boolean hasMessage(final String key) {
        final ConfigurationNode node = ((ScopedConfigurationNode<ConfigurationNode>)this.msgs).node((Object[])key.split("\\."));
        return !node.virtual() && !node.isNull();
    }
    
    public Component getRandomFromList(final String key, final String... placeholders) {
        final List<String> msgs = this.getStringList(key, placeholders);
        final String msg = msgs.get(this.random.nextInt(msgs.size() - 1));
        return this.toComponent(msg);
    }
    
    public boolean isEmpty(final String key) {
        return this.getString(key, new String[0]).length() == 0;
    }
    
    public BaseComponent[] getBC(final String key, final String... placeholders) {
        return this.getBC(this.getComponent(key, placeholders));
    }
    
    public BaseComponent[] getBC(final Component component) {
        return BungeeComponentSerializer.get().serialize(component);
    }
    
    public Component getComponent(final String key, final String... placeholders) {
        final String m = this.getString(key, placeholders);
        return ((ComponentSerializer<I, Component, String>)this.getMiniMessage()).deserialize(m);
    }
    
    public MiniMessage getMiniMessage() {
        if (this.miniMessage == null) {
            this.miniMessage = MiniMessage.miniMessage();
        }
        return this.miniMessage;
    }
    
    public Component toComponent(final String message) {
        return ((ComponentSerializer<I, Component, String>)this.getMiniMessage()).deserialize(color(message));
    }
    
    public static String color(String msg) {
        for (final Map.Entry<String, String> entry : Messages.colorReplacements.entrySet()) {
            final String legacy = entry.getKey();
            final String mini = entry.getValue();
            msg = msg.replaceAll(Matcher.quoteReplacement("&" + legacy), Matcher.quoteReplacement(mini));
            msg = msg.replaceAll(Matcher.quoteReplacement('·' + legacy), Matcher.quoteReplacement(mini));
        }
        return msg;
    }
    
    public void reload() {
        this.loadMessagesFile(this.defaultValues, this.moving);
    }
    
    public CommentedConfigurationNode getRootNode() {
        return this.msgs;
    }
    
    public void save() {
        try {
            this.loader.save(this.msgs);
        }
        catch (final IOException e) {
            this.logger.log(Level.SEVERE, "Unable to save messages file:", e);
        }
    }
    
    public static Map<String, Object> makeDefaults(final Object... args) {
        final Map<String, Object> defaults = new LinkedHashMap<String, Object>();
        for (int i = 0; i < args.length; i += 2) {
            if (!(args[i] instanceof String)) {
                throw new IllegalArgumentException("Key must be string! It was " + args[i].toString());
            }
            if (i + 1 >= args.length) {
                throw new IllegalArgumentException("Odd arguments supplied! (must have a key and a value)");
            }
            defaults.put((String)args[i], args[i + 1]);
        }
        return defaults;
    }
    
    static {
        colorReplacements = new ImmutableMap.Builder().put((Object)"0", (Object)"<black>").put((Object)"1", (Object)"<dark_blue>").put((Object)"2", (Object)"<dark_green>").put((Object)"3", (Object)"<dark_aqua>").put((Object)"4", (Object)"<dark_red>").put((Object)"5", (Object)"<dark_purple>").put((Object)"6", (Object)"<gold>").put((Object)"7", (Object)"<gray>").put((Object)"8", (Object)"<dark_gray>").put((Object)"9", (Object)"<blue>").put((Object)"a", (Object)"<green>").put((Object)"b", (Object)"<aqua>").put((Object)"c", (Object)"<red>").put((Object)"d", (Object)"<light_purple>").put((Object)"e", (Object)"<yellow>").put((Object)"f", (Object)"<white>").put((Object)"k", (Object)"<magic>").put((Object)"l", (Object)"<bold>").put((Object)"m", (Object)"<strikethrough>").put((Object)"n", (Object)"<underlined>").put((Object)"o", (Object)"<italic>").put((Object)"r", (Object)"<reset>").build();
    }
}
