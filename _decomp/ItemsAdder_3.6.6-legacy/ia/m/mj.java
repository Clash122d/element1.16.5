// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.lang.reflect.Field;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import org.bukkit.craftbukkit.v1_16_R3.CraftParticle;
import org.bukkit.Particle;
import java.util.HashMap;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = mF.class, version = Version.v1_16_R3)
public class mJ implements mF
{
    static HashMap<String, Particle> LU;
    
    @Override
    public Particle bW(String replace) {
        replace = replace.replace("minecraft:", "");
        final Particle particle = rg.b(replace, Particle.class, null);
        if (particle != null) {
            return particle;
        }
        return mJ.LU.get(replace);
    }
    
    static {
        mJ.LU = new HashMap<String, Particle>();
        final Field b = iV.b(CraftParticle.class, MinecraftKey.class);
        if (b != null) {
            for (final CraftParticle craftParticle : CraftParticle.values()) {
                mJ.LU.put(((MinecraftKey)iV.a(b, craftParticle)).getKey(), Particle.valueOf(craftParticle.name()));
            }
        }
        else {
            ru.dU("Failed to initialize Particles implementation for " + MinecraftVersion.getVersion().name());
        }
    }
}
