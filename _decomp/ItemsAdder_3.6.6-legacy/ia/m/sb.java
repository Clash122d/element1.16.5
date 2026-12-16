// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import it.unimi.dsi.fastutil.ints.IntArrays;
import java.util.Collection;
import java.util.ArrayList;

@Deprecated
public class sb extends ArrayList<Integer>
{
    public sb() {
    }
    
    public sb(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public sb(final Collection<Integer> c) {
        super(c);
    }
    
    @Override
    public int hashCode() {
        final int[] ak = this.ak(false);
        int n = 1;
        final int[] array = ak;
        for (int length = array.length, i = 0; i < length; ++i) {
            n = 31 * n + array[i];
        }
        return 31 * n + this.size();
    }
    
    public int[] ak(final boolean b) {
        final Integer[] array = this.toArray(new Integer[0]);
        final int[] array2 = new int[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = ((array[i] == null) ? 0 : array[i]);
        }
        if (b) {
            IntArrays.quickSort(array2);
        }
        return array2;
    }
}
