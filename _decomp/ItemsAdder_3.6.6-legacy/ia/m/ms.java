// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.BlockFace;
import java.util.HashMap;

public final class mS
{
    private static final HashMap<BlockFace, Object> LX;
    
    public static <T extends Enum> T a(final Class<? extends Enum> clazz, final BlockFace key) {
        if (clazz == null) {
            return null;
        }
        if (mS.LX.size() == 0) {
            for (final Enum value : (Enum[])clazz.getEnumConstants()) {
                if (value != null) {
                    mS.LX.put(BlockFace.valueOf(value.toString().toUpperCase()), value);
                }
            }
        }
        return (T)mS.LX.get(key);
    }
    
    static {
        LX = new HashMap<BlockFace, Object>();
    }
}
