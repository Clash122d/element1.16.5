// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

public interface UndoableCommand
{
    void execute();
    
    void undo();
    
    void redo();
    
    String getName();
    
    boolean shouldExecute();
}
