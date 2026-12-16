// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal;

import java.util.Collection;
import java.util.List;
import lonelibs.com.jayway.jsonpath.Configuration;

public interface EvaluationContext
{
    Configuration configuration();
    
    Object rootDocument();
    
     <T> T getValue();
    
     <T> T getValue(final boolean p0);
    
     <T> T getPath();
    
    List<String> getPathList();
    
    Collection<PathRef> updateOperations();
}
