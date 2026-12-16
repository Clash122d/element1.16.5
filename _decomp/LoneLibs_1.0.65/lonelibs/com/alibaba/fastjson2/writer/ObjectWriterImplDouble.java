// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.writer;

import java.lang.reflect.Type;
import lonelibs.com.alibaba.fastjson2.JSONWriter;
import java.text.DecimalFormat;

final class ObjectWriterImplDouble extends ObjectWriterPrimitiveImpl
{
    static final ObjectWriterImplDouble INSTANCE;
    private final DecimalFormat format;
    
    public ObjectWriterImplDouble(final DecimalFormat format) {
        this.format = format;
    }
    
    @Override
    public void writeJSONB(final JSONWriter jsonWriter, final Object object, final Object fieldName, final Type fieldType, final long features) {
        if (object == null) {
            jsonWriter.writeNull();
            return;
        }
        jsonWriter.writeDouble((double)object);
    }
    
    @Override
    public void write(final JSONWriter jsonWriter, final Object object, final Object fieldName, final Type fieldType, final long features) {
        if (object == null) {
            jsonWriter.writeNull();
            return;
        }
        DecimalFormat decimalFormat = this.format;
        if (decimalFormat == null) {
            final String format = jsonWriter.getContext().getDateFormat();
            if (format != null && format.indexOf("#") != -1) {
                decimalFormat = new DecimalFormat(format);
            }
        }
        if (decimalFormat != null) {
            final String str = decimalFormat.format(object);
            jsonWriter.writeRaw(str);
            return;
        }
        jsonWriter.writeDouble((double)object);
        final long features2 = jsonWriter.getFeatures(features);
        if ((features2 & JSONWriter.Feature.WriteClassName.mask) != 0x0L && (features2 & JSONWriter.Feature.WriteNonStringKeyAsString.mask) == 0x0L && (features2 & JSONWriter.Feature.NotWriteNumberClassName.mask) == 0x0L && fieldType != Double.class && fieldType != Double.TYPE) {
            jsonWriter.writeRaw('D');
        }
    }
    
    static {
        INSTANCE = new ObjectWriterImplDouble(null);
    }
}
