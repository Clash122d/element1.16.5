// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.ArrayList;
import java.lang.reflect.Modifier;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;

final class MissingConstructorError extends InternalErrorDetail<MissingConstructorError>
{
    private final TypeLiteral<?> type;
    private final boolean atInjectRequired;
    
    MissingConstructorError(final TypeLiteral<?> type, final boolean atInjectRequired, final List<Object> sources) {
        super(ErrorId.MISSING_CONSTRUCTOR, "No injectable constructor for type " + type + ".", sources, null);
        this.type = type;
        this.atInjectRequired = atInjectRequired;
    }
    
    @Override
    public boolean isMergeable(final ErrorDetail<?> other) {
        if (other instanceof MissingConstructorError) {
            final MissingConstructorError otherMissing = (MissingConstructorError)other;
            return Objects.equal(this.type, otherMissing.type) && Objects.equal(this.atInjectRequired, otherMissing.atInjectRequired);
        }
        return false;
    }
    
    @Override
    protected void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        formatter.format("\n", new Object[0]);
        final Class<?> rawType = this.type.getRawType();
        if (this.atInjectRequired) {
            formatter.format("Injector is configured to require @Inject constructors but %s does not have a @Inject annotated constructor.\n", rawType);
        }
        else {
            Constructor<?> noArgConstructor = null;
            try {
                noArgConstructor = this.type.getRawType().getDeclaredConstructor((Class<?>[])new Class[0]);
            }
            catch (final NoSuchMethodException ex) {}
            if (noArgConstructor == null) {
                formatter.format("%s does not have a @Inject annotated constructor or a no-arg constructor.\n", rawType);
            }
            else if (Modifier.isPrivate(noArgConstructor.getModifiers()) && !Modifier.isPrivate(rawType.getModifiers())) {
                formatter.format("%s has a private no-arg constructor but the class is not private. Guice can only use a private no-arg constructor if it is defined in a private class.\n", rawType);
            }
        }
        formatter.format("\n", new Object[0]);
        final List<List<Object>> sourcesList = new ArrayList<List<Object>>();
        sourcesList.add(this.getSources());
        mergeableErrors.forEach(error -> sourcesList.add(error.getSources()));
        formatter.format("%s\n", Messages.bold("Requested by:"));
        int sourceListIndex = 1;
        for (final List<Object> sources : sourcesList) {
            ErrorFormatter.formatSources(sourceListIndex++, Lists.reverse(sources), formatter);
        }
    }
    
    @Override
    public MissingConstructorError withSources(final List<Object> newSources) {
        return new MissingConstructorError(this.type, this.atInjectRequired, newSources);
    }
}
