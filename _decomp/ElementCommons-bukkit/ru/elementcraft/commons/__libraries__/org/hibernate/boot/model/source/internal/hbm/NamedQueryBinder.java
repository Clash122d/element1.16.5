// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryCollectionLoadReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryJoinReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryScalarReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSynchronizeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.QueryBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.ImplicitHbmResultSetMappingDescriptorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinitionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedNativeQueryType;
import java.io.Serializable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmQueryParamType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedQueryType;

public class NamedQueryBinder
{
    public static void processNamedQuery(final HbmLocalMetadataBuildingContext context, final JaxbHbmNamedQueryType namedQueryBinding) {
        processNamedQuery(context, namedQueryBinding, "");
    }
    
    public static void processNamedQuery(final HbmLocalMetadataBuildingContext context, final JaxbHbmNamedQueryType namedQueryBinding, final String prefix) {
        final String registrationName = prefix + namedQueryBinding.getName();
        final NamedHqlQueryDefinition.Builder queryBuilder = new NamedHqlQueryDefinition.Builder(registrationName).setComment(namedQueryBinding.getComment()).setCacheable(namedQueryBinding.isCacheable()).setCacheMode(namedQueryBinding.getCacheMode()).setCacheRegion(namedQueryBinding.getCacheRegion()).setTimeout(namedQueryBinding.getTimeout()).setReadOnly(namedQueryBinding.isReadOnly()).setFlushMode(namedQueryBinding.getFlushMode()).setFetchSize(namedQueryBinding.getFetchSize());
        boolean foundQuery = false;
        for (final Object content : namedQueryBinding.getContent()) {
            if (content instanceof String) {
                final String hqlString = StringHelper.nullIfEmpty(((String)content).trim());
                if (!StringHelper.isNotEmpty(hqlString)) {
                    continue;
                }
                queryBuilder.setHqlString(hqlString);
                foundQuery = true;
            }
            else {
                final JaxbHbmQueryParamType paramTypeBinding = ((JAXBElement)content).getValue();
                queryBuilder.addParameterTypeHint(paramTypeBinding.getName(), paramTypeBinding.getType());
            }
        }
        if (!foundQuery) {
            throw new MappingException(String.format("Named query [%s] did not specify query string", namedQueryBinding.getName()), context.getOrigin());
        }
        context.getMetadataCollector().addNamedQuery(queryBuilder.build());
    }
    
    public static void processNamedNativeQuery(final HbmLocalMetadataBuildingContext context, final JaxbHbmNamedNativeQueryType namedQueryBinding) {
        processNamedNativeQuery(context, namedQueryBinding, "");
    }
    
    public static void processNamedNativeQuery(final HbmLocalMetadataBuildingContext context, final JaxbHbmNamedNativeQueryType namedQueryBinding, final String prefix) {
        if (namedQueryBinding.isCallable()) {
            DeprecationLogger.DEPRECATION_LOGGER.warn("Marking named native queries as callable is no longer supported; use `@jakarta.persistence.NamedStoredProcedureQuery` instead.  Ignoring.");
        }
        final String registrationName = prefix + namedQueryBinding.getName();
        final NamedNativeQueryDefinitionBuilder builder = new NamedNativeQueryDefinitionBuilder(registrationName).setComment(namedQueryBinding.getComment()).setCacheable(namedQueryBinding.isCacheable()).setCacheMode(namedQueryBinding.getCacheMode()).setCacheRegion(namedQueryBinding.getCacheRegion()).setTimeout(namedQueryBinding.getTimeout()).setReadOnly(namedQueryBinding.isReadOnly()).setFlushMode(namedQueryBinding.getFlushMode()).setFetchSize(namedQueryBinding.getFetchSize()).setResultSetMappingName(namedQueryBinding.getResultsetRef());
        final ImplicitHbmResultSetMappingDescriptorBuilder implicitResultSetMappingBuilder = new ImplicitHbmResultSetMappingDescriptorBuilder(registrationName, context);
        boolean foundQuery = false;
        for (final Object content : namedQueryBinding.getContent()) {
            final boolean wasQuery = processNamedQueryContentItem(content, builder, implicitResultSetMappingBuilder, namedQueryBinding, context);
            if (wasQuery) {
                foundQuery = true;
            }
        }
        if (!foundQuery) {
            throw new MappingException(String.format("Named native query [%s] did not specify query string", namedQueryBinding.getName()), context.getOrigin());
        }
        if (implicitResultSetMappingBuilder.hasAnyReturns()) {
            if (StringHelper.isNotEmpty(namedQueryBinding.getResultsetRef())) {
                throw new MappingException(String.format("Named native query [%s] specified both a resultset-ref and an inline mapping of results", namedQueryBinding.getName()), context.getOrigin());
            }
            context.getMetadataCollector().addResultSetMapping(implicitResultSetMappingBuilder.build(context));
            builder.setResultSetMappingName(implicitResultSetMappingBuilder.getRegistrationName());
        }
        if (namedQueryBinding.isCallable()) {
            final NamedProcedureCallDefinition definition = QueryBinder.createStoredProcedure(builder, (MetadataBuildingContext)context, () -> illegalCallSyntax(context, namedQueryBinding, builder.getSqlString()));
            context.getMetadataCollector().addNamedProcedureCallDefinition(definition);
            DeprecationLogger.DEPRECATION_LOGGER.warn("Marking named native queries as callable is deprecated; use `<named-stored-procedure-query/>` instead.");
        }
        else {
            context.getMetadataCollector().addNamedNativeQuery(builder.build());
        }
    }
    
    private static MappingException illegalCallSyntax(final HbmLocalMetadataBuildingContext context, final JaxbHbmNamedNativeQueryType namedQueryBinding, final String sqlString) {
        return new MappingException(String.format("Callable named native query [%s] doesn't use the JDBC call syntax: %s", namedQueryBinding.getName(), sqlString), context.getOrigin());
    }
    
    private static boolean processNamedQueryContentItem(final Object content, final NamedNativeQueryDefinitionBuilder queryBuilder, final ImplicitHbmResultSetMappingDescriptorBuilder implicitResultSetMappingBuilder, final JaxbHbmNamedNativeQueryType namedQueryBinding, final HbmLocalMetadataBuildingContext context) {
        if (content instanceof String) {
            final String contentString = StringHelper.nullIfEmpty(((String)content).trim());
            if (contentString != null) {
                queryBuilder.setSqlString((String)content);
                return true;
            }
            return false;
        }
        else {
            if (content instanceof JAXBElement) {
                return processNamedQueryContentItem(((JAXBElement)content).getValue(), queryBuilder, implicitResultSetMappingBuilder, namedQueryBinding, context);
            }
            if (content instanceof JaxbHbmQueryParamType) {
                final JaxbHbmQueryParamType paramTypeBinding = (JaxbHbmQueryParamType)content;
                queryBuilder.addParameterTypeHint(paramTypeBinding.getName(), paramTypeBinding.getType());
            }
            else if (content instanceof JaxbHbmSynchronizeType) {
                final JaxbHbmSynchronizeType synchronizedSpace = (JaxbHbmSynchronizeType)content;
                queryBuilder.addSynchronizedQuerySpace(synchronizedSpace.getTable());
            }
            else if (content instanceof JaxbHbmNativeQueryScalarReturnType) {
                implicitResultSetMappingBuilder.addReturn((JaxbHbmNativeQueryScalarReturnType)content);
            }
            else if (content instanceof JaxbHbmNativeQueryReturnType) {
                implicitResultSetMappingBuilder.addReturn((JaxbHbmNativeQueryReturnType)content);
            }
            else if (content instanceof JaxbHbmNativeQueryJoinReturnType) {
                implicitResultSetMappingBuilder.addReturn((JaxbHbmNativeQueryJoinReturnType)content);
            }
            else {
                if (!(content instanceof JaxbHbmNativeQueryCollectionLoadReturnType)) {
                    throw new MappingException(String.format(Locale.ENGLISH, "Encountered unexpected content type [%s] for named native query [%s] : [%s]", content.getClass().getName(), namedQueryBinding.getName(), content), context.getOrigin());
                }
                implicitResultSetMappingBuilder.addReturn((JaxbHbmNativeQueryCollectionLoadReturnType)content);
            }
            return false;
        }
    }
}
