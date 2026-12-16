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
import java.lang.annotation.Annotation;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.internal.annotation.Chunk3d;
import com.sk89q.worldedit.math.BlockVector3;
import org.enginehub.piston.converter.ArgumentConverters;
import com.google.common.reflect.TypeToken;
import org.enginehub.piston.CommandManager;
import java.util.List;
import java.util.function.Function;
import com.google.common.collect.Range;
import org.enginehub.piston.converter.ArgumentConverter;

public class Chunk3dVectorConverter<C, T> implements ArgumentConverter<T>
{
    private final ArgumentConverter<C> componentConverter;
    private final Range<Integer> componentCount;
    private final Function<List<C>, T> vectorConstructor;
    private final String acceptableArguments;
    
    public static void register(final CommandManager commandManager) {
        final CommaSeparatedValuesConverter<Integer> intConverter = CommaSeparatedValuesConverter.wrap((ArgumentConverter<Integer>)ArgumentConverters.get((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)Integer.TYPE)));
        commandManager.registerConverter(Key.of(BlockVector3.class, Chunk3d.class), new Chunk3dVectorConverter<Object, BlockVector3>((ArgumentConverter<?>)intConverter, (Range<Integer>)Range.closed((Comparable)2, (Comparable)3), cmps -> {
            switch (cmps.size()) {
                case 2: {
                    return BlockVector3.at(cmps.get(0), 0, cmps.get(1));
                }
                case 3: {
                    return BlockVector3.at(cmps.get(0), cmps.get(1), cmps.get(2));
                }
                default: {
                    throw new AssertionError((Object)"Expected 2 or 3 components");
                }
            }
        }, "block vector in the form x,z or x,y,z"));
    }
    
    private Chunk3dVectorConverter(final ArgumentConverter<C> componentConverter, final Range<Integer> componentCount, final Function<List<C>, T> vectorConstructor, final String acceptableArguments) {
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
        if (!this.componentCount.contains((Comparable)components.get().size())) {
            return (ConversionResult<T>)FailedConversion.from(new IllegalArgumentException("Must have " + this.componentCount + " vector components"));
        }
        final T vector = this.vectorConstructor.apply((List<C>)ImmutableList.copyOf((Collection)components.get()));
        return SuccessfulConversion.fromSingle(vector);
    }
}
