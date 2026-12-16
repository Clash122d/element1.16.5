// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.SQLLoadableCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.AliasConstantsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.QueryableCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.SQLLoadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderCollectionStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderEntityStandard;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.Iterator;
import java.util.Collections;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class ResultSetMappingProcessor implements SQLQueryParser.ParserContext
{
    private static final CoreMessageLogger LOG;
    private final ResultSetMapping resultSetMapping;
    private final Map<String, NativeQuery.ResultNode> alias2Return;
    private final Map<String, String> alias2OwnerAlias;
    private final Map<String, EntityPersister> alias2Persister;
    private final Map<String, String> alias2Suffix;
    private final Map<String, CollectionPersister> alias2CollectionPersister;
    private final Map<String, String> alias2CollectionSuffix;
    private final Map<String, Map<String, String[]>> entityPropertyResultMaps;
    private final Map<String, Map<String, String[]>> collectionPropertyResultMaps;
    private final SessionFactoryImplementor factory;
    private int entitySuffixSeed;
    private int collectionSuffixSeed;
    
    public ResultSetMappingProcessor(final ResultSetMapping resultSetMapping, final SessionFactoryImplementor factory) {
        this.alias2Return = new HashMap<String, NativeQuery.ResultNode>();
        this.alias2OwnerAlias = new HashMap<String, String>();
        this.alias2Persister = new HashMap<String, EntityPersister>();
        this.alias2Suffix = new HashMap<String, String>();
        this.alias2CollectionPersister = new HashMap<String, CollectionPersister>();
        this.alias2CollectionSuffix = new HashMap<String, String>();
        this.entityPropertyResultMaps = new HashMap<String, Map<String, String[]>>();
        this.collectionPropertyResultMaps = new HashMap<String, Map<String, String[]>>();
        this.resultSetMapping = resultSetMapping;
        this.factory = factory;
    }
    
    private Map<String, String[]> internalGetPropertyResultsMap(final String alias) {
        Map<String, String[]> propertyResultMaps = this.collectionPropertyResultMaps.get(alias);
        if (propertyResultMaps == null) {
            propertyResultMaps = this.entityPropertyResultMaps.get(alias);
        }
        if (propertyResultMaps != null) {
            return propertyResultMaps;
        }
        final NativeQuery.ResultNode rtn = this.alias2Return.get(alias);
        if (rtn instanceof NativeQuery.ReturnProperty && !(rtn instanceof NativeQuery.FetchReturn)) {
            return null;
        }
        return Collections.emptyMap();
    }
    
    public SQLQueryParser.ParserContext process() {
        this.resultSetMapping.visitResultBuilders((i, resultBuilder) -> {
            if (resultBuilder instanceof NativeQuery.RootReturn) {
                final NativeQuery.RootReturn rootReturn = (NativeQuery.RootReturn)resultBuilder;
                this.alias2Return.put(rootReturn.getTableAlias(), rootReturn);
                resultBuilder.visitFetchBuilders(this::processFetchBuilder);
            }
            else if (resultBuilder instanceof NativeQuery.CollectionReturn) {
                final NativeQuery.CollectionReturn collectionReturn = (NativeQuery.CollectionReturn)resultBuilder;
                this.alias2Return.put(collectionReturn.getTableAlias(), collectionReturn);
                final Map<String, String[]> propertyResultsMap = Collections.emptyMap();
                this.addCollection(collectionReturn.getNavigablePath().getFullPath(), collectionReturn.getTableAlias(), propertyResultsMap);
            }
            return;
        });
        this.resultSetMapping.visitLegacyFetchBuilders(fetchBuilder -> {
            this.alias2Return.put(fetchBuilder.getTableAlias(), fetchBuilder);
            this.alias2OwnerAlias.put(fetchBuilder.getTableAlias(), fetchBuilder.getOwnerAlias());
            return;
        });
        for (final NativeQuery.ResultNode queryReturn : this.alias2Return.values()) {
            this.processReturn(queryReturn);
        }
        return this;
    }
    
    private void processFetchBuilder(final String attributeName, final FetchBuilder fetchBuilder) {
        if (fetchBuilder instanceof DynamicFetchBuilderLegacy) {
            this.resultSetMapping.addLegacyFetchBuilder((DynamicFetchBuilderLegacy)fetchBuilder);
        }
        else if (fetchBuilder instanceof NativeQuery.FetchReturn) {
            final NativeQuery.FetchReturn fetchReturn = (NativeQuery.FetchReturn)fetchBuilder;
            this.alias2Return.put(fetchReturn.getTableAlias(), fetchReturn);
            this.alias2OwnerAlias.put(fetchReturn.getTableAlias(), fetchReturn.getOwnerAlias());
        }
        fetchBuilder.visitFetchBuilders(this::processFetchBuilder);
    }
    
    public ResultSetMapping generateResultMapping(final boolean queryHadAliases) {
        if (!queryHadAliases) {
            return this.resultSetMapping;
        }
        final ResultSetMapping resultSetMapping = ResultSetMapping.resolveResultSetMapping(null, false, this.factory);
        final Set<String> visited = new HashSet<String>();
        this.resultSetMapping.visitResultBuilders((i, resultBuilder) -> {
            if (resultBuilder instanceof NativeQuery.RootReturn) {
                final NativeQuery.RootReturn rootReturn = (NativeQuery.RootReturn)resultBuilder;
                final String suffix = this.alias2Suffix.get(rootReturn.getTableAlias());
                visited.add(rootReturn.getTableAlias());
                if (suffix == null) {
                    resultSetMapping.addResultBuilder(resultBuilder);
                }
                else {
                    final DynamicResultBuilderEntityStandard resultBuilderEntity = this.createSuffixedResultBuilder(rootReturn, suffix);
                    resultSetMapping.addResultBuilder(resultBuilderEntity);
                    this.alias2Return.put(rootReturn.getTableAlias(), resultBuilderEntity);
                }
            }
            else if (resultBuilder instanceof NativeQuery.CollectionReturn) {
                final NativeQuery.CollectionReturn collectionReturn = (NativeQuery.CollectionReturn)resultBuilder;
                final String suffix2 = this.alias2CollectionSuffix.get(collectionReturn.getTableAlias());
                if (suffix2 == null) {
                    resultSetMapping.addResultBuilder(resultBuilder);
                }
                else {
                    final CompleteResultBuilderCollectionStandard resultBuilderCollection = this.createSuffixedResultBuilder(collectionReturn, suffix2, this.alias2Suffix.get(collectionReturn.getTableAlias()));
                    resultSetMapping.addResultBuilder(resultBuilderCollection);
                    this.alias2Return.put(collectionReturn.getTableAlias(), resultBuilderCollection);
                }
            }
            else {
                resultSetMapping.addResultBuilder(resultBuilder);
            }
            return;
        });
        this.resultSetMapping.visitLegacyFetchBuilders(fetchBuilder -> this.applyFetchBuilder(resultSetMapping, fetchBuilder, visited));
        return resultSetMapping;
    }
    
    private void applyFetchBuilder(final ResultSetMapping resultSetMapping, final DynamicFetchBuilderLegacy fetchBuilder, final Set<String> visited) {
        if (!visited.add(fetchBuilder.getTableAlias())) {
            return;
        }
        final String suffix = this.alias2Suffix.get(fetchBuilder.getTableAlias());
        if (suffix == null) {
            resultSetMapping.addLegacyFetchBuilder(fetchBuilder);
        }
        else {
            if (!visited.contains(fetchBuilder.getOwnerAlias())) {
                this.applyFetchBuilder(resultSetMapping, this.alias2Return.get(fetchBuilder.getOwnerAlias()), visited);
            }
            final DynamicResultBuilderEntityStandard ownerBuilder = this.alias2Return.get(fetchBuilder.getOwnerAlias());
            final DynamicResultBuilderEntityStandard resultBuilderEntity = this.createSuffixedResultBuilder(this.alias2Persister.get(fetchBuilder.getTableAlias()).findContainingEntityMapping(), fetchBuilder.getTableAlias(), suffix, null, this.determineNavigablePath(fetchBuilder));
            final SQLLoadable loadable = this.alias2Persister.get(fetchBuilder.getOwnerAlias());
            final String[] columnAliases = loadable.getSubclassPropertyColumnAliases(fetchBuilder.getFetchableName(), this.alias2Suffix.get(fetchBuilder.getOwnerAlias()));
            List<String> columnNames;
            if (columnAliases.length == 0) {
                final CollectionPersister collectionPersister = this.alias2CollectionPersister.get(fetchBuilder.getTableAlias());
                if (collectionPersister == null) {
                    columnNames = Collections.emptyList();
                }
                else {
                    final String collectionSuffix = this.alias2CollectionSuffix.get(fetchBuilder.getTableAlias());
                    final String[] keyColumnAliases = collectionPersister.getKeyColumnAliases(collectionSuffix);
                    columnNames = Arrays.asList(keyColumnAliases);
                    if (collectionPersister.hasIndex()) {
                        resultBuilderEntity.addProperty(CollectionPart.Nature.INDEX.getName(), collectionPersister.getIndexColumnAliases(collectionSuffix));
                    }
                }
            }
            else {
                columnNames = Arrays.asList(columnAliases);
            }
            ownerBuilder.addFetchBuilder(fetchBuilder.getFetchableName(), new DynamicFetchBuilderLegacy(fetchBuilder.getTableAlias(), fetchBuilder.getOwnerAlias(), fetchBuilder.getFetchableName(), columnNames, Collections.emptyMap(), resultBuilderEntity));
            this.alias2Return.put(fetchBuilder.getTableAlias(), resultBuilderEntity);
        }
    }
    
    private NavigablePath determineNavigablePath(final DynamicFetchBuilderLegacy fetchBuilder) {
        final NativeQuery.ResultNode ownerResult = this.alias2Return.get(fetchBuilder.getOwnerAlias());
        if (ownerResult instanceof NativeQuery.RootReturn) {
            return ((NativeQuery.RootReturn)ownerResult).getNavigablePath().append(fetchBuilder.getFetchableName());
        }
        return this.determineNavigablePath((DynamicFetchBuilderLegacy)ownerResult).append(fetchBuilder.getFetchableName());
    }
    
    private DynamicResultBuilderEntityStandard createSuffixedResultBuilder(final NativeQuery.RootReturn rootReturn, final String suffix) {
        return this.createSuffixedResultBuilder(rootReturn.getEntityMapping(), rootReturn.getTableAlias(), suffix, rootReturn.getLockMode(), new NavigablePath(rootReturn.getEntityMapping().getEntityName(), rootReturn.getTableAlias()));
    }
    
    private DynamicResultBuilderEntityStandard createSuffixedResultBuilder(final EntityMappingType entityMapping, final String tableAlias, final String suffix, final LockMode lockMode, final NavigablePath navigablePath) {
        final SQLLoadable loadable = (SQLLoadable)entityMapping.getEntityPersister();
        final DynamicResultBuilderEntityStandard resultBuilderEntity = new DynamicResultBuilderEntityStandard(entityMapping, tableAlias, navigablePath);
        resultBuilderEntity.setLockMode(lockMode);
        final String[] identifierAliases = loadable.getIdentifierAliases(suffix);
        resultBuilderEntity.addIdColumnAliases(identifierAliases);
        resultBuilderEntity.setDiscriminatorAlias(loadable.getDiscriminatorAlias(suffix));
        if (loadable.hasIdentifierProperty()) {
            resultBuilderEntity.addProperty(loadable.getIdentifierPropertyName(), identifierAliases);
        }
        final String[] propertyNames = loadable.getPropertyNames();
        for (int i = 0; i < propertyNames.length; ++i) {
            if (loadable.isPropertySelectable(i)) {
                final String propertyName = propertyNames[i];
                final String[] columnAliases = loadable.getSubclassPropertyColumnAliases(propertyName, suffix);
                final Type propertyType = loadable.getPropertyType(propertyName);
                this.addFetchBuilder(suffix, loadable, resultBuilderEntity, tableAlias, identifierAliases, propertyName, columnAliases, propertyType);
            }
        }
        return resultBuilderEntity;
    }
    
    private void addFetchBuilder(final String suffix, final SQLLoadable loadable, final DynamicFetchBuilderContainer resultBuilderEntity, final String tableAlias, final String[] identifierAliases, final String propertyName, final String[] columnAliases, final Type propertyType) {
        if (propertyType instanceof CollectionType) {
            final CollectionType collectionType = (CollectionType)propertyType;
            String[] keyColumnAliases;
            if (collectionType.useLHSPrimaryKey()) {
                keyColumnAliases = identifierAliases;
            }
            else {
                keyColumnAliases = loadable.getSubclassPropertyColumnAliases(collectionType.getLHSPropertyName(), suffix);
            }
            resultBuilderEntity.addProperty(propertyName, keyColumnAliases);
        }
        else if (propertyType instanceof ComponentType) {
            final Map<String, FetchBuilder> fetchBuilderMap = new HashMap<String, FetchBuilder>();
            final DynamicFetchBuilderLegacy fetchBuilder = new DynamicFetchBuilderLegacy("", tableAlias, propertyName, null, fetchBuilderMap);
            final ComponentType componentType = (ComponentType)propertyType;
            final String[] propertyNames = componentType.getPropertyNames();
            final Type[] propertyTypes = componentType.getSubtypes();
            int aliasIndex = 0;
            for (int i = 0; i < propertyNames.length; ++i) {
                final int columnSpan = propertyTypes[i].getColumnSpan(loadable.getFactory());
                this.addFetchBuilder(suffix, loadable, fetchBuilder, tableAlias, identifierAliases, propertyNames[i], ArrayHelper.slice(columnAliases, aliasIndex, columnSpan), propertyTypes[i]);
                aliasIndex += columnSpan;
            }
            resultBuilderEntity.addFetchBuilder(propertyName, fetchBuilder);
        }
        else if (columnAliases.length != 0) {
            if (propertyType instanceof EntityType) {
                final ToOneAttributeMapping toOne = (ToOneAttributeMapping)loadable.findAttributeMapping(propertyName);
                if (!toOne.getIdentifyingColumnsTableExpression().equals(loadable.getMappedTableDetails().getTableName())) {
                    assert columnAliases.length == 1;
                    final String[] targetAliases = { toOne.getTargetKeyPropertyName() };
                    resultBuilderEntity.addProperty(propertyName, targetAliases);
                    return;
                }
            }
            resultBuilderEntity.addProperty(propertyName, columnAliases);
        }
    }
    
    private CompleteResultBuilderCollectionStandard createSuffixedResultBuilder(final NativeQuery.CollectionReturn collectionReturn, final String suffix, final String entitySuffix) {
        final CollectionPersister collectionPersister = collectionReturn.getPluralAttribute().getCollectionDescriptor();
        String[] elementColumnAliases;
        if (collectionPersister.getElementType() instanceof EntityType) {
            final Loadable elementPersister = (Loadable)((QueryableCollection)collectionPersister).getElementPersister();
            final String[] propertyNames = elementPersister.getPropertyNames();
            final String[] identifierAliases = elementPersister.getIdentifierAliases(entitySuffix);
            final String discriminatorAlias = elementPersister.getDiscriminatorAlias(entitySuffix);
            final List<String> aliases = new ArrayList<String>(propertyNames.length + identifierAliases.length + ((discriminatorAlias != null) ? 1 : 0));
            Collections.addAll(aliases, identifierAliases);
            if (discriminatorAlias != null) {
                aliases.add(discriminatorAlias);
            }
            for (int i = 0; i < propertyNames.length; ++i) {
                Collections.addAll(aliases, elementPersister.getPropertyAliases(entitySuffix, i));
            }
            elementColumnAliases = ArrayHelper.toStringArray(aliases);
        }
        else {
            elementColumnAliases = collectionPersister.getElementColumnAliases(suffix);
        }
        return new CompleteResultBuilderCollectionStandard(collectionReturn.getTableAlias(), collectionReturn.getNavigablePath(), collectionReturn.getPluralAttribute(), collectionPersister.getKeyColumnAliases(suffix), (String[])(collectionPersister.hasIndex() ? collectionPersister.getIndexColumnAliases(suffix) : null), elementColumnAliases);
    }
    
    private SQLLoadable getSQLLoadable(final String entityName) throws MappingException {
        final EntityPersister entityDescriptor = this.factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        if (!(entityDescriptor instanceof SQLLoadable)) {
            throw new MappingException("class persister is not SQLLoadable: " + entityName);
        }
        return (SQLLoadable)entityDescriptor;
    }
    
    private String generateEntitySuffix() {
        return AliasConstantsHelper.get(this.entitySuffixSeed++);
    }
    
    private String generateCollectionSuffix() {
        return this.collectionSuffixSeed++ + "__";
    }
    
    private void processReturn(final NativeQuery.ResultNode rtn) {
        if (rtn instanceof NativeQuery.RootReturn) {
            this.processRootReturn((NativeQuery.RootReturn)rtn);
        }
        else if (rtn instanceof NativeQuery.FetchReturn) {
            this.processFetchReturn((NativeQuery.FetchReturn)rtn);
        }
        else if (rtn instanceof NativeQuery.InstantiationResultNode) {
            this.processConstructorReturn((NativeQuery.InstantiationResultNode<?>)rtn);
        }
        else if (rtn instanceof NativeQuery.ReturnProperty) {
            this.processScalarReturn((NativeQuery.ReturnProperty)rtn);
        }
        else {
            if (!(rtn instanceof NativeQuery.ReturnableResultNode)) {
                throw new IllegalStateException("Unrecognized NativeSQLQueryReturn concrete type encountered : " + rtn);
            }
            this.processPropertyReturn((NativeQuery.ReturnableResultNode)rtn);
        }
    }
    
    private void processPropertyReturn(final NativeQuery.ReturnableResultNode rtn) {
    }
    
    private void processConstructorReturn(final NativeQuery.InstantiationResultNode<?> rtn) {
    }
    
    private void processScalarReturn(final NativeQuery.ReturnProperty typeReturn) {
    }
    
    private void processRootReturn(final NativeQuery.RootReturn rootReturn) {
        if (this.alias2Persister.containsKey(rootReturn.getTableAlias())) {
            return;
        }
        final SQLLoadable persister = (SQLLoadable)rootReturn.getEntityMapping().getEntityPersister();
        final Map<String, String[]> propertyResultsMap = Collections.emptyMap();
        this.addPersister(rootReturn.getTableAlias(), propertyResultsMap, persister);
    }
    
    private void addPersister(final String alias, final Map<String, String[]> propertyResult, final SQLLoadable persister) {
        this.alias2Persister.put(alias, persister);
        final String suffix = this.generateEntitySuffix();
        ResultSetMappingProcessor.LOG.tracev("Mapping alias [{0}] to entity-suffix [{1}]", alias, suffix);
        this.alias2Suffix.put(alias, suffix);
        this.entityPropertyResultMaps.put(alias, propertyResult);
    }
    
    private void addCollection(final String role, final String alias, final Map<String, String[]> propertyResults) {
        final SQLLoadableCollection collectionDescriptor = (SQLLoadableCollection)this.factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(role);
        this.alias2CollectionPersister.put(alias, collectionDescriptor);
        final String suffix = this.generateCollectionSuffix();
        ResultSetMappingProcessor.LOG.tracev("Mapping alias [{0}] to collection-suffix [{1}]", alias, suffix);
        this.alias2CollectionSuffix.put(alias, suffix);
        this.collectionPropertyResultMaps.put(alias, propertyResults);
        if (collectionDescriptor.isOneToMany() || collectionDescriptor.isManyToMany()) {
            final SQLLoadable persister = (SQLLoadable)collectionDescriptor.getElementPersister();
            this.addPersister(alias, this.filter(propertyResults), persister);
        }
    }
    
    private Map<String, String[]> filter(final Map<String, String[]> propertyResults) {
        final Map<String, String[]> result = new HashMap<String, String[]>(propertyResults.size());
        final String keyPrefix = "element.";
        for (final Map.Entry<String, String[]> element : propertyResults.entrySet()) {
            final String path = element.getKey();
            if (path.startsWith("element.")) {
                result.put(path.substring("element.".length()), element.getValue());
            }
        }
        return result;
    }
    
    private void processFetchReturn(final NativeQuery.FetchReturn fetchReturn) {
        final String alias = fetchReturn.getTableAlias();
        if (this.alias2Persister.containsKey(alias) || this.alias2CollectionPersister.containsKey(alias)) {
            return;
        }
        final String ownerAlias = fetchReturn.getOwnerAlias();
        if (!this.alias2Return.containsKey(ownerAlias)) {
            throw new HibernateException("Owner alias [" + ownerAlias + "] is unknown for alias [" + alias);
        }
        if (!this.alias2Persister.containsKey(ownerAlias)) {
            this.processReturn(this.alias2Return.get(ownerAlias));
        }
        final SQLLoadable ownerPersister = this.alias2Persister.get(ownerAlias);
        final Type returnType = ownerPersister.getPropertyType(fetchReturn.getFetchableName());
        if (returnType instanceof CollectionType) {
            final String role = ownerPersister.getEntityName() + "." + fetchReturn.getFetchableName();
            final Map<String, String[]> propertyResultsMap = Collections.emptyMap();
            this.addCollection(role, alias, propertyResultsMap);
        }
        else if (returnType instanceof EntityType) {
            final EntityType eType = (EntityType)returnType;
            final String returnEntityName = eType.getAssociatedEntityName();
            final SQLLoadable persister = this.getSQLLoadable(returnEntityName);
            final Map<String, String[]> propertyResultsMap2 = Collections.emptyMap();
            this.addPersister(alias, propertyResultsMap2, persister);
        }
    }
    
    @Override
    public boolean isEntityAlias(final String alias) {
        return this.getEntityPersister(alias) != null;
    }
    
    @Override
    public boolean isCollectionAlias(final String alias) {
        return this.getCollectionPersister(alias) != null;
    }
    
    @Override
    public SQLLoadable getEntityPersister(final String alias) {
        return this.alias2Persister.get(alias);
    }
    
    @Override
    public SQLLoadableCollection getCollectionPersister(final String alias) {
        return this.alias2CollectionPersister.get(alias);
    }
    
    @Override
    public String getEntitySuffix(final String alias) {
        return this.alias2Suffix.get(alias);
    }
    
    @Override
    public String getCollectionSuffix(final String alias) {
        return this.alias2CollectionSuffix.get(alias);
    }
    
    public String getOwnerAlias(final String alias) {
        return this.alias2OwnerAlias.get(alias);
    }
    
    @Override
    public Map<String, String[]> getPropertyResultsMap(final String alias) {
        return this.internalGetPropertyResultsMap(alias);
    }
    
    static {
        LOG = CoreLogging.messageLogger(ResultSetMappingProcessor.class);
    }
}
