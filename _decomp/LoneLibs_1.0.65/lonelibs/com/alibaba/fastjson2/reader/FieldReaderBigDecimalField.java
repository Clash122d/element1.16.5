// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.reader;

import lonelibs.com.alibaba.fastjson2.util.TypeUtils;
import lonelibs.com.alibaba.fastjson2.JSONException;
import lonelibs.com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.lang.reflect.Field;
import lonelibs.com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;

final class FieldReaderBigDecimalField<T> extends FieldReaderObjectField<T>
{
    FieldReaderBigDecimalField(final String fieldName, final Class fieldType, final int ordinal, final long features, final String format, final BigDecimal defaultValue, final JSONSchema schema, final Field field) {
        super(fieldName, fieldType, fieldType, ordinal, features, format, defaultValue, schema, field);
    }
    
    @Override
    public void readFieldValue(final JSONReader jsonReader, final T object) {
        final BigDecimal fieldValue = jsonReader.readBigDecimal();
        if (this.schema != null) {
            this.schema.assertValidate(fieldValue);
        }
        try {
            this.field.set(object, fieldValue);
        }
        catch (final Exception e) {
            throw new JSONException(jsonReader.info("set " + this.fieldName + " error"), e);
        }
    }
    
    @Override
    public void accept(final T object, final int value) {
        if (this.schema != null) {
            this.schema.assertValidate(value);
        }
        try {
            this.field.set(object, BigDecimal.valueOf(value));
        }
        catch (final Exception e) {
            throw new JSONException("set " + this.fieldName + " error", e);
        }
    }
    
    @Override
    public void accept(final T object, final long value) {
        if (this.schema != null) {
            this.schema.assertValidate(value);
        }
        try {
            this.field.set(object, BigDecimal.valueOf(value));
        }
        catch (final Exception e) {
            throw new JSONException("set " + this.fieldName + " error", e);
        }
    }
    
    @Override
    public void accept(final T object, final Object value) {
        final BigDecimal decimalValue = TypeUtils.toBigDecimal(value);
        if (this.schema != null) {
            this.schema.assertValidate(decimalValue);
        }
        try {
            this.field.set(object, decimalValue);
        }
        catch (final Exception e) {
            throw new JSONException("set " + this.fieldName + " error", e);
        }
    }
}
