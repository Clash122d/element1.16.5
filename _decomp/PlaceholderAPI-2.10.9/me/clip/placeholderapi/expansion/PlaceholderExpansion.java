// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.expansion;

import org.jetbrains.annotations.ApiStatus;
import java.util.Objects;
import org.jetbrains.annotations.Contract;
import org.bukkit.configuration.ConfigurationSection;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import org.bukkit.Bukkit;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderHook;

public abstract class PlaceholderExpansion extends PlaceholderHook
{
    @NotNull
    public abstract String getIdentifier();
    
    @NotNull
    public abstract String getAuthor();
    
    @NotNull
    public abstract String getVersion();
    
    @NotNull
    public String getName() {
        return this.getIdentifier();
    }
    
    @Nullable
    public String getRequiredPlugin() {
        return this.getPlugin();
    }
    
    @NotNull
    public List<String> getPlaceholders() {
        return Collections.emptyList();
    }
    
    public boolean persist() {
        return false;
    }
    
    public final boolean isRegistered() {
        return this.getPlaceholderAPI().getLocalExpansionManager().findExpansionByIdentifier(this.getIdentifier()).map(it -> it.equals(this)).orElse(false);
    }
    
    public boolean canRegister() {
        return this.getRequiredPlugin() == null || Bukkit.getPluginManager().getPlugin(this.getRequiredPlugin()) != null;
    }
    
    public boolean register() {
        return this.getPlaceholderAPI().getLocalExpansionManager().register(this);
    }
    
    public final boolean unregister() {
        return this.getPlaceholderAPI().getLocalExpansionManager().unregister(this);
    }
    
    @NotNull
    public final PlaceholderAPIPlugin getPlaceholderAPI() {
        return PlaceholderAPIPlugin.getInstance();
    }
    
    @Nullable
    public final ConfigurationSection getConfigSection() {
        return this.getPlaceholderAPI().getConfig().getConfigurationSection("expansions." + this.getIdentifier());
    }
    
    @Nullable
    public final ConfigurationSection getConfigSection(@NotNull final String path) {
        final ConfigurationSection section = this.getConfigSection();
        return (section == null) ? null : section.getConfigurationSection(path);
    }
    
    @Nullable
    @Contract("_, !null -> !null")
    public final Object get(@NotNull final String path, final Object def) {
        final ConfigurationSection section = this.getConfigSection();
        return (section == null) ? def : section.get(path, def);
    }
    
    public final int getInt(@NotNull final String path, final int def) {
        final ConfigurationSection section = this.getConfigSection();
        return (section == null) ? def : section.getInt(path, def);
    }
    
    public final long getLong(@NotNull final String path, final long def) {
        final ConfigurationSection section = this.getConfigSection();
        return (section == null) ? def : section.getLong(path, def);
    }
    
    public final double getDouble(@NotNull final String path, final double def) {
        final ConfigurationSection section = this.getConfigSection();
        return (section == null) ? def : section.getDouble(path, def);
    }
    
    @Nullable
    @Contract("_, !null -> !null")
    public final String getString(@NotNull final String path, @Nullable final String def) {
        final ConfigurationSection section = this.getConfigSection();
        return (section == null) ? def : section.getString(path, def);
    }
    
    @NotNull
    public final List<String> getStringList(@NotNull final String path) {
        final ConfigurationSection section = this.getConfigSection();
        return (section == null) ? Collections.emptyList() : section.getStringList(path);
    }
    
    public final boolean configurationContains(@NotNull final String path) {
        final ConfigurationSection section = this.getConfigSection();
        return section != null && section.contains(path);
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PlaceholderExpansion)) {
            return false;
        }
        final PlaceholderExpansion expansion = (PlaceholderExpansion)o;
        return this.getIdentifier().equals(expansion.getIdentifier()) && this.getAuthor().equals(expansion.getAuthor()) && this.getVersion().equals(expansion.getVersion());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.getIdentifier(), this.getAuthor(), this.getVersion());
    }
    
    @Override
    public final String toString() {
        return String.format("PlaceholderExpansion[name: '%s', author: '%s', version: '%s']", this.getName(), this.getAuthor(), this.getVersion());
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public String getPlugin() {
        return null;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public String getDescription() {
        return null;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "2.11.0")
    public String getLink() {
        return null;
    }
}
