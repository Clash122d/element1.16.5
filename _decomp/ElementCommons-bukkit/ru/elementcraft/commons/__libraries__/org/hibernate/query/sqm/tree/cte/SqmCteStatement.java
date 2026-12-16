// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelectCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import java.util.function.Function;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchOrder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteSearchClauseKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public class SqmCteStatement<T> extends AbstractSqmNode implements SqmVisitableNode, JpaCteCriteria<T>
{
    private final SqmCteContainer cteContainer;
    private final SqmCteTable<T> cteTable;
    private SqmSelectQuery<?> cteDefinition;
    private CteMaterialization materialization;
    private CteSearchClauseKind searchClauseKind;
    private List<JpaSearchOrder> searchBySpecifications;
    private String searchAttributeName;
    private List<JpaCteCriteriaAttribute> cycleAttributes;
    private String cycleMarkAttributeName;
    private String cyclePathAttributeName;
    private SqmLiteral<Object> cycleValue;
    private SqmLiteral<Object> noCycleValue;
    
    public SqmCteStatement(final String name, final SqmSelectQuery<T> cteDefinition, final SqmCteContainer cteContainer, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.cteDefinition = cteDefinition;
        this.cteContainer = cteContainer;
        this.materialization = CteMaterialization.UNDEFINED;
        this.searchBySpecifications = Collections.emptyList();
        this.cycleAttributes = Collections.emptyList();
        this.cteTable = SqmCteTable.createStatementTable(name, this, cteDefinition);
    }
    
    public SqmCteStatement(final String name, final SqmSelectQuery<T> nonRecursiveQueryPart, final boolean unionDistinct, final Function<JpaCteCriteria<T>, AbstractQuery<T>> finalCriteriaProducer, final SqmCteContainer cteContainer, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.cteContainer = cteContainer;
        this.materialization = CteMaterialization.UNDEFINED;
        this.searchBySpecifications = Collections.emptyList();
        this.cycleAttributes = Collections.emptyList();
        this.cteTable = SqmCteTable.createStatementTable(name, this, nonRecursiveQueryPart);
        final AbstractQuery<T> recursiveQueryPart = finalCriteriaProducer.apply(this);
        if (nonRecursiveQueryPart instanceof Subquery) {
            if (unionDistinct) {
                this.cteDefinition = (SqmSelectQuery)nodeBuilder.union((Subquery<?>)(SqmSubQuery)nonRecursiveQueryPart, (Subquery<?>[])new Subquery[] { (SqmSubQuery)recursiveQueryPart });
            }
            else {
                this.cteDefinition = (SqmSelectQuery)nodeBuilder.unionAll((Subquery<?>)(SqmSubQuery)nonRecursiveQueryPart, (Subquery<?>[])new Subquery[] { (SqmSubQuery)recursiveQueryPart });
            }
        }
        else if (unionDistinct) {
            this.cteDefinition = (SqmSelectQuery)nodeBuilder.union((CriteriaQuery<?>)(SqmSelectStatement)nonRecursiveQueryPart, (CriteriaQuery<?>[])new CriteriaQuery[] { (SqmSelectStatement)recursiveQueryPart });
        }
        else {
            this.cteDefinition = (SqmSelectQuery)nodeBuilder.unionAll((CriteriaQuery<?>)(SqmSelectStatement)nonRecursiveQueryPart, (CriteriaQuery<?>[])new CriteriaQuery[] { (SqmSelectStatement)recursiveQueryPart });
        }
    }
    
    private SqmCteStatement(final NodeBuilder builder, final SqmCteContainer cteContainer, final SqmCteTable<T> cteTable, final SqmSelectQuery<?> cteDefinition, final CteMaterialization materialization, final CteSearchClauseKind searchClauseKind, final List<JpaSearchOrder> searchBySpecifications, final String searchAttributeName, final List<JpaCteCriteriaAttribute> cycleAttributes, final String cycleMarkAttributeName, final String cyclePathAttributeName, final SqmLiteral<Object> cycleValue, final SqmLiteral<Object> noCycleValue) {
        super(builder);
        this.cteContainer = cteContainer;
        this.cteTable = cteTable;
        this.cteDefinition = cteDefinition;
        this.materialization = materialization;
        this.searchClauseKind = searchClauseKind;
        this.searchBySpecifications = searchBySpecifications;
        this.searchAttributeName = searchAttributeName;
        this.cycleAttributes = cycleAttributes;
        this.cycleMarkAttributeName = cycleMarkAttributeName;
        this.cyclePathAttributeName = cyclePathAttributeName;
        this.cycleValue = cycleValue;
        this.noCycleValue = noCycleValue;
    }
    
    @Override
    public SqmCteStatement<T> copy(final SqmCopyContext context) {
        final SqmCteStatement<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCteStatement<T> copy = context.registerCopy(this, new SqmCteStatement(this.nodeBuilder(), this.cteContainer, (SqmCteTable<Object>)this.cteTable, null, this.materialization, this.searchClauseKind, this.searchBySpecifications, this.searchAttributeName, this.cycleAttributes, this.cycleMarkAttributeName, this.cyclePathAttributeName, (this.cycleValue == null) ? null : this.cycleValue.copy(context), (this.noCycleValue == null) ? null : this.noCycleValue.copy(context)));
        copy.cteDefinition = this.cteDefinition.copy(context);
        return copy;
    }
    
    @Override
    public String getName() {
        return this.cteTable.getName();
    }
    
    public SqmCteTable<?> getCteTable() {
        return this.cteTable;
    }
    
    @Override
    public SqmSelectQuery<?> getCteDefinition() {
        return this.cteDefinition;
    }
    
    @Override
    public SqmCteContainer getCteContainer() {
        return this.cteContainer;
    }
    
    @Override
    public CteMaterialization getMaterialization() {
        return this.materialization;
    }
    
    @Override
    public void setMaterialization(final CteMaterialization materialization) {
        this.materialization = materialization;
    }
    
    @Override
    public CteSearchClauseKind getSearchClauseKind() {
        return this.searchClauseKind;
    }
    
    @Override
    public List<JpaSearchOrder> getSearchBySpecifications() {
        return this.searchBySpecifications;
    }
    
    @Override
    public String getSearchAttributeName() {
        return this.searchAttributeName;
    }
    
    @Override
    public List<JpaCteCriteriaAttribute> getCycleAttributes() {
        return this.cycleAttributes;
    }
    
    @Override
    public String getCycleMarkAttributeName() {
        return this.cycleMarkAttributeName;
    }
    
    @Override
    public String getCyclePathAttributeName() {
        return this.cyclePathAttributeName;
    }
    
    @Override
    public Object getCycleValue() {
        return (this.cycleValue == null) ? null : this.cycleValue.getLiteralValue();
    }
    
    @Override
    public Object getNoCycleValue() {
        return (this.noCycleValue == null) ? null : this.noCycleValue.getLiteralValue();
    }
    
    public SqmLiteral<Object> getCycleLiteral() {
        return this.cycleValue;
    }
    
    public SqmLiteral<Object> getNoCycleLiteral() {
        return this.noCycleValue;
    }
    
    @Override
    public JpaCteCriteriaType<T> getType() {
        return this.cteTable;
    }
    
    @Override
    public void search(final CteSearchClauseKind kind, final String searchAttributeName, final List<JpaSearchOrder> searchOrders) {
        if (kind == null || searchAttributeName == null || searchOrders == null || searchOrders.isEmpty()) {
            this.searchClauseKind = null;
            this.searchBySpecifications = Collections.emptyList();
            this.searchAttributeName = null;
        }
        else {
            final List<JpaSearchOrder> orders = new ArrayList<JpaSearchOrder>(searchOrders.size());
            for (final JpaSearchOrder order : searchOrders) {
                if (!this.cteTable.getAttributes().contains(order.getAttribute())) {
                    throw new IllegalArgumentException("Illegal search order attribute '" + ((order.getAttribute() == null) ? "null" : order.getAttribute().getName()) + "' passed, which is not part of the JpaCteCriteria!");
                }
                orders.add(order);
            }
            this.searchClauseKind = kind;
            this.searchAttributeName = searchAttributeName;
            this.searchBySpecifications = orders;
        }
    }
    
    @Override
    public <X> void cycleUsing(final String cycleMarkAttributeName, final String cyclePathAttributeName, final X cycleValue, final X noCycleValue, final List<JpaCteCriteriaAttribute> cycleAttributes) {
        if (cycleMarkAttributeName == null || cycleAttributes == null || cycleAttributes.isEmpty()) {
            this.cycleMarkAttributeName = null;
            this.cyclePathAttributeName = null;
            this.cycleValue = null;
            this.noCycleValue = null;
            this.cycleAttributes = Collections.emptyList();
        }
        else {
            if (cycleValue == null || noCycleValue == null) {
                throw new IllegalArgumentException("Null is an illegal value for cycle mark values!");
            }
            final SqmExpression<X> cycleValueLiteral = this.nodeBuilder().literal(cycleValue);
            final SqmExpression<X> noCycleValueLiteral = this.nodeBuilder().literal(noCycleValue);
            if (cycleValueLiteral.getNodeType() != noCycleValueLiteral.getNodeType()) {
                throw new IllegalArgumentException("Inconsistent types for cycle mark values: [" + cycleValueLiteral.getNodeType() + ", " + noCycleValueLiteral.getNodeType());
            }
            final List<JpaCteCriteriaAttribute> attributes = new ArrayList<JpaCteCriteriaAttribute>(cycleAttributes.size());
            for (final JpaCteCriteriaAttribute cycleAttribute : cycleAttributes) {
                if (!this.cteTable.getAttributes().contains(cycleAttribute)) {
                    throw new IllegalArgumentException("Illegal cycle attribute '" + ((cycleAttribute == null) ? "null" : cycleAttribute.getName()) + "' passed, which is not part of the JpaCteCriteria!");
                }
                attributes.add(cycleAttribute);
            }
            this.cycleMarkAttributeName = cycleMarkAttributeName;
            this.cyclePathAttributeName = cyclePathAttributeName;
            this.cycleValue = (SqmLiteral)cycleValueLiteral;
            this.noCycleValue = (SqmLiteral)noCycleValueLiteral;
            this.cycleAttributes = attributes;
        }
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCteStatement(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.cteTable.getName() == null) {
            sb.append("generated_");
        }
        sb.append(this.cteTable.getCteName());
        sb.append(" (");
        final List<SqmCteTableColumn> columns = this.cteTable.getColumns();
        sb.append(columns.get(0).getColumnName());
        for (int i = 1; i < columns.size(); ++i) {
            sb.append(", ");
            sb.append(columns.get(i).getColumnName());
        }
        sb.append(") as ");
        if (this.getMaterialization() != CteMaterialization.UNDEFINED) {
            sb.append(this.getMaterialization()).append(' ');
        }
        if (this.getCteDefinition() instanceof SqmSubQuery) {
            ((SqmSubQuery)this.getCteDefinition()).appendHqlString(sb);
        }
        else {
            sb.append('(');
            ((SqmSelectStatement)this.getCteDefinition()).appendHqlString(sb);
            sb.append(')');
        }
        if (this.getSearchClauseKind() != null) {
            sb.append(" search ");
            if (this.getSearchClauseKind() == CteSearchClauseKind.DEPTH_FIRST) {
                sb.append(" depth ");
            }
            else {
                sb.append(" breadth ");
            }
            sb.append(" first by ");
            String separator = "";
            for (final JpaSearchOrder searchBySpecification : this.getSearchBySpecifications()) {
                sb.append(separator);
                sb.append(searchBySpecification.getAttribute().getName());
                if (searchBySpecification.getSortOrder() != null) {
                    if (searchBySpecification.getSortOrder() == SortDirection.ASCENDING) {
                        sb.append(" asc");
                    }
                    else {
                        sb.append(" desc");
                    }
                    if (searchBySpecification.getNullPrecedence() != null) {
                        switch (searchBySpecification.getNullPrecedence()) {
                            case FIRST: {
                                sb.append(" nulls first");
                                break;
                            }
                            case LAST: {
                                sb.append(" nulls last");
                                break;
                            }
                        }
                    }
                }
                separator = ", ";
            }
            sb.append(" set ");
            sb.append(this.getSearchAttributeName());
        }
        if (this.getCycleMarkAttributeName() != null) {
            sb.append(" cycle ");
            String separator = "";
            for (final JpaCteCriteriaAttribute cycleColumn : this.getCycleAttributes()) {
                sb.append(separator);
                sb.append(cycleColumn.getName());
                separator = ", ";
            }
            sb.append(" set ");
            sb.append(this.getCycleMarkAttributeName());
            sb.append(" to ");
            this.getCycleLiteral().appendHqlString(sb);
            sb.append(" default ");
            this.getNoCycleLiteral().appendHqlString(sb);
            if (this.getCyclePathAttributeName() != null) {
                sb.append(" using ");
                sb.append(this.getCyclePathAttributeName());
            }
        }
    }
}
