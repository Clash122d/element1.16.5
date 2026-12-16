// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ObjectArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TupleType;

@Incubating
public class AnonymousTupleType<T> implements TupleType<T>, DomainType<T>, ReturnableType<T>, SqmPathSource<T>
{
    private final ObjectArrayJavaType javaTypeDescriptor;
    private final SqmSelectableNode<?>[] components;
    private final Map<String, Integer> componentIndexMap;
    
    public AnonymousTupleType(final SqmSubQuery<T> subQuery) {
        this(extractSqmExpressibles(subQuery));
    }
    
    public AnonymousTupleType(final SqmSelectableNode<?>[] components) {
        this.components = components;
        this.javaTypeDescriptor = new ObjectArrayJavaType(getTypeDescriptors(components));
        final Map<String, Integer> map = (Map<String, Integer>)CollectionHelper.linkedMapOfSize(components.length);
        for (int i = 0; i < components.length; ++i) {
            final SqmSelectableNode<?> component = components[i];
            final String alias = component.getAlias();
            if (alias == null) {
                throw new SemanticException("Select item at position " + (i + 1) + " in select list has no alias (aliases are required in CTEs and in subqueries occurring in from clause)");
            }
            map.put(alias, i);
        }
        this.componentIndexMap = map;
    }
    
    private static SqmSelectableNode<?>[] extractSqmExpressibles(final SqmSubQuery<?> subQuery) {
        final SqmSelectClause selectClause = subQuery.getQuerySpec().getSelectClause();
        if (selectClause == null || selectClause.getSelectionItems().isEmpty()) {
            throw new IllegalArgumentException("subquery has no selection items");
        }
        return selectClause.getSelectionItems().toArray(SqmSelectableNode[]::new);
    }
    
    private static JavaType<?>[] getTypeDescriptors(final SqmSelectableNode<?>[] components) {
        final JavaType<?>[] typeDescriptors = new JavaType[components.length];
        for (int i = 0; i < components.length; ++i) {
            typeDescriptors[i] = components[i].getExpressible().getExpressibleJavaType();
        }
        return typeDescriptors;
    }
    
    public AnonymousTupleTableGroupProducer resolveTableGroupProducer(final String aliasStem, final List<SqlSelection> sqlSelections, final FromClauseAccess fromClauseAccess) {
        return new AnonymousTupleTableGroupProducer(this, aliasStem, sqlSelections, fromClauseAccess);
    }
    
    public List<String> determineColumnNames() {
        final int componentCount = this.componentCount();
        final List<String> columnNames = new ArrayList<String>(componentCount);
        for (int i = 0; i < componentCount; ++i) {
            final SqmSelectableNode<?> selectableNode = this.getSelectableNode(i);
            final String componentName = this.getComponentName(i);
            if (selectableNode instanceof SqmPath) {
                addColumnNames(columnNames, ((SqmPath)selectableNode).getNodeType().getSqmPathType(), componentName);
            }
            else {
                columnNames.add(componentName);
            }
        }
        return columnNames;
    }
    
    private static void addColumnNames(final List<String> columnNames, final DomainType<?> domainType, final String componentName) {
        if (domainType instanceof EntityDomainType) {
            final EntityDomainType<?> entityDomainType = (EntityDomainType)domainType;
            final SingularPersistentAttribute<?, ?> idAttribute = entityDomainType.findIdAttribute();
            final String idPath = (idAttribute == null) ? componentName : (componentName + "_" + idAttribute.getName());
            addColumnNames(columnNames, entityDomainType.getIdentifierDescriptor().getSqmPathType(), idPath);
        }
        else if (domainType instanceof ManagedDomainType) {
            for (Attribute<?, ?> attribute : ((ManagedDomainType)domainType).getAttributes()) {
                if (!(attribute instanceof SingularPersistentAttribute)) {
                    throw new IllegalArgumentException("Only embeddables without collections are supported");
                }
                final DomainType<?> attributeType = ((SingularPersistentAttribute)attribute).getType();
                addColumnNames(columnNames, attributeType, componentName + "_" + attribute.getName());
            }
        }
        else {
            columnNames.add(componentName);
        }
    }
    
    @Override
    public int componentCount() {
        return this.components.length;
    }
    
    @Override
    public String getComponentName(final int index) {
        return this.components[index].getAlias();
    }
    
    @Override
    public List<String> getComponentNames() {
        return new ArrayList<String>(this.componentIndexMap.keySet());
    }
    
    @Override
    public SqmExpressible<?> get(final int index) {
        return this.components[index].getExpressible();
    }
    
    @Override
    public SqmExpressible<?> get(final String componentName) {
        final Integer index = this.componentIndexMap.get(componentName);
        return (index == null) ? null : this.components[index].getExpressible();
    }
    
    protected Integer getIndex(final String componentName) {
        return this.componentIndexMap.get(componentName);
    }
    
    public SqmSelectableNode<?> getSelectableNode(final int index) {
        return this.components[index];
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final Integer index = this.componentIndexMap.get(name);
        if (index == null) {
            return null;
        }
        final SqmSelectableNode<?> component = this.components[index];
        if (!(component instanceof SqmPath)) {
            return new AnonymousTupleSimpleSqmPathSource<Object>(name, component.getExpressible().getSqmType(), Bindable.BindableType.SINGULAR_ATTRIBUTE);
        }
        final SqmPath<?> sqmPath = (SqmPath)component;
        final Bindable<?> model = sqmPath.getModel();
        if (model instanceof SingularPersistentAttribute) {
            return new AnonymousTupleSqmAssociationPathSource<Object, Object>(name, sqmPath, ((SingularPersistentAttribute)model).getType());
        }
        if (model instanceof PluralPersistentAttribute) {
            return new AnonymousTupleSqmAssociationPathSource<Object, Object>(name, sqmPath, ((PluralPersistentAttribute)model).getElementType());
        }
        if (sqmPath.getNodeType() instanceof EntityDomainType) {
            return new AnonymousTupleSqmAssociationPathSource<Object, Object>(name, sqmPath, (SimpleDomainType)sqmPath.getNodeType());
        }
        return new AnonymousTupleSqmPathSource<Object>(name, sqmPath);
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        return (JavaType<T>)this.javaTypeDescriptor;
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return Bindable.BindableType.ENTITY_TYPE;
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.ENTITY;
    }
    
    @Override
    public String getPathName() {
        return "tuple" + System.identityHashCode(this);
    }
    
    @Override
    public DomainType<T> getSqmPathType() {
        return this;
    }
    
    @Override
    public DomainType<T> getSqmType() {
        return this;
    }
    
    @Override
    public SqmPath<T> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        throw new UnsupportedMappingException("AnonymousTupleType cannot be used to create an SqmPath - that would be an SqmFrom which are created directly");
    }
    
    @Override
    public Class<T> getBindableJavaType() {
        return (Class<T>)this.javaTypeDescriptor.getJavaType();
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.getBindableJavaType();
    }
    
    @Override
    public String toString() {
        return "AnonymousTupleType" + Arrays.toString(this.components);
    }
}
