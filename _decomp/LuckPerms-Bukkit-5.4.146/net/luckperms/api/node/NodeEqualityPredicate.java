// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

import java.util.function.Predicate;

@FunctionalInterface
public interface NodeEqualityPredicate
{
    public static final NodeEqualityPredicate EXACT = new DummyNodeEqualityPredicate("EXACT");
    public static final NodeEqualityPredicate ONLY_KEY = new DummyNodeEqualityPredicate("ONLY_KEY");
    public static final NodeEqualityPredicate IGNORE_VALUE = new DummyNodeEqualityPredicate("IGNORE_VALUE");
    public static final NodeEqualityPredicate IGNORE_EXPIRY_TIME = new DummyNodeEqualityPredicate("IGNORE_EXPIRY_TIME");
    public static final NodeEqualityPredicate IGNORE_EXPIRY_TIME_AND_VALUE = new DummyNodeEqualityPredicate("IGNORE_EXPIRY_TIME_AND_VALUE");
    public static final NodeEqualityPredicate IGNORE_VALUE_OR_IF_TEMPORARY = new DummyNodeEqualityPredicate("IGNORE_VALUE_OR_IF_TEMPORARY");
    
    boolean areEqual(final Node p0, final Node p1);
    
    default Predicate<Node> equalTo(final Node node) {
        return other -> this.areEqual(node, other);
    }
}
