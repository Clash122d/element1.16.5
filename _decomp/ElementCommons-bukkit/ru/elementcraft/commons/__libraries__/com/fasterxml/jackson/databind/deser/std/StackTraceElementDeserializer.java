// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;

public class StackTraceElementDeserializer extends StdScalarDeserializer<StackTraceElement>
{
    private static final long serialVersionUID = 1L;
    protected final JsonDeserializer<?> _adapterDeserializer;
    
    @Deprecated
    public StackTraceElementDeserializer() {
        this((JsonDeserializer<?>)null);
    }
    
    protected StackTraceElementDeserializer(final JsonDeserializer<?> ad) {
        super(StackTraceElement.class);
        this._adapterDeserializer = ad;
    }
    
    public static JsonDeserializer<?> construct(final DeserializationContext ctxt) throws JsonMappingException {
        if (ctxt == null) {
            return new StackTraceElementDeserializer();
        }
        final JsonDeserializer<?> adapterDeser = ctxt.findNonContextualValueDeserializer(ctxt.constructType(Adapter.class));
        return new StackTraceElementDeserializer(adapterDeser);
    }
    
    @Override
    public StackTraceElement deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final JsonToken t = p.currentToken();
        if (t == JsonToken.START_OBJECT || t == JsonToken.FIELD_NAME) {
            Adapter adapted;
            if (this._adapterDeserializer == null) {
                adapted = ctxt.readValue(p, Adapter.class);
            }
            else {
                adapted = (Adapter)this._adapterDeserializer.deserialize(p, ctxt);
            }
            return this.constructValue(ctxt, adapted);
        }
        if (t == JsonToken.START_ARRAY && ctxt.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            p.nextToken();
            final StackTraceElement value = this.deserialize(p, ctxt);
            if (p.nextToken() != JsonToken.END_ARRAY) {
                this.handleMissingEndArrayForSingle(p, ctxt);
            }
            return value;
        }
        return (StackTraceElement)ctxt.handleUnexpectedToken(this._valueClass, p);
    }
    
    protected StackTraceElement constructValue(final DeserializationContext ctxt, final Adapter adapted) {
        return this.constructValue(ctxt, adapted.className, adapted.methodName, adapted.fileName, adapted.lineNumber, adapted.moduleName, adapted.moduleVersion, adapted.classLoaderName);
    }
    
    @Deprecated
    protected StackTraceElement constructValue(final DeserializationContext ctxt, final String className, final String methodName, final String fileName, final int lineNumber, final String moduleName, final String moduleVersion) {
        return this.constructValue(ctxt, className, methodName, fileName, lineNumber, moduleName, moduleVersion, null);
    }
    
    protected StackTraceElement constructValue(final DeserializationContext ctxt, final String className, final String methodName, final String fileName, final int lineNumber, final String moduleName, final String moduleVersion, final String classLoaderName) {
        return new StackTraceElement(className, methodName, fileName, lineNumber);
    }
    
    public static final class Adapter
    {
        public String className;
        public String classLoaderName;
        public String declaringClass;
        public String format;
        public String fileName;
        public String methodName;
        public int lineNumber;
        public String moduleName;
        public String moduleVersion;
        public boolean nativeMethod;
        
        public Adapter() {
            this.className = "";
            this.fileName = "";
            this.methodName = "";
            this.lineNumber = -1;
        }
    }
}
