// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ClassWrapper;

public class NBTIntArrayList extends NBTList<int[]>
{
    private final NBTContainer tmpContainer;
    
    protected NBTIntArrayList(final NBTCompound owner, final String name, final NBTType type, final Object list) {
        super(owner, name, type, list);
        this.tmpContainer = new NBTContainer();
    }
    
    @Override
    protected Object asTag(final int[] object) {
        try {
            final Constructor<?> con = ClassWrapper.NMS_NBTTAGINTARRAY.getClazz().getDeclaredConstructor(int[].class);
            con.setAccessible(true);
            return con.newInstance(object);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            throw new NbtApiException("Error while wrapping the Object " + object + " to it's NMS object!", e);
        }
    }
    
    @Override
    public int[] get(final int index) {
        try {
            final Object obj = ReflectionMethod.LIST_GET.run(this.listObject, index);
            ReflectionMethod.COMPOUND_SET.run(this.tmpContainer.getCompound(), "tmp", obj);
            final int[] val = this.tmpContainer.getIntArray("tmp");
            this.tmpContainer.removeKey("tmp");
            return val;
        }
        catch (final NumberFormatException nf) {
            return null;
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
}
