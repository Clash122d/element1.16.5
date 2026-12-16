// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;

public class lK
{
    static Constructor<lJ> HG;
    
    public static lJ a(final double d, final float f, final float f2) {
        if (lK.HG == null) {
            lK.HG = iR.a(lJ.class, false, Double.TYPE, Float.TYPE, Float.TYPE);
            if (lK.HG == null) {
                throw new RuntimeException("Failed to get constructor for the look controller.");
            }
        }
        try {
            return lK.HG.newInstance(d, f, f2);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
}
