// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Iterator;
import java.util.Collection;
import java.util.Set;

public abstract class AbstractBooleanSet extends AbstractBooleanCollection implements Cloneable, BooleanSet
{
    protected AbstractBooleanSet() {
    }
    
    @Override
    public abstract BooleanIterator iterator();
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Set)) {
            return false;
        }
        final Set<?> s = (Set<?>)o;
        if (s.size() != this.size()) {
            return false;
        }
        if (s instanceof BooleanSet) {
            return this.containsAll((BooleanCollection)s);
        }
        return this.containsAll(s);
    }
    
    @Override
    public int hashCode() {
        int h = 0;
        int n = this.size();
        final BooleanIterator i = this.iterator();
        while (n-- != 0) {
            final boolean k = i.nextBoolean();
            h += (k ? 1231 : 1237);
        }
        return h;
    }
    
    @Override
    public boolean remove(final boolean k) {
        return super.rem(k);
    }
    
    @Deprecated
    @Override
    public boolean rem(final boolean k) {
        return this.remove(k);
    }
}
