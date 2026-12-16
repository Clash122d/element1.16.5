// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

public abstract class AbstractUndoableCommand implements UndoableCommand
{
    protected String name;
    
    @Override
    public void execute() {
    }
    
    @Override
    public void undo() {
    }
    
    @Override
    public void redo() {
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    @Override
    public boolean shouldExecute() {
        return true;
    }
}
