// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import java.util.stream.Stream;
import org.enginehub.piston.converter.SuggestionHelper;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.UnknownDirectionException;
import javax.annotation.Nullable;
import java.util.Optional;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.SuccessfulConversion;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.lang.annotation.Annotation;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.internal.annotation.MultiDirection;
import com.google.auto.value.AutoAnnotation;
import com.sk89q.worldedit.internal.annotation.Direction;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import com.google.common.collect.ImmutableSet;
import org.enginehub.piston.converter.ArgumentConverter;

public abstract class AbstractDirectionConverter<D> implements ArgumentConverter<D>
{
    private static final ImmutableSet<String> ORTHOGONAL;
    private static final ImmutableSet<String> RELATIVE;
    private static final ImmutableSet<String> DIAGONAL;
    private final WorldEdit worldEdit;
    private final boolean includeDiagonals;
    private final ImmutableList<String> suggestions;
    
    @AutoAnnotation
    private static Direction direction(final boolean includeDiagonals) {
        return new AutoAnnotation_AbstractDirectionConverter_direction(includeDiagonals);
    }
    
    @AutoAnnotation
    private static MultiDirection multiDirection(final boolean includeDiagonals) {
        return new AutoAnnotation_AbstractDirectionConverter_multiDirection(includeDiagonals);
    }
    
    protected static <D> void register(final CommandManager commandManager, final AbstractDirectionConverter<D> converter, final Class<D> keyClass, final boolean includeDiagonals) {
        commandManager.registerConverter((Key<D>)Key.of((Class<T>)keyClass, direction(includeDiagonals)), converter);
        commandManager.registerConverter((Key<D>)Key.of((Class<T>)keyClass, multiDirection(includeDiagonals)), CommaSeparatedValuesConverter.wrap(converter));
    }
    
    protected AbstractDirectionConverter(final WorldEdit worldEdit, final boolean includeDiagonals) {
        this.worldEdit = worldEdit;
        this.includeDiagonals = includeDiagonals;
        this.suggestions = (ImmutableList<String>)ImmutableList.builder().addAll((Iterable)AbstractDirectionConverter.ORTHOGONAL).addAll((Iterable)AbstractDirectionConverter.RELATIVE).addAll((Iterable)(includeDiagonals ? AbstractDirectionConverter.DIAGONAL : ImmutableList.of())).build();
    }
    
    @Override
    public ConversionResult<D> convert(final String argument, final InjectedValueAccess context) {
        final Optional<Object> injectedValue = context.injectedValue((Key<Object>)Key.of((Class<T>)Actor.class));
        final Class<Player> obj = Player.class;
        Objects.requireNonNull(obj);
        final Optional<Object> filter = injectedValue.filter(obj::isInstance);
        final Class<Player> obj2 = Player.class;
        Objects.requireNonNull(obj2);
        final Player player = filter.map((Function<? super Object, ?>)obj2::cast).orElse(null);
        try {
            return (ConversionResult<D>)SuccessfulConversion.fromSingle(this.convertDirection(argument, player, this.includeDiagonals));
        }
        catch (final Exception e) {
            return (ConversionResult<D>)FailedConversion.from(e);
        }
    }
    
    protected abstract D convertDirection(final String argument, @Nullable final Player player, final boolean includeDiagonals) throws UnknownDirectionException;
    
    @Override
    public Component describeAcceptableArguments() {
        return TextComponent.of("`me` to use facing direction, or any " + (this.includeDiagonals ? "direction" : "non-diagonal direction"));
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return SuggestionHelper.limitByPrefix(this.suggestions.stream(), input);
    }
    
    protected WorldEdit getWorldEdit() {
        return this.worldEdit;
    }
    
    static {
        ORTHOGONAL = ImmutableSet.of((Object)"north", (Object)"south", (Object)"east", (Object)"west", (Object)"up", (Object)"down", (Object[])new String[0]);
        RELATIVE = ImmutableSet.of((Object)"me", (Object)"forward", (Object)"back", (Object)"left", (Object)"right");
        DIAGONAL = ImmutableSet.of((Object)"northeast", (Object)"northwest", (Object)"southeast", (Object)"southwest");
    }
}
