// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.lang.reflect.InvocationTargetException;

public class C
{
    String R;
    String S;
    
    public C() {
        this.R = null;
        this.S = null;
    }
    
    public static Object a(final Class clazz) {
        return clazz.getCanonicalName();
    }
    
    public double g() {
        this.R = new D(this).toString();
        this.S = new E(this).toString();
        try {
            return (double)Class.forName(this.R).getDeclaredMethod(this.S, (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        }
        catch (final ClassNotFoundException | NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {
            return 0.800000011920929;
        }
    }
}
