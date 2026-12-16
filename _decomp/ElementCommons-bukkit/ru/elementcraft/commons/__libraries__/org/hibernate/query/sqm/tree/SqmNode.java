// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaNode;

public interface SqmNode extends JpaCriteriaNode
{
    public static final Logger log = Logger.getLogger(SqmNode.class);
    
    default String asLoggableText() {
        SqmNode.log.debugf("#asLoggableText not defined for %s - using #toString", this.getClass().getName());
        return this.toString();
    }
    
    NodeBuilder nodeBuilder();
    
    SqmNode copy(final SqmCopyContext p0);
}
