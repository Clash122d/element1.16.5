// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dependencyChecker;

import java.util.Optional;
import org.bukkit.plugin.Plugin;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;

public class DependencyChecker
{
    List<PluginRequirement> requirements;
    DependencyListeners listeners;
    
    public DependencyChecker() {
        this.requirements = new ArrayList<PluginRequirement>();
        this.listeners = new DependencyListeners();
    }
    
    public DependencyChecker addDependency(final String pluginId, final Consumer<PluginRequirement.PluginRequirementBuilder> builder) {
        final PluginRequirement.PluginRequirementBuilder requirementBuilder = PluginRequirement.of(pluginId);
        builder.accept(requirementBuilder);
        this.requirements.add(requirementBuilder.build());
        return this;
    }
    
    public DependencyChecker addListener(final DependencyListener listener) {
        this.listeners.addDependencyListener(listener);
        return this;
    }
    
    public void handleDependencies() {
        this.requirements.stream().peek(x -> {
            final Optional<Plugin> requiredPlugin = x.getRequiredPlugin();
            if (!x.isOptional() && requiredPlugin.isEmpty()) {
                throw new UnsatisfiedDependencyException(x);
            }
        }).forEach(requirement -> {
            final Optional<Plugin> requiredPlugin2 = requirement.getRequiredPlugin();
            requirement.adaptPlugin(requiredPlugin2.orElse(null)).ifPresent(adapter -> this.listeners.handleAdapter(requirement.getRequirementAdapter().getAdapterClass(), adapter));
        });
    }
}
