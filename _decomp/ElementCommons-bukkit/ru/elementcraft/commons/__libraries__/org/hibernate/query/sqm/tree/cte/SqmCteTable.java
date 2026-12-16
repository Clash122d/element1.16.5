// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleTableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleSimpleSqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.CteTupleTableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleType;

public class SqmCteTable<T> extends AnonymousTupleType<T> implements JpaCteCriteriaType<T>
{
    private final String name;
    private final SqmCteStatement<T> cteStatement;
    private final List<SqmCteTableColumn> columns;
    
    private SqmCteTable(final String name, final SqmCteStatement<T> cteStatement, final SqmSelectableNode<?>[] sqmSelectableNodes) {
        super(sqmSelectableNodes);
        this.name = name;
        this.cteStatement = cteStatement;
        final List<SqmCteTableColumn> columns = new ArrayList<SqmCteTableColumn>(this.componentCount());
        for (int i = 0; i < this.componentCount(); ++i) {
            columns.add(new SqmCteTableColumn(this, this.getComponentName(i), this.get(i)));
        }
        this.columns = columns;
    }
    
    public static <X> SqmCteTable<X> createStatementTable(final String name, final SqmCteStatement<X> cteStatement, final SqmSelectQuery<X> selectStatement) {
        final SqmSelectableNode<?>[] sqmSelectableNodes = selectStatement.getQueryPart().getFirstQuerySpec().getSelectClause().getSelectionItems().toArray(SqmSelectableNode[]::new);
        return new SqmCteTable<X>(name, cteStatement, sqmSelectableNodes);
    }
    
    @Override
    public CteTupleTableGroupProducer resolveTableGroupProducer(final String aliasStem, final List<SqlSelection> sqlSelections, final FromClauseAccess fromClauseAccess) {
        return new CteTupleTableGroupProducer(this, aliasStem, sqlSelections, fromClauseAccess);
    }
    
    public String getCteName() {
        return this.name;
    }
    
    public AnonymousTupleType<?> getTupleType() {
        return this;
    }
    
    public List<SqmCteTableColumn> getColumns() {
        return this.columns;
    }
    
    public SqmCteStatement<T> getCteStatement() {
        return this.cteStatement;
    }
    
    @Override
    public String getName() {
        if (Character.isDigit(this.name.charAt(0))) {
            return null;
        }
        return this.name;
    }
    
    @Override
    public DomainType<T> getType() {
        return this;
    }
    
    @Override
    public List<JpaCteCriteriaAttribute> getAttributes() {
        return (List<JpaCteCriteriaAttribute>)this.columns;
    }
    
    @Override
    public JpaCteCriteriaAttribute getAttribute(final String name) {
        final Integer index = this.getIndex(name);
        if (index == null) {
            return null;
        }
        return this.columns.get(index);
    }
    
    @Override
    public SqmExpressible<?> get(final String componentName) {
        final SqmExpressible<?> sqmExpressible = super.get(componentName);
        if (sqmExpressible != null) {
            return sqmExpressible;
        }
        return this.determineRecursiveCteAttributeType(this.name);
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final SqmPathSource<?> subPathSource = super.findSubPathSource(name);
        if (subPathSource != null) {
            return subPathSource;
        }
        final BasicType<?> type = this.determineRecursiveCteAttributeType(name);
        if (type == null) {
            return null;
        }
        return new AnonymousTupleSimpleSqmPathSource<Object>(name, type, Bindable.BindableType.SINGULAR_ATTRIBUTE);
    }
    
    private BasicType<?> determineRecursiveCteAttributeType(final String name) {
        if (name.equals(this.cteStatement.getSearchAttributeName())) {
            return this.cteStatement.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType((Class<?>)String.class);
        }
        if (name.equals(this.cteStatement.getCyclePathAttributeName())) {
            return this.cteStatement.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType((Class<?>)String.class);
        }
        if (name.equals(this.cteStatement.getCycleMarkAttributeName())) {
            return (BasicType)this.cteStatement.getCycleLiteral().getNodeType();
        }
        return null;
    }
}
