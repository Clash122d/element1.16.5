// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.writer;

import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.time.OffsetTime;
import java.lang.reflect.Type;
import lonelibs.com.alibaba.fastjson2.JSONWriter;
import java.util.Locale;
import lonelibs.com.alibaba.fastjson2.codec.DateTimeCodec;

final class ObjectWriterImplOffsetTime extends DateTimeCodec implements ObjectWriter
{
    static final ObjectWriterImplOffsetTime INSTANCE;
    
    public ObjectWriterImplOffsetTime(final String format, final Locale locale) {
        super(format, locale);
    }
    
    @Override
    public void write(final JSONWriter jsonWriter, final Object object, final Object fieldName, final Type fieldType, final long features) {
        if (object == null) {
            jsonWriter.writeNull();
            return;
        }
        final JSONWriter.Context ctx = jsonWriter.context;
        final OffsetTime time = (OffsetTime)object;
        DateTimeFormatter formatter = this.getDateFormatter();
        if (formatter == null) {
            formatter = ctx.getDateFormatter();
        }
        if (formatter == null) {
            jsonWriter.writeOffsetTime(time);
        }
        else {
            final String str = formatter.format(time);
            jsonWriter.writeString(str);
        }
    }
    
    static {
        INSTANCE = new ObjectWriterImplOffsetTime(null, null);
    }
}
