// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.objectmapping;

import com.earth2me.essentials.libs.configurate.objectmapping.meta.Required;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.Matches;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.Comment;
import com.earth2me.essentials.libs.configurate.util.NamingSchemes;
import com.earth2me.essentials.libs.configurate.BasicConfigurationNode;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import java.lang.reflect.Modifier;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.AnnotatedType;
import com.earth2me.essentials.libs.configurate.util.CheckedFunction;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import java.util.Objects;
import java.util.Iterator;
import com.earth2me.essentials.libs.configurate.util.NamingScheme;
import java.util.function.Consumer;
import java.util.HashMap;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.PostProcessor;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.Processor;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.Constraint;
import java.lang.annotation.Annotation;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.NodeResolver;
import java.util.List;
import java.lang.reflect.Type;
import java.util.Map;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializer;

final class ObjectMapperFactoryImpl implements ObjectMapper.Factory, TypeSerializer<Object>
{
    private static final int MAXIMUM_MAPPERS_SIZE = 64;
    private final Map<Type, ObjectMapper<?>> mappers;
    private final List<NodeResolver.Factory> resolverFactories;
    private final List<FieldDiscoverer<?>> fieldDiscoverers;
    private final Map<Class<? extends Annotation>, List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>>> constraints;
    private final Map<Class<? extends Annotation>, List<Definition<?, ?, ? extends Processor.Factory<?, ?>>>> processors;
    private final List<PostProcessor.Factory> postProcessors;
    public static final String CLASS_KEY = "__class__";
    static final ObjectMapper.Factory INSTANCE;
    
    ObjectMapperFactoryImpl(final Builder builder) {
        this.mappers = new LinkedHashMap<Type, ObjectMapper<?>>() {
            private static final long serialVersionUID = 1838651306004330732L;
            
            @Override
            protected boolean removeEldestEntry(final Map.Entry<Type, ObjectMapper<?>> eldest) {
                return this.size() > 64;
            }
        };
        Collections.reverse(this.resolverFactories = new ArrayList<NodeResolver.Factory>(builder.resolvers));
        final NamingScheme scheme = builder.namingScheme;
        if (scheme != null) {
            this.resolverFactories.add((name, element) -> {
                final String key = scheme.coerce(name);
                return node -> node.node(key);
            });
        }
        Collections.reverse(this.fieldDiscoverers = new ArrayList<FieldDiscoverer<?>>(builder.discoverer));
        this.constraints = new HashMap<Class<? extends Annotation>, List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>>>();
        for (final Definition<?, ?, ? extends Constraint.Factory<?, ?>> def : builder.constraints) {
            this.constraints.computeIfAbsent((Class<? extends Annotation>)def.annotation(), k -> new ArrayList()).add(def);
        }
        this.constraints.values().forEach(Collections::reverse);
        this.processors = new HashMap<Class<? extends Annotation>, List<Definition<?, ?, ? extends Processor.Factory<?, ?>>>>();
        for (final Definition<?, ?, ? extends Processor.Factory<?, ?>> def2 : builder.processors) {
            this.processors.computeIfAbsent((Class<? extends Annotation>)def2.annotation(), k -> new ArrayList()).add(def2);
        }
        this.processors.values().forEach(Collections::reverse);
        Collections.reverse(this.postProcessors = new ArrayList<PostProcessor.Factory>(builder.postProcessors));
    }
    
    @Override
    public ObjectMapper<?> get(final Type type) throws SerializationException {
        Objects.requireNonNull(type, "type");
        if (GenericTypeReflector.isMissingTypeParameters(type)) {
            throw new SerializationException(type, "Raw types are not supported!");
        }
        synchronized (this.mappers) {
            return computeFromMap(this.mappers, type, this::computeMapper);
        }
    }
    
    @Override
    public TypeSerializer<Object> asTypeSerializer() {
        return this;
    }
    
    private ObjectMapper<?> computeMapper(final Type type) throws SerializationException {
        for (final FieldDiscoverer<?> discoverer : this.fieldDiscoverers) {
            final ObjectMapper<?> result = this.newMapper(type, discoverer);
            if (result != null) {
                return result;
            }
        }
        throw new SerializationException(type, "Could not find factory for type " + type);
    }
    
    private <I, V> ObjectMapper<V> newMapper(final Type type, final FieldDiscoverer<I> discoverer) throws SerializationException {
        final List<FieldData<I, V>> fields = new ArrayList<FieldData<I, V>>();
        final FieldDiscoverer.InstanceFactory<I> candidate = discoverer.discover(GenericTypeReflector.annotate(type), (name, fieldType, container, deserializer, serializer) -> this.makeData(fields, name, fieldType, container, (FieldData.Deserializer<Object>)deserializer, (CheckedFunction<Object, Object, Exception>)serializer));
        if (candidate == null) {
            return null;
        }
        final List<PostProcessor> postProcessors = this.computePostProcessors(type);
        if (candidate instanceof FieldDiscoverer.MutableInstanceFactory) {
            return new ObjectMapperImpl.Mutable<Object, V>(type, (List<FieldData<?, V>>)fields, (FieldDiscoverer.MutableInstanceFactory)candidate, postProcessors);
        }
        return new ObjectMapperImpl<Object, V>(type, (List<FieldData<?, V>>)fields, candidate, postProcessors);
    }
    
    private List<PostProcessor> computePostProcessors(final Type type) throws SerializationException {
        if (this.postProcessors.isEmpty()) {
            return Collections.emptyList();
        }
        final List<PostProcessor> createdProcessors = new ArrayList<PostProcessor>();
        for (final PostProcessor.Factory factory : this.postProcessors) {
            final PostProcessor candidate = factory.createProcessor(type);
            if (candidate != null) {
                createdProcessors.add(candidate);
            }
        }
        return Collections.unmodifiableList((List<? extends PostProcessor>)createdProcessors);
    }
    
    private <I, O> void makeData(final List<FieldData<I, O>> fields, final String name, final AnnotatedType type, final AnnotatedElement container, final FieldData.Deserializer<I> deserializer, final CheckedFunction<O, Object, Exception> serializer) {
        NodeResolver resolver = null;
        for (final NodeResolver.Factory factory : this.resolverFactories) {
            final NodeResolver next = factory.make(name, container);
            if (next != null) {
                if (next != NodeResolver.SKIP_FIELD) {
                    resolver = next;
                    break;
                }
                break;
            }
        }
        if (resolver == null) {
            return;
        }
        final Type normalizedType = GenericTypeReflector.box(type.getType());
        final List<Constraint<?>> constraints = new ArrayList<Constraint<?>>();
        final List<Processor<?>> processors = new ArrayList<Processor<?>>();
        for (final Annotation annotation : container.getAnnotations()) {
            final List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>> definitions = this.constraints.get(annotation.annotationType());
            if (definitions != null) {
                for (final Definition<?, ?, ? extends Constraint.Factory<?, ?>> def : definitions) {
                    if (GenericTypeReflector.isSuperType(def.type(), normalizedType)) {
                        constraints.add(((Constraint.Factory)def.factory()).make(annotation, type.getType()));
                    }
                }
            }
            final List<Definition<?, ?, ? extends Processor.Factory<?, ?>>> processorDefs = this.processors.get(annotation.annotationType());
            if (processorDefs != null) {
                for (final Definition<?, ?, ? extends Processor.Factory<?, ?>> processorDef : processorDefs) {
                    if (GenericTypeReflector.isSuperType(processorDef.type(), normalizedType)) {
                        processors.add(((Processor.Factory)processorDef.factory()).make(annotation, type.getType()));
                    }
                }
            }
        }
        final AnnotatedType combinedType = GenericTypeReflector.updateAnnotations(type, container.getAnnotations());
        fields.add(FieldData.of(name, combinedType, constraints, processors, deserializer, serializer, resolver));
    }
    
    @Override
    public Object deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        final Type clazz = this.instantiableType(node, type, node.node("__class__").getString());
        return this.get(clazz).load(node);
    }
    
    private Type instantiableType(final ConfigurationNode node, final Type type, final String configuredName) throws SerializationException {
        final Class<?> rawType = GenericTypeReflector.erase(type);
        Type retClass;
        if (rawType.isInterface() || Modifier.isAbstract(rawType.getModifiers())) {
            if (configuredName == null) {
                throw new SerializationException(node, type, "No available configured type for instances of this type");
            }
            try {
                retClass = Class.forName(configuredName);
            }
            catch (final ClassNotFoundException e) {
                throw new SerializationException(node, type, "Unknown class of object " + configuredName, e);
            }
            if (!GenericTypeReflector.isSuperType(type, retClass)) {
                throw new SerializationException(node, type, "Configured type " + configuredName + " does not extend " + rawType.getCanonicalName());
            }
        }
        else {
            retClass = type;
        }
        return retClass;
    }
    
    @Override
    public void serialize(final Type type, final Object obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null) {
            final ConfigurationNode clazz = node.node("__class__");
            node.set(null);
            if (!clazz.virtual()) {
                node.node("__class__").set(clazz);
            }
            return;
        }
        final Class<?> rawType = GenericTypeReflector.erase(type);
        ObjectMapper<?> mapper;
        if (rawType.isInterface() || Modifier.isAbstract(rawType.getModifiers())) {
            node.node("__class__").set(obj.getClass().getName());
            mapper = this.get(obj.getClass());
        }
        else {
            mapper = this.get(type);
        }
        mapper.save(obj, node);
    }
    
    @Override
    public Object emptyValue(final Type specificType, final ConfigurationOptions options) {
        try {
            return this.get(specificType).load(BasicConfigurationNode.root(options.shouldCopyDefaults(false)));
        }
        catch (final SerializationException ex) {
            return null;
        }
    }
    
    private static <K, V, E extends Exception> V computeFromMap(final Map<K, V> map, final K key, final CheckedFunction<K, V, E> creator) throws E, Exception {
        try {
            return map.computeIfAbsent(key, k -> {
                try {
                    return creator.apply(k);
                }
                catch (final Exception e) {
                    if (e instanceof RuntimeException) {
                        throw (RuntimeException)e;
                    }
                    else {
                        throw new StacklessWrapper(e);
                    }
                }
            });
        }
        catch (final StacklessWrapper ex) {
            throw (Exception)ex.getCause();
        }
    }
    
    static Factory.Builder defaultBuilder() {
        return new Builder().defaultNamingScheme(NamingSchemes.LOWER_CASE_DASHED).addNodeResolver(NodeResolver.nodeKey()).addNodeResolver(NodeResolver.keyFromSetting()).addNodeResolver(NodeResolver.nodeFromParent()).addProcessor(Comment.class, Processor.comments()).addConstraint(Matches.class, String.class, Constraint.pattern()).addConstraint(Required.class, Constraint.required()).addPostProcessor(PostProcessor.methodsAnnotatedPostProcess()).addDiscoverer(FieldDiscoverer.emptyConstructorObject()).addDiscoverer(FieldDiscoverer.record());
    }
    
    static {
        INSTANCE = defaultBuilder().build();
    }
    
    private static class StacklessWrapper extends RuntimeException
    {
        private static final long serialVersionUID = 1759625646560465255L;
        
        StacklessWrapper(final Throwable cause) {
            super(cause);
        }
        
        @Override
        public Throwable fillInStackTrace() {
            return this;
        }
    }
    
    static class Builder implements Factory.Builder
    {
        private NamingScheme namingScheme;
        private final List<NodeResolver.Factory> resolvers;
        private final List<FieldDiscoverer<?>> discoverer;
        private final List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>> constraints;
        private final List<Definition<?, ?, ? extends Processor.Factory<?, ?>>> processors;
        private final List<PostProcessor.Factory> postProcessors;
        
        Builder() {
            this.resolvers = new ArrayList<NodeResolver.Factory>();
            this.discoverer = new ArrayList<FieldDiscoverer<?>>();
            this.constraints = new ArrayList<Definition<?, ?, ? extends Constraint.Factory<?, ?>>>();
            this.processors = new ArrayList<Definition<?, ?, ? extends Processor.Factory<?, ?>>>();
            this.postProcessors = new ArrayList<PostProcessor.Factory>();
        }
        
        @Override
        public Factory.Builder defaultNamingScheme(final NamingScheme scheme) {
            this.namingScheme = scheme;
            return this;
        }
        
        @Override
        public Builder addNodeResolver(final NodeResolver.Factory resolver) {
            this.resolvers.add(resolver);
            return this;
        }
        
        @Override
        public Builder addDiscoverer(final FieldDiscoverer<?> discoverer) {
            this.discoverer.add(discoverer);
            return this;
        }
        
        @Override
        public <A extends Annotation, T> Builder addProcessor(final Class<A> definition, final Class<T> valueType, final Processor.Factory<A, T> factory) {
            this.processors.add(Definition.of((Class<?>)definition, (Class<?>)valueType, factory));
            return this;
        }
        
        @Override
        public <A extends Annotation, T> Builder addConstraint(final Class<A> definition, final Class<T> valueType, final Constraint.Factory<A, T> factory) {
            this.constraints.add(Definition.of((Class<?>)definition, (Class<?>)valueType, factory));
            return this;
        }
        
        @Override
        public Builder addPostProcessor(final PostProcessor.Factory factory) {
            this.postProcessors.add(Objects.requireNonNull(factory, "factory"));
            return this;
        }
        
        @Override
        public ObjectMapper.Factory build() {
            return new ObjectMapperFactoryImpl(this);
        }
    }
}
