// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class su<T>
{
    private static final sw<?> Vh;
    private final AtomicReference<sw<T>> Vi;
    
    public su() {
        this.Vi = new AtomicReference<sw<T>>((sw<T>)su.Vh);
    }
    
    public boolean add(final T t) {
        final sw newValue = new sw(null);
        newValue.Vk = (T)t;
        sw expectedValue;
        do {
            expectedValue = this.Vi.get();
            newValue.Vj = expectedValue;
            newValue.size = expectedValue.size + 1;
        } while (!this.Vi.compareAndSet(expectedValue, newValue));
        return true;
    }
    
    public int size() {
        return ((sw<Object>)this.Vi.get()).size;
    }
    
    public List<T> pQ() {
        final ArrayList list = new ArrayList(this.size() + 100);
        sw<Object> c;
        do {
            c = (sw<Object>)this.Vi.get();
        } while (!this.Vi.compareAndSet((sw<T>)c, (sw<T>)su.Vh));
        while (c != su.Vh) {
            list.add(c.Vk);
            c = c.Vj;
        }
        return list;
    }
    
    static {
        Vh = new sw<Object>(null);
    }
}
