// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJson;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.io.ByteArrayOutputStream;

public final class JsonConstructorUtils
{
    public static final int JSON_ABSENT_ON_NULL = 1;
    public static final int JSON_WITH_UNIQUE_KEYS = 2;
    
    private JsonConstructorUtils() {
    }
    
    public static void jsonObjectAppend(final ByteArrayOutputStream byteArrayOutputStream, final String s, final Value value) {
        if (byteArrayOutputStream.size() > 1) {
            byteArrayOutputStream.write(44);
        }
        JSONByteArrayTarget.encodeString(byteArrayOutputStream, s).write(58);
        final byte[] bytesNoCopy = value.convertTo(TypeInfo.TYPE_JSON).getBytesNoCopy();
        byteArrayOutputStream.write(bytesNoCopy, 0, bytesNoCopy.length);
    }
    
    public static Value jsonObjectFinish(final ByteArrayOutputStream byteArrayOutputStream, final int n) {
        byteArrayOutputStream.write(125);
        final byte[] byteArray = byteArrayOutputStream.toByteArray();
        if ((n & 0x2) != 0x0) {
            try {
                JSONBytesSource.parse(byteArray, (JSONTarget<Object>)new JSONValidationTargetWithUniqueKeys());
            }
            catch (final RuntimeException ex) {
                final String s = JSONBytesSource.parse(byteArray, (JSONTarget<String>)new JSONStringTarget());
                throw DbException.getInvalidValueException("JSON WITH UNIQUE KEYS", (s.length() < 128) ? byteArray : (s.substring(0, 128) + "..."));
            }
        }
        return ValueJson.getInternal(byteArray);
    }
    
    public static void jsonArrayAppend(final ByteArrayOutputStream byteArrayOutputStream, Value null, final int n) {
        if (null == ValueNull.INSTANCE) {
            if ((n & 0x1) != 0x0) {
                return;
            }
            null = ValueJson.NULL;
        }
        if (byteArrayOutputStream.size() > 1) {
            byteArrayOutputStream.write(44);
        }
        final byte[] bytesNoCopy = null.convertTo(TypeInfo.TYPE_JSON).getBytesNoCopy();
        byteArrayOutputStream.write(bytesNoCopy, 0, bytesNoCopy.length);
    }
}
