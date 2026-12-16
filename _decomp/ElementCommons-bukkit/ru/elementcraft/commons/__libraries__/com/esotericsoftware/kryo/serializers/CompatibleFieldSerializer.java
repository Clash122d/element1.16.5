// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Registration;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.InputChunked;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.ObjectMap;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.OutputChunked;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public class CompatibleFieldSerializer<T> extends FieldSerializer<T>
{
    private static final int binarySearchThreshold = 32;
    private final CompatibleFieldSerializerConfig config;
    
    public CompatibleFieldSerializer(final Kryo kryo, final Class type) {
        this(kryo, type, new CompatibleFieldSerializerConfig());
    }
    
    public CompatibleFieldSerializer(final Kryo kryo, final Class type, final CompatibleFieldSerializerConfig config) {
        super(kryo, type, config);
        this.config = config;
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final T object) {
        final int pop = this.pushTypeVariables();
        final CachedField[] fields = this.cachedFields.fields;
        final ObjectMap context = kryo.getGraphContext();
        if (!context.containsKey(this)) {
            if (Log.TRACE) {
                Log.trace("kryo", "Write fields for class: " + this.type.getName());
            }
            context.put(this, null);
            output.writeVarInt(fields.length, true);
            for (int i = 0, n = fields.length; i < n; ++i) {
                if (Log.TRACE) {
                    Log.trace("kryo", "Write field name: " + fields[i].name + Util.pos(output.position()));
                }
                output.writeString(fields[i].name);
            }
        }
        final boolean chunked = this.config.chunked;
        final boolean readUnknownTagData = this.config.readUnknownFieldData;
        OutputChunked outputChunked = null;
        Output fieldOutput;
        if (chunked) {
            outputChunked = (OutputChunked)(fieldOutput = new OutputChunked(output, this.config.chunkSize));
        }
        else {
            fieldOutput = output;
        }
        for (int j = 0, n2 = fields.length; j < n2; ++j) {
            final CachedField cachedField = fields[j];
            if (Log.TRACE) {
                this.log("Write", cachedField, output.position());
            }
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
    
    @Override
    public T read(final Kryo kryo, final Input input, final Class<? extends T> type) {
        final int pop = this.pushTypeVariables();
        final T object = this.create(kryo, input, type);
        kryo.reference(object);
        CachedField[] fields = kryo.getGraphContext().get(this);
        if (fields == null) {
            fields = this.readFields(kryo, input);
        }
        final boolean chunked = this.config.chunked;
        final boolean readUnknownTagData = this.config.readUnknownFieldData;
        InputChunked inputChunked = null;
        Input fieldInput;
        if (chunked) {
            inputChunked = (InputChunked)(fieldInput = new InputChunked(input, this.config.chunkSize));
        }
        else {
            fieldInput = input;
        }
        for (int i = 0, n = fields.length; i < n; ++i) {
            final CachedField cachedField = fields[i];
            if (readUnknownTagData) {
                Registration registration;
                try {
                    registration = kryo.readClass(fieldInput);
                }
                catch (final KryoException ex) {
                    final String message = "Unable to read unknown data (unknown type). (" + this.getType().getName() + "#" + cachedField + ")";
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
                            Log.trace("kryo", "Read unknown data, type: " + Util.className(valueClass) + Util.pos(input.position()));
                        }
                        try {
                            kryo.readObject(fieldInput, (Class<Object>)valueClass);
                        }
                        catch (final KryoException ex2) {
                            final String message2 = "Unable to read unknown data, type: " + Util.className(valueClass) + " (" + this.getType().getName() + "#" + cachedField + ")";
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
                    else if (cachedField.valueClass != null && !Util.isAssignableTo(valueClass, cachedField.field.getType())) {
                        final String message = "Read type is incompatible with the field type: " + Util.className(valueClass) + " -> " + Util.className(cachedField.valueClass) + " (" + this.getType().getName() + "#" + cachedField + ")";
                        if (!chunked) {
                            throw new KryoException(message);
                        }
                        if (Log.DEBUG) {
                            Log.debug("kryo", message);
                        }
                        inputChunked.nextChunk();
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
                    throw new KryoException("Unknown field. (" + this.getType().getName() + ")");
                }
                if (Log.TRACE) {
                    Log.trace("kryo", "Skip unknown field.");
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
    
    private CachedField[] readFields(final Kryo kryo, final Input input) {
        if (Log.TRACE) {
            Log.trace("kryo", "Read fields for class: " + this.type.getName());
        }
        final int length = input.readVarInt(true);
        final String[] names = new String[length];
        for (int i = 0; i < length; ++i) {
            names[i] = input.readString();
            if (Log.TRACE) {
                Log.trace("kryo", "Read field name: " + names[i]);
            }
        }
        final CachedField[] fields = new CachedField[length];
        final CachedField[] allFields = this.cachedFields.fields;
        if (length < 32) {
            int j = 0;
        Label_0132:
            while (j < length) {
                final String schemaName = names[j];
                while (true) {
                    for (int ii = 0, nn = allFields.length; ii < nn; ++ii) {
                        if (allFields[ii].name.equals(schemaName)) {
                            fields[j] = allFields[ii];
                            ++j;
                            continue Label_0132;
                        }
                    }
                    if (Log.TRACE) {
                        Log.trace("kryo", "Unknown field will be skipped: " + schemaName);
                    }
                    continue;
                }
            }
        }
        else {
            final int lastFieldIndex = allFields.length - 1;
            int k = 0;
        Label_0246:
            while (k < length) {
                final String schemaName2 = names[k];
                int low = 0;
                int high = lastFieldIndex;
                while (true) {
                    while (low <= high) {
                        final int mid = low + high >>> 1;
                        final int compare = schemaName2.compareTo(allFields[mid].name);
                        if (compare < 0) {
                            high = mid - 1;
                        }
                        else {
                            if (compare <= 0) {
                                fields[k] = allFields[mid];
                                ++k;
                                continue Label_0246;
                            }
                            low = mid + 1;
                        }
                    }
                    if (Log.TRACE) {
                        Log.trace("kryo", "Unknown field will be skipped: " + schemaName2);
                    }
                    continue;
                }
            }
        }
        kryo.getGraphContext().put(this, fields);
        return fields;
    }
    
    public CompatibleFieldSerializerConfig getCompatibleFieldSerializerConfig() {
        return this.config;
    }
    
    public static class CompatibleFieldSerializerConfig extends FieldSerializerConfig
    {
        boolean readUnknownFieldData;
        boolean chunked;
        int chunkSize;
        
        public CompatibleFieldSerializerConfig() {
            this.readUnknownFieldData = true;
            this.chunkSize = 1024;
        }
        
        @Override
        public CompatibleFieldSerializerConfig clone() {
            return (CompatibleFieldSerializerConfig)super.clone();
        }
        
        public void setReadUnknownFieldData(final boolean readUnknownTagData) {
            this.readUnknownFieldData = readUnknownTagData;
        }
        
        public boolean getReadUnknownTagData() {
            return this.readUnknownFieldData;
        }
        
        public void setChunkedEncoding(final boolean chunked) {
            this.chunked = chunked;
            if (Log.TRACE) {
                Log.trace("kryo", "CompatibleFieldSerializerConfig setChunked: " + chunked);
            }
        }
        
        public boolean getChunkedEncoding() {
            return this.chunked;
        }
        
        public void setChunkSize(final int chunkSize) {
            this.chunkSize = chunkSize;
            if (Log.TRACE) {
                Log.trace("kryo", "CompatibleFieldSerializerConfig setChunkSize: " + chunkSize);
            }
        }
        
        public int getChunkSize() {
            return this.chunkSize;
        }
    }
}
