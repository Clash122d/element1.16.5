// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping;

import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializer;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.GenericTypeReflector;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.UnmodifiableCollections;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.NodeResolver;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedFunction;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Processor;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Constraint;
import java.util.List;
import java.lang.reflect.AnnotatedType;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class FieldData<I, O>
{
    static <I, O> FieldData<I, O> of(final String name, final AnnotatedType resolvedFieldType, final List<Constraint<?>> constraints, final List<Processor<?>> processors, final Deserializer<I> deserializer, final CheckedFunction<O, Object, Exception> serializer, final NodeResolver resolver) {
        return new AutoValue_FieldData<I, O>(name, resolvedFieldType, UnmodifiableCollections.copyOf(constraints), UnmodifiableCollections.copyOf(processors), deserializer, serializer, resolver);
    }
    
    FieldData() {
    }
    
    public abstract String name();
    
    public abstract AnnotatedType resolvedType();
    
    abstract List<Constraint<?>> constraints();
    
    abstract List<Processor<?>> processors();
    
    abstract Deserializer<I> deserializer();
    
    abstract CheckedFunction<O, Object, Exception> serializer();
    
    abstract NodeResolver nodeResolver();
    
    public boolean isValid(final Object instance) {
        try {
            this.validate(instance);
            return true;
        }
        catch (final SerializationException ex) {
            return false;
        }
    }
    
    public void validate(final Object instance) throws SerializationException {
        if (instance != null && !GenericTypeReflector.erase(GenericTypeReflector.box(this.resolvedType().getType())).isInstance(instance)) {
            throw new SerializationException("Object " + instance + " is not of expected type " + this.resolvedType().getType());
        }
        for (final Constraint<?> constraint : this.constraints()) {
            constraint.validate(instance);
        }
    }
    
    TypeSerializer<?> serializerFrom(final ConfigurationNode node) throws SerializationException {
        final TypeSerializer<?> serial = node.options().serializers().get(this.resolvedType().getType());
        if (serial == null) {
            throw new SerializationException("No TypeSerializer found for field " + this.name() + " of type " + this.resolvedType().getType());
        }
        return serial;
    }
    
    public ConfigurationNode resolveNode(final ConfigurationNode source) {
        return this.nodeResolver().resolve(source);
    }
    
    @FunctionalInterface
    public interface Deserializer<I>
    {
        void accept(final I intermediate, final Object newValue, final Supplier<Object> implicitInitializer);
    }
}
