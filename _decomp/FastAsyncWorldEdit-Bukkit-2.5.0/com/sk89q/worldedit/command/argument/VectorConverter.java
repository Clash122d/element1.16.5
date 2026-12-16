// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.SuccessfulConversion;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.Vector2;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.math.BlockVector2;
import org.enginehub.piston.converter.ArgumentConverters;
import com.google.common.reflect.TypeToken;
import org.enginehub.piston.CommandManager;
import java.util.List;
import java.util.function.Function;
import com.sk89q.worldedit.math.BlockVector3;
import org.enginehub.piston.converter.ArgumentConverter;

public class VectorConverter<C, T> implements ArgumentConverter<T>
{
    private static final CommaSeparatedValuesConverter<Integer> INT_CONVERTER;
    public static final VectorConverter<Integer, BlockVector3> BLOCK_VECTOR_3_CONVERTER;
    private final ArgumentConverter<C> componentConverter;
    private final int componentCount;
    private final Function<List<C>, T> vectorConstructor;
    private final String acceptableArguments;
    
    public static void register(final CommandManager commandManager) {
        final CommaSeparatedValuesConverter<Double> doubleConverter = CommaSeparatedValuesConverter.wrap((ArgumentConverter<Double>)ArgumentConverters.get((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)Double.TYPE)));
        commandManager.registerConverter(Key.of(BlockVector2.class), new VectorConverter<Object, BlockVector2>((ArgumentConverter<?>)VectorConverter.INT_CONVERTER, 2, cmps -> BlockVector2.at(cmps.get(0), cmps.get(1)), "block vector in the form x,z"));
        commandManager.registerConverter(Key.of(Vector2.class), new VectorConverter<Object, Vector2>((ArgumentConverter<?>)doubleConverter, 2, cmps -> Vector2.at(cmps.get(0), cmps.get(1)), "vector in the form x,z"));
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)BlockVector3.class), (ArgumentConverter<Object>)VectorConverter.BLOCK_VECTOR_3_CONVERTER);
        commandManager.registerConverter(Key.of(Vector3.class), new VectorConverter<Object, Vector3>((ArgumentConverter<?>)doubleConverter, 3, cmps -> Vector3.at(cmps.get(0), cmps.get(1), cmps.get(2)), "vector in the form x,y,z"));
    }
    
    private VectorConverter(final ArgumentConverter<C> componentConverter, final int componentCount, final Function<List<C>, T> vectorConstructor, final String acceptableArguments) {
        this.componentConverter = componentConverter;
        this.componentCount = componentCount;
        this.vectorConstructor = vectorConstructor;
        this.acceptableArguments = acceptableArguments;
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return TextComponent.of("any " + this.acceptableArguments);
    }
    
    @Override
    public ConversionResult<T> convert(final String argument, final InjectedValueAccess context) {
        final ConversionResult<C> components = this.componentConverter.convert(argument, context);
        if (!components.isSuccessful()) {
            return components.failureAsAny();
        }
        if (components.get().size() != this.componentCount) {
            return (ConversionResult<T>)FailedConversion.from(new IllegalArgumentException("Must have exactly " + this.componentCount + " vector components"));
        }
        final T vector = this.vectorConstructor.apply((List<C>)ImmutableList.copyOf((Collection)components.get()));
        return SuccessfulConversion.fromSingle(vector);
    }
    
    static {
        INT_CONVERTER = CommaSeparatedValuesConverter.wrap((ArgumentConverter<Integer>)ArgumentConverters.get((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)Integer.TYPE)));
        BLOCK_VECTOR_3_CONVERTER = new VectorConverter<Integer, BlockVector3>((ArgumentConverter<Integer>)VectorConverter.INT_CONVERTER, 3, cmps -> BlockVector3.at(cmps.get(0), cmps.get(1), cmps.get(2)), "block vector in the form x,y,z");
    }
}
