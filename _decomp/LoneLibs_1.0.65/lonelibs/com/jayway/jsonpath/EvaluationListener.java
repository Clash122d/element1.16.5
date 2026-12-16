// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath;

public interface EvaluationListener
{
    EvaluationContinuation resultFound(final FoundResult p0);
    
    public enum EvaluationContinuation
    {
        CONTINUE, 
        ABORT;
    }
    
    public interface FoundResult
    {
        int index();
        
        String path();
        
        Object result();
    }
}
