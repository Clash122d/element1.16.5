// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.World;
import java.lang.ref.WeakReference;

public abstract class gB<T> implements gC
{
    public final WeakReference<World> zt;
    public final List<T> zu;
    boolean zm;
    
    public gB(final World referent) {
        this.zu = new ArrayList<T>();
        this.zm = true;
        this.zt = new WeakReference<World>(referent);
    }
    
    public boolean iQ() {
        return this.zm;
    }
    
    public void P(final boolean zm) {
        this.zm = zm;
    }
    
    public static <T extends gC> void b(final ArrayList<T> list) {
        if (list != null) {
            final Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                ((gC)iterator.next()).unregister();
            }
            list.clear();
        }
    }
    
    @Override
    public void unregister() {
        this.P(false);
    }
}
