// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.policies.removal;

import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.List;

public class CompositeRemovalPolicy implements RemovalPolicy
{
    private final List<RemovalPolicy> policies;
    private final CoreAbility ability;
    
    public CompositeRemovalPolicy(final CoreAbility ability, final List<RemovalPolicy> policies) {
        this.policies = policies;
        this.ability = ability;
    }
    
    public CompositeRemovalPolicy(final CoreAbility ability, final RemovalPolicy... policies) {
        this.policies = new ArrayList<RemovalPolicy>(Arrays.asList(policies));
        this.ability = ability;
    }
    
    @Override
    public boolean shouldRemove() {
        if (this.policies.isEmpty()) {
            return false;
        }
        for (final RemovalPolicy policy : this.policies) {
            if (policy.shouldRemove()) {
                return true;
            }
        }
        return false;
    }
    
    public void load(final ConfigurationSection config, final String prefix) {
        if (this.policies.isEmpty()) {
            return;
        }
        final String pathPrefix = prefix + ".RemovalPolicy.";
        final Iterator<RemovalPolicy> iterator = this.policies.iterator();
        while (iterator.hasNext()) {
            final RemovalPolicy policy = iterator.next();
            final ConfigurationSection section = config.getConfigurationSection(pathPrefix + policy.getName());
            if (section != null) {
                final boolean enabled = section.getBoolean("Enabled");
                if (!enabled) {
                    iterator.remove();
                }
                else {
                    policy.load(section);
                }
            }
        }
    }
    
    @Override
    public void load(final ConfigurationSection config) {
        if (this.policies.isEmpty()) {
            return;
        }
        final String element = this.ability.getElement().getName();
        final String abilityName = this.ability.getName();
        this.load(config, "Abilities." + element + "." + abilityName);
    }
    
    public void addPolicy(final RemovalPolicy policy) {
        this.policies.add(policy);
    }
    
    public void removePolicyType(final Class<? extends RemovalPolicy> type) {
        this.policies.removeIf(policy -> type.isAssignableFrom(policy.getClass()));
    }
    
    @Override
    public String getName() {
        return "Composite";
    }
}
