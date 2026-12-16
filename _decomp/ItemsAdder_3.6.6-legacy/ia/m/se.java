// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Collection;

@Deprecated
public class se extends sb
{
    public se() {
    }
    
    public se(final int n) {
        super(n);
    }
    
    public se(final Collection<Integer> collection) {
        super(collection);
    }
    
    @Override
    public int hashCode() {
        final int[] ak = this.ak(true);
        int n = 1;
        final int[] array = ak;
        for (int length = array.length, i = 0; i < length; ++i) {
            n = 31 * n + array[i];
        }
        return 31 * n + this.size();
    }
}
