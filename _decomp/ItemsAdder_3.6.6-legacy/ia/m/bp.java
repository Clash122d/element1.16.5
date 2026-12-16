// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import javax.annotation.Nullable;
import org.bukkit.entity.EntityType;

public class bP extends bS
{
    public static final String nD = "spawn_egg";
    public EntityType gX;
    public eL nE;
    private bL nF;
    
    public bP(final eL el, final EntityType gx) {
        super(el);
        this.gX = gx;
    }
    
    public bP(final eL el, final eL ne) {
        super(el);
        this.nE = ne;
    }
    
    @Nullable
    public bL ez() {
        if (this.nF != null) {
            return this.nF;
        }
        if (!this.nE.uu.aJ("mob")) {
            return null;
        }
        return (bL)this.nE.uu.aK("mob");
    }
    
    public boolean eA() {
        return this.nE != null;
    }
}
