// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.World;
import org.bukkit.generator.BlockPopulator;

public abstract class gx<T> extends BlockPopulator implements gC
{
    public final World zk;
    public final List<T> zl;
    boolean zm;
    final int zn;
    final int zo;
    
    public gx(final World zk) {
        this.zl = new ArrayList<T>();
        this.zm = true;
        this.zk = zk;
        this.zo = zk.getMaxHeight() - 1;
        this.zn = jQ.f(zk);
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
    
    public void unregister() {
        this.P(false);
        this.zk.getPopulators().remove(this);
    }
}
