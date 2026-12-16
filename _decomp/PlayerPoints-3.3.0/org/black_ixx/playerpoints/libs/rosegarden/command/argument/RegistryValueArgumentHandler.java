// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.bukkit.NamespacedKey;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.bukkit.Registry;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.bukkit.Keyed;

public class RegistryValueArgumentHandler<T extends Keyed> extends ArgumentHandler<T>
{
    private final Registry<T> registry;
    
    public RegistryValueArgumentHandler(final Class<T> handledType, final Registry<T> registry) {
        super(handledType);
        this.registry = registry;
    }
    
    @Override
    public T handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        final NamespacedKey key = NamespacedKey.fromString(input.toLowerCase());
        final StringPlaceholders placeholders = StringPlaceholders.of("type", this.getHandledType().getSimpleName(), "input", input);
        if (key == null) {
            throw new HandledArgumentException("argument-handler-registry-value", placeholders);
        }
        final T value = (T)this.registry.get(key);
        if (value == null) {
            throw new HandledArgumentException("argument-handler-registry-value", placeholders);
        }
        return value;
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return this.registry.stream().map(x -> x.getKey().getKey()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
