// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;

public final class ValueBinary extends ValueBytesBase
{
    private TypeInfo type;
    
    private ValueBinary(final byte[] array) {
        super(array);
    }
    
    public static ValueBinary get(final byte[] array) {
        return getNoCopy(Utils.cloneByteArray(array));
    }
    
    public static ValueBinary getNoCopy(final byte[] array) {
        final ValueBinary valueBinary = new ValueBinary(array);
        if (array.length > SysProperties.OBJECT_CACHE_MAX_PER_ELEMENT_SIZE) {
            return valueBinary;
        }
        return (ValueBinary)Value.cache(valueBinary);
    }
    
    @Override
    public TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            type = (this.type = new TypeInfo(5, this.value.length, 0, null));
        }
        return type;
    }
    
    @Override
    public int getValueType() {
        return 5;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            final int length = this.value.length;
            return super.getSQL(sb.append("CAST("), n).append(" AS BINARY(").append((length > 0) ? length : true).append("))");
        }
        return super.getSQL(sb, n);
    }
    
    @Override
    public String getString() {
        return new String(this.value, StandardCharsets.UTF_8);
    }
}
