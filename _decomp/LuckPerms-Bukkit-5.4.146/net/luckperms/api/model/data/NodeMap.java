// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.model.data;

import net.luckperms.api.context.ContextSet;
import java.util.function.Predicate;
import net.luckperms.api.util.Tristate;
import net.luckperms.api.node.NodeEqualityPredicate;
import net.luckperms.api.node.Node;
import java.util.Collection;
import net.luckperms.api.context.ImmutableContextSet;
import java.util.Map;

public interface NodeMap
{
    Map<ImmutableContextSet, Collection<Node>> toMap();
    
    Collection<Node> toCollection();
    
    Tristate contains(final Node p0, final NodeEqualityPredicate p1);
    
    DataMutateResult add(final Node p0);
    
    DataMutateResult.WithMergedNode add(final Node p0, final TemporaryNodeMergeStrategy p1);
    
    DataMutateResult remove(final Node p0);
    
    void clear();
    
    void clear(final Predicate<? super Node> p0);
    
    void clear(final ContextSet p0);
    
    void clear(final ContextSet p0, final Predicate<? super Node> p1);
}
