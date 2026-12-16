// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ConvertedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.CustomMutabilityConvertedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.NamedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ImmutableNamedBasicTypeImpl;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

public class BasicTypeRegistry implements Serializable
{
    private static final CoreMessageLogger LOG;
    private final TypeConfiguration typeConfiguration;
    private final Map<JdbcType, Map<JavaType<?>, BasicType<?>>> registryValues;
    private boolean primed;
    private final Map<String, BasicType<?>> typesByName;
    private final Map<String, BasicTypeReference<?>> typeReferencesByName;
    
    public BasicTypeRegistry(final TypeConfiguration typeConfiguration) {
        this.registryValues = new ConcurrentHashMap<JdbcType, Map<JavaType<?>, BasicType<?>>>();
        this.typesByName = new ConcurrentHashMap<String, BasicType<?>>();
        this.typeReferencesByName = new ConcurrentHashMap<String, BasicTypeReference<?>>();
        this.typeConfiguration = typeConfiguration;
    }
    
    public <J> BasicType<J> getRegisteredType(final String key) {
        BasicType<?> basicType = this.typesByName.get(key);
        if (basicType == null) {
            basicType = this.resolveTypeReference(key);
        }
        return (BasicType<J>)basicType;
    }
    
    private BasicType<?> resolveTypeReference(final String name) {
        final BasicTypeReference<?> typeReference = this.typeReferencesByName.get(name);
        if (typeReference == null) {
            return null;
        }
        if (!name.equals(typeReference.getName())) {
            final BasicType<?> basicType = this.typesByName.get(typeReference.getName());
            if (basicType != null) {
                return basicType;
            }
        }
        return this.createBasicType(name, typeReference);
    }
    
    private BasicType<?> createBasicType(final String name, final BasicTypeReference<?> typeReference) {
        final JavaType<Object> javaType = this.typeConfiguration.getJavaTypeRegistry().getDescriptor(typeReference.getBindableJavaType());
        final JdbcType jdbcType = this.typeConfiguration.getJdbcTypeRegistry().getDescriptor(typeReference.getSqlTypeCode());
        final BasicType<?> createdType = createBasicType(typeReference, javaType, jdbcType);
        this.primeRegistryEntry(createdType);
        this.typesByName.put(typeReference.getName(), createdType);
        this.typesByName.put(name, createdType);
        return createdType;
    }
    
    private static BasicType<?> createBasicType(final BasicTypeReference<?> typeReference, final JavaType<Object> javaType, final JdbcType jdbcType) {
        final String name = typeReference.getName();
        if (typeReference.getConverter() == null) {
            return typeReference.isForceImmutable() ? new ImmutableNamedBasicTypeImpl<Object>(javaType, jdbcType, name) : new NamedBasicTypeImpl<Object>(javaType, jdbcType, name);
        }
        final BasicValueConverter<?, ?> converter = typeReference.getConverter();
        assert javaType == converter.getDomainJavaType();
        return typeReference.isForceImmutable() ? new CustomMutabilityConvertedBasicTypeImpl<Object>(name, jdbcType, (BasicValueConverter<Object, ?>)converter, ImmutableMutabilityPlan.instance()) : new ConvertedBasicTypeImpl<Object>(name, jdbcType, (BasicValueConverter<Object, ?>)converter);
    }
    
    public <J> BasicType<J> getRegisteredType(final Type javaType) {
        return this.getRegisteredType(javaType.getTypeName());
    }
    
    public <J> BasicType<J> getRegisteredType(final Class<J> javaType) {
        return this.getRegisteredType(javaType.getTypeName());
    }
    
    public <J> BasicType<J> resolve(final BasicTypeReference<J> basicTypeReference) {
        return this.getRegisteredType(basicTypeReference.getName());
    }
    
    public <J> BasicType<J> resolve(final Class<J> javaType, final int sqlTypeCode) {
        return this.resolve((Type)javaType, sqlTypeCode);
    }
    
    public <J> BasicType<J> resolve(final Type javaType, final int sqlTypeCode) {
        return this.resolve(this.typeConfiguration.getJavaTypeRegistry().getDescriptor(javaType), sqlTypeCode);
    }
    
    public <J> BasicType<J> resolve(final JavaType<J> javaType, final int sqlTypeCode) {
        return this.resolve(javaType, this.typeConfiguration.getJdbcTypeRegistry().getDescriptor(sqlTypeCode));
    }
    
    public <J> BasicType<J> resolve(final JavaType<J> javaType, final JdbcType jdbcType) {
        return this.resolve(javaType, jdbcType, () -> this.resolvedType((JavaType<Object>)javaType, jdbcType));
    }
    
    private <J> BasicType<J> resolvedType(final JavaType<J> javaType, final JdbcType jdbcType) {
        if (javaType instanceof BasicPluralJavaType && jdbcType instanceof ArrayJdbcType) {
            return (BasicType<J>)this.resolvedType((ArrayJdbcType)jdbcType, (BasicPluralJavaType<Object>)(BasicPluralJavaType)javaType);
        }
        return new BasicTypeImpl<J>(javaType, jdbcType);
    }
    
    private <E> BasicType<?> resolvedType(final ArrayJdbcType arrayType, final BasicPluralJavaType<E> castPluralJavaType) {
        final BasicType<E> elementType = this.resolve(castPluralJavaType.getElementJavaType(), arrayType.getElementJdbcType());
        final BasicType<?> resolvedType = castPluralJavaType.resolveType(this.typeConfiguration, this.typeConfiguration.getCurrentBaseSqlTypeIndicators().getDialect(), elementType, null, this.typeConfiguration.getCurrentBaseSqlTypeIndicators());
        if (resolvedType instanceof BasicPluralType) {
            this.register(resolvedType);
        }
        else if (resolvedType == null) {
            final Class<?> elementJavaTypeClass = elementType.getJavaTypeDescriptor().getJavaTypeClass();
            if (elementJavaTypeClass != null && elementJavaTypeClass.isArray() && elementJavaTypeClass != byte[].class) {
                throw new MappingException("Nested arrays (with the exception of byte[][]) are not supported");
            }
        }
        return resolvedType;
    }
    
    public <J> BasicType<J> resolve(final JavaType<J> javaType, final JdbcType jdbcType, final String baseTypeName) {
        return this.resolve(javaType, jdbcType, () -> new NamedBasicTypeImpl(javaType, jdbcType, baseTypeName));
    }
    
    public <J> BasicType<J> resolve(final JavaType<J> javaType, final JdbcType jdbcType, final Supplier<BasicType<J>> creator) {
        final BasicType<?> registeredBasicType = this.registryForJdbcType(jdbcType).get(javaType);
        return (BasicType<J>)((registeredBasicType != null) ? registeredBasicType : this.createIfUnregistered((JavaType<Object>)javaType, jdbcType, (Supplier<BasicType<Object>>)creator));
    }
    
    private <J> BasicType<J> createIfUnregistered(final JavaType<J> javaType, final JdbcType jdbcType, final Supplier<BasicType<J>> creator) {
        final BasicType<J> registeredType = this.getRegisteredType(javaType.getJavaType());
        if (registeredTypeMatches(javaType, jdbcType, registeredType)) {
            return registeredType;
        }
        final BasicType<J> createdType = creator.get();
        this.register(javaType, jdbcType, createdType);
        return createdType;
    }
    
    private static <J> boolean registeredTypeMatches(final JavaType<J> javaType, final JdbcType jdbcType, final BasicType<J> registeredType) {
        return registeredType != null && registeredType.getJdbcType() == jdbcType && registeredType.getMappedJavaType() == javaType;
    }
    
    private <J> void register(final JavaType<J> javaType, final JdbcType jdbcType, final BasicType<J> createdType) {
        if (createdType != null) {
            this.registryForJdbcType(jdbcType).put(javaType, createdType);
            try {
                this.typeConfiguration.getMetadataBuildingContext().getBootstrapContext().registerAdHocBasicType(createdType);
            }
            catch (final Exception ex) {}
        }
    }
    
    public void register(final BasicType<?> type) {
        this.register(type, type.getRegistrationKeys());
    }
    
    public void register(final BasicType<?> type, final String key) {
        this.register(type, new String[] { key });
    }
    
    public void register(final BasicType<?> type, final String... keys) {
        if (!this.isPrimed()) {
            throw new IllegalStateException("BasicTypeRegistry not yet primed.  Calls to `#register` not valid until after primed");
        }
        if (type == null) {
            throw new HibernateException("Type to register cannot be null");
        }
        this.applyOrOverwriteEntry(type);
        if (CollectionHelper.isEmpty(keys)) {
            BasicTypeRegistry.LOG.typeDefinedNoRegistrationKeys(type);
        }
        else {
            this.applyRegistrationKeys(type, keys);
        }
    }
    
    private void applyOrOverwriteEntry(final BasicType<?> type) {
        final JdbcType jdbcType = type.getJdbcType();
        final BasicType<?> existing = this.registryForJdbcType(jdbcType).put(type.getMappedJavaType(), type);
        if (existing != null) {
            BasicTypeRegistry.LOG.debugf("BasicTypeRegistry registration overwritten (%s + %s); previous =`%s`", jdbcType.getFriendlyName(), type.getJavaTypeDescriptor(), existing);
        }
    }
    
    public <T> CustomType<T> register(final UserType<T> type, final String... keys) {
        final CustomType<T> customType = new CustomType<T>(type, keys, this.typeConfiguration);
        this.register(customType);
        return customType;
    }
    
    public void unregister(final String... keys) {
        for (final String key : keys) {
            this.typesByName.remove(key);
        }
    }
    
    @Internal
    public void addTypeReferenceRegistrationKey(final String typeReferenceKey, final String... additionalTypeReferenceKeys) {
        final BasicTypeReference<?> basicTypeReference = this.typeReferencesByName.get(typeReferenceKey);
        if (basicTypeReference == null) {
            throw new IllegalArgumentException("Couldn't find type reference with name: " + typeReferenceKey);
        }
        for (final String additionalTypeReferenceKey : additionalTypeReferenceKeys) {
            this.typeReferencesByName.put(additionalTypeReferenceKey, basicTypeReference);
        }
    }
    
    public boolean isPrimed() {
        return this.primed;
    }
    
    public void primed() {
        this.primed = true;
    }
    
    public void addPrimeEntry(final BasicType<?> type, final String legacyTypeClassName, final String[] registrationKeys) {
        if (this.primed) {
            throw new IllegalStateException("BasicTypeRegistry already primed");
        }
        if (type == null) {
            throw new HibernateException("Type to register cannot be null");
        }
        this.primeRegistryEntry(type);
        if (StringHelper.isNotEmpty(legacyTypeClassName)) {
            this.typesByName.put(legacyTypeClassName, type);
        }
        if (registrationKeys == null || registrationKeys.length == 0) {
            BasicTypeRegistry.LOG.typeDefinedNoRegistrationKeys(type);
        }
        else {
            this.applyRegistrationKeys(type, registrationKeys);
        }
    }
    
    public void addPrimeEntry(final BasicTypeReference<?> type, final String legacyTypeClassName, final String[] registrationKeys) {
        if (this.primed) {
            throw new IllegalStateException("BasicTypeRegistry already primed");
        }
        if (type == null) {
            throw new HibernateException("Type to register cannot be null");
        }
        if (StringHelper.isNotEmpty(legacyTypeClassName)) {
            this.typeReferencesByName.put(legacyTypeClassName, type);
        }
        if (registrationKeys == null || registrationKeys.length == 0) {
            BasicTypeRegistry.LOG.typeDefinedNoRegistrationKeys(type);
        }
        else {
            this.applyRegistrationKeys(type, registrationKeys);
        }
    }
    
    private void primeRegistryEntry(final BasicType<?> type) {
        final JdbcType jdbcType = type.getJdbcType();
        final BasicType<?> existing = this.registryForJdbcType(jdbcType).get(type.getMappedJavaType());
        if (existing != null) {
            BasicTypeRegistry.LOG.debugf("Skipping registration of BasicType (%s + %s); still priming.  existing = %s", jdbcType.getFriendlyName(), type.getJavaTypeDescriptor(), existing);
        }
        else {
            this.registryForJdbcType(jdbcType).put(type.getMappedJavaType(), type);
        }
    }
    
    private Map<JavaType<?>, BasicType<?>> registryForJdbcType(final JdbcType jdbcType) {
        return this.registryValues.computeIfAbsent(jdbcType, key -> new ConcurrentHashMap());
    }
    
    private void applyRegistrationKeys(final BasicType<?> type, final String[] keys) {
        for (String key : keys) {
            if (key != null) {
                key = key.intern();
                BasicTypeRegistry.LOG.debugf("Adding type registration %s -> %s", key, type);
                final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type old = this.typesByName.put(key, type);
                if (old != null && old != type) {
                    BasicTypeRegistry.LOG.debugf("Type registration key [%s] overrode previous entry : `%s`", key, old);
                }
            }
        }
    }
    
    private void applyRegistrationKeys(final BasicTypeReference<?> type, final String[] keys) {
        for (String key : keys) {
            if (key != null) {
                key = key.intern();
                BasicTypeRegistry.LOG.debugf("Adding type registration %s -> %s", key, type);
                final BasicTypeReference<?> old = this.typeReferencesByName.put(key, type);
                if (old != null && old != type) {
                    BasicTypeRegistry.LOG.debugf("Type registration key [%s] overrode previous entry : `%s`", key, old);
                }
            }
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(BasicTypeRegistry.class);
    }
}
