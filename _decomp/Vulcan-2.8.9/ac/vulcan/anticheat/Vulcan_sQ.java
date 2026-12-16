// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.NoSuchElementException;
import java.util.Calendar;
import java.util.Iterator;

class Vulcan_sq implements Iterator
{
    private final Calendar Vulcan_l;
    private final Calendar Vulcan_M;
    private static final long a;
    
    Vulcan_sq(final Calendar vulcan_M, final Calendar vulcan_l) {
        this.Vulcan_l = vulcan_l;
        (this.Vulcan_M = vulcan_M).add(5, -1);
    }
    
    public boolean hasNext() {
        return this.Vulcan_M.before(this.Vulcan_l);
    }
    
    public Object next() {
        final long n = Vulcan_sq.a ^ 0x7791BE0C153EL;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        Label_0037: {
            Calendar calendar;
            try {
                final Object o;
                calendar = (Calendar)(o = this.Vulcan_M);
                if (!vulcan_p) {
                    return o;
                }
                final Vulcan_sq vulcan_sq = this;
                final Calendar calendar2 = vulcan_sq.Vulcan_l;
                final boolean b = calendar.equals(calendar2);
                if (b) {
                    break Label_0037;
                }
                break Label_0037;
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final Vulcan_sq vulcan_sq = this;
                final Calendar calendar2 = vulcan_sq.Vulcan_l;
                final boolean b = calendar.equals(calendar2);
                if (b) {
                    throw new NoSuchElementException();
                }
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_M.add(5, 1);
        return this.Vulcan_M.clone();
    }
    
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
    static {
        a = Vulcan_a.a(-7233792087282085061L, -3248589134438838017L, null).a(248822028180936L);
    }
    
    private static NoSuchElementException a(final NoSuchElementException ex) {
        return ex;
    }
}
