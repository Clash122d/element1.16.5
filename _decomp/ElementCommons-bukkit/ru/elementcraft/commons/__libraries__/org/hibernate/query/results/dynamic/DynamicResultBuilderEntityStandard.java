// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ManyToManyCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;

public class DynamicResultBuilderEntityStandard extends AbstractFetchBuilderContainer<DynamicResultBuilderEntityStandard> implements DynamicResultBuilderEntity, NativeQuery.RootReturn
{
    private static final String ELEMENT_PREFIX;
    private static final String INDEX_PREFIX;
    private final NavigablePath navigablePath;
    private final EntityMappingType entityMapping;
    private final String tableAlias;
    private LockMode lockMode;
    private List<String> idColumnNames;
    private String discriminatorColumnName;
    
    public DynamicResultBuilderEntityStandard(final EntityMappingType entityMapping, final String tableAlias) {
        this(entityMapping, tableAlias, new NavigablePath(entityMapping.getEntityName()));
    }
    
    public DynamicResultBuilderEntityStandard(final EntityMappingType entityMapping, final String tableAlias, final NavigablePath navigablePath) {
        this.navigablePath = navigablePath;
        this.entityMapping = entityMapping;
        this.tableAlias = tableAlias;
    }
    
    private DynamicResultBuilderEntityStandard(final DynamicResultBuilderEntityStandard original) {
        super(original);
        this.navigablePath = original.navigablePath;
        this.entityMapping = original.entityMapping;
        this.tableAlias = original.tableAlias;
        this.lockMode = original.lockMode;
        this.idColumnNames = ((original.idColumnNames == null) ? null : List.copyOf((Collection<? extends String>)original.idColumnNames));
        this.discriminatorColumnName = original.discriminatorColumnName;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.entityMapping.getJavaType().getJavaTypeClass();
    }
    
    @Override
    public EntityMappingType getEntityMapping() {
        return this.entityMapping;
    }
    
    @Override
    public String getTableAlias() {
        return this.tableAlias;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public LockMode getLockMode() {
        return this.lockMode;
    }
    
    @Override
    public NativeQuery.RootReturn addIdColumnAliases(final String... aliases) {
        if (this.idColumnNames == null) {
            this.idColumnNames = new ArrayList<String>(aliases.length);
        }
        Collections.addAll(this.idColumnNames, aliases);
        return this;
    }
    
    @Override
    public String getDiscriminatorAlias() {
        return this.discriminatorColumnName;
    }
    
    @Override
    protected String getPropertyBase() {
        return this.entityMapping.getEntityName();
    }
    
    @Override
    public DynamicResultBuilderEntityStandard cacheKeyInstance() {
        return new DynamicResultBuilderEntityStandard(this);
    }
    
    @Override
    public EntityResult buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        return this.buildResultOrFetch(tableGroup -> this.entityMapping.createDomainResult(this.navigablePath, tableGroup, this.tableAlias, domainResultCreationState), (Fetchable)null, jdbcResultsMetadata, domainResultCreationState);
    }
    
    public Fetch buildFetch(final FetchParent parent, final Fetchable fetchable, final JdbcValuesMetadata jdbcResultsMetadata, final DomainResultCreationState domainResultCreationState) {
        return this.buildResultOrFetch(tableGroup -> parent.generateFetchableFetch(fetchable, parent.resolveNavigablePath(fetchable), FetchTiming.IMMEDIATE, true, null, domainResultCreationState), fetchable, jdbcResultsMetadata, domainResultCreationState);
    }
    
    private <T> T buildResultOrFetch(final Function<TableGroup, T> resultOrFetchBuilder, final Fetchable fetchable, final JdbcValuesMetadata jdbcResultsMetadata, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationState = ResultsHelper.impl(domainResultCreationState);
        final FromClauseAccess fromClauseAccess = domainResultCreationState.getSqlAstCreationState().getFromClauseAccess();
        TableGroup collectionTableGroup;
        NavigablePath elementNavigablePath;
        if (fetchable instanceof PluralAttributeMapping) {
            collectionTableGroup = fromClauseAccess.getTableGroup(this.navigablePath);
            elementNavigablePath = this.navigablePath.append(CollectionPart.Nature.ELEMENT.getName());
        }
        else {
            collectionTableGroup = null;
            elementNavigablePath = this.navigablePath;
        }
        final TableGroup tableGroup = fromClauseAccess.resolveTableGroup(elementNavigablePath, np -> {
            if (this.lockMode != null) {
                domainResultCreationState.getSqlAstCreationState().registerLockMode(this.tableAlias, this.lockMode);
            }
            return this.entityMapping.createRootTableGroup(true, this.navigablePath, this.tableAlias, new SqlAliasBaseConstant(this.tableAlias), null, creationState);
        });
        final TableReference tableReference = tableGroup.getPrimaryTableReference();
        final FetchBuilder idFetchBuilder = this.findIdFetchBuilder();
        List<String> keyColumnAliases;
        if (this.idColumnNames != null) {
            keyColumnAliases = this.idColumnNames;
        }
        else if (idFetchBuilder != null) {
            keyColumnAliases = ((DynamicFetchBuilder)idFetchBuilder).getColumnAliases();
        }
        else {
            keyColumnAliases = null;
        }
        if (keyColumnAliases != null) {
            ModelPart keyPart;
            TableGroup keyTableGroup;
            if (fetchable instanceof PluralAttributeMapping) {
                final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)fetchable;
                if (pluralAttributeMapping.getCollectionDescriptor().isOneToMany()) {
                    keyPart = this.entityMapping.getIdentifierMapping();
                    keyTableGroup = tableGroup;
                }
                else {
                    final ManyToManyCollectionPart elementDescriptor = (ManyToManyCollectionPart)pluralAttributeMapping.getElementDescriptor();
                    keyPart = elementDescriptor.getForeignKeyDescriptor().getKeyPart();
                    keyTableGroup = collectionTableGroup;
                    List<String> idColumnAliases;
                    if (idFetchBuilder instanceof DynamicFetchBuilder) {
                        idColumnAliases = ((DynamicFetchBuilder)idFetchBuilder).getColumnAliases();
                    }
                    else {
                        idColumnAliases = ((CompleteFetchBuilder)idFetchBuilder).getColumnAliases();
                    }
                    this.entityMapping.getIdentifierMapping().forEachSelectable((selectionIndex, selectableMapping) -> this.resolveSqlSelection(idColumnAliases.get(selectionIndex), tableReference, selectableMapping, jdbcResultsMetadata, domainResultCreationState));
                }
            }
            else {
                keyPart = this.entityMapping.getIdentifierMapping();
                keyTableGroup = tableGroup;
            }
            keyPart.forEachSelectable((selectionIndex, selectableMapping) -> this.resolveSqlSelection(keyColumnAliases.get(selectionIndex), keyTableGroup.resolveTableReference(selectableMapping.getContainingTableExpression()), selectableMapping, jdbcResultsMetadata, domainResultCreationState));
        }
        if (this.discriminatorColumnName != null) {
            this.resolveSqlSelection(this.discriminatorColumnName, tableReference, this.entityMapping.getDiscriminatorMapping(), jdbcResultsMetadata, domainResultCreationState);
        }
        try {
            final Map.Entry<String, NavigablePath> currentRelativePath = creationState.getCurrentRelativePath();
            String prefix;
            if (currentRelativePath == null) {
                prefix = "";
            }
            else {
                prefix = currentRelativePath.getKey().replace(DynamicResultBuilderEntityStandard.ELEMENT_PREFIX, "").replace(DynamicResultBuilderEntityStandard.INDEX_PREFIX, "");
            }
            creationState.pushExplicitFetchMementoResolver(relativePath -> {
                if (relativePath.startsWith(prefix)) {
                    int startIndex;
                    if (relativePath.regionMatches(prefix.length(), DynamicResultBuilderEntityStandard.ELEMENT_PREFIX, 0, DynamicResultBuilderEntityStandard.ELEMENT_PREFIX.length())) {
                        startIndex = prefix.length() + DynamicResultBuilderEntityStandard.ELEMENT_PREFIX.length();
                    }
                    else {
                        startIndex = prefix.length();
                    }
                    return this.findFetchBuilder(relativePath.substring(startIndex));
                }
                else {
                    return null;
                }
            });
            return resultOrFetchBuilder.apply(tableGroup);
        }
        finally {
            creationState.popExplicitFetchMementoResolver();
        }
    }
    
    private FetchBuilder findIdFetchBuilder() {
        final EntityIdentifierMapping identifierMapping = this.entityMapping.getIdentifierMapping();
        if (identifierMapping instanceof SingleAttributeIdentifierMapping) {
            return this.findFetchBuilder(((SingleAttributeIdentifierMapping)identifierMapping).getAttributeName());
        }
        return this.findFetchBuilder(identifierMapping.getPartName());
    }
    
    private void resolveSqlSelection(final String columnAlias, final TableReference tableReference, final SelectableMapping selectableMapping, final JdbcValuesMetadata jdbcResultsMetadata, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        creationStateImpl.resolveSqlSelection(ResultsHelper.resolveSqlExpression(creationStateImpl, jdbcResultsMetadata, tableReference, selectableMapping, columnAlias), selectableMapping.getJdbcMapping().getJdbcJavaType(), null, domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
    }
    
    @Override
    public DynamicResultBuilderEntityStandard setLockMode(final LockMode lockMode) {
        this.lockMode = lockMode;
        return this;
    }
    
    @Override
    public DynamicResultBuilderEntityStandard setDiscriminatorAlias(final String columnName) {
        this.discriminatorColumnName = columnName;
        return this;
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.navigablePath.hashCode();
        result = 31 * result + this.entityMapping.hashCode();
        result = 31 * result + this.tableAlias.hashCode();
        result = 31 * result + ((this.lockMode != null) ? this.lockMode.hashCode() : 0);
        result = 31 * result + ((this.idColumnNames != null) ? this.idColumnNames.hashCode() : 0);
        result = 31 * result + ((this.discriminatorColumnName != null) ? this.discriminatorColumnName.hashCode() : 0);
        return result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DynamicResultBuilderEntityStandard that = (DynamicResultBuilderEntityStandard)o;
        return this.navigablePath.equals(that.navigablePath) && this.entityMapping.equals(that.entityMapping) && this.tableAlias.equals(that.tableAlias) && this.lockMode == that.lockMode && Objects.equals(this.idColumnNames, that.idColumnNames) && Objects.equals(this.discriminatorColumnName, that.discriminatorColumnName) && super.equals(o);
    }
    
    static {
        ELEMENT_PREFIX = CollectionPart.Nature.ELEMENT.getName();
        INDEX_PREFIX = CollectionPart.Nature.INDEX.getName();
    }
}
