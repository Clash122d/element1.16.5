// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.OneToManyTableGroup;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;

public class OneToManyCollectionPart extends AbstractEntityCollectionPart implements TableGroupJoinProducer
{
    private final String mapKeyPropertyName;
    private AssociationKey fetchAssociationKey;
    
    public OneToManyCollectionPart(final CollectionPart.Nature nature, final Collection bootCollectionDescriptor, final CollectionPersister collectionDescriptor, final EntityMappingType elementTypeDescriptor, final MappingModelCreationProcess creationProcess) {
        this(nature, bootCollectionDescriptor, collectionDescriptor, elementTypeDescriptor, NotFoundAction.EXCEPTION, creationProcess);
    }
    
    public OneToManyCollectionPart(final CollectionPart.Nature nature, final Collection bootCollectionDescriptor, final CollectionPersister collectionDescriptor, final EntityMappingType elementTypeDescriptor, final NotFoundAction notFoundAction, final MappingModelCreationProcess creationProcess) {
        super(nature, bootCollectionDescriptor, collectionDescriptor, elementTypeDescriptor, notFoundAction, creationProcess);
        if (nature == CollectionPart.Nature.INDEX && bootCollectionDescriptor instanceof Map) {
            this.mapKeyPropertyName = ((Map)bootCollectionDescriptor).getMapKeyPropertyName();
        }
        else {
            this.mapKeyPropertyName = null;
        }
    }
    
    protected OneToManyCollectionPart(final OneToManyCollectionPart original) {
        super(original);
        this.mapKeyPropertyName = original.mapKeyPropertyName;
        this.fetchAssociationKey = original.fetchAssociationKey;
    }
    
    @Override
    public EntityCollectionPart.Cardinality getCardinality() {
        return EntityCollectionPart.Cardinality.ONE_TO_MANY;
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.getAssociatedEntityMappingType().getIdentifierMapping().breakDownJdbcValues(this.disassemble(domainValue, session), offset, x, y, valueConsumer, session);
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.getCollectionDescriptor().getAttributeMapping().getKeyDescriptor().getContainingTableExpression();
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.getCollectionDescriptor().getAttributeMapping().getKeyDescriptor().getSelectable(columnIndex);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return this.getCollectionDescriptor().getAttributeMapping().getKeyDescriptor().getKeyPart().forEachSelectable(offset, consumer);
    }
    
    @Override
    protected AssociationKey resolveFetchAssociationKey() {
        return this.fetchAssociationKey;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        return this.getAssociatedEntityMappingType().containsTableReference(tableExpression);
    }
    
    @Override
    public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
        return SqlAstJoinType.INNER;
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        return this.getCollectionDescriptor().getAttributeMapping().getKeyDescriptor().isSimpleJoinPredicate(predicate);
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final TableGroup elementTableGroup = ((OneToManyTableGroup)lhs).getElementTableGroup();
        if (this.mapKeyPropertyName != null) {
            final EntityCollectionPart elementPart = (EntityCollectionPart)this.getCollectionDescriptor().getAttributeMapping().getElementDescriptor();
            final EntityMappingType elementEntity = elementPart.getAssociatedEntityMappingType();
            final AttributeMapping mapKeyAttribute = elementEntity.findAttributeMapping(this.mapKeyPropertyName);
            if (mapKeyAttribute instanceof ToOneAttributeMapping) {
                final ToOneAttributeMapping toOne = (ToOneAttributeMapping)mapKeyAttribute;
                final NavigablePath mapKeyPropertyPath = navigablePath.append(this.mapKeyPropertyName);
                final TableGroupJoin tableGroupJoin = toOne.createTableGroupJoin(mapKeyPropertyPath, elementTableGroup, null, null, null, fetched, addsPredicate, creationState);
                creationState.getFromClauseAccess().registerTableGroup(mapKeyPropertyPath, tableGroupJoin.getJoinedGroup());
                return tableGroupJoin;
            }
        }
        return new TableGroupJoin(navigablePath, joinType, elementTableGroup, null);
    }
    
    @Override
    public TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        return this.createTableGroupInternal(true, navigablePath, fetched, explicitSourceAlias, creationState.getSqlAliasBaseGenerator().createSqlAliasBase(this.getSqlAliasStem()), creationState);
    }
    
    public TableGroup createAssociatedTableGroup(final boolean canUseInnerJoins, final NavigablePath append, final boolean fetched, final String sourceAlias, final SqlAliasBase sqlAliasBase, final SqlAstCreationState creationState) {
        return this.createTableGroupInternal(canUseInnerJoins, append, fetched, sourceAlias, sqlAliasBase, creationState);
    }
    
    @Override
    public boolean finishInitialization(final CollectionPersister collectionDescriptor, final Collection bootValueMapping, final String fkTargetModelPartName, final MappingModelCreationProcess creationProcess) {
        final PluralAttributeMapping pluralAttribute = this.getCollectionDescriptor().getAttributeMapping();
        if (pluralAttribute == null) {
            return false;
        }
        final ForeignKeyDescriptor foreignKey = pluralAttribute.getKeyDescriptor();
        if (foreignKey == null) {
            return false;
        }
        this.fetchAssociationKey = foreignKey.getAssociationKey();
        return true;
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.getEntityMappingType().getJdbcMapping(index);
    }
}
