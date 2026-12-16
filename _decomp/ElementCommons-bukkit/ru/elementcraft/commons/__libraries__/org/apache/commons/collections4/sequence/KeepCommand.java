// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.sequence;

public class KeepCommand<T> extends EditCommand<T>
{
    public KeepCommand(final T object) {
        super(object);
    }
    
    @Override
    public void accept(final CommandVisitor<T> visitor) {
        visitor.visitKeepCommand(this.getObject());
    }
}
