// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.debug;

public interface DebuggableScript
{
    boolean isTopLevel();
    
    boolean isFunction();
    
    String getFunctionName();
    
    int getParamCount();
    
    int getParamAndVarCount();
    
    String getParamOrVarName(final int p0);
    
    String getSourceName();
    
    boolean isGeneratedScript();
    
    int[] getLineNumbers();
    
    int getFunctionCount();
    
    DebuggableScript getFunction(final int p0);
    
    DebuggableScript getParent();
}
