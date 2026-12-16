// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.yml;

import org.bukkit.configuration.ConfigurationSection;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.HashSet;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;
import ru.abstractcoder.abstractcooldown.handle.ProcessableCommand;
import java.util.Set;
import ru.abstractcoder.abstractcooldown.handle.ProcessableCommandFactory;

public class MainConfig extends YmlConfig
{
    private final ProcessableCommandFactory processableCommandFactory;
    private final Set<ProcessableCommand> processableCommandSet;
    private List<String> groupPriorities;
    
    public MainConfig(final JavaPlugin plugin, final ProcessableCommandFactory processableCommandFactory) {
        super(plugin, "config", true);
        this.processableCommandSet = new HashSet<ProcessableCommand>();
        this.processableCommandFactory = processableCommandFactory;
        this.update();
    }
    
    private void update() {
        if (this.isUsingVault()) {
            this.groupPriorities = (this.yml.isList("groupPriorities") ? ((List)this.yml.getStringList("groupPriorities").stream().map(String::toLowerCase).collect(Collectors.toList())) : new ArrayList<String>());
        }
        this.processableCommandSet.clear();
        final ConfigurationSection commandsSection = this.yml.getConfigurationSection("commands");
        commandsSection.getKeys(false).forEach(key -> this.processableCommandSet.add(this.processableCommandFactory.createProcessableCommand(key, commandsSection.getConfigurationSection(key))));
    }
    
    @Override
    public void reload() {
        super.reload();
        this.update();
    }
    
    public Set<ProcessableCommand> getProcessableCommandSet() {
        return this.processableCommandSet;
    }
    
    public boolean isUsingVault() {
        return this.yml.getBoolean("useVault");
    }
    
    public List<String> getGroupPriorities() {
        return this.groupPriorities;
    }
    
    public int getGroupPriority(final String group) {
        for (int i = 0; i < this.groupPriorities.size(); ++i) {
            if (this.groupPriorities.get(i).equals(group)) {
                return this.groupPriorities.size() - i;
            }
        }
        return 0;
    }
}
