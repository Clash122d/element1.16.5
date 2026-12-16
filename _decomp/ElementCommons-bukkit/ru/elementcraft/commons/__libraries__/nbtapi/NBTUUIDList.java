// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.UUIDUtil;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ClassWrapper;
import java.util.UUID;

public class NBTUUIDList extends NBTList<UUID>
{
    private final NBTContainer tmpContainer;
    
    protected NBTUUIDList(final NBTCompound owner, final String name, final NBTType type, final Object list) {
        super(owner, name, type, list);
        this.tmpContainer = new NBTContainer();
    }
    
    @Override
    protected Object asTag(final UUID object) {
        try {
            final Constructor<?> con = ClassWrapper.NMS_NBTTAGINTARRAY.getClazz().getDeclaredConstructor(int[].class);
            con.setAccessible(true);
            return con.newInstance(UUIDUtil.uuidToIntArray(object));
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            throw new NbtApiException("Error while wrapping the Object " + object + " to it's NMS object!", e);
        }
    }
    
    @Override
    public UUID get(final int index) {
        try {
            final Object obj = ReflectionMethod.LIST_GET.run(this.listObject, index);
            ReflectionMethod.COMPOUND_SET.run(this.tmpContainer.getCompound(), "tmp", obj);
            final int[] val = this.tmpContainer.getIntArray("tmp");
            this.tmpContainer.removeKey("tmp");
            return UUIDUtil.uuidFromIntArray(val);
        }
        catch (final NumberFormatException nf) {
            return null;
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
}
