// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import java.util.Iterator;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedAndMetadata;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.EnumResolver;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.KeyDeserializers;

public class StdKeyDeserializers implements KeyDeserializers, Serializable
{
    private static final long serialVersionUID = 1L;
    
    public static KeyDeserializer constructEnumKeyDeserializer(final EnumResolver enumResolver) {
        return new StdKeyDeserializer.EnumKD(enumResolver, null);
    }
    
    public static KeyDeserializer constructEnumKeyDeserializer(final EnumResolver enumResolver, final AnnotatedMethod factory) {
        return new StdKeyDeserializer.EnumKD(enumResolver, factory);
    }
    
    public static KeyDeserializer constructEnumKeyDeserializer(final EnumResolver enumRes, final EnumResolver byEnumNamingResolver, final EnumResolver byToStringResolver, final EnumResolver byIndexResolver) {
        return new StdKeyDeserializer.EnumKD(enumRes, null, byEnumNamingResolver, byToStringResolver, byIndexResolver);
    }
    
    public static KeyDeserializer constructEnumKeyDeserializer(final EnumResolver enumResolver, final AnnotatedMethod factory, final EnumResolver enumNamingResolver, final EnumResolver byToStringResolver, final EnumResolver byIndexResolver) {
        return new StdKeyDeserializer.EnumKD(enumResolver, factory, enumNamingResolver, byToStringResolver, byIndexResolver);
    }
    
    public static KeyDeserializer constructDelegatingKeyDeserializer(final DeserializationConfig config, final JavaType type, final JsonDeserializer<?> deser) {
        return new StdKeyDeserializer.DelegatingKD(type.getRawClass(), deser);
    }
    
    public static KeyDeserializer findStringBasedKeyDeserializer(final DeserializationConfig config, final JavaType type) throws JsonMappingException {
        final BeanDescription beanDesc = config.introspectForCreation(type);
        final AnnotatedAndMetadata<AnnotatedConstructor, JsonCreator.Mode> ctorInfo = _findStringConstructor(beanDesc);
        if (ctorInfo != null && ctorInfo.metadata != null) {
            return _constructCreatorKeyDeserializer(config, ctorInfo.annotated);
        }
        final List<AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode>> factoryCandidates = beanDesc.getFactoryMethodsWithMode();
        factoryCandidates.removeIf(m -> ((AnnotatedMethod)m.annotated).getParameterCount() != 1 || ((AnnotatedMethod)m.annotated).getRawParameterType(0) != String.class || m.metadata == JsonCreator.Mode.PROPERTIES);
        final AnnotatedMethod explicitFactory = _findExplicitStringFactoryMethod(factoryCandidates);
        if (explicitFactory != null) {
            return _constructCreatorKeyDeserializer(config, explicitFactory);
        }
        if (ctorInfo != null) {
            return _constructCreatorKeyDeserializer(config, ctorInfo.annotated);
        }
        if (!factoryCandidates.isEmpty()) {
            return _constructCreatorKeyDeserializer(config, (AnnotatedMember)factoryCandidates.get(0).annotated);
        }
        return null;
    }
    
    private static KeyDeserializer _constructCreatorKeyDeserializer(final DeserializationConfig config, final AnnotatedMember creator) {
        if (creator instanceof AnnotatedConstructor) {
            final Constructor<?> rawCtor = ((AnnotatedConstructor)creator).getAnnotated();
            if (config.canOverrideAccessModifiers()) {
                ClassUtil.checkAndFixAccess(rawCtor, config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new StdKeyDeserializer.StringCtorKeyDeserializer(rawCtor);
        }
        final Method m = ((AnnotatedMethod)creator).getAnnotated();
        if (config.canOverrideAccessModifiers()) {
            ClassUtil.checkAndFixAccess(m, config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new StdKeyDeserializer.StringFactoryKeyDeserializer(m);
    }
    
    private static AnnotatedAndMetadata<AnnotatedConstructor, JsonCreator.Mode> _findStringConstructor(final BeanDescription beanDesc) {
        for (final AnnotatedAndMetadata<AnnotatedConstructor, JsonCreator.Mode> entry : beanDesc.getConstructorsWithMode()) {
            final AnnotatedConstructor ctor = entry.annotated;
            if (ctor.getParameterCount() == 1 && String.class == ctor.getRawParameterType(0)) {
                return entry;
            }
        }
        return null;
    }
    
    private static AnnotatedMethod _findExplicitStringFactoryMethod(final List<AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode>> candidates) throws JsonMappingException {
        AnnotatedMethod match = null;
        for (final AnnotatedAndMetadata<AnnotatedMethod, JsonCreator.Mode> entry : candidates) {
            if (entry.metadata != null) {
                if (match != null) {
                    final Class<?> rawKeyType = entry.annotated.getDeclaringClass();
                    throw new IllegalArgumentException("Multiple suitable annotated Creator factory methods to be used as the Key deserializer for type " + ClassUtil.nameOf(rawKeyType));
                }
                match = entry.annotated;
            }
        }
        return match;
    }
    
    @Override
    public KeyDeserializer findKeyDeserializer(final JavaType type, final DeserializationConfig config, final BeanDescription beanDesc) throws JsonMappingException {
        Class<?> raw = type.getRawClass();
        if (raw.isPrimitive()) {
            raw = ClassUtil.wrapperType(raw);
        }
        return StdKeyDeserializer.forType(raw);
    }
}
