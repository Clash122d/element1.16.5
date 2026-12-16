// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import java.util.HashSet;
import com.projectkorra.projectkorra.event.AbilityEndEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.patch.PatchDebugger;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.patch.PatchConfig;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import java.util.Set;
import org.bukkit.entity.Player;
import java.time.Duration;
import java.util.Map;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class ActiveAbilityManager implements Listener
{
    public static final ActiveAbilityManager instance;
    private final Plugin plugin;
    private final Map<String, Duration> abilityEndDelays;
    private final Map<Player, Set<String>> activeAbilities;
    
    public ActiveAbilityManager() {
        this.plugin = (Plugin)ProjectKorra.plugin;
        this.abilityEndDelays = (Map<String, Duration>)FastMap.newMap();
        this.activeAbilities = (Map<Player, Set<String>>)FastMap.newMap();
        final FileConfiguration config = PatchConfig.getConfig();
        for (String abilityName : config.getConfigurationSection("active-ability-handler.abilityEndDelays").getKeys(false)) {
            this.abilityEndDelays.put(abilityName, Duration.ofSeconds(config.getInt("active-ability-handler.abilityEndDelays." + abilityName)));
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onAbilityStart(final AbilityStartEvent event) {
        final Ability ability = event.getAbility();
        final Player player = ability.getPlayer();
        final String abilityName = ability.getName();
        this.activeAbilities(player).add(abilityName);
        PatchDebugger.instance.debug("Ability start event: %s for player %s", abilityName, player.getName());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAbilityEnd(final AbilityEndEvent event) {
        final Ability ability = event.getAbility();
        final Player player = ability.getPlayer();
        final String abilityName = ability.getName();
        final Duration delay = this.abilityEndDelays.get(abilityName);
        final Runnable task = () -> this.activeAbilities(player).remove(abilityName);
        if (delay != null) {
            this.plugin.getServer().getScheduler().runTaskLater(this.plugin, task, delay.toMillis() / 50L);
        }
        else {
            task.run();
        }
        PatchDebugger.instance.debug("Ability end event: %s for player %s", abilityName, player.getName());
    }
    
    public Set<String> activeAbilities(final Player player) {
        return this.activeAbilities.computeIfAbsent(player, p -> new HashSet(8, 0.25f));
    }
    
    static {
        instance = new ActiveAbilityManager();
    }
}
