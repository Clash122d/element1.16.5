// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.filter;

import lonelibs.com.jayway.jsonpath.Predicate;

public interface Evaluator
{
    boolean evaluate(final ValueNode p0, final ValueNode p1, final Predicate.PredicateContext p2);
}
