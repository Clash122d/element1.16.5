// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public class VersionFieldSerializer<T> extends FieldSerializer<T>
{
    private final VersionFieldSerializerConfig config;
    private int typeVersion;
    private int[] fieldVersion;
    
    public VersionFieldSerializer(final Kryo kryo, final Class type) {
        this(kryo, type, new VersionFieldSerializerConfig());
    }
    
    public VersionFieldSerializer(final Kryo kryo, final Class type, final VersionFieldSerializerConfig config) {
        super(kryo, type, config);
        this.config = config;
        this.setAcceptsNull(true);
        this.initializeCachedFields();
    }
    
    @Override
    protected void initializeCachedFields() {
        final CachedField[] fields = this.cachedFields.fields;
        this.fieldVersion = new int[fields.length];
        for (int i = 0, n = fields.length; i < n; ++i) {
            final Field field = fields[i].field;
            final Since since = field.getAnnotation(Since.class);
            if (since != null) {
                this.fieldVersion[i] = since.value();
                this.typeVersion = Math.max(this.fieldVersion[i], this.typeVersion);
            }
            else {
                this.fieldVersion[i] = 0;
            }
        }
        if (Log.DEBUG) {
            Log.debug("Version for type " + this.getType().getName() + ": " + this.typeVersion);
        }
    }
    
    @Override
    public void removeField(final String fieldName) {
        super.removeField(fieldName);
        this.initializeCachedFields();
    }
    
    @Override
    public void removeField(final CachedField field) {
        super.removeField(field);
        this.initializeCachedFields();
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final T object) {
        if (object == null) {
            output.writeByte((byte)0);
            return;
        }
        final int pop = this.pushTypeVariables();
        final CachedField[] fields = this.cachedFields.fields;
        output.writeVarInt(this.typeVersion + 1, true);
        for (int i = 0, n = fields.length; i < n; ++i) {
            if (Log.TRACE) {
                this.log("Write", fields[i], output.position());
            }
            fields[i].write(output, object);
        }
        this.popTypeVariables(pop);
    }
    
    @Override
    public T read(final Kryo kryo, final Input input, final Class<? extends T> type) {
        int version = input.readVarInt(true);
        if (version == 0) {
            return null;
        }
        --version;
        if (!this.config.compatible && version != this.typeVersion) {
            throw new KryoException("Version is not compatible: " + version + " != " + this.typeVersion);
        }
        final int pop = this.pushTypeVariables();
        final T object = this.create(kryo, input, type);
        kryo.reference(object);
        final CachedField[] fields = this.cachedFields.fields;
        for (int i = 0, n = fields.length; i < n; ++i) {
            if (this.fieldVersion[i] > version) {
                if (Log.DEBUG) {
                    Log.debug("Skip field: " + fields[i].field.getName());
                }
            }
            else {
                if (Log.TRACE) {
                    this.log("Read", fields[i], input.position());
                }
                fields[i].read(input, object);
            }
        }
        this.popTypeVariables(pop);
        return object;
    }
    
    public VersionFieldSerializerConfig getVersionFieldSerializerConfig() {
        return this.config;
    }
    
    public static class VersionFieldSerializerConfig extends FieldSerializerConfig
    {
        boolean compatible;
        
        public VersionFieldSerializerConfig() {
            this.compatible = true;
        }
        
        @Override
        public VersionFieldSerializerConfig clone() {
            return (VersionFieldSerializerConfig)super.clone();
        }
        
        public void setCompatible(final boolean compatible) {
            this.compatible = compatible;
            if (Log.TRACE) {
                Log.trace("kryo", "VersionFieldSerializerConfig setCompatible: " + compatible);
            }
        }
        
        public boolean getCompatible() {
            return this.compatible;
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface Since {
        int value() default 0;
    }
}
