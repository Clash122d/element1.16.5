// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.List;
import org.enginehub.piston.converter.SuccessfulConversion;
import org.enginehub.piston.converter.FailedConversion;
import java.util.Locale;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.lang.reflect.Field;
import org.enginehub.piston.inject.Key;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.world.weather.WeatherType;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldedit.world.fluid.FluidCategory;
import com.sk89q.worldedit.world.fluid.FluidType;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.item.ItemCategory;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.world.block.BlockCategory;
import com.sk89q.worldedit.world.block.BlockType;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.registry.Registry;
import org.enginehub.piston.converter.ArgumentConverter;
import com.sk89q.worldedit.registry.Keyed;

public final class RegistryConverter<V extends Keyed> implements ArgumentConverter<V>
{
    private final Registry<V> registry;
    private final TextComponent choices;
    
    public static void register(final CommandManager commandManager) {
        ImmutableList.of((Object)BlockType.class, (Object)BlockCategory.class, (Object)ItemType.class, (Object)ItemCategory.class, (Object)BiomeType.class, (Object)EntityType.class, (Object)FluidType.class, (Object)FluidCategory.class, (Object)GameMode.class, (Object)WeatherType.class).stream().map(c -> c).forEach(registryType -> commandManager.registerConverter((Key<Keyed>)Key.of((Class<T>)registryType), from(registryType)));
    }
    
    private static <V extends Keyed> RegistryConverter<V> from(final Class<Keyed> registryType) {
        try {
            final Field registryField = registryType.getDeclaredField("REGISTRY");
            final Registry<V> registry = (Registry<V>)registryField.get(null);
            return new RegistryConverter<V>(registry);
        }
        catch (final NoSuchFieldException e) {
            throw new IllegalArgumentException("Not a registry-backed type: " + registryType.getName());
        }
        catch (final IllegalAccessException e2) {
            throw new IllegalStateException("Registry field inaccessible on " + registryType.getName());
        }
    }
    
    private RegistryConverter(final Registry<V> registry) {
        this.registry = registry;
        this.choices = TextComponent.of("any " + registry.getName());
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.choices;
    }
    
    @Override
    public ConversionResult<V> convert(final String argument, final InjectedValueAccess injectedValueAccess) {
        final V result = this.registry.get(argument.toLowerCase(Locale.ROOT));
        return (ConversionResult<V>)((result == null) ? FailedConversion.from(new IllegalArgumentException("Not a valid " + this.registry.getName() + ": " + argument)) : SuccessfulConversion.fromSingle(result));
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return SuggestionHelper.getRegistrySuggestions(this.registry, input).collect((Collector<? super String, ?, List<String>>)Collectors.toList());
    }
}
