// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid.StandardRandomStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.UUIDJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

@Deprecated(since = "6.0")
public class UUIDGenerator implements IdentifierGenerator, StandardGenerator
{
    private static final CoreMessageLogger LOG;
    public static final String UUID_GEN_STRATEGY = "uuid_gen_strategy";
    public static final String UUID_GEN_STRATEGY_CLASS = "uuid_gen_strategy_class";
    private UUIDGenerationStrategy strategy;
    private UUIDJavaType.ValueTransformer valueTransformer;
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) throws MappingException {
        this.strategy = (UUIDGenerationStrategy)parameters.get("uuid_gen_strategy");
        if (this.strategy == null) {
            final String strategyClassName = parameters.getProperty("uuid_gen_strategy_class");
            if (strategyClassName != null) {
                try {
                    final Class<?> strategyClass = serviceRegistry.requireService(ClassLoaderService.class).classForName(strategyClassName);
                    try {
                        this.strategy = (UUIDGenerationStrategy)strategyClass.newInstance();
                    }
                    catch (final Exception e) {
                        UUIDGenerator.LOG.unableToInstantiateUuidGenerationStrategy(e);
                    }
                }
                catch (final ClassLoadingException ignore) {
                    UUIDGenerator.LOG.unableToLocateUuidGenerationStrategy(strategyClassName);
                }
            }
        }
        if (this.strategy == null) {
            this.strategy = StandardRandomStrategy.INSTANCE;
        }
        if (UUID.class.isAssignableFrom(type.getReturnedClass())) {
            this.valueTransformer = UUIDJavaType.PassThroughTransformer.INSTANCE;
        }
        else if (String.class.isAssignableFrom(type.getReturnedClass())) {
            this.valueTransformer = UUIDJavaType.ToStringTransformer.INSTANCE;
        }
        else {
            if (!byte[].class.isAssignableFrom(type.getReturnedClass())) {
                throw new HibernateException("Unanticipated return type [" + type.getReturnedClassName() + "] for UUID conversion");
            }
            this.valueTransformer = UUIDJavaType.ToBytesTransformer.INSTANCE;
        }
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object object) throws HibernateException {
        return this.valueTransformer.transform(this.strategy.generateUUID(session));
    }
    
    static {
        LOG = CoreLogging.messageLogger(UUIDGenerator.class);
    }
}
