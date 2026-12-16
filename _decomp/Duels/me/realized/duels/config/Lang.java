// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config;

import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.util.Loadable;
import me.realized.duels.util.Log;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import java.util.Set;
import java.util.Iterator;
import java.util.regex.Pattern;
import me.realized.duels.util.StringUtil;
import java.util.List;
import org.bukkit.configuration.MemorySection;
import me.realized.duels.util.config.convert.Converter;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.HashMap;
import java.util.Map;
import me.realized.duels.util.Reloadable;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.config.AbstractConfiguration;

public class Lang extends AbstractConfiguration<DuelsPlugin> implements Reloadable
{
    private final Config config;
    private final Map<String, String> messages;
    
    public Lang(final DuelsPlugin plugin) {
        super(plugin, "lang");
        this.messages = new HashMap<String, String>();
        this.config = plugin.getConfiguration();
    }
    
    @Override
    protected void loadValues(FileConfiguration configuration) throws Exception {
        if (configuration.getInt("config-version", 0) < this.getLatestVersion()) {
            configuration = this.convert(null);
        }
        final Map<String, String> strings = new HashMap<String, String>();
        Object value = null;
        for (String key : configuration.getKeys(true)) {
            if (key.equals("config-version")) {
                continue;
            }
            if (key.startsWith(".")) {
                key = key.substring(1);
            }
            value = configuration.get(key);
            if (value == null) {
                continue;
            }
            if (value instanceof MemorySection) {
                continue;
            }
            final String message = (value instanceof List) ? StringUtil.fromList((List<?>)value) : value.toString();
            if (key.startsWith("STRINGS")) {
                final String[] args = key.split(Pattern.quote("."));
                strings.put(args[args.length - 1], message);
            }
            else {
                this.messages.put(key, message);
            }
        }
        this.messages.replaceAll((key, value) -> {
            strings.entrySet().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Map.Entry<String, String> entry = iterator2.next();
                final String placeholder = "{" + (String)entry.getKey();
                if (StringUtil.containsIgnoreCase(value, placeholder)) {
                    value = value.replaceAll("(?i)" + Pattern.quote(placeholder), (String)entry.getValue());
                }
            }
            return value;
        });
    }
    
    @Override
    protected Set<String> transferredSections() {
        return Sets.newHashSet((Object[])new String[] { "STRINGS" });
    }
    
    @Override
    public void handleUnload() {
        this.messages.clear();
    }
    
    private String getRawMessage(final String key) {
        final String message = this.messages.get(key);
        if (message == null) {
            Log.error((Loadable)this, "Failed to load message: provided key '" + key + "' has no assigned value");
            return null;
        }
        return message.isEmpty() ? null : message;
    }
    
    public String getMessage(final String key) {
        final String message = this.getRawMessage(key);
        return (message != null) ? StringUtil.color(message) : null;
    }
    
    private String replace(String message, Object... replacers) {
        if (replacers.length == 1 && replacers[0] instanceof Object[]) {
            replacers = (Object[])replacers[0];
        }
        for (int i = 0; i < replacers.length && i + 1 < replacers.length; i += 2) {
            message = message.replace("%" + replacers[i].toString(), (CharSequence)String.valueOf(replacers[i + 1]));
        }
        return message;
    }
    
    public String getMessage(final String key, final Object... replacers) {
        final String message = this.getMessage(key);
        return (message != null) ? this.replace(message, replacers) : null;
    }
    
    public void sendMessage(final CommandSender receiver, final String key, final Object... replacers) {
        final String message = this.getRawMessage(key);
        if (message == null) {
            return;
        }
        if (receiver instanceof final Player player) {
            this.config.playSound(player, message);
        }
        receiver.sendMessage(StringUtil.color(this.replace(message, replacers)));
    }
    
    public void sendMessage(final Collection<? extends CommandSender> senders, final String key, final Object... replacers) {
        senders.forEach(player -> this.sendMessage(player, key, replacers));
    }
}
