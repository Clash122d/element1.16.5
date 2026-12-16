// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.World;

public enum rS
{
    ANY(-1, -1), 
    UNKNOWN(-1, -1), 
    DAY(1000, 6000), 
    NOON(6000, 13000), 
    NIGHT(13000, 18000), 
    MIDNIGHT(18000, 23999);
    
    final int start;
    final int end;
    
    private rS(final int start, final int end) {
        this.start = start;
        this.end = end;
    }
    
    public int py() {
        return this.start;
    }
    
    public int pz() {
        return this.end;
    }
    
    public static rS c(final long n) {
        for (final rS rs : values()) {
            if (n >= rs.py() && n < rs.pz()) {
                return rs;
            }
        }
        return rS.UNKNOWN;
    }
    
    public static rS m(final World world) {
        return c(world.getTime());
    }
    
    public rS en(String upperCase) {
        upperCase = upperCase.toUpperCase();
        try {
            return valueOf(upperCase);
        }
        catch (final Exception ex) {
            return rS.UNKNOWN;
        }
    }
    
    public static boolean a(final World world, final rS rs, final rS rs2) {
        return world.getTime() >= rs.py() && world.getTime() <= rs2.pz();
    }
}
