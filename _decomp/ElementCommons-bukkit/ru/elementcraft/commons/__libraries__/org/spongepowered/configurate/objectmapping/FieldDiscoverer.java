// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping;

import java.lang.reflect.AnnotatedElement;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;
import java.util.function.Supplier;
import java.lang.reflect.AnnotatedType;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedFunction;

public interface FieldDiscoverer<I>
{
    default FieldDiscoverer<?> record() {
        return RecordFieldDiscoverer.INSTANCE;
    }
    
    default FieldDiscoverer<?> object(final CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory) {
        return new ObjectFieldDiscoverer(Objects.requireNonNull(instanceFactory, "instanceFactory"), null);
    }
    
    default FieldDiscoverer<?> object(final CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory, final String instanceUnavailableErrorMessage) {
        Objects.requireNonNull(instanceUnavailableErrorMessage, "instanceUnavailableErrorMessage");
        return new ObjectFieldDiscoverer(Objects.requireNonNull(instanceFactory, "instanceFactory"), instanceUnavailableErrorMessage);
    }
    
    default FieldDiscoverer<?> emptyConstructorObject() {
        return ObjectFieldDiscoverer.EMPTY_CONSTRUCTOR_INSTANCE;
    }
    
     <V> InstanceFactory<I> discover(final AnnotatedType target, final FieldCollector<I, V> collector) throws SerializationException;
    
    @FunctionalInterface
    public interface FieldCollector<I, V>
    {
        void accept(final String name, final AnnotatedType type, final AnnotatedElement annotations, final FieldData.Deserializer<I> deserializer, final CheckedFunction<V, Object, Exception> serializer);
    }
    
    public interface MutableInstanceFactory<I> extends InstanceFactory<I>
    {
        void complete(final Object instance, final I intermediate) throws SerializationException;
    }
    
    public interface InstanceFactory<I>
    {
        I begin();
        
        Object complete(final I intermediate) throws SerializationException;
        
        boolean canCreateInstances();
    }
}
