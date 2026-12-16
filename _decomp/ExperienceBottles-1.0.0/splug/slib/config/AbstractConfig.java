// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractConfig<T extends JavaPlugin>
{
    private final T plugin;
    private final FileConfiguration cfg;
    private final String pluginName;
    private final Map<String, String> messages;
    
    public AbstractConfig(final T plugin) {
        this.messages = new HashMap<String, String>();
        plugin.saveDefaultConfig();
        this.plugin = plugin;
        this.cfg = plugin.getConfig();
        this.pluginName = plugin.getName();
        this.parseMessages(this.cfg.getConfigurationSection("messages"));
    }
    
    public AbstractConfig(final T plugin, final String pluginName) {
        this.messages = new HashMap<String, String>();
        plugin.saveDefaultConfig();
        this.plugin = plugin;
        this.cfg = plugin.getConfig();
        this.pluginName = pluginName;
        this.parseMessages(this.cfg.getConfigurationSection("messages"));
    }
    
    private void parseMessages(final ConfigurationSection messagesSection) {
        this.messages.put("version", this.plugin.getDescription().getVersion());
        if (messagesSection == null) {
            return;
        }
        String path = messagesSection.getCurrentPath();
        if (path == null) {
            return;
        }
        path = path.replace("messages.", "");
        final String pluginFormat = "§8[§6%s§8]".formatted(this.pluginName);
        for (final String component : messagesSection.getKeys(false)) {
            if (messagesSection.isConfigurationSection(component)) {
                this.parseMessages(messagesSection.getConfigurationSection(component));
            }
            else {
                final String message = messagesSection.getString(component);
                if (message == null) {
                    continue;
                }
                this.messages.put("%s.%s".formatted(path, component), message.replace("%plugin%", pluginFormat));
            }
        }
    }
    
    protected void log(final String logInfo) {
        this.plugin.getLogger().warning("§f[§6\u041a\u043e\u043d\u0444\u0438\u0433§f] §c%s".formatted(logInfo));
    }
    
    protected void log(final String logInfo, final ConfigurationSection section) {
        this.plugin.getLogger().warning("§f[§6\u041a\u043e\u043d\u0444\u0438\u0433§f] §c%s §f| \u043f\u0443\u0442\u044c: %s".formatted(logInfo, section.getCurrentPath()));
    }
    
    public String getMsgByKey(final String key) {
        return (this.messages.get(key) != null) ? this.messages.get(key) : "§8[§6%s§8] §c\u041d\u0435\u0437\u0430\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u043e\u0432\u0430\u043d\u043d\u043e\u0435 \u0432 \u043a\u043e\u043d\u0444\u0438\u0433\u0435 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435 §f| \u043a\u043b\u044e\u0447: %s".formatted(this.pluginName, key);
    }
    
    public Component getCompMsgByKey(final String key) {
        return (Component)Component.text((this.messages.get(key) != null) ? this.messages.get(key) : "§8[§6%s§8] §c\u041d\u0435\u0437\u0430\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u043e\u0432\u0430\u043d\u043d\u043e\u0435 \u0432 \u043a\u043e\u043d\u0444\u0438\u0433\u0435 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435 §f| \u043a\u043b\u044e\u0447: %s".formatted(this.pluginName, key));
    }
    
    @Generated
    public T getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public FileConfiguration getCfg() {
        return this.cfg;
    }
    
    @Generated
    public String getPluginName() {
        return this.pluginName;
    }
    
    @Generated
    public Map<String, String> getMessages() {
        return this.messages;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbstractConfig)) {
            return false;
        }
        final AbstractConfig<?> other = (AbstractConfig<?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$plugin = this.getPlugin();
        final Object other$plugin = other.getPlugin();
        Label_0065: {
            if (this$plugin == null) {
                if (other$plugin == null) {
                    break Label_0065;
                }
            }
            else if (this$plugin.equals(other$plugin)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$cfg = this.getCfg();
        final Object other$cfg = other.getCfg();
        Label_0102: {
            if (this$cfg == null) {
                if (other$cfg == null) {
                    break Label_0102;
                }
            }
            else if (this$cfg.equals(other$cfg)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$pluginName = this.getPluginName();
        final Object other$pluginName = other.getPluginName();
        Label_0139: {
            if (this$pluginName == null) {
                if (other$pluginName == null) {
                    break Label_0139;
                }
            }
            else if (this$pluginName.equals(other$pluginName)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$messages = this.getMessages();
        final Object other$messages = other.getMessages();
        if (this$messages == null) {
            if (other$messages == null) {
                return true;
            }
        }
        else if (this$messages.equals(other$messages)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbstractConfig;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $plugin = this.getPlugin();
        result = result * 59 + (($plugin == null) ? 43 : $plugin.hashCode());
        final Object $cfg = this.getCfg();
        result = result * 59 + (($cfg == null) ? 43 : $cfg.hashCode());
        final Object $pluginName = this.getPluginName();
        result = result * 59 + (($pluginName == null) ? 43 : $pluginName.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AbstractConfig(plugin=" + String.valueOf(this.getPlugin()) + ", cfg=" + String.valueOf(this.getCfg()) + ", pluginName=" + this.getPluginName() + ", messages=" + String.valueOf(this.getMessages());
    }
}
