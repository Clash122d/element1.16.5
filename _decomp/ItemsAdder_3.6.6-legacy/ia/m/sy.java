// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.concurrent.atomic.AtomicInteger;

public class sy
{
    private final AtomicInteger Vp;
    
    public sy() {
        this.Vp = new AtomicInteger();
    }
    
    public boolean pS() {
        final int andDecrement = this.Vp.getAndDecrement();
        if (andDecrement == sz.RUNNING_GOT_TASKS.ordinal()) {
            return true;
        }
        if (andDecrement == sz.RUNNING_NO_TASKS.ordinal()) {
            return false;
        }
        throw new AssertionError();
    }
    
    public boolean pT() {
        return this.Vp.get() != sz.RUNNING_GOT_TASKS.ordinal() && this.Vp.getAndSet(sz.RUNNING_GOT_TASKS.ordinal()) == sz.WAITING.ordinal();
    }
}
