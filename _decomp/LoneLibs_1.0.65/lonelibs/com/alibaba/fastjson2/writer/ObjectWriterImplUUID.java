// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.writer;

import java.util.UUID;
import java.lang.reflect.Type;
import lonelibs.com.alibaba.fastjson2.JSONWriter;

final class ObjectWriterImplUUID extends ObjectWriterPrimitiveImpl
{
    static final ObjectWriterImplUUID INSTANCE;
    
    @Override
    public void writeJSONB(final JSONWriter jsonWriter, final Object object, final Object fieldName, final Type fieldType, final long features) {
        if (object == null) {
            jsonWriter.writeNull();
            return;
        }
        jsonWriter.writeUUID((UUID)object);
    }
    
    @Override
    public void write(final JSONWriter jsonWriter, final Object object, final Object fieldName, final Type fieldType, final long features) {
        if (object == null) {
            jsonWriter.writeNull();
            return;
        }
        jsonWriter.writeUUID((UUID)object);
    }
    
    static {
        INSTANCE = new ObjectWriterImplUUID();
    }
}
