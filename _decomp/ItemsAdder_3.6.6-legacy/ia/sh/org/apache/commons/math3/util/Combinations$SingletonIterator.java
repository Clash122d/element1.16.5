// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.NoSuchElementException;
import java.util.Iterator;

class Combinations$SingletonIterator implements Iterator<int[]>
{
    private final int[] singleton;
    private boolean more;
    
    Combinations$SingletonIterator(final int[] singleton) {
        this.more = true;
        this.singleton = singleton;
    }
    
    public boolean hasNext() {
        return this.more;
    }
    
    public int[] next() {
        if (this.more) {
            this.more = false;
            return this.singleton;
        }
        throw new NoSuchElementException();
    }
    
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
