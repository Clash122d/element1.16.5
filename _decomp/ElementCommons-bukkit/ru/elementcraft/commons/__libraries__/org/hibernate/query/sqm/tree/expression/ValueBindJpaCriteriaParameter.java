// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;

public class ValueBindJpaCriteriaParameter<T> extends JpaCriteriaParameter<T>
{
    private final T value;
    
    public ValueBindJpaCriteriaParameter(final BindableType<? super T> type, final T value, final NodeBuilder nodeBuilder) {
        super(null, type, false, nodeBuilder);
        assert !(!type.isInstance(value));
        this.value = value;
    }
    
    private ValueBindJpaCriteriaParameter(final ValueBindJpaCriteriaParameter<T> original) {
        super(original);
        this.value = original.value;
    }
    
    @Override
    public ValueBindJpaCriteriaParameter<T> copy(final SqmCopyContext context) {
        final ValueBindJpaCriteriaParameter<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new ValueBindJpaCriteriaParameter((ValueBindJpaCriteriaParameter<Object>)this));
    }
    
    @Override
    public T getValue() {
        return this.value;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o;
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }
    
    @Override
    public int compareTo(final SqmParameter anotherParameter) {
        if (this == anotherParameter) {
            return 0;
        }
        return 1;
    }
}
