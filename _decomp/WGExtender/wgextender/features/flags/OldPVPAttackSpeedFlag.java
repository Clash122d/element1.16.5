// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.flags;

import com.sk89q.worldguard.protection.flags.BooleanFlag;

public class OldPVPAttackSpeedFlag extends BooleanFlag
{
    private static OldPVPAttackSpeedFlag instance;
    
    public OldPVPAttackSpeedFlag() {
        super("oldpvp-attackspeed");
    }
    
    public static OldPVPAttackSpeedFlag getInstance() {
        return OldPVPAttackSpeedFlag.instance;
    }
    
    public static void assignInstance() {
        OldPVPAttackSpeedFlag.instance = new OldPVPAttackSpeedFlag();
    }
}
