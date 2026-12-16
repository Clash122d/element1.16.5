// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.objectmapping;

import java.lang.reflect.AnnotatedElement;
import java.util.Objects;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.util.function.Supplier;
import java.lang.reflect.AnnotatedType;
import com.earth2me.essentials.libs.configurate.util.CheckedFunction;

public interface FieldDiscoverer<I>
{
    default FieldDiscoverer<?> record() {
        return RecordFieldDiscoverer.INSTANCE;
    }
    
    default FieldDiscoverer<?> object(final CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory) {
        return new ObjectFieldDiscoverer(Objects.requireNonNull(instanceFactory, "instanceFactory"), null, false);
    }
    
    default FieldDiscoverer<?> object(final CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory, final String instanceUnavailableErrorMessage) {
        Objects.requireNonNull(instanceUnavailableErrorMessage, "instanceUnavailableErrorMessage");
        return new ObjectFieldDiscoverer(Objects.requireNonNull(instanceFactory, "instanceFactory"), instanceUnavailableErrorMessage, false);
    }
    
    default FieldDiscoverer<?> instantiableObject(final CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory) {
        return new ObjectFieldDiscoverer(Objects.requireNonNull(instanceFactory, "instanceFactory"), null, true);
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
