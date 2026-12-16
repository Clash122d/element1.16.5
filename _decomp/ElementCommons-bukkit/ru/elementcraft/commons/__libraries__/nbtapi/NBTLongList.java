// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ClassWrapper;

public class NBTLongList extends NBTList<Long>
{
    protected NBTLongList(final NBTCompound owner, final String name, final NBTType type, final Object list) {
        super(owner, name, type, list);
    }
    
    @Override
    protected Object asTag(final Long object) {
        try {
            final Constructor<?> con = ClassWrapper.NMS_NBTTAGLONG.getClazz().getDeclaredConstructor(Long.TYPE);
            con.setAccessible(true);
            return con.newInstance(object);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            throw new NbtApiException("Error while wrapping the Object " + object + " to it's NMS object!", e);
        }
    }
    
    @Override
    public Long get(final int index) {
        try {
            final Object obj = ReflectionMethod.LIST_GET.run(this.listObject, index);
            return Long.valueOf(obj.toString().replace("L", ""));
        }
        catch (final NumberFormatException nf) {
            return 0L;
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
}
