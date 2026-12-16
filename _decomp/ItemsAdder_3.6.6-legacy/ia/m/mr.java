// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Particle;
import java.util.HashMap;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = mF.class, version = Version.v1_20_4)
public class mR implements mF
{
    static final HashMap<String, Particle> LW;
    
    @Override
    public Particle bW(String key) {
        if (!key.contains(":") && !key.startsWith("minecraft:")) {
            key = "minecraft:" + key;
        }
        return mR.LW.get(key);
    }
    
    static {
        LW = new HashMap<String, Particle>();
        for (final mH mh : mH.values()) {
            mR.LW.put(mh.minecraftKey, mh.bukkit);
        }
    }
}
