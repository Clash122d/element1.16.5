// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.spi;

import java.util.List;
import java.util.ArrayList;

public interface DotIdentifierSequence
{
    DotIdentifierSequence getParent();
    
    String getLocalName();
    
    String getFullPath();
    
    DotIdentifierSequence append(final String p0);
    
    default DotIdentifierSequence[] getParts() {
        final List<DotIdentifierSequence> list = new ArrayList<DotIdentifierSequence>();
        this.parts(list);
        return list.toArray(new DotIdentifierSequence[0]);
    }
    
    default void parts(final List<DotIdentifierSequence> list) {
        final DotIdentifierSequence parent = this.getParent();
        if (parent != null) {
            parent.parts(list);
        }
        list.add(this);
    }
    
    default boolean isRoot() {
        return this.getParent() == null;
    }
}
