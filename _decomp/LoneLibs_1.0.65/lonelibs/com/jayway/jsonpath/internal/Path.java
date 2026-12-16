// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal;

import lonelibs.com.jayway.jsonpath.Configuration;

public interface Path
{
    EvaluationContext evaluate(final Object p0, final Object p1, final Configuration p2);
    
    EvaluationContext evaluate(final Object p0, final Object p1, final Configuration p2, final boolean p3);
    
    boolean isDefinite();
    
    boolean isFunctionPath();
    
    boolean isRootPath();
}
