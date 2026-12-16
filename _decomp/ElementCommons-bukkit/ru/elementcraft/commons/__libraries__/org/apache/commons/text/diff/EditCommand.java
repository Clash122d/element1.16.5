// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.diff;

public abstract class EditCommand<T>
{
    private final T object;
    
    protected EditCommand(final T object) {
        this.object = object;
    }
    
    public abstract void accept(final CommandVisitor<T> p0);
    
    protected T getObject() {
        return this.object;
    }
}
