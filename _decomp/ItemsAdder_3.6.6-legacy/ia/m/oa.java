// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import java.util.List;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.Location;
import com.comphenix.protocol.events.PacketContainer;
import java.lang.reflect.Constructor;

public abstract class oA
{
    public static final double NO = 0.35;
    static Constructor<oA> HG;
    private static boolean NP;
    protected PacketContainer NQ;
    protected rO NR;
    
    public static oA H(final Location location) {
        if (oA.NP) {
            return null;
        }
        if (oA.HG == null) {
            if (!iY.Gd) {
                return null;
            }
            oA.HG = iR.a(oA.class, true, Location.class);
            if (oA.HG == null) {
                oA.NP = true;
                ru.dU("Failed to get shadow constructor.");
                return null;
            }
        }
        try {
            return oA.HG.newInstance(location);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            oA.NP = true;
            ru.a("Error getting shadow constructor", (Throwable)ex);
            return null;
        }
    }
    
    public abstract void m(final List<ah> p0);
    
    public abstract void n(final List<ah> p0);
    
    public abstract void a(final double p0, final double p1, final double p2, final List<ah> p3);
    
    public void a(final Player player, final PacketContainer packetContainer) {
        ms.a(player, packetContainer, false);
    }
    
    static {
        oA.NP = false;
    }
}
