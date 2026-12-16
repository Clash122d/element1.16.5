// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.item;

import com.google.common.collect.Iterables;
import org.bukkit.Material;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.Objects;
import org.bukkit.configuration.ConfigurationSection;

public class ItemStackReader
{
    public static final ItemStackReader DEFAULT;
    
    protected ItemStackReader() {
    }
    
    public final ItemStackBuilder read(final ConfigurationSection config) {
        return this.read(config, VariableReplacer.NOOP);
    }
    
    public ItemStackBuilder read(final ConfigurationSection config, final VariableReplacer variableReplacer) {
        return ItemStackBuilder.of(this.parseMaterial(config)).apply(isb -> {
            this.parseData(config);
            Objects.requireNonNull(isb);
            final OptionalInt optionalInt;
            optionalInt.ifPresent(isb::data);
            this.parseName(config);
            Objects.requireNonNull(variableReplacer);
            final Optional<String> optional;
            optional.map((Function<? super String, ?>)variableReplacer::replace);
            Objects.requireNonNull(isb);
            final Optional<Object> optional2;
            optional2.ifPresent((Consumer<? super Object>)isb::name);
            this.parseLore(config);
            Objects.requireNonNull(variableReplacer);
            final Optional<List<String>> optional3;
            optional3.map((Function<? super List<String>, ?>)variableReplacer::replace);
            Objects.requireNonNull(isb);
            final Optional<Object> optional4;
            optional4.ifPresent((Consumer<? super Object>)isb::lore);
        });
    }
    
    protected Material parseMaterial(final ConfigurationSection config) {
        return this.parseMaterial(config.getString("material"));
    }
    
    protected Material parseMaterial(final String name) {
        try {
            return Material.valueOf(name.toUpperCase());
        }
        catch (final IllegalArgumentException e) {
            throw new IllegalArgumentException("Unable to parse material '" + name + "'");
        }
    }
    
    protected OptionalInt parseData(final ConfigurationSection config) {
        if (config.contains("data")) {
            return OptionalInt.of(config.getInt("data"));
        }
        return OptionalInt.empty();
    }
    
    protected Optional<String> parseName(final ConfigurationSection config) {
        if (config.contains("name")) {
            return Optional.of(config.getString("name"));
        }
        return Optional.empty();
    }
    
    protected Optional<List<String>> parseLore(final ConfigurationSection config) {
        if (config.contains("lore")) {
            return (Optional<List<String>>)Optional.of(config.getStringList("lore"));
        }
        return Optional.empty();
    }
    
    static {
        DEFAULT = new ItemStackReader();
    }
    
    @FunctionalInterface
    public interface VariableReplacer
    {
        public static final VariableReplacer NOOP = string -> string;
        
        String replace(final String p0);
        
        default Iterable<String> replace(final List<String> list) {
            return Iterables.transform((Iterable)list, this::replace);
        }
    }
}
