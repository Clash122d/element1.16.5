// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.Optional;
import java.util.Locale;
import javax.annotation.Nullable;
import java.util.Objects;
import com.sk89q.worldedit.registry.Registry;
import com.sk89q.worldedit.registry.Keyed;

public class RegistryFlag<T extends Keyed> extends Flag<T>
{
    private final Registry<T> registry;
    
    public RegistryFlag(final String name, final Registry<T> registry) {
        super(name);
        Objects.requireNonNull(registry, "registry cannot be null.");
        this.registry = registry;
    }
    
    public RegistryFlag(final String name, @Nullable final RegionGroup defaultGroup, final Registry<T> registry) {
        super(name, defaultGroup);
        Objects.requireNonNull(registry, "registry cannot be null.");
        this.registry = registry;
    }
    
    @Override
    public T parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String key = context.getUserInput().trim().toLowerCase(Locale.ROOT);
        return Optional.ofNullable(this.registry.get(key)).orElseThrow(() -> {
            new InvalidFlagFormat("Unknown " + this.registry.getName() + ": " + key);
            return;
        });
    }
    
    public Registry<T> getRegistry() {
        return this.registry;
    }
    
    @Override
    public T unmarshal(@Nullable final Object o) {
        return (T)this.registry.get(String.valueOf(o).toLowerCase(Locale.ROOT));
    }
    
    @Override
    public Object marshal(final T o) {
        return o.getId();
    }
}
