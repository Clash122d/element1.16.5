// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;

public interface JpaSelection<T> extends JpaTupleElement<T>, Selection<T>
{
    List<? extends JpaSelection<?>> getSelectionItems();
    
    default List<Selection<?>> getCompoundSelectionItems() {
        return Collections.unmodifiableList((List<? extends Selection<?>>)this.getSelectionItems());
    }
    
    JpaSelection<T> alias(final String p0);
}
