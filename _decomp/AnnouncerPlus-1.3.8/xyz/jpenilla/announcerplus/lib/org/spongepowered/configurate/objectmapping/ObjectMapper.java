// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Constraint;
import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Processor;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.NodeResolver;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.NamingScheme;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

public interface ObjectMapper<V>
{
    default Factory factory() {
        return ObjectMapperFactoryImpl.INSTANCE;
    }
    
    default Factory.Builder emptyFactoryBuilder() {
        return new ObjectMapperFactoryImpl.Builder();
    }
    
    default Factory.Builder factoryBuilder() {
        return ObjectMapperFactoryImpl.defaultBuilder();
    }
    
    V load(final ConfigurationNode source) throws SerializationException;
    
    void save(final V value, final ConfigurationNode target) throws SerializationException;
    
    List<? extends FieldData<?, V>> fields();
    
    Type mappedType();
    
    boolean canCreateInstances();
    
    public interface Factory
    {
        default <V> ObjectMapper<V> get(final TypeToken<V> type) throws SerializationException {
            return (ObjectMapper<V>)this.get(type.getType());
        }
        
        default <V> ObjectMapper<V> get(final Class<V> clazz) throws SerializationException {
            return (ObjectMapper<V>)this.get((Type)clazz);
        }
        
        ObjectMapper<?> get(final Type type) throws SerializationException;
        
        TypeSerializer<Object> asTypeSerializer();
        
        public interface Builder
        {
            Builder defaultNamingScheme(final NamingScheme scheme);
            
            Builder addNodeResolver(final NodeResolver.Factory resolver);
            
            Builder addDiscoverer(final FieldDiscoverer<?> discoverer);
            
            default <A extends Annotation> Builder addProcessor(final Class<A> definition, final Processor.Factory<A, Object> factory) {
                return this.addProcessor(definition, Object.class, factory);
            }
            
             <A extends Annotation, T> Builder addProcessor(final Class<A> definition, final Class<T> valueType, final Processor.Factory<A, T> factory);
            
            default <A extends Annotation> Builder addConstraint(final Class<A> definition, final Constraint.Factory<A, Object> factory) {
                return this.addConstraint(definition, Object.class, factory);
            }
            
             <A extends Annotation, T> Builder addConstraint(final Class<A> definition, final Class<T> valueType, final Constraint.Factory<A, T> factory);
            
            Factory build();
        }
    }
    
    public interface Mutable<V> extends ObjectMapper<V>
    {
        void load(final V value, final ConfigurationNode node) throws SerializationException;
    }
}
