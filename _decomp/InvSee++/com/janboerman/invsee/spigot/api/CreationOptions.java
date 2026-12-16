// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import org.bukkit.Bukkit;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.logging.LogGranularity;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.logging.LogOptions;
import com.janboerman.invsee.spigot.api.template.Mirror;
import org.bukkit.plugin.Plugin;

public class CreationOptions<Slot> implements Cloneable
{
    private Plugin plugin;
    private Title title;
    private boolean offlinePlayerSupport;
    private Mirror<Slot> mirror;
    private boolean unknownPlayerSupport;
    private boolean bypassExempt;
    private LogOptions logOptions;
    private PlaceholderPalette placeholderPalette;
    
    CreationOptions(final Plugin plugin, final Title title, final boolean offlinePlayerSupport, final Mirror<Slot> mirror, final boolean unknownPlayerSupport, final boolean bypassExempt, final LogOptions logOptions, final PlaceholderPalette palette) {
        this.offlinePlayerSupport = true;
        this.unknownPlayerSupport = true;
        this.bypassExempt = false;
        this.logOptions = new LogOptions();
        this.placeholderPalette = PlaceholderPalette.empty();
        this.plugin = plugin;
        this.title = Objects.requireNonNull(title);
        this.offlinePlayerSupport = offlinePlayerSupport;
        this.mirror = Objects.requireNonNull(mirror);
        this.unknownPlayerSupport = unknownPlayerSupport;
        this.bypassExempt = bypassExempt;
        this.logOptions = Objects.requireNonNull(logOptions);
        this.placeholderPalette = palette;
    }
    
    public static <Slot> CreationOptions<Slot> of(final Plugin plugin, final Title title, final boolean offlinePlayerSupport, final Mirror<Slot> mirror, final boolean unknownPlayerSupport, final boolean bypassExempt, final LogOptions logOptions, final PlaceholderPalette placeholderPalette) {
        return new CreationOptions<Slot>(plugin, title, offlinePlayerSupport, mirror, unknownPlayerSupport, bypassExempt, logOptions, placeholderPalette);
    }
    
    @Deprecated
    public static <Slot> CreationOptions<Slot> of(final Title title, final boolean offlinePlayerSupport, final Mirror<Slot> mirror, final boolean unknownPlayerSupport) throws Exception {
        final Plugin plugin = (Plugin)JavaPlugin.getPlugin((Class)Class.forName("com.janboerman.invsee.spigot.InvseePlusPlus"));
        return new CreationOptions<Slot>(plugin, title, offlinePlayerSupport, mirror, unknownPlayerSupport, false, new LogOptions().withGranularity(LogGranularity.LOG_NEVER), PlaceholderPalette.empty());
    }
    
    @Deprecated
    public static <Slot> CreationOptions<Slot> of(final Title title, final boolean offlinePlayerSupport, final Mirror<Slot> mirror, final boolean unknownPlayerSupport, final boolean bypassExempt) throws Exception {
        final Plugin plugin = (Plugin)JavaPlugin.getPlugin((Class)Class.forName("com.janboerman.invsee.spigot.InvseePlusPlus"));
        return new CreationOptions<Slot>(plugin, title, offlinePlayerSupport, mirror, unknownPlayerSupport, bypassExempt, new LogOptions().withGranularity(LogGranularity.LOG_NEVER), PlaceholderPalette.empty());
    }
    
    @Deprecated
    public static <Slot> CreationOptions<Slot> of(final Plugin plugin, final Title title, final boolean offlinePlayerSupport, final Mirror<Slot> mirror, final boolean unknownPlayerSupport, final boolean bypassExempt, final LogOptions logOptions) {
        return new CreationOptions<Slot>(plugin, title, offlinePlayerSupport, mirror, unknownPlayerSupport, bypassExempt, logOptions, PlaceholderPalette.empty());
    }
    
    @Deprecated
    public static CreationOptions<PlayerInventorySlot> defaultMainInventory() {
        return defaultMainInventory(Bukkit.getPluginManager().getPlugin("InvseePlusPlus"));
    }
    
    public static CreationOptions<PlayerInventorySlot> defaultMainInventory(final Plugin plugin) {
        return new CreationOptions<PlayerInventorySlot>(plugin, Title.defaultMainInventory(), true, Mirror.defaultPlayerInventory(), true, false, new LogOptions(), PlaceholderPalette.empty());
    }
    
    @Deprecated
    public static CreationOptions<EnderChestSlot> defaultEnderInventory() {
        return defaultEnderInventory(Bukkit.getPluginManager().getPlugin("InvseePlusPlus"));
    }
    
    public static CreationOptions<EnderChestSlot> defaultEnderInventory(final Plugin plugin) {
        return new CreationOptions<EnderChestSlot>(plugin, Title.defaultEnderInventory(), true, Mirror.defaultEnderChest(), true, false, new LogOptions(), PlaceholderPalette.empty());
    }
    
    public CreationOptions<Slot> clone() {
        return new CreationOptions<Slot>(this.getPlugin(), this.getTitle(), this.isOfflinePlayerSupported(), this.getMirror(), this.isUnknownPlayerSupported(), this.canBypassExemptedPlayers(), this.getLogOptions().clone(), this.getPlaceholderPalette());
    }
    
    public CreationOptions<Slot> withPlugin(final Plugin plugin) {
        this.plugin = Objects.requireNonNull(plugin, "plugin cannot be null");
        return this;
    }
    
    public CreationOptions<Slot> withTitle(final Title title) {
        this.title = Objects.requireNonNull(title, "title cannot be null");
        return this;
    }
    
    public CreationOptions<Slot> withTitle(final String title) {
        return this.withTitle(Title.of(title));
    }
    
    public CreationOptions<Slot> withOfflinePlayerSupport(final boolean offlinePlayerSupport) {
        this.offlinePlayerSupport = offlinePlayerSupport;
        return this;
    }
    
    public CreationOptions<Slot> withMirror(final Mirror<Slot> mirror) {
        this.mirror = Objects.requireNonNull(mirror, "mirror cannot be null");
        return this;
    }
    
    public CreationOptions<Slot> withUnknownPlayerSupport(final boolean unknownPlayerSupport) {
        this.unknownPlayerSupport = unknownPlayerSupport;
        return this;
    }
    
    public CreationOptions<Slot> withBypassExemptedPlayers(final boolean bypassExemptedPlayers) {
        this.bypassExempt = bypassExemptedPlayers;
        return this;
    }
    
    public CreationOptions<Slot> withLogOptions(final LogOptions logOptions) {
        this.logOptions = Objects.requireNonNull(logOptions, "logOptions cannot be null");
        return this;
    }
    
    public CreationOptions<Slot> withPlaceholderPalette(final PlaceholderPalette placeholderPalette) {
        this.placeholderPalette = placeholderPalette;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CreationOptions)) {
            return false;
        }
        final CreationOptions<?> that = (CreationOptions<?>)o;
        return this.getPlugin().equals((Object)that.getPlugin()) && this.getTitle().equals(that.getTitle()) && this.isOfflinePlayerSupported() == that.isOfflinePlayerSupported() && this.getMirror() == that.getMirror() && this.isUnknownPlayerSupported() == that.isUnknownPlayerSupported() && this.canBypassExemptedPlayers() == that.canBypassExemptedPlayers() && Objects.equals(this.getLogOptions(), that.getLogOptions()) && Objects.equals(this.getPlaceholderPalette(), that.getPlaceholderPalette());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getPlugin(), this.getTitle(), this.isOfflinePlayerSupported(), this.getMirror(), this.isUnknownPlayerSupported(), this.getLogOptions(), this.getPlaceholderPalette());
    }
    
    @Override
    public String toString() {
        return "CreationOptions{plugin=" + this.getPlugin() + ",title=" + this.getTitle() + ",offlinePlayerSupport=" + this.isOfflinePlayerSupported() + ",mirror=" + this.getMirror() + ",unknownPlayerSupport=" + this.isUnknownPlayerSupported() + ",bypassExempt=" + this.canBypassExemptedPlayers() + ",logOptions=" + this.getLogOptions() + ",placeholderPalette=" + this.getPlaceholderPalette() + "}";
    }
    
    public Plugin getPlugin() {
        if (this.plugin == null) {
            try {
                this.plugin = (Plugin)JavaPlugin.getPlugin((Class)Class.forName("com.janboerman.invsee.spigot.InvseePlusPlus"));
            }
            catch (final ClassNotFoundException e) {
                throw new RuntimeException("Woops, I screwed up severely. Please report this issue (including stack trace) at https://github.com/Jannyboy11/InvSee-plus-plus", e);
            }
        }
        return this.plugin;
    }
    
    public Title getTitle() {
        return this.title;
    }
    
    public boolean isOfflinePlayerSupported() {
        return this.offlinePlayerSupport;
    }
    
    public Mirror<Slot> getMirror() {
        return this.mirror;
    }
    
    public boolean isUnknownPlayerSupported() {
        return this.unknownPlayerSupport;
    }
    
    public boolean canBypassExemptedPlayers() {
        return this.bypassExempt;
    }
    
    public LogOptions getLogOptions() {
        return this.logOptions;
    }
    
    public PlaceholderPalette getPlaceholderPalette() {
        return this.placeholderPalette;
    }
}
