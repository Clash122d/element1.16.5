// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.EntityType;

public class fD extends fE
{
    final EntityType xp;
    final List<fA> xq;
    final List<fC> xr;
    final boolean xs;
    
    public fD(final EntityType xp, final boolean xs) {
        this.xp = xp;
        this.xs = xs;
        this.xq = new ArrayList<fA>();
        this.xr = new ArrayList<fC>();
    }
    
    public EntityType getType() {
        return this.xp;
    }
    
    public boolean hX() {
        return this.xs;
    }
    
    public boolean hY() {
        return this.xq.size() > 0;
    }
    
    public List<fA> hZ() {
        return this.xq;
    }
    
    @Override
    public void a(final fF ff) {
        this.xq.add(ff);
        super.a(ff);
    }
    
    public void a(final fC fc) {
        this.xq.add(fc);
        this.xr.add(fc);
    }
    
    public List<fC> ia() {
        return this.xr;
    }
    
    public boolean ib() {
        return this.xr.size() > 0;
    }
    
    @Deprecated
    public Optional<fC> bo(final String anObject) {
        if (!this.ib()) {
            return Optional.empty();
        }
        for (final fC value : this.xr) {
            if (value.hG.equals(anObject)) {
                return Optional.of(value);
            }
        }
        return Optional.empty();
    }
}
