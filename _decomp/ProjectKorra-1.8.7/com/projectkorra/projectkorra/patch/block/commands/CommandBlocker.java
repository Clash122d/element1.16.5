// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch.block.commands;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ActiveAbilityManager;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.Collection;
import com.projectkorra.projectkorra.patch.PatchConfig;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.event.Listener;

public class CommandBlocker implements Listener
{
    private final Set<BlockingRule> rules;
    
    public CommandBlocker() {
        this.rules = new HashSet<BlockingRule>(16, 0.25f);
        final FileConfiguration config = PatchConfig.getConfig();
        for (String abilityName : config.getConfigurationSection("command-blocker").getKeys(false)) {
            this.rules.add(new BlockingRule(abilityName, config.getStringList("command-blocker." + abilityName + ".blocked"), config.getString("command-blocker." + abilityName + ".message")));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        final Player player = event.getPlayer();
        final Set<String> activeAbilities = ActiveAbilityManager.instance.activeAbilities(player);
        final String command = event.getMessage();
        for (final String activeAbility : activeAbilities) {
            for (final BlockingRule rule : this.rules) {
                if (rule.abilityName.equalsIgnoreCase(activeAbility)) {
                    for (final String blockedCommand : rule.commands) {
                        if (command.startsWith(blockedCommand)) {
                            event.setCancelled(true);
                            player.sendMessage(rule.message);
                        }
                    }
                }
            }
        }
    }
    
    record BlockingRule(String abilityName, Collection<String> commands, String message) {}
}
