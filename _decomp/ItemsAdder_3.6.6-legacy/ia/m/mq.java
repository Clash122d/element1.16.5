// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Particle;
import java.util.HashMap;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = mF.class, version = Version.v1_20_R2)
public class mQ implements mF
{
    static final HashMap<String, Particle> LV;
    
    @Override
    public Particle bW(String key) {
        if (!key.contains(":") && !key.startsWith("minecraft:")) {
            key = "minecraft:" + key;
        }
        return mQ.LV.get(key);
    }
    
    static {
        LV = new HashMap<String, Particle>();
        for (final mH mh : mH.values()) {
            mQ.LV.put(mh.minecraftKey, mh.bukkit);
        }
    }
}
