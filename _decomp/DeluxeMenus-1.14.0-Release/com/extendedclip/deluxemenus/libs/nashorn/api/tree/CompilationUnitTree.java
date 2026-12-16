// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.List;

public interface CompilationUnitTree extends Tree
{
    List<? extends Tree> getSourceElements();
    
    String getSourceName();
    
    boolean isStrict();
    
    LineMap getLineMap();
    
    ModuleTree getModule();
}
