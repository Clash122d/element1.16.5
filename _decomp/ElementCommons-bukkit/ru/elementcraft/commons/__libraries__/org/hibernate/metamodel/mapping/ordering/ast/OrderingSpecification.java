// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;

public class OrderingSpecification implements Node
{
    private final OrderingExpression orderingExpression;
    private String collation;
    private SortDirection sortOrder;
    private NullPrecedence nullPrecedence;
    private String orderByValue;
    
    public OrderingSpecification(final OrderingExpression orderingExpression, final String orderByValue) {
        this.sortOrder = SortDirection.ASCENDING;
        this.nullPrecedence = NullPrecedence.NONE;
        this.orderingExpression = orderingExpression;
        this.orderByValue = orderByValue;
    }
    
    public OrderingExpression getExpression() {
        return this.orderingExpression;
    }
    
    public String getCollation() {
        return this.collation;
    }
    
    public void setCollation(final String collation) {
        this.collation = collation;
    }
    
    public SortDirection getSortOrder() {
        return this.sortOrder;
    }
    
    public void setSortOrder(final SortDirection sortOrder) {
        this.sortOrder = sortOrder;
    }
    
    public NullPrecedence getNullPrecedence() {
        return this.nullPrecedence;
    }
    
    public void setNullPrecedence(final NullPrecedence nullPrecedence) {
        this.nullPrecedence = nullPrecedence;
    }
    
    public String getOrderByValue() {
        return this.orderByValue;
    }
    
    public void setOrderByValue(final String orderByValue) {
        this.orderByValue = orderByValue;
    }
}
