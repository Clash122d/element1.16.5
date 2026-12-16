// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.versionlookup.viaversion;

import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Player;
import java.lang.reflect.Method;

public class ViaVersionAccessorImplLegacy implements ViaVersionAccessor
{
    private static Class viaClass;
    private static Method apiAccessor;
    private static Method getPlayerVersionMethod;
    
    @Override
    public int Vulcan_n(final Object[] array) {
        final Player player = (Player)array[0];
        ((Long)array[1]).longValue();
        final String vulcan_g = ViaVersionLookupUtils.Vulcan_g();
        Label_0102: {
            try {
                final Object obj;
                final Class clazz = (Class)(obj = ViaVersionAccessorImplLegacy.viaClass);
                if (vulcan_g == null) {
                    break Label_0102;
                }
                if (clazz != null) {
                    break Label_0102;
                }
            }
            catch (final ClassNotFoundException ex) {
                throw a(ex);
            }
            try {
                ViaVersionAccessorImplLegacy.viaClass = Class.forName("us.myles.ViaVersion.api.Via");
                final Class<?> forName = Class.forName("us.myles.ViaVersion.api.ViaAPI");
                ViaVersionAccessorImplLegacy.apiAccessor = ViaVersionAccessorImplLegacy.viaClass.getMethod("getAPI", (Class[])new Class[0]);
                ViaVersionAccessorImplLegacy.getPlayerVersionMethod = forName.getMethod("getPlayerVersion", Object.class);
            }
            catch (final ClassNotFoundException | NoSuchMethodException ex2) {
                ((Throwable)ex2).printStackTrace();
            }
            try {
                final Object obj = ViaVersionAccessorImplLegacy.apiAccessor.invoke(null, new Object[0]);
                return (int)ViaVersionAccessorImplLegacy.getPlayerVersionMethod.invoke(obj, player);
            }
            catch (final IllegalAccessException | InvocationTargetException ex3) {
                ((Throwable)ex3).printStackTrace();
                return -1;
            }
        }
    }
    
    private static ClassNotFoundException a(final ClassNotFoundException ex) {
        return ex;
    }
}
