// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultMementoBasicStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultMementoCollectionStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.FetchMementoEmbeddableStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.FetchMementoEntityStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMementoBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultMementoEntityStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.FetchMementoBasicStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.FetchMementoHbmStandard;
import java.util.Set;
import java.util.HashSet;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryPropertyReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.NamedResultSetMappingMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMemento;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryScalarReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryJoinReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryCollectionLoadReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryReturnType;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.BootLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmResultSetMappingType;
import java.util.Map;
import java.util.List;

public class HbmResultSetMappingDescriptor implements NamedResultSetMappingDescriptor
{
    private final String registrationName;
    private final List<ResultDescriptor> resultDescriptors;
    private final Map<String, Map<String, JoinDescriptor>> joinDescriptors;
    private final Map<String, HbmFetchParent> fetchParentByAlias;
    
    public HbmResultSetMappingDescriptor(final JaxbHbmResultSetMappingType hbmResultSetMapping, final MetadataBuildingContext context) {
        this.registrationName = hbmResultSetMapping.getName();
        BootLogging.BOOT_LOGGER.debugf("Creating explicit HbmResultSetMappingDescriptor : %s", this.registrationName);
        final List<?> hbmValueMappingsSource = hbmResultSetMapping.getValueMappingSources();
        final List<ResultDescriptor> localResultDescriptors = (List<ResultDescriptor>)CollectionHelper.arrayList(hbmValueMappingsSource.size());
        this.joinDescriptors = new HashMap<String, Map<String, JoinDescriptor>>();
        this.fetchParentByAlias = new HashMap<String, HbmFetchParent>();
        boolean foundCollectionReturn = false;
        for (int i = 0; i < hbmValueMappingsSource.size(); ++i) {
            final Object hbmValueMapping = hbmValueMappingsSource.get(i);
            if (hbmValueMapping == null) {
                throw new IllegalStateException("ValueMappingSources contained null reference(s)");
            }
            if (hbmValueMapping instanceof JaxbHbmNativeQueryReturnType) {
                final JaxbHbmNativeQueryReturnType hbmEntityReturn = (JaxbHbmNativeQueryReturnType)hbmValueMapping;
                final EntityResultDescriptor entityResultDescriptor = new EntityResultDescriptor(hbmEntityReturn, () -> this.joinDescriptors, this.registrationName, context);
                localResultDescriptors.add(entityResultDescriptor);
                this.fetchParentByAlias.put(entityResultDescriptor.tableAlias, entityResultDescriptor);
            }
            else if (hbmValueMapping instanceof JaxbHbmNativeQueryCollectionLoadReturnType) {
                final JaxbHbmNativeQueryCollectionLoadReturnType hbmCollectionReturn = (JaxbHbmNativeQueryCollectionLoadReturnType)hbmValueMapping;
                foundCollectionReturn = true;
                final CollectionResultDescriptor collectionResultDescriptor = new CollectionResultDescriptor(hbmCollectionReturn, () -> this.joinDescriptors, this.registrationName, context);
                localResultDescriptors.add(collectionResultDescriptor);
                this.fetchParentByAlias.put(collectionResultDescriptor.tableAlias, collectionResultDescriptor);
            }
            else if (hbmValueMapping instanceof JaxbHbmNativeQueryJoinReturnType) {
                final JaxbHbmNativeQueryJoinReturnType jaxbHbmJoinReturn = (JaxbHbmNativeQueryJoinReturnType)hbmValueMapping;
                collectJoinFetch(jaxbHbmJoinReturn, this.joinDescriptors, this.fetchParentByAlias, this.registrationName, context);
            }
            else {
                if (!(hbmValueMapping instanceof JaxbHbmNativeQueryScalarReturnType)) {
                    throw new IllegalArgumentException("Unknown NativeQueryReturn type : " + hbmValueMapping.getClass().getName());
                }
                final JaxbHbmNativeQueryScalarReturnType hbmScalarReturn = (JaxbHbmNativeQueryScalarReturnType)hbmValueMapping;
                localResultDescriptors.add(new ScalarDescriptor(hbmScalarReturn));
            }
        }
        if (foundCollectionReturn && localResultDescriptors.size() > 1) {
            throw new MappingException("Cannot combine other returns with a collection return (" + this.registrationName);
        }
        this.resultDescriptors = localResultDescriptors;
    }
    
    public static void collectJoinFetch(final JaxbHbmNativeQueryJoinReturnType jaxbHbmJoin, final Map<String, Map<String, JoinDescriptor>> joinDescriptors, final Map<String, HbmFetchParent> fetchParentByAlias, final String registrationName, final MetadataBuildingContext context) {
        final String fullPropertyPath = jaxbHbmJoin.getProperty();
        final int firstDot = fullPropertyPath.indexOf(46);
        if (firstDot < 1) {
            throw new MappingException("Illegal <return-join/> property attribute: `" + fullPropertyPath + "`.  Shouldbe in the form `{ownerAlias.joinedPropertyPath}` (" + registrationName);
        }
        final String ownerTableAlias = fullPropertyPath.substring(0, firstDot);
        final String propertyPath = fullPropertyPath.substring(firstDot + 1);
        final String tableAlias = jaxbHbmJoin.getAlias();
        Map<String, JoinDescriptor> joinDescriptorsForAlias = joinDescriptors.get(ownerTableAlias);
        if (joinDescriptorsForAlias == null) {
            joinDescriptorsForAlias = new HashMap<String, JoinDescriptor>();
            joinDescriptors.put(ownerTableAlias, joinDescriptorsForAlias);
        }
        final JoinDescriptor existing = joinDescriptorsForAlias.get(propertyPath);
        if (existing != null) {
            throw new MappingException("Property join specified twice for join-return `" + ownerTableAlias + "." + propertyPath + "` (" + registrationName);
        }
        final JoinDescriptor joinDescriptor = new JoinDescriptor(jaxbHbmJoin, () -> joinDescriptors, () -> fetchParentByAlias, registrationName, context);
        joinDescriptorsForAlias.put(propertyPath, joinDescriptor);
        fetchParentByAlias.put(tableAlias, joinDescriptor);
    }
    
    public HbmResultSetMappingDescriptor(final String registrationName, final List<ResultDescriptor> resultDescriptors, final Map<String, Map<String, JoinDescriptor>> joinDescriptors, final Map<String, HbmFetchParent> fetchParentsByAlias) {
        this.registrationName = registrationName;
        this.resultDescriptors = resultDescriptors;
        this.joinDescriptors = joinDescriptors;
        assert fetchParentsByAlias != null;
        assert joinDescriptors != null;
        this.fetchParentByAlias = fetchParentsByAlias;
    }
    
    @Override
    public String getRegistrationName() {
        return this.registrationName;
    }
    
    @Override
    public NamedResultSetMappingMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
        BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Resolving HbmResultSetMappingDescriptor into memento for [%s]", this.registrationName);
        final List<ResultMemento> resultMementos = new ArrayList<ResultMemento>(this.resultDescriptors.size());
        this.resultDescriptors.forEach(descriptor -> resultMementos.add(descriptor.resolve(resolutionContext)));
        return new NamedResultSetMappingMementoImpl(this.registrationName, resultMementos);
    }
    
    public static List<HbmFetchDescriptor> extractPropertyFetchDescriptors(final List<JaxbHbmNativeQueryPropertyReturnType> hbmReturnProperties, final HbmFetchParent fetchParent, final String registrationName, final MetadataBuildingContext context) {
        final List<HbmFetchDescriptor> propertyFetchDescriptors = new ArrayList<HbmFetchDescriptor>(hbmReturnProperties.size());
        hbmReturnProperties.forEach(propertyReturn -> propertyFetchDescriptors.add(new PropertyFetchDescriptor(propertyReturn, fetchParent, registrationName, context)));
        return propertyFetchDescriptors;
    }
    
    public static void applyFetchJoins(final Supplier<Map<String, Map<String, JoinDescriptor>>> joinDescriptorsAccess, final String tableAlias, final List<HbmFetchDescriptor> propertyFetchDescriptors) {
        final Map<String, Map<String, JoinDescriptor>> joinDescriptors = joinDescriptorsAccess.get();
        if (joinDescriptors == null) {
            return;
        }
        final Map<String, JoinDescriptor> ownerJoinDescriptors = joinDescriptors.get(tableAlias);
        if (ownerJoinDescriptors != null) {
            final Set<String> processedFetchableNames = new HashSet<String>();
            ownerJoinDescriptors.forEach((fetchableName, joinDescriptor) -> {
                final boolean added = processedFetchableNames.add(fetchableName);
                if (added) {
                    propertyFetchDescriptors.add(joinDescriptor);
                }
                else {
                    for (int i = 0; i < propertyFetchDescriptors.size(); ++i) {
                        final HbmFetchDescriptor propertyFetchDescriptor = propertyFetchDescriptors.get(i);
                        if (propertyFetchDescriptor.getFetchablePath().equals(fetchableName)) {
                            propertyFetchDescriptors.set(i, joinDescriptor);
                        }
                    }
                }
            });
        }
    }
    
    public static class HbmFetchParentMemento implements FetchMementoHbmStandard.FetchParentMemento
    {
        private final NavigablePath navigablePath;
        private final FetchableContainer fetchableContainer;
        
        public HbmFetchParentMemento(final NavigablePath navigablePath, final FetchableContainer fetchableContainer) {
            this.navigablePath = navigablePath;
            this.fetchableContainer = fetchableContainer;
        }
        
        @Override
        public NavigablePath getNavigablePath() {
            return this.navigablePath;
        }
        
        @Override
        public FetchableContainer getFetchableContainer() {
            return this.fetchableContainer;
        }
    }
    
    public static class EntityResultDescriptor implements ResultDescriptor, HbmFetchParent
    {
        private final String entityName;
        private final String tableAlias;
        private final String discriminatorColumnAlias;
        private final LockMode lockMode;
        private final List<HbmFetchDescriptor> propertyFetchDescriptors;
        private final Supplier<Map<String, Map<String, JoinDescriptor>>> joinDescriptorsAccess;
        private final String registrationName;
        private HbmFetchParentMemento thisAsParentMemento;
        
        public EntityResultDescriptor(final JaxbHbmNativeQueryReturnType hbmEntityReturn, final Supplier<Map<String, Map<String, JoinDescriptor>>> joinDescriptorsAccess, final String registrationName, final MetadataBuildingContext context) {
            assert joinDescriptorsAccess != null;
            if (hbmEntityReturn.getEntityName() == null) {
                this.entityName = context.getMetadataCollector().getImports().get(hbmEntityReturn.getClazz());
            }
            else {
                this.entityName = hbmEntityReturn.getEntityName();
            }
            if (this.entityName == null) {
                throw new MappingException("Entity <return/> mapping did not specify entity name");
            }
            this.tableAlias = hbmEntityReturn.getAlias();
            if (this.tableAlias == null) {
                throw new MappingException("Entity <return/> mapping did not specify alias");
            }
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Creating EntityResultDescriptor (%s : %s) for ResultSet mapping - %s", this.tableAlias, this.entityName, registrationName);
            this.discriminatorColumnAlias = ((hbmEntityReturn.getReturnDiscriminator() == null) ? null : hbmEntityReturn.getReturnDiscriminator().getColumn());
            this.lockMode = hbmEntityReturn.getLockMode();
            this.joinDescriptorsAccess = joinDescriptorsAccess;
            this.registrationName = registrationName;
            this.propertyFetchDescriptors = HbmResultSetMappingDescriptor.extractPropertyFetchDescriptors(hbmEntityReturn.getReturnProperty(), this, registrationName, context);
        }
        
        @Override
        public ResultMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Resolving HBM EntityResultDescriptor into memento - %s : %s (%s)", this.tableAlias, this.entityName, this.registrationName);
            final EntityMappingType entityDescriptor = resolutionContext.getSessionFactory().getRuntimeMetamodels().getEntityMappingType(this.entityName);
            HbmResultSetMappingDescriptor.applyFetchJoins(this.joinDescriptorsAccess, this.tableAlias, this.propertyFetchDescriptors);
            final NavigablePath entityPath = new NavigablePath(this.entityName);
            FetchMementoBasic discriminatorMemento;
            if (this.discriminatorColumnAlias == null) {
                discriminatorMemento = null;
            }
            else {
                if (entityDescriptor.getDiscriminatorMapping() == null) {
                    throw new MappingException("Discriminator column mapping given for non-discriminated entity [" + this.entityName + "] as part of resultset mapping [" + this.registrationName);
                }
                discriminatorMemento = new FetchMementoBasicStandard(entityPath.append("{discriminator}"), entityDescriptor.getDiscriminatorMapping(), this.discriminatorColumnAlias);
            }
            final Map<String, FetchMemento> fetchDescriptorMap = new HashMap<String, FetchMemento>();
            this.propertyFetchDescriptors.forEach(hbmFetchDescriptor -> fetchDescriptorMap.put(hbmFetchDescriptor.getFetchablePath(), hbmFetchDescriptor.resolve(resolutionContext)));
            return new ResultMementoEntityStandard(this.tableAlias, entityDescriptor, this.lockMode, discriminatorMemento, fetchDescriptorMap);
        }
        
        @Override
        public FetchMementoHbmStandard.FetchParentMemento resolveParentMemento(final ResultSetMappingResolutionContext resolutionContext) {
            if (this.thisAsParentMemento == null) {
                final EntityMappingType entityDescriptor = resolutionContext.getSessionFactory().getRuntimeMetamodels().getEntityMappingType(this.entityName);
                this.thisAsParentMemento = new HbmFetchParentMemento(new NavigablePath(entityDescriptor.getEntityName()), entityDescriptor);
            }
            return this.thisAsParentMemento;
        }
    }
    
    public static class PropertyFetchDescriptor implements HbmFetchDescriptor
    {
        private final HbmFetchParent parent;
        private final String propertyPath;
        private final String[] propertyPathParts;
        private final List<String> columnAliases;
        
        public PropertyFetchDescriptor(final JaxbHbmNativeQueryPropertyReturnType hbmPropertyMapping, final HbmFetchParent parent, final String registrationName, final MetadataBuildingContext context) {
            this.parent = parent;
            this.propertyPath = hbmPropertyMapping.getName();
            this.propertyPathParts = this.propertyPath.split("\\.");
            this.columnAliases = extractColumnAliases(hbmPropertyMapping, context);
            if (this.columnAliases.size() > 1) {
                final Value value = getValue(parent, this.propertyPath, context);
                assert value instanceof Component;
                final Component component = (Component)value;
                final int[] originalPropertyOrder = component.sortProperties();
                if (originalPropertyOrder != null) {
                    final String[] originalColumns = this.columnAliases.toArray(new String[0]);
                    for (int i = 0; i < originalPropertyOrder.length; ++i) {
                        final int originalIndex = originalPropertyOrder[i];
                        this.columnAliases.set(i, originalColumns[originalIndex]);
                    }
                }
            }
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Creating PropertyFetchDescriptor (%s : %s) for ResultSet mapping - %s", parent, this.propertyPath, registrationName);
        }
        
        private static Value getValue(final HbmFetchParent parent, final String propertyPath, final MetadataBuildingContext context) {
            if (parent instanceof EntityResultDescriptor) {
                final PersistentClass entityBinding = context.getMetadataCollector().getEntityBinding(((EntityResultDescriptor)parent).entityName);
                Value value = null;
                final StringTokenizer st = new StringTokenizer(propertyPath, ".", false);
                try {
                    while (st.hasMoreElements()) {
                        final String element = (String)st.nextElement();
                        if (value == null) {
                            Property identifierProperty = entityBinding.getIdentifierProperty();
                            if (identifierProperty != null && identifierProperty.getName().equals(element)) {
                                value = identifierProperty.getValue();
                            }
                            else if (identifierProperty == null && entityBinding.getIdentifierMapper() != null) {
                                try {
                                    identifierProperty = entityBinding.getIdentifierMapper().getProperty(element);
                                    value = identifierProperty.getValue();
                                }
                                catch (final MappingException ex) {}
                            }
                            if (value != null) {
                                continue;
                            }
                            value = entityBinding.getProperty(element).getValue();
                        }
                        else if (value instanceof Component) {
                            value = ((Component)value).getProperty(element).getValue();
                        }
                        else if (value instanceof ToOne) {
                            value = context.getMetadataCollector().getEntityBinding(((ToOne)value).getReferencedEntityName()).getProperty(element).getValue();
                        }
                        else {
                            if (!(value instanceof OneToMany)) {
                                final Collection collection = (Collection)value;
                                final String s = element;
                                switch (s) {
                                    case "key": {
                                        value = collection.getKey();
                                        continue;
                                    }
                                    case "element": {
                                        value = collection.getElement();
                                        continue;
                                    }
                                    case "index": {
                                        if (collection instanceof IndexedCollection) {
                                            value = ((IndexedCollection)collection).getIndex();
                                            continue;
                                        }
                                        break;
                                    }
                                }
                                throw new MappingException("property [" + element + "] not found on collection [" + collection.getRole());
                            }
                            value = ((OneToMany)value).getAssociatedClass().getProperty(element).getValue();
                        }
                    }
                    return value;
                }
                catch (final MappingException e) {
                    throw new MappingException("property [" + propertyPath + "] not found on entity [" + entityBinding.getEntityName());
                }
            }
            if (parent instanceof CollectionResultDescriptor) {
                final Collection collectionBinding = context.getMetadataCollector().getCollectionBinding(((CollectionResultDescriptor)parent).collectionPath.getFullPath());
                return collectionBinding.getElement();
            }
            assert parent instanceof JoinDescriptor;
            final JoinDescriptor joinDescriptor = (JoinDescriptor)parent;
            final HbmFetchParent joinParent = (HbmFetchParent)joinDescriptor.fetchParentByAliasAccess.get().get(joinDescriptor.ownerTableAlias);
            return getValue(joinParent, joinDescriptor.propertyPath + "." + propertyPath, context);
        }
        
        @Override
        public String getFetchablePath() {
            return this.propertyPath;
        }
        
        public List<String> getColumnAliases() {
            return this.columnAliases;
        }
        
        private static List<String> extractColumnAliases(final JaxbHbmNativeQueryPropertyReturnType hbmPropertyMapping, final MetadataBuildingContext context) {
            if (hbmPropertyMapping.getColumn() != null) {
                return Collections.singletonList(hbmPropertyMapping.getColumn());
            }
            final List<String> columnAliases = new ArrayList<String>(hbmPropertyMapping.getReturnColumn().size());
            hbmPropertyMapping.getReturnColumn().forEach(column -> columnAliases.add(column.getName()));
            return columnAliases;
        }
        
        @Override
        public FetchMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Resolving HBM PropertyFetchDescriptor into memento - %s : %s", this.parent, this.propertyPath);
            final FetchMementoHbmStandard.FetchParentMemento fetchParentMemento = this.parent.resolveParentMemento(resolutionContext);
            Fetchable fetchable = (Fetchable)fetchParentMemento.getFetchableContainer().findSubPart(this.propertyPathParts[0], null);
            NavigablePath navigablePath = fetchParentMemento.getNavigablePath().append(fetchable.getFetchableName());
            for (int i = 1; i < this.propertyPathParts.length; ++i) {
                if (!(fetchable instanceof FetchableContainer)) {
                    throw new MappingException(String.format(Locale.ROOT, "Non-terminal property path did not reference FetchableContainer - %s ", navigablePath));
                }
                fetchable = (Fetchable)((FetchableContainer)fetchable.getPartMappingType()).findSubPart(this.propertyPathParts[i], null);
                navigablePath = navigablePath.append(fetchable.getFetchableName());
            }
            final BasicValuedModelPart basicPart = fetchable.asBasicValuedModelPart();
            if (basicPart != null) {
                return new FetchMementoBasicStandard(navigablePath, basicPart, this.columnAliases.get(0));
            }
            if (fetchable instanceof EntityValuedFetchable) {
                return new FetchMementoEntityStandard(navigablePath, (EntityValuedFetchable)fetchable, this.columnAliases);
            }
            assert fetchable instanceof EmbeddableValuedModelPart;
            return new FetchMementoEmbeddableStandard(navigablePath, (EmbeddableValuedModelPart)fetchable, this.columnAliases);
        }
        
        @Override
        public ResultMemento asResultMemento(final NavigablePath path, final ResultSetMappingResolutionContext resolutionContext) {
            throw new UnsupportedOperationException("PropertyFetchDescriptor cannot be converted to a result");
        }
    }
    
    public static class JoinDescriptor implements HbmFetchDescriptor, HbmFetchParent
    {
        private final String ownerTableAlias;
        private final String tableAlias;
        private final String propertyPath;
        private final LockMode lockMode;
        private final List<HbmFetchDescriptor> propertyFetchDescriptors;
        private final Supplier<Map<String, Map<String, JoinDescriptor>>> joinDescriptorsAccess;
        private final Supplier<Map<String, HbmFetchParent>> fetchParentByAliasAccess;
        private FetchMementoHbmStandard memento;
        private HbmFetchParentMemento thisAsParentMemento;
        
        public JoinDescriptor(final JaxbHbmNativeQueryJoinReturnType hbmJoinReturn, final Supplier<Map<String, Map<String, JoinDescriptor>>> joinDescriptorsAccess, final Supplier<Map<String, HbmFetchParent>> fetchParentByAliasAccess, final String registrationName, final MetadataBuildingContext context) {
            this.joinDescriptorsAccess = joinDescriptorsAccess;
            this.fetchParentByAliasAccess = fetchParentByAliasAccess;
            final String fullPropertyPath = hbmJoinReturn.getProperty();
            final int firstDot = fullPropertyPath.indexOf(46);
            if (firstDot < 1) {
                throw new MappingException("Illegal <return-join/> property attribute: `" + fullPropertyPath + "`.  Shouldbe in the form `{ownerAlias.joinedPropertyPath}`");
            }
            this.ownerTableAlias = fullPropertyPath.substring(0, firstDot);
            this.propertyPath = fullPropertyPath.substring(firstDot + 1);
            this.tableAlias = hbmJoinReturn.getAlias();
            if (this.tableAlias == null) {
                throw new MappingException("<return-join/> did not specify alias [" + this.ownerTableAlias + "." + this.propertyPath);
            }
            this.lockMode = hbmJoinReturn.getLockMode();
            this.propertyFetchDescriptors = HbmResultSetMappingDescriptor.extractPropertyFetchDescriptors(hbmJoinReturn.getReturnProperty(), this, registrationName, context);
        }
        
        @Override
        public String getFetchablePath() {
            return this.propertyPath;
        }
        
        @Override
        public FetchMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Resolving HBM JoinDescriptor into memento - %s : %s . %s", this.tableAlias, this.ownerTableAlias, this.propertyPath);
            if (this.memento == null) {
                final HbmFetchParentMemento thisAsParentMemento = this.resolveParentMemento(resolutionContext);
                HbmResultSetMappingDescriptor.applyFetchJoins(this.joinDescriptorsAccess, this.tableAlias, this.propertyFetchDescriptors);
                final Map<String, FetchMemento> fetchDescriptorMap = new HashMap<String, FetchMemento>();
                final List<String> keyColumnNames = new ArrayList<String>();
                final boolean isPlural = thisAsParentMemento.getFetchableContainer() instanceof PluralAttributeMapping;
                this.propertyFetchDescriptors.forEach(hbmFetchDescriptor -> {
                    if (isPlural && "key".equals(hbmFetchDescriptor.getFetchablePath())) {
                        keyColumnNames.addAll(((PropertyFetchDescriptor)hbmFetchDescriptor).getColumnAliases());
                    }
                    else {
                        fetchDescriptorMap.put(hbmFetchDescriptor.getFetchablePath(), hbmFetchDescriptor.resolve(resolutionContext));
                    }
                    return;
                });
                this.memento = new FetchMementoHbmStandard(thisAsParentMemento.getNavigablePath(), this.ownerTableAlias, this.tableAlias, keyColumnNames, this.lockMode, thisAsParentMemento, fetchDescriptorMap, (Fetchable)thisAsParentMemento.getFetchableContainer());
            }
            return this.memento;
        }
        
        @Override
        public HbmFetchParentMemento resolveParentMemento(final ResultSetMappingResolutionContext resolutionContext) {
            if (this.thisAsParentMemento == null) {
                final HbmFetchParent hbmFetchParent = (HbmFetchParent)this.fetchParentByAliasAccess.get().get(this.ownerTableAlias);
                if (hbmFetchParent == null) {
                    throw new MappingException("Could not locate join-return owner by alias [" + this.ownerTableAlias + "] for join path [" + this.propertyPath);
                }
                final FetchMementoHbmStandard.FetchParentMemento ownerMemento = hbmFetchParent.resolveParentMemento(resolutionContext);
                final String[] parts = this.propertyPath.split("\\.");
                NavigablePath navigablePath;
                if (ownerMemento.getFetchableContainer() instanceof PluralAttributeMapping) {
                    navigablePath = ownerMemento.getNavigablePath().append(CollectionPart.Nature.ELEMENT.getName());
                }
                else {
                    navigablePath = ownerMemento.getNavigablePath();
                }
                navigablePath = navigablePath.append(parts[0]);
                FetchableContainer fetchable = (FetchableContainer)ownerMemento.getFetchableContainer().findSubPart(parts[0], null);
                for (int i = 1; i < parts.length; ++i) {
                    navigablePath = navigablePath.append(parts[i]);
                    fetchable = (FetchableContainer)fetchable.findSubPart(parts[i], null);
                }
                this.thisAsParentMemento = new HbmFetchParentMemento(navigablePath, fetchable);
            }
            return this.thisAsParentMemento;
        }
        
        @Override
        public ResultMemento asResultMemento(final NavigablePath path, final ResultSetMappingResolutionContext resolutionContext) {
            throw new UnsupportedOperationException();
        }
    }
    
    public static class CollectionResultDescriptor implements ResultDescriptor, HbmFetchParent
    {
        private final NavigablePath collectionPath;
        private final String tableAlias;
        private final LockMode lockMode;
        private final Supplier<Map<String, Map<String, JoinDescriptor>>> joinDescriptorsAccess;
        private final List<HbmFetchDescriptor> propertyFetchDescriptors;
        private ResultMemento memento;
        private FetchMementoHbmStandard.FetchParentMemento thisAsParentMemento;
        
        public CollectionResultDescriptor(final JaxbHbmNativeQueryCollectionLoadReturnType hbmCollectionReturn, final Supplier<Map<String, Map<String, JoinDescriptor>>> joinDescriptorsAccess, final String registrationName, final MetadataBuildingContext context) {
            final String role = hbmCollectionReturn.getRole();
            final int dotIndex = role.indexOf(46);
            final String entityName = role.substring(0, dotIndex);
            final InFlightMetadataCollector metadataCollector = context.getMetadataCollector();
            final String fullEntityName = metadataCollector.getImports().get(entityName);
            this.collectionPath = new NavigablePath(fullEntityName + "." + role.substring(dotIndex + 1));
            this.tableAlias = hbmCollectionReturn.getAlias();
            if (this.tableAlias == null) {
                throw new MappingException(String.format(Locale.ROOT, "<return-collection/> did not specify alias - %s", this.collectionPath));
            }
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Creating CollectionResultDescriptor (%s : %s)", this.tableAlias, this.collectionPath);
            this.lockMode = hbmCollectionReturn.getLockMode();
            this.joinDescriptorsAccess = joinDescriptorsAccess;
            this.propertyFetchDescriptors = HbmResultSetMappingDescriptor.extractPropertyFetchDescriptors(hbmCollectionReturn.getReturnProperty(), this, registrationName, context);
        }
        
        @Override
        public ResultMemento resolve(final ResultSetMappingResolutionContext resolutionContext) {
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Resolving HBM CollectionResultDescriptor into memento - %s : %s", this.tableAlias, this.collectionPath);
            if (this.memento == null) {
                HbmResultSetMappingDescriptor.applyFetchJoins(this.joinDescriptorsAccess, this.tableAlias, this.propertyFetchDescriptors);
                final FetchMementoHbmStandard.FetchParentMemento thisAsParentMemento = this.resolveParentMemento(resolutionContext);
                this.memento = new ResultMementoCollectionStandard(this.tableAlias, thisAsParentMemento.getNavigablePath(), (PluralAttributeMapping)thisAsParentMemento.getFetchableContainer());
            }
            return this.memento;
        }
        
        @Override
        public FetchMementoHbmStandard.FetchParentMemento resolveParentMemento(final ResultSetMappingResolutionContext resolutionContext) {
            if (this.thisAsParentMemento == null) {
                final CollectionPersister collectionDescriptor = resolutionContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.collectionPath.getFullPath());
                this.thisAsParentMemento = new HbmFetchParentMemento(this.collectionPath, collectionDescriptor.getAttributeMapping());
            }
            return this.thisAsParentMemento;
        }
    }
    
    public static class ScalarDescriptor implements ResultDescriptor
    {
        private final String columnName;
        private final String hibernateTypeName;
        
        public ScalarDescriptor(final String columnName, final String hibernateTypeName) {
            this.columnName = columnName;
            this.hibernateTypeName = hibernateTypeName;
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Creating ScalarDescriptor (%s)", columnName);
        }
        
        public ScalarDescriptor(final JaxbHbmNativeQueryScalarReturnType hbmScalarReturn) {
            this(hbmScalarReturn.getColumn(), hbmScalarReturn.getType());
        }
        
        @Override
        public ResultMementoBasicStandard resolve(final ResultSetMappingResolutionContext resolutionContext) {
            BootQueryLogging.BOOT_QUERY_LOGGER.debugf("Resolving HBM ScalarDescriptor into memento - %s", this.columnName);
            if (this.hibernateTypeName == null) {
                return new ResultMementoBasicStandard(this.columnName, null, resolutionContext);
            }
            final BasicType<?> namedType = resolutionContext.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(this.hibernateTypeName);
            if (namedType == null) {
                throw new IllegalArgumentException("Could not resolve named type : " + this.hibernateTypeName);
            }
            return new ResultMementoBasicStandard(this.columnName, namedType, resolutionContext);
        }
    }
    
    public interface HbmFetchDescriptor extends FetchDescriptor
    {
        String getFetchablePath();
    }
    
    public interface HbmFetchParent
    {
        FetchMementoHbmStandard.FetchParentMemento resolveParentMemento(final ResultSetMappingResolutionContext p0);
    }
}
