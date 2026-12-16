// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Particle;

public final class mG
{
    private final mF LR;
    private static mG LS;
    public static final Particle LT;
    
    mG() {
        this.LR = iR.l(mF.class);
    }
    
    private static mG kI() {
        if (mG.LS == null) {
            mG.LS = new mG();
        }
        return mG.LS;
    }
    
    public static mF kJ() {
        return kI().LR;
    }
    
    static {
        LT = kJ().bW("minecraft:poof");
    }
}
