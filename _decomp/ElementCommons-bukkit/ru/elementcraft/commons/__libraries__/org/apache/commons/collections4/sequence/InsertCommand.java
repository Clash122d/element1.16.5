// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.sequence;

public class InsertCommand<T> extends EditCommand<T>
{
    public InsertCommand(final T object) {
        super(object);
    }
    
    @Override
    public void accept(final CommandVisitor<T> visitor) {
        visitor.visitInsertCommand(this.getObject());
    }
}
