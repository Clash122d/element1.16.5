// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.writer;

import java.lang.reflect.InvocationTargetException;
import lonelibs.com.alibaba.fastjson2.JSONException;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

final class FieldWriterInt32Method<T> extends FieldWriterInt32<T>
{
    FieldWriterInt32Method(final String fieldName, final int ordinal, final long features, final String format, final String label, final Field field, final Method method, final Class fieldClass) {
        super(fieldName, ordinal, features, format, label, fieldClass, fieldClass, field, method);
    }
    
    @Override
    public Object getFieldValue(final T object) {
        try {
            return this.method.invoke(object, new Object[0]);
        }
        catch (final IllegalArgumentException | IllegalAccessException | InvocationTargetException e) {
            throw new JSONException("invoke getter method error, " + this.fieldName, e);
        }
    }
}
