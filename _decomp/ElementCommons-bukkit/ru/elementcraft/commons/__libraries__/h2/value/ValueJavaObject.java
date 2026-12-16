// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;

public final class ValueJavaObject extends ValueBytesBase
{
    private static final ValueJavaObject EMPTY;
    
    private ValueJavaObject(final byte[] array) {
        super(array);
    }
    
    public static ValueJavaObject getNoCopy(final byte[] array) {
        final int length = array.length;
        if (length == 0) {
            return ValueJavaObject.EMPTY;
        }
        final ValueJavaObject valueJavaObject = new ValueJavaObject(array);
        if (length > SysProperties.OBJECT_CACHE_MAX_PER_ELEMENT_SIZE) {
            return valueJavaObject;
        }
        return (ValueJavaObject)Value.cache(valueJavaObject);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_JAVA_OBJECT;
    }
    
    @Override
    public int getValueType() {
        return 35;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            return super.getSQL(sb.append("CAST("), 0).append(" AS JAVA_OBJECT)");
        }
        return super.getSQL(sb, 0);
    }
    
    @Override
    public String getString() {
        throw DbException.get(22018, "JAVA_OBJECT to CHARACTER VARYING");
    }
    
    static {
        EMPTY = new ValueJavaObject(Utils.EMPTY_BYTES);
    }
}
