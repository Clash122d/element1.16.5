// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public abstract class AbstractJpaSelection<T> extends AbstractJpaTupleElement<T> implements SqmSelectableNode<T>, JpaSelection<T>
{
    protected AbstractJpaSelection(final SqmExpressible<? super T> sqmExpressible, final NodeBuilder criteriaBuilder) {
        super(sqmExpressible, criteriaBuilder);
    }
    
    @Override
    public JpaSelection<T> alias(final String alias) {
        this.setAlias(alias);
        return this;
    }
    
    @Override
    public boolean isCompoundSelection() {
        return false;
    }
    
    @Override
    public List<? extends JpaSelection<?>> getSelectionItems() {
        throw new IllegalStateException("Not a compound selection");
    }
}
