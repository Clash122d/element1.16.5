// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch.vulkan;

import lombok.Generated;
import java.util.HashSet;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Bukkit;
import java.time.Duration;
import java.util.stream.Stream;
import java.util.Iterator;
import java.util.Objects;
import org.bukkit.event.EventHandler;
import java.util.Set;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.PatchDebugger;
import com.projectkorra.projectkorra.ActiveAbilityManager;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.util.function.Predicate;
import java.util.Collection;
import org.bukkit.event.Listener;

public class VulcanListener implements Listener
{
    private final Collection<ExclusionRule> rules;
    private final Collection<Predicate<VulcanFlagEvent>> tempBypassDetectors;
    
    @EventHandler
    public void onVulcanFlag(final VulcanFlagEvent event) {
        final String check = event.getCheck().getName();
        final Player player = event.getPlayer();
        final Set<String> activeAbilities = ActiveAbilityManager.instance.activeAbilities(player);
        final String playerName = player.getName();
        PatchDebugger.instance.debug("""
                                     Vulkan flag detected:
                                     === Check: %s
                                     === Player: %s
                                     === Active abilities: %s""", check, playerName, activeAbilities.toString());
        if (this.tempBypassDetectors.stream().anyMatch(bypassDetector -> bypassDetector.test(event)) || activeAbilities.stream().anyMatch(activeAbility -> this.shouldBeCancelled(activeAbility, check))) {
            event.setCancelled(true);
            PatchDebugger.instance.debug("Cancelled Vulcan flag %s for player %s", check, playerName);
        }
    }
    
    private boolean shouldBeCancelled(final String activeAbility, final String check) {
        for (final ExclusionRule rule : this.rules) {
            if (rule.ability().equalsIgnoreCase(activeAbility)) {
                final Stream<String> stream = rule.checks().stream();
                Objects.requireNonNull(check);
                return stream.anyMatch(check::equalsIgnoreCase);
            }
        }
        return false;
    }
    
    protected void registerRule(final String ability, final Collection<String> checks) {
        this.rules.add(new ExclusionRule(ability, checks));
    }
    
    void applyBypass(final Predicate<VulcanFlagEvent> bypassDetector) {
        this.tempBypassDetectors.add(bypassDetector);
    }
    
    void removeBypass(final Predicate<VulcanFlagEvent> bypassDetector) {
        this.tempBypassDetectors.remove(bypassDetector);
    }
    
    void applyTempBypass(final Duration bypassTime, final Predicate<VulcanFlagEvent> bypassDetector) {
        this.applyBypass(bypassDetector);
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> this.removeBypass(bypassDetector), bypassTime.toSeconds() * 20L);
    }
    
    @Generated
    public VulcanListener() {
        this.rules = new HashSet<ExclusionRule>(16, 0.25f);
        this.tempBypassDetectors = new HashSet<Predicate<VulcanFlagEvent>>(16, 0.25f);
    }
}
