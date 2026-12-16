// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Vulcan_sp
{
    final Map Vulcan_D;
    final Map Vulcan_H;
    final List Vulcan_W;
    final List Vulcan_z;
    private static final long a;
    
    protected Vulcan_sp() {
        final long n = Vulcan_sp.a ^ 0x2AE557AD3FEBL;
        final boolean vulcan_u = Vulcan_c.Vulcan_u();
        final boolean b = vulcan_u;
        boolean b3 = false;
        Label_0088: {
            Label_0079: {
                try {
                    this.Vulcan_D = new HashMap();
                    this.Vulcan_H = Collections.unmodifiableMap((Map<?, ?>)this.Vulcan_D);
                    this.Vulcan_W = new ArrayList(25);
                    this.Vulcan_z = Collections.unmodifiableList((List<?>)this.Vulcan_W);
                    if (AbstractCheck.Vulcan_U() != 0) {
                        return;
                    }
                    final boolean b2 = b;
                    if (b2) {
                        break Label_0079;
                    }
                    break Label_0079;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b2 = b;
                    if (b2) {
                        b3 = false;
                        break Label_0088;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b3 = true;
        }
        Vulcan_c.Vulcan_K(b3);
    }
    
    static {
        a = Vulcan_a.a(-980827494453004193L, -5595375784617896275L, null).a(1238483976137L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
