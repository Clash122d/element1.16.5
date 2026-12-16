// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.HbmLocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryCollectionLoadReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryJoinReturnType;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryScalarReturnType;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class ImplicitHbmResultSetMappingDescriptorBuilder
{
    private final String registrationName;
    private final MetadataBuildingContext metadataBuildingContext;
    private final List<ResultDescriptor> resultDescriptors;
    private Map<String, Map<String, HbmResultSetMappingDescriptor.JoinDescriptor>> joinDescriptors;
    private Map<String, HbmResultSetMappingDescriptor.HbmFetchParent> fetchParentByAlias;
    private boolean foundEntityReturn;
    private boolean foundCollectionReturn;
    
    public ImplicitHbmResultSetMappingDescriptorBuilder(final String queryRegistrationName, final MetadataBuildingContext metadataBuildingContext) {
        this.registrationName = queryRegistrationName;
        BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Creating implicit HbmResultSetMappingDescriptor for named-native-query : %s", this.registrationName);
        this.metadataBuildingContext = metadataBuildingContext;
        this.resultDescriptors = new ArrayList<ResultDescriptor>();
    }
    
    public ImplicitHbmResultSetMappingDescriptorBuilder(final String queryRegistrationName, final int numberOfReturns, final MetadataBuildingContext metadataBuildingContext) {
        this.registrationName = queryRegistrationName;
        this.metadataBuildingContext = metadataBuildingContext;
        this.resultDescriptors = new ArrayList<ResultDescriptor>(numberOfReturns);
    }
    
    public String getRegistrationName() {
        return this.registrationName;
    }
    
    public boolean hasAnyReturns() {
        return !this.resultDescriptors.isEmpty();
    }
    
    public ImplicitHbmResultSetMappingDescriptorBuilder addReturn(final JaxbHbmNativeQueryScalarReturnType returnMapping) {
        this.resultDescriptors.add(new HbmResultSetMappingDescriptor.ScalarDescriptor(returnMapping.getColumn(), returnMapping.getType()));
        return this;
    }
    
    public ImplicitHbmResultSetMappingDescriptorBuilder addReturn(final JaxbHbmNativeQueryReturnType returnMapping) {
        this.foundEntityReturn = true;
        final HbmResultSetMappingDescriptor.EntityResultDescriptor resultDescriptor = new HbmResultSetMappingDescriptor.EntityResultDescriptor(returnMapping, () -> this.joinDescriptors, this.registrationName, this.metadataBuildingContext);
        this.resultDescriptors.add(resultDescriptor);
        if (this.fetchParentByAlias == null) {
            this.fetchParentByAlias = new HashMap<String, HbmResultSetMappingDescriptor.HbmFetchParent>();
        }
        this.fetchParentByAlias.put(returnMapping.getAlias(), resultDescriptor);
        return this;
    }
    
    public ImplicitHbmResultSetMappingDescriptorBuilder addReturn(final JaxbHbmNativeQueryJoinReturnType returnMapping) {
        if (this.joinDescriptors == null) {
            this.joinDescriptors = new HashMap<String, Map<String, HbmResultSetMappingDescriptor.JoinDescriptor>>();
        }
        if (this.fetchParentByAlias == null) {
            this.fetchParentByAlias = new HashMap<String, HbmResultSetMappingDescriptor.HbmFetchParent>();
        }
        HbmResultSetMappingDescriptor.collectJoinFetch(returnMapping, this.joinDescriptors, this.fetchParentByAlias, this.registrationName, this.metadataBuildingContext);
        return this;
    }
    
    public ImplicitHbmResultSetMappingDescriptorBuilder addReturn(final JaxbHbmNativeQueryCollectionLoadReturnType returnMapping) {
        this.foundCollectionReturn = true;
        final HbmResultSetMappingDescriptor.CollectionResultDescriptor resultDescriptor = new HbmResultSetMappingDescriptor.CollectionResultDescriptor(returnMapping, () -> this.joinDescriptors, this.registrationName, this.metadataBuildingContext);
        this.resultDescriptors.add(resultDescriptor);
        if (this.fetchParentByAlias == null) {
            this.fetchParentByAlias = new HashMap<String, HbmResultSetMappingDescriptor.HbmFetchParent>();
        }
        this.fetchParentByAlias.put(returnMapping.getAlias(), resultDescriptor);
        return this;
    }
    
    public HbmResultSetMappingDescriptor build(final HbmLocalMetadataBuildingContext context) {
        if (this.foundCollectionReturn && this.resultDescriptors.size() > 1) {
            throw new MappingException("HBM return-collection ResultSet mapping cannot define entity or scalar returns : " + this.registrationName, context.getOrigin());
        }
        if (this.joinDescriptors != null && !this.foundEntityReturn && !this.foundCollectionReturn) {
            throw new MappingException("HBM return-join ResultSet mapping must be used in conjunction with root entity or collection return : " + this.registrationName, context.getOrigin());
        }
        return new HbmResultSetMappingDescriptor(this.registrationName, this.resultDescriptors, (this.joinDescriptors != null) ? this.joinDescriptors : Collections.emptyMap(), (this.fetchParentByAlias != null) ? this.fetchParentByAlias : Collections.emptyMap());
    }
}
