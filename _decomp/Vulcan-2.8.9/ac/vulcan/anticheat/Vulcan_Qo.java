// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Arrays;

final class Vulcan_Qo extends Vulcan_QN
{
    private final char[] Vulcan_u;
    
    Vulcan_Qo(final char[] array) {
        Arrays.sort(this.Vulcan_u = array.clone());
    }
    
    public int Vulcan_K(final Object[] array) {
        ((Long)array[0]).longValue();
        final char[] array2 = (char[])array[1];
        final int intValue = (int)array[2];
        ((Integer)array[3]).intValue();
        ((Integer)array[4]).intValue();
        final int vulcan_U = Vulcan__R.Vulcan_U();
        int binarySearch = 0;
        Label_0087: {
            try {
                binarySearch = Arrays.binarySearch(this.Vulcan_u, array2[intValue]);
                if (vulcan_U != 0) {
                    return binarySearch;
                }
                if (binarySearch < 0) {
                    break Label_0087;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return binarySearch;
        }
        return binarySearch;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
