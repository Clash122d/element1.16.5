// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;

public final class ValueVarbinary extends ValueBytesBase
{
    public static final ValueVarbinary EMPTY;
    private TypeInfo type;
    
    private ValueVarbinary(final byte[] array) {
        super(array);
    }
    
    public static ValueVarbinary get(byte[] cloneByteArray) {
        if (cloneByteArray.length == 0) {
            return ValueVarbinary.EMPTY;
        }
        cloneByteArray = Utils.cloneByteArray(cloneByteArray);
        return getNoCopy(cloneByteArray);
    }
    
    public static ValueVarbinary getNoCopy(final byte[] array) {
        if (array.length == 0) {
            return ValueVarbinary.EMPTY;
        }
        final ValueVarbinary valueVarbinary = new ValueVarbinary(array);
        if (array.length > SysProperties.OBJECT_CACHE_MAX_PER_ELEMENT_SIZE) {
            return valueVarbinary;
        }
        return (ValueVarbinary)Value.cache(valueVarbinary);
    }
    
    @Override
    public TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            type = (this.type = new TypeInfo(6, this.value.length, 0, null));
        }
        return type;
    }
    
    @Override
    public int getValueType() {
        return 6;
    }
    
    @Override
    public String getString() {
        return new String(this.value, StandardCharsets.UTF_8);
    }
    
    static {
        EMPTY = new ValueVarbinary(Utils.EMPTY_BYTES);
    }
}
