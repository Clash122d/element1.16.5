// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.CustomIdGeneratorCreationContext;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Locale;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.UUIDJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;

public class UuidGenerator implements BeforeExecutionGenerator
{
    private final UuidValueGenerator generator;
    private final UUIDJavaType.ValueTransformer valueTransformer;
    
    @Internal
    public UuidGenerator(final Class<?> memberType) {
        this.generator = StandardRandomStrategy.INSTANCE;
        this.valueTransformer = this.determineProperTransformer(memberType);
    }
    
    private UuidGenerator(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator config, final Member idMember) {
        if (config.algorithm() != UuidValueGenerator.class) {
            if (config.style() != ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator.Style.AUTO) {
                throw new MappingException(String.format(Locale.ROOT, "Style [%s] should not be specified with custom UUID value generator : %s.%s", config.style().name(), idMember.getDeclaringClass().getName(), idMember.getName()));
            }
            this.generator = instantiateCustomGenerator(config.algorithm());
        }
        else if (config.style() == ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator.Style.TIME) {
            this.generator = new CustomVersionOneStrategy();
        }
        else {
            this.generator = StandardRandomStrategy.INSTANCE;
        }
        final Class<?> propertyType = ReflectHelper.getPropertyType(idMember);
        this.valueTransformer = this.determineProperTransformer(propertyType);
    }
    
    private static UuidValueGenerator instantiateCustomGenerator(final Class<? extends UuidValueGenerator> algorithmClass) {
        try {
            return (UuidValueGenerator)algorithmClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw new HibernateException("Unable to instantiate " + algorithmClass.getName(), (Throwable)e);
        }
    }
    
    private UUIDJavaType.ValueTransformer determineProperTransformer(final Class<?> propertyType) {
        if (UUID.class.isAssignableFrom(propertyType)) {
            return UUIDJavaType.PassThroughTransformer.INSTANCE;
        }
        if (String.class.isAssignableFrom(propertyType)) {
            return UUIDJavaType.ToStringTransformer.INSTANCE;
        }
        if (byte[].class.isAssignableFrom(propertyType)) {
            return UUIDJavaType.ToBytesTransformer.INSTANCE;
        }
        throw new HibernateException("Unanticipated return type [" + propertyType.getName() + "] for UUID conversion");
    }
    
    public UuidGenerator(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator config, final Member idMember, final CustomIdGeneratorCreationContext creationContext) {
        this(config, idMember);
    }
    
    public UuidGenerator(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator config, final Member member, final GeneratorCreationContext creationContext) {
        this(config, member);
    }
    
    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_ONLY;
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object owner, final Object currentValue, final EventType eventType) {
        return this.valueTransformer.transform(this.generator.generateUuid(session));
    }
    
    @Internal
    public UuidValueGenerator getValueGenerator() {
        return this.generator;
    }
    
    @Internal
    public UUIDJavaType.ValueTransformer getValueTransformer() {
        return this.valueTransformer;
    }
}
