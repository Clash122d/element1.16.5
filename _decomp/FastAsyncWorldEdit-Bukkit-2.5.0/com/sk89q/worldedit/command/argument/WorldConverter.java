// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.SuccessfulConversion;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.ConversionResult;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import java.util.stream.Stream;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.World;
import org.enginehub.piston.converter.ArgumentConverter;

public class WorldConverter implements ArgumentConverter<World>
{
    public static final WorldConverter WORLD_CONVERTER;
    private final TextComponent choices;
    
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)World.class), (ArgumentConverter<Object>)WorldConverter.WORLD_CONVERTER);
    }
    
    private WorldConverter() {
        this.choices = TextComponent.of("any world");
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.choices;
    }
    
    private Stream<? extends World> getWorlds() {
        return WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds().stream();
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return this.getWorlds().map((Function<? super World, ?>)World::getId).filter(world -> world.startsWith(input)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    @Override
    public ConversionResult<World> convert(final String s, final InjectedValueAccess injectedValueAccess) {
        final World result = (World)this.getWorlds().filter(world -> world.getId().equals(s)).findAny().orElse(null);
        return (ConversionResult<World>)((result == null) ? FailedConversion.from(new IllegalArgumentException("Not a valid world: " + s)) : SuccessfulConversion.fromSingle(result));
    }
    
    static {
        WORLD_CONVERTER = new WorldConverter();
    }
}
