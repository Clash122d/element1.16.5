// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import org.enginehub.piston.converter.FailedConversion;
import java.util.Collection;
import org.enginehub.piston.converter.ConversionResult;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.MathUtils;
import com.sk89q.worldedit.util.Location;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.lang.annotation.Annotation;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.internal.annotation.Offset;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.math.BlockVector3;
import org.enginehub.piston.converter.ArgumentConverter;

public class OffsetConverter implements ArgumentConverter<BlockVector3>
{
    private final DirectionVectorConverter directionVectorConverter;
    private final VectorConverter<Integer, BlockVector3> vectorConverter;
    
    public static void register(final WorldEdit worldEdit, final CommandManager commandManager) {
        commandManager.registerConverter(Key.of(BlockVector3.class, Offset.class), new OffsetConverter(worldEdit));
    }
    
    private OffsetConverter(final WorldEdit worldEdit) {
        this.vectorConverter = VectorConverter.BLOCK_VECTOR_3_CONVERTER;
        this.directionVectorConverter = new DirectionVectorConverter(worldEdit, true);
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(this.directionVectorConverter.describeAcceptableArguments())).append(", or ")).append(this.vectorConverter.describeAcceptableArguments())).build();
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        if (input.startsWith("^") && context.injectedValue((Key<Object>)Key.of((Class<T>)Actor.class)).filter(actor -> actor instanceof Locatable).isPresent()) {
            return this.vectorConverter.getSuggestions(input.substring(1), context).stream().map(s -> "^" + s).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return (List<String>)ImmutableList.copyOf(Iterables.concat((Iterable)this.directionVectorConverter.getSuggestions(input, context), (Iterable)this.vectorConverter.getSuggestions(input, context)));
    }
    
    private BlockVector3 rotateToRelative(final Location location, final BlockVector3 relativeOffset) {
        final float pitch = location.getPitch();
        final float yaw = location.getYaw();
        final double f = MathUtils.dCos(yaw + 90.0);
        final double g = MathUtils.dSin(yaw + 90.0);
        final double j = MathUtils.dCos(-pitch + 90.0);
        final double k = MathUtils.dSin(-pitch + 90.0);
        final Vector3 m1 = location.getDirection();
        final Vector3 m2 = Vector3.at(f * j, k, g * j);
        final Vector3 m3 = m1.cross(m2).multiply(-1.0);
        final AffineTransform transform = new AffineTransform(m1.getX(), m2.getX(), m3.getX(), 0.0, m1.getY(), m2.getY(), m3.getY(), 0.0, m1.getZ(), m2.getZ(), m3.getZ(), 0.0);
        return transform.apply(relativeOffset.toVector3()).round().toBlockPoint();
    }
    
    @Override
    public ConversionResult<BlockVector3> convert(final String input, final InjectedValueAccess context) {
        if (input.startsWith("^")) {
            try {
                final Actor actor = context.injectedValue((Key<Actor>)Key.of((Class<T>)Actor.class)).orElseThrow(() -> new IllegalStateException("An actor is required to use relative offsets"));
                if (!(actor instanceof Locatable)) {
                    throw new IllegalStateException("Only a locatable actor may use relative offsets");
                }
                final Location location = ((Locatable)actor).getLocation();
                return this.vectorConverter.convert(input.substring(1), context).map(blockVector3s -> blockVector3s.stream().map(vector -> this.rotateToRelative(location, vector)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
            }
            catch (final IllegalStateException e) {
                return (ConversionResult<BlockVector3>)FailedConversion.from(e);
            }
        }
        return this.directionVectorConverter.convert(input, context).orElse(this.vectorConverter.convert(input, context));
    }
}
