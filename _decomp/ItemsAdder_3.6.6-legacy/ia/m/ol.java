// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.network.syncher.DataWatcherObject;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftSlime;
import org.apache.commons.lang.reflect.FieldUtils;
import net.minecraft.world.entity.monster.EntitySlime;
import org.bukkit.entity.Entity;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = oJ.class, version = Version.v1_17_R1)
public class oL implements oJ
{
    static Object Od;
    
    @Override
    public void a(final Entity entity, final int i) {
        if (oL.Od == null) {
            try {
                oL.Od = FieldUtils.readStaticField((Class)EntitySlime.class, "bU", true);
            }
            catch (final IllegalAccessException ex) {
                ru.dU("Error getting SIZE field of Slime entity.");
                ex.printStackTrace();
                return;
            }
        }
        ((CraftSlime)entity).getHandle().getDataWatcher().set((DataWatcherObject)oL.Od, (Object)i);
    }
    
    static {
        oL.Od = null;
    }
}
