// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Entity;

public final class oK
{
    private final oJ Ob;
    private static oK Oc;
    
    oK() {
        this.Ob = iR.a(oJ.class, true);
    }
    
    private static oK lp() {
        if (oK.Oc == null) {
            oK.Oc = new oK();
        }
        return oK.Oc;
    }
    
    public static void a(final Entity entity, final int n) {
        lp().Ob.a(entity, n);
    }
}
