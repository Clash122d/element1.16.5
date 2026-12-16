// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.diff;

public interface CommandVisitor<T>
{
    void visitDeleteCommand(final T p0);
    
    void visitInsertCommand(final T p0);
    
    void visitKeepCommand(final T p0);
}
