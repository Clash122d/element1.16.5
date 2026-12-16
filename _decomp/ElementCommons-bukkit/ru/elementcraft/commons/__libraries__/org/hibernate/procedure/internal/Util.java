// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.UnknownSqlResultSetMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;

public class Util
{
    private Util() {
    }
    
    public static void resolveResultSetMappings(final String[] resultSetMappingNames, final Class[] resultSetMappingClasses, final ResultSetMapping resultSetMapping, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        if (!ArrayHelper.isEmpty(resultSetMappingNames)) {
            if (!ArrayHelper.isEmpty(resultSetMappingClasses)) {
                throw new IllegalArgumentException("Cannot specify both result-set mapping names and classes");
            }
            resolveResultSetMappingNames(resultSetMappingNames, resultSetMapping, querySpaceConsumer, context);
        }
        else if (!ArrayHelper.isEmpty(resultSetMappingClasses)) {
            resolveResultSetMappingClasses(resultSetMappingClasses, resultSetMapping, querySpaceConsumer, context);
        }
    }
    
    public static void resolveResultSetMappingNames(final String[] resultSetMappingNames, final ResultSetMapping resultSetMapping, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        final NamedObjectRepository namedObjectRepository = context.getSessionFactory().getQueryEngine().getNamedObjectRepository();
        for (final String resultSetMappingName : resultSetMappingNames) {
            final NamedResultSetMappingMemento memento = namedObjectRepository.getResultSetMappingMemento(resultSetMappingName);
            if (memento == null) {
                throw new UnknownSqlResultSetMappingException("Unknown SqlResultSetMapping [" + resultSetMappingName);
            }
            memento.resolve(resultSetMapping, querySpaceConsumer, context);
        }
    }
    
    public static void resolveResultSetMappingClasses(final Class[] resultSetMappingClasses, final ResultSetMapping resultSetMapping, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        final MappingMetamodelImplementor mappingMetamodel = context.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
        final JavaTypeRegistry javaTypeRegistry = mappingMetamodel.getTypeConfiguration().getJavaTypeRegistry();
        for (final Class<?> resultSetMappingClass : resultSetMappingClasses) {
            final EntityPersister entityDescriptor = mappingMetamodel.findEntityDescriptor(resultSetMappingClass);
            if (entityDescriptor != null) {
                resultSetMapping.addResultBuilder(new EntityDomainResultBuilder(entityDescriptor));
                for (final String querySpace : entityDescriptor.getSynchronizedQuerySpaces()) {
                    querySpaceConsumer.accept(querySpace);
                }
            }
            else {
                final JavaType<?> basicType = javaTypeRegistry.getDescriptor(resultSetMappingClass);
                if (basicType != null) {
                    resultSetMapping.addResultBuilder(new ScalarDomainResultBuilder<Object>(basicType));
                }
            }
        }
    }
}
