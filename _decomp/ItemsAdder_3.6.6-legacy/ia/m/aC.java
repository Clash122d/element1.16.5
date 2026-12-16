// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.entity.Player;

public class ac
{
    public Player fb;
    public ag renderer;
    public AtomicBoolean fc;
    
    public ac(final Player fb, final ag renderer) {
        this.fb = fb;
        this.renderer = renderer;
        this.fc = new AtomicBoolean();
    }
    
    public void c(final int n) {
        jd.jO().aM(this.fb);
        this.renderer.bn();
        if (this.renderer.gf.iW != null && !this.renderer.gf.iW.hT) {
            mW.c(this.fb, n);
        }
    }
    
    public void W() {
        jd.jO().aN(this.fb);
        if (this.fc.get()) {
            return;
        }
        this.fc.set(true);
        mW.be(this.fb);
    }
}
