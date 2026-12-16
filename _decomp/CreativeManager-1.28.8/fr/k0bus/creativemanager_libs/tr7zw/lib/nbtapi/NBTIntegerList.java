// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ReflectionMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ClassWrapper;

public class NBTIntegerList extends NBTList<Integer>
{
    protected NBTIntegerList(final NBTCompound owner, final String name, final NBTType type, final Object list) {
        super(owner, name, type, list);
    }
    
    @Override
    protected Object asTag(final Integer object) {
        try {
            final Constructor<?> con = ClassWrapper.NMS_NBTTAGINT.getClazz().getDeclaredConstructor(Integer.TYPE);
            con.setAccessible(true);
            return con.newInstance(object);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            throw new NbtApiException("Error while wrapping the Object " + object + " to it's NMS object!", e);
        }
    }
    
    @Override
    public Integer get(final int index) {
        try {
            final Object obj = ReflectionMethod.LIST_GET.run(this.listObject, index);
            return Integer.valueOf(obj.toString());
        }
        catch (final NumberFormatException nf) {
            return 0;
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
}
