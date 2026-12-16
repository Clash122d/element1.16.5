// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;

public interface Selection<X> extends TupleElement<X>
{
    Selection<X> alias(final String p0);
    
    boolean isCompoundSelection();
    
    List<Selection<?>> getCompoundSelectionItems();
}
