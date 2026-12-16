// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Registration;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.InputChunked;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.OutputChunked;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.IntMap;

public class TaggedFieldSerializer<T> extends FieldSerializer<T>
{
    private CachedField[] writeTags;
    private IntMap<CachedField> readTags;
    private final TaggedFieldSerializerConfig config;
    
    public TaggedFieldSerializer(final Kryo kryo, final Class type) {
        this(kryo, type, new TaggedFieldSerializerConfig());
    }
    
    public TaggedFieldSerializer(final Kryo kryo, final Class type, final TaggedFieldSerializerConfig config) {
        super(kryo, type, config);
        this.config = config;
        this.setAcceptsNull(true);
    }
    
    @Override
    protected void initializeCachedFields() {
        CachedField[] fields = this.cachedFields.fields;
        for (int i = 0, n = fields.length; i < n; ++i) {
            final Field field = fields[i].field;
            if (field.getAnnotation(Tag.class) == null) {
                if (Log.TRACE) {
                    Log.trace("kryo", "Ignoring field without tag: " + fields[i]);
                }
                super.removeField(fields[i]);
            }
        }
        fields = this.cachedFields.fields;
        final ArrayList writeTags = new ArrayList(fields.length);
        this.readTags = new IntMap<CachedField>((int)(fields.length / 0.8f));
        for (final CachedField cachedField : fields) {
            final Field field2 = cachedField.field;
            final int tag = field2.getAnnotation(Tag.class).value();
            if (this.readTags.containsKey(tag)) {
                throw new KryoException(String.format("Duplicate tag %d on fields: %s and %s", tag, field2, writeTags.get(tag)));
            }
            this.readTags.put(tag, cachedField);
            if (field2.getAnnotation(Deprecated.class) == null) {
                writeTags.add(cachedField);
            }
            cachedField.tag = tag;
        }
        this.writeTags = writeTags.toArray(new CachedField[writeTags.size()]);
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
        final CachedField[] writeTags = this.writeTags;
        output.writeVarInt(writeTags.length + 1, true);
        this.writeHeader(kryo, output, object);
        final boolean chunked = this.config.chunked;
        final boolean readUnknownTagData = this.config.readUnknownTagData;
        OutputChunked outputChunked = null;
        Output fieldOutput;
        if (chunked) {
            outputChunked = (OutputChunked)(fieldOutput = new OutputChunked(output, this.config.chunkSize));
        }
        else {
            fieldOutput = output;
        }
        for (int i = 0, n = writeTags.length; i < n; ++i) {
            final CachedField cachedField = writeTags[i];
            if (Log.TRACE) {
                this.log("Write", cachedField, output.position());
            }
            output.writeVarInt(cachedField.tag, true);
            if (readUnknownTagData) {
                Class valueClass = null;
                try {
                    if (object != null) {
                        final Object value = cachedField.field.get(object);
                        if (value != null) {
                            valueClass = value.getClass();
                        }
                    }
                }
                catch (final IllegalAccessException ex) {}
                kryo.writeClass(fieldOutput, valueClass);
                if (valueClass == null) {
                    if (chunked) {
                        outputChunked.endChunk();
                    }
                    continue;
                }
                else {
                    cachedField.setCanBeNull(false);
                    cachedField.setValueClass(valueClass);
                    cachedField.setReuseSerializer(false);
                }
            }
            cachedField.write(fieldOutput, object);
            if (chunked) {
                outputChunked.endChunk();
            }
        }
        this.popTypeVariables(pop);
    }
    
    protected void writeHeader(final Kryo kryo, final Output output, final T object) {
    }
    
    @Override
    public T read(final Kryo kryo, final Input input, final Class<? extends T> type) {
        int fieldCount = input.readVarInt(true);
        if (fieldCount == 0) {
            return null;
        }
        --fieldCount;
        final int pop = this.pushTypeVariables();
        final T object = this.create(kryo, input, type);
        kryo.reference(object);
        final boolean chunked = this.config.chunked;
        final boolean readUnknownTagData = this.config.readUnknownTagData;
        InputChunked inputChunked = null;
        Input fieldInput;
        if (chunked) {
            inputChunked = (InputChunked)(fieldInput = new InputChunked(input, this.config.chunkSize));
        }
        else {
            fieldInput = input;
        }
        final IntMap<CachedField> readTags = this.readTags;
        for (int i = 0; i < fieldCount; ++i) {
            final int tag = input.readVarInt(true);
            final CachedField cachedField = readTags.get(tag);
            if (readUnknownTagData) {
                Registration registration;
                try {
                    registration = kryo.readClass(fieldInput);
                }
                catch (final KryoException ex) {
                    final String message = "Unable to read unknown tag " + tag + " data (unknown type). (" + this.getType().getName() + "#" + cachedField + ")";
                    if (!chunked) {
                        throw new KryoException(message, ex);
                    }
                    if (Log.DEBUG) {
                        Log.debug("kryo", message, ex);
                    }
                    inputChunked.nextChunk();
                    continue;
                }
                if (registration == null) {
                    if (chunked) {
                        inputChunked.nextChunk();
                    }
                    continue;
                }
                else {
                    final Class valueClass = registration.getType();
                    if (cachedField == null) {
                        if (Log.TRACE) {
                            Log.trace("kryo", "Read unknown tag " + tag + " data, type: " + Util.className(valueClass));
                        }
                        try {
                            kryo.readObject(fieldInput, (Class<Object>)valueClass);
                        }
                        catch (final KryoException ex2) {
                            final String message2 = "Unable to read unknown tag " + tag + " data, type: " + Util.className(valueClass) + " (" + this.getType().getName() + "#" + cachedField + ")";
                            if (!chunked) {
                                throw new KryoException(message2, ex2);
                            }
                            if (Log.DEBUG) {
                                Log.debug("kryo", message2, ex2);
                            }
                        }
                        if (chunked) {
                            inputChunked.nextChunk();
                        }
                        continue;
                    }
                    else {
                        cachedField.setCanBeNull(false);
                        cachedField.setValueClass(valueClass);
                        cachedField.setReuseSerializer(false);
                    }
                }
            }
            else if (cachedField == null) {
                if (!chunked) {
                    throw new KryoException("Unknown field tag: " + tag + " (" + this.getType().getName() + ")");
                }
                if (Log.TRACE) {
                    Log.trace("kryo", "Skip unknown field tag: " + tag);
                }
                inputChunked.nextChunk();
                continue;
            }
            if (Log.TRACE) {
                this.log("Read", cachedField, input.position());
            }
            cachedField.read(fieldInput, object);
            if (chunked) {
                inputChunked.nextChunk();
            }
        }
        this.popTypeVariables(pop);
        return object;
    }
    
    public TaggedFieldSerializerConfig getTaggedFieldSerializerConfig() {
        return this.config;
    }
    
    public static class TaggedFieldSerializerConfig extends FieldSerializerConfig
    {
        boolean readUnknownTagData;
        boolean chunked;
        int chunkSize;
        
        public TaggedFieldSerializerConfig() {
            this.chunkSize = 1024;
        }
        
        @Override
        public TaggedFieldSerializerConfig clone() {
            return (TaggedFieldSerializerConfig)super.clone();
        }
        
        public void setReadUnknownTagData(final boolean readUnknownTagData) {
            this.readUnknownTagData = readUnknownTagData;
        }
        
        public boolean getReadUnknownTagData() {
            return this.readUnknownTagData;
        }
        
        public void setChunkedEncoding(final boolean chunked) {
            this.chunked = chunked;
            if (Log.TRACE) {
                Log.trace("kryo", "TaggedFieldSerializerConfig setChunked: " + chunked);
            }
        }
        
        public boolean getChunkedEncoding() {
            return this.chunked;
        }
        
        public void setChunkSize(final int chunkSize) {
            this.chunkSize = chunkSize;
            if (Log.TRACE) {
                Log.trace("kryo", "TaggedFieldSerializerConfig setChunkSize: " + chunkSize);
            }
        }
        
        public int getChunkSize() {
            return this.chunkSize;
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface Tag {
        int value();
    }
}
