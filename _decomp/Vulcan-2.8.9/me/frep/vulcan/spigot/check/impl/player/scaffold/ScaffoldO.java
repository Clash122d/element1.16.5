// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'O', complexType = "Expand", description = "Invalid block face.", experimental = true)
public class ScaffoldO extends AbstractCheck
{
    private static boolean Vulcan_j;
    
    public ScaffoldO(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        if (((Vulcan_QF)array[1]).Vulcan_x(new Object[] { (long)array[0] ^ 0x6E241BA2B323L })) {}
    }
    
    public static void Vulcan_i(final boolean vulcan_j) {
        ScaffoldO.Vulcan_j = vulcan_j;
    }
    
    public static boolean Vulcan_W() {
        return ScaffoldO.Vulcan_j;
    }
    
    public static boolean Vulcan_p() {
        final boolean vulcan_W = Vulcan_W();
        try {
            if (!vulcan_W) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (!Vulcan_p()) {
            Vulcan_i(true);
        }
    }
}
