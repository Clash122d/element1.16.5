// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.command.sender;

public abstract class AbstractCommandSender<S> implements CommandSender
{
    protected final S delegate;
    
    public AbstractCommandSender(final S delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AbstractCommandSender<?> that = (AbstractCommandSender<?>)o;
        return this.delegate.equals(that.delegate);
    }
    
    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }
}
