// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.flags;

import com.sk89q.worldguard.protection.flags.BooleanFlag;

public class OldPVPNoShieldBlockFlag extends BooleanFlag
{
    private static OldPVPNoShieldBlockFlag instance;
    
    public OldPVPNoShieldBlockFlag() {
        super("oldpvp-noshieldblock");
    }
    
    public static OldPVPNoShieldBlockFlag getInstance() {
        return OldPVPNoShieldBlockFlag.instance;
    }
    
    public static void assignInstance() {
        OldPVPNoShieldBlockFlag.instance = new OldPVPNoShieldBlockFlag();
    }
}
