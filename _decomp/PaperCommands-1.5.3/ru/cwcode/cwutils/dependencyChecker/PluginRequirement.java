// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dependencyChecker;

import java.util.NoSuchElementException;
import java.util.function.Supplier;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.cwutils.server.ServerUtils;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;

public class PluginRequirement
{
    private final String pluginId;
    private final String versionMin;
    private final String versionMax;
    private final boolean optional;
    private final RequirementAdapter<?> requirementAdapter;
    
    PluginRequirement(final String pluginId, final String versionMin, final String versionMax, final boolean optional, @Nullable final RequirementAdapter<?> requirementAdapter) {
        this.pluginId = pluginId;
        this.versionMin = versionMin;
        this.versionMax = versionMax;
        this.optional = optional;
        this.requirementAdapter = requirementAdapter;
    }
    
    public static PluginRequirementBuilder of(final String pluginId) {
        return new PluginRequirementBuilder(pluginId);
    }
    
    @Override
    public String toString() {
        return "PluginRequirement{pluginId='" + this.pluginId + "', versionMin='" + this.versionMin + "', versionMax='" + this.versionMax + "', optional=" + this.optional;
    }
    
    public Optional<Plugin> getRequiredPlugin() {
        return Optional.ofNullable(Bukkit.getPluginManager().getPlugin(this.pluginId)).filter(this::isVersionAcceptable);
    }
    
    public String getProvidedVersion() {
        return this.getPlugin().map(x -> x.getDescription().getVersion()).orElse("absent");
    }
    
    public Optional<Object> adaptPlugin(final Plugin plugin) {
        if (this.requirementAdapter == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.requirementAdapter.adapt(plugin));
    }
    
    public int versionMinNum() {
        return ServerUtils.getVersionWeight(this.versionMin);
    }
    
    public int versionMaxNum() {
        return ServerUtils.getVersionWeight(this.versionMax);
    }
    
    public boolean isOptional() {
        return this.optional;
    }
    
    public RequirementAdapter<?> getRequirementAdapter() {
        return this.requirementAdapter;
    }
    
    @NotNull
    private Optional<Plugin> getPlugin() {
        return Optional.ofNullable(Bukkit.getPluginManager().getPlugin(this.pluginId));
    }
    
    private boolean isVersionAcceptable(final Plugin plugin) {
        final int currentVersion = ServerUtils.getVersionWeight(plugin.getDescription().getVersion());
        return (this.versionMinNum() == 0 || currentVersion >= this.versionMinNum()) && (this.versionMaxNum() == 0 || currentVersion <= this.versionMaxNum());
    }
    
    public static class PluginRequirementBuilder
    {
        private final String pluginId;
        private String versionMin;
        private String versionMax;
        private boolean optional;
        private RequirementAdapter<?> requirementAdapter;
        
        PluginRequirementBuilder(final String pluginId) {
            this.versionMin = "any";
            this.versionMax = "any";
            this.optional = false;
            this.pluginId = pluginId;
        }
        
        public PluginRequirementBuilder versionMin(final String versionMin) {
            this.versionMin = versionMin;
            return this;
        }
        
        public PluginRequirementBuilder versionMax(final String versionMax) {
            this.versionMax = versionMax;
            return this;
        }
        
        public PluginRequirementBuilder optional(final boolean optional) {
            this.optional = optional;
            return this;
        }
        
        public PluginRequirementBuilder optional() {
            return this.optional(true);
        }
        
        public <T> PluginRequirementBuilder adapter(final Class<T> clazz, final Function<Plugin, T> adapter, final Supplier<T> absentPluginAdapter) {
            this.requirementAdapter = new RequirementAdapter<Object>(clazz, adapter, absentPluginAdapter);
            return this;
        }
        
        public <T> PluginRequirementBuilder adapter(final Class<T> clazz, final Function<Plugin, T> adapter) {
            this.requirementAdapter = new RequirementAdapter<Object>(clazz, adapter, () -> {
                new NoSuchElementException(String.format("Plugin %s is required", this.pluginId));
                throw;
            });
            return this;
        }
        
        public PluginRequirement build() {
            return new PluginRequirement(this.pluginId, this.versionMin, this.versionMax, this.optional, this.requirementAdapter);
        }
    }
}
