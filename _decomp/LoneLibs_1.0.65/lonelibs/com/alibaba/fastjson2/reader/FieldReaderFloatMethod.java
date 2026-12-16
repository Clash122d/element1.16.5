// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.reader;

import lonelibs.com.alibaba.fastjson2.util.TypeUtils;
import lonelibs.com.alibaba.fastjson2.JSONException;
import lonelibs.com.alibaba.fastjson2.JSONReader;
import java.util.function.BiConsumer;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import lonelibs.com.alibaba.fastjson2.schema.JSONSchema;
import java.util.Locale;

final class FieldReaderFloatMethod<T> extends FieldReaderObject<T>
{
    FieldReaderFloatMethod(final String fieldName, final int ordinal, final long features, final String format, final Locale locale, final Float defaultValue, final JSONSchema schema, final Method setter) {
        super(fieldName, Float.class, Float.class, ordinal, features, format, locale, defaultValue, schema, setter, null, null);
    }
    
    @Override
    public void readFieldValue(final JSONReader jsonReader, final T object) {
        final Float fieldValue = jsonReader.readFloat();
        if (this.schema != null) {
            this.schema.assertValidate(fieldValue);
        }
        try {
            this.method.invoke(object, fieldValue);
        }
        catch (final Exception e) {
            throw new JSONException(jsonReader.info("set " + this.fieldName + " error"), e);
        }
    }
    
    @Override
    public void accept(final T object, final Object value) {
        final Float floatValue = TypeUtils.toFloat(value);
        if (this.schema != null) {
            this.schema.assertValidate(floatValue);
        }
        try {
            this.method.invoke(object, floatValue);
        }
        catch (final Exception e) {
            throw new JSONException("set " + this.fieldName + " error", e);
        }
    }
}
