// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Collection;
import java.util.Set;

public abstract class AbstractDoubleSet extends AbstractDoubleCollection implements Cloneable, DoubleSet
{
    protected AbstractDoubleSet() {
    }
    
    @Override
    public abstract DoubleIterator iterator();
    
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
        if (s instanceof DoubleSet) {
            return this.containsAll((DoubleCollection)s);
        }
        return this.containsAll(s);
    }
    
    @Override
    public int hashCode() {
        int h = 0;
        int n = this.size();
        final DoubleIterator i = this.iterator();
        while (n-- != 0) {
            final double k = i.nextDouble();
            h += HashCommon.double2int(k);
        }
        return h;
    }
    
    @Override
    public boolean remove(final double k) {
        return super.rem(k);
    }
    
    @Deprecated
    @Override
    public boolean rem(final double k) {
        return this.remove(k);
    }
}
