// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import com.sk89q.worldedit.world.World;
import org.enginehub.piston.converter.SuccessfulConversion;
import com.sk89q.worldedit.extent.Extent;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.ConversionResult;
import java.util.Collections;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.Location;
import org.enginehub.piston.converter.ArgumentConverter;

public class LocationConverter implements ArgumentConverter<Location>
{
    public static final LocationConverter LOCATION_CONVERTER;
    private final WorldConverter worldConverter;
    private final VectorConverter<Integer, BlockVector3> vectorConverter;
    private final Component desc;
    
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)Location.class), (ArgumentConverter<Object>)LocationConverter.LOCATION_CONVERTER);
    }
    
    private LocationConverter() {
        this.worldConverter = WorldConverter.WORLD_CONVERTER;
        this.vectorConverter = VectorConverter.BLOCK_VECTOR_3_CONVERTER;
        this.desc = TextComponent.of("any world, x, y, and z");
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.desc;
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        if (input.contains(",")) {
            return Collections.emptyList();
        }
        return this.worldConverter.getSuggestions(input, context);
    }
    
    @Override
    public ConversionResult<Location> convert(final String s, final InjectedValueAccess injectedValueAccess) {
        final String[] split4 = s.split(",", 4);
        if (split4.length != 4) {
            return (ConversionResult<Location>)FailedConversion.from(new IllegalArgumentException("Must have exactly 1 world and 3 vector components"));
        }
        final String[] split5 = s.split(",", 2);
        final ConversionResult<World> world = this.worldConverter.convert(split5[0], injectedValueAccess);
        if (!world.isSuccessful()) {
            return (FailedConversion)world;
        }
        final ConversionResult<BlockVector3> vector = this.vectorConverter.convert(split5[1], injectedValueAccess);
        if (!vector.isSuccessful()) {
            return (FailedConversion)vector;
        }
        final Location location = new Location(world.get().iterator().next(), vector.get().iterator().next().toVector3());
        return SuccessfulConversion.fromSingle(location);
    }
    
    static {
        LOCATION_CONVERTER = new LocationConverter();
    }
}
