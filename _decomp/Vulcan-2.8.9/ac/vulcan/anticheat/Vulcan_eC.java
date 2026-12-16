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

class Vulcan_ec
{
    final Map Vulcan_A;
    final Map Vulcan_j;
    final List Vulcan_J;
    final List Vulcan_O;
    private static final long a;
    
    protected Vulcan_ec() {
        final long n = Vulcan_ec.a ^ 0x24B27404603DL;
        final boolean vulcan_Y = Vulcan_sQ.Vulcan_Y();
        final boolean b = vulcan_Y;
        boolean b3 = false;
        Label_0088: {
            Label_0079: {
                try {
                    this.Vulcan_A = new HashMap();
                    this.Vulcan_j = Collections.unmodifiableMap((Map<?, ?>)this.Vulcan_A);
                    this.Vulcan_J = new ArrayList(25);
                    this.Vulcan_O = Collections.unmodifiableList((List<?>)this.Vulcan_J);
                    if (AbstractCheck.Vulcan_K() == 0) {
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
        Vulcan_sQ.Vulcan_m(b3);
    }
    
    static {
        a = Vulcan_a.a(1798862005129815092L, 5336299593817767791L, null).a(269871548211637L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
