// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.lang.reflect.Field;
import org.bukkit.entity.LivingEntity;

public abstract class iQ
{
    public static void a(final LivingEntity livingEntity, final Field field, final Field field2, final Object o, final Object o2) {
        iV.a(field, o, o2);
        iV.a(field2, o2, o);
    }
}
