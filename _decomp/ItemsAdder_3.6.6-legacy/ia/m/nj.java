// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;

public class nJ
{
    public Player fb;
    public long MQ;
    public long MR;
    public long MS;
    public int MT;
    
    public nJ(final Player fb) {
        this.MQ = System.currentTimeMillis();
        this.MR = System.currentTimeMillis();
        this.MS = -1L;
        this.MT = 0;
        this.fb = fb;
    }
    
    public boolean lg() {
        return System.currentTimeMillis() - this.MQ < 70L;
    }
    
    public void lh() {
        if (this.MS == -1L || System.currentTimeMillis() - this.MS >= 350L) {
            ru.dU("Warning! " + this.fb.getName() + " " + this.fb.getUniqueId() + " is spamming recipe click packets!");
            this.MS = System.currentTimeMillis();
        }
    }
    
    public void li() {
        this.MQ = System.currentTimeMillis();
        ++this.MT;
    }
    
    public boolean lj() {
        if (System.currentTimeMillis() - this.MR >= 1000L) {
            try {
                return this.MT > 10;
            }
            finally {
                this.MT = 0;
                this.MR = System.currentTimeMillis();
            }
        }
        return false;
    }
}
