// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems;

import com.sk89q.worldguard.protection.flags.StateFlag;

public class TrapTeleportDenyFlag extends StateFlag
{
    private static TrapTeleportDenyFlag flag;
    
    public TrapTeleportDenyFlag(final String name, final boolean def) {
        super(name, def);
    }
    
    public static TrapTeleportDenyFlag getInstance() {
        if (TrapTeleportDenyFlag.flag == null) {
            TrapTeleportDenyFlag.flag = new TrapTeleportDenyFlag("trap-teleport-deny", false);
        }
        return TrapTeleportDenyFlag.flag;
    }
}
