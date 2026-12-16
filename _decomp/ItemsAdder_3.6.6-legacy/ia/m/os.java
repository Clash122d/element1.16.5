// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.lang.reflect.Field;
import org.bukkit.craftbukkit.v1_20_R3.entity.CraftSlime;
import net.minecraft.network.syncher.DataWatcherObject;
import net.minecraft.world.entity.monster.EntitySlime;
import org.bukkit.entity.Entity;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = oJ.class, version = Version.v1_20_4)
public class oS implements oJ
{
    static Object Od;
    
    @Override
    public void a(final Entity entity, final int i) {
        if (oS.Od == null) {
            try {
                final Field b = iV.b(EntitySlime.class, DataWatcherObject.class);
                if (b == null) {
                    throw new NullPointerException();
                }
                oS.Od = iV.a(b, null);
            }
            catch (final Exception ex) {
                ru.dU("Error getting SIZE field of Slime entity.");
                ex.printStackTrace();
                return;
            }
        }
        ((CraftSlime)entity).getHandle().an().b((DataWatcherObject)oS.Od, (Object)i);
    }
    
    static {
        oS.Od = null;
    }
}
