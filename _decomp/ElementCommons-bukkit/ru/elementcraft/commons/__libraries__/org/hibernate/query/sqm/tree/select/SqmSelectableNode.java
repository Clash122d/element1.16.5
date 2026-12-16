// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;

public interface SqmSelectableNode<T> extends JpaSelection<T>, SqmTypedNode<T>
{
    void visitSubSelectableNodes(final Consumer<SqmSelectableNode<?>> p0);
    
    SqmSelectableNode<T> copy(final SqmCopyContext p0);
    
    default Integer getTupleLength() {
        final DomainType<T> sqmType = (this.getNodeType() == null) ? null : this.getNodeType().getSqmType();
        return (sqmType == null) ? 1 : sqmType.getTupleLength();
    }
}
