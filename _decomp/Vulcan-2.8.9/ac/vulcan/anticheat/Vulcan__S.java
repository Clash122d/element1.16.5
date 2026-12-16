// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.util.Random;

public class Vulcan__s
{
    public static final Random Vulcan_a;
    
    public static int Vulcan_c(final Object[] array) {
        return Vulcan_b(new Object[] { Vulcan__s.Vulcan_a });
    }
    
    public static int Vulcan_b(final Object[] array) {
        return ((Random)array[0]).nextInt();
    }
    
    public static int Vulcan_r(final Object[] array) {
        return Vulcan_q(new Object[] { Vulcan__s.Vulcan_a, new Integer((int)array[0]) });
    }
    
    public static int Vulcan_q(final Object[] array) {
        return ((Random)array[0]).nextInt((int)array[1]);
    }
    
    public static long Vulcan_T(final Object[] array) {
        return Vulcan_M(new Object[] { Vulcan__s.Vulcan_a });
    }
    
    public static long Vulcan_M(final Object[] array) {
        return ((Random)array[0]).nextLong();
    }
    
    public static boolean Vulcan_c(final Object[] array) {
        return Vulcan_Z(new Object[] { Vulcan__s.Vulcan_a });
    }
    
    public static boolean Vulcan_Z(final Object[] array) {
        return ((Random)array[0]).nextBoolean();
    }
    
    public static float Vulcan_H(final Object[] array) {
        return Vulcan_T(new Object[] { Vulcan__s.Vulcan_a });
    }
    
    public static float Vulcan_T(final Object[] array) {
        return ((Random)array[0]).nextFloat();
    }
    
    public static double Vulcan_C(final Object[] array) {
        return Vulcan_k(new Object[] { Vulcan__s.Vulcan_a });
    }
    
    public static double Vulcan_k(final Object[] array) {
        return ((Random)array[0]).nextDouble();
    }
    
    static {
        Vulcan_a = new Vulcan_sP();
    }
}
