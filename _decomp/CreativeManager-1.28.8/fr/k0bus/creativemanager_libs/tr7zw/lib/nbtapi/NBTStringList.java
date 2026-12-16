// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ClassWrapper;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ReflectionMethod;

public class NBTStringList extends NBTList<String>
{
    protected NBTStringList(final NBTCompound owner, final String name, final NBTType type, final Object list) {
        super(owner, name, type, list);
    }
    
    @Override
    public String get(final int index) {
        try {
            return (String)ReflectionMethod.LIST_GET_STRING.run(this.listObject, index);
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
    
    @Override
    protected Object asTag(final String object) {
        try {
            final Constructor<?> con = ClassWrapper.NMS_NBTTAGSTRING.getClazz().getDeclaredConstructor(String.class);
            con.setAccessible(true);
            return con.newInstance(object);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            throw new NbtApiException("Error while wrapping the Object " + object + " to it's NMS object!", e);
        }
    }
}
