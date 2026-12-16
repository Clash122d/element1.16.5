// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.custom.registry;

import org.bukkit.plugin.java.PluginClassLoader;
import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.block.custom.impl.MissingCustomBlock;
import org.by1337.blib.BLib;
import java.util.function.Function;
import org.bukkit.plugin.Plugin;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import org.by1337.blib.block.custom.CustomBlock;
import org.by1337.blib.util.SpacedNameKey;
import java.util.Map;

public class BlockRegistry
{
    private static BlockRegistry instance;
    private final Map<SpacedNameKey, CustomBlock> LOOKUP;
    private final Map<String, Set<SpacedNameKey>> LOOKUP_BY_PLUGIN;
    
    private BlockRegistry() {
        this.LOOKUP = new HashMap<SpacedNameKey, CustomBlock>();
        this.LOOKUP_BY_PLUGIN = new HashMap<String, Set<SpacedNameKey>>();
    }
    
    public void register(final SpacedNameKey spacedNameKey, final CustomBlock type) {
        final Plugin plugin = getPlugin(type.getClass());
        if (this.LOOKUP.containsKey(spacedNameKey)) {
            plugin.getLogger().severe("Failed to register custom block!");
            throw new IllegalStateException("Failed to register custom block! id: " + String.valueOf(spacedNameKey) + " block: " + type.getClass().getCanonicalName());
        }
        this.LOOKUP.put(spacedNameKey, type);
        this.LOOKUP_BY_PLUGIN.computeIfAbsent(plugin.getName(), k -> new HashSet()).add(spacedNameKey);
    }
    
    public CustomBlock getCustomBlockOr(final SpacedNameKey id, final Function<SpacedNameKey, CustomBlock> block) {
        final CustomBlock type = this.LOOKUP.get(id);
        if (type == null) {
            BLib.getApi().getMessage().error("Missing custom block! Id: %s", id);
            return block.apply(id);
        }
        return type;
    }
    
    @NotNull
    public CustomBlock getCustomBlock(final SpacedNameKey id) {
        return this.getCustomBlockOr(id, (Function<SpacedNameKey, CustomBlock>)MissingCustomBlock::new);
    }
    
    public Optional<CustomBlock> getCustomBlockOptional(final SpacedNameKey id) {
        return Optional.ofNullable(this.getCustomBlockOr(id, k -> null));
    }
    
    public void unregister(final CustomBlock type) {
        final Plugin plugin = getPlugin(type.getClass());
        this.LOOKUP.remove(type.getId());
        final Set<SpacedNameKey> set = this.LOOKUP_BY_PLUGIN.get(plugin.getName());
        if (set != null) {
            set.remove(type.getId());
            if (set.isEmpty()) {
                this.LOOKUP_BY_PLUGIN.remove(plugin.getName());
            }
        }
    }
    
    public void unregister(final SpacedNameKey id) {
        this.unregister(this.LOOKUP.get(id));
    }
    
    public void unregisterAll(final Plugin plugin) {
        final Set<SpacedNameKey> set = this.LOOKUP_BY_PLUGIN.remove(plugin.getName());
        if (set != null) {
            for (final SpacedNameKey spacedNameKey : set) {
                this.LOOKUP.remove(spacedNameKey);
            }
        }
    }
    
    public Collection<CustomBlock> getAll() {
        return Collections.unmodifiableCollection((Collection<? extends CustomBlock>)this.LOOKUP.values());
    }
    
    public static Plugin getPlugin(final Class<? extends CustomBlock> type) {
        final ClassLoader classLoader = type.getClassLoader();
        if (classLoader instanceof final PluginClassLoader pluginClassLoader) {
            return (Plugin)pluginClassLoader.getPlugin();
        }
        throw new IllegalStateException("Failed to get plugin!");
    }
    
    public static BlockRegistry get() {
        return BlockRegistry.instance;
    }
    
    static {
        BlockRegistry.instance = new BlockRegistry();
    }
}
