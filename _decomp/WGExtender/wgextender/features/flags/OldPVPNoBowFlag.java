// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.flags;

import com.sk89q.worldguard.protection.flags.BooleanFlag;

public class OldPVPNoBowFlag extends BooleanFlag
{
    private static OldPVPNoBowFlag instance;
    
    public OldPVPNoBowFlag() {
        super("oldpvp-nobow");
    }
    
    public static OldPVPNoBowFlag getInstance() {
        return OldPVPNoBowFlag.instance;
    }
    
    public static void assignInstance() {
        OldPVPNoBowFlag.instance = new OldPVPNoBowFlag();
    }
}
