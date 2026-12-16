// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt.streamer;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.jnbt.NBTInputStream;
import java.io.IOException;
import java.io.DataInputStream;
import com.sk89q.jnbt.NBTConstants;
import org.apache.logging.log4j.Logger;

public class StreamDelegate
{
    private static final Logger LOGGER;
    private static final byte[][] ZERO_KEYS;
    private static final StreamDelegate[] ZERO_VALUES;
    private byte[] buffer;
    private byte[][] keys;
    private StreamDelegate[] values;
    private LazyReader lazyReader;
    private ValueReader elemReader;
    private InfoReader infoReader;
    private ValueReader valueReader;
    
    public StreamDelegate() {
        this.keys = StreamDelegate.ZERO_KEYS;
        this.values = StreamDelegate.ZERO_VALUES;
    }
    
    public StreamDelegate addAndGetParent(final String name) {
        this.add(name);
        return this;
    }
    
    public StreamDelegate add() {
        return this.add("");
    }
    
    public StreamDelegate add(final String name) {
        return this.add(name, new StreamDelegate());
    }
    
    private StreamDelegate add(final String name, final StreamDelegate scope) {
        if (this.valueReader != null) {
            StreamDelegate.LOGGER.warn("Scope {} | {} may not run, as the stream is only read once, and a value reader is already set", (Object)name, (Object)scope);
        }
        final byte[] bytes = name.getBytes(NBTConstants.CHARSET);
        int maxSize = bytes.length;
        final byte[][] tmpKeys = new byte[this.keys.length + 1][];
        final StreamDelegate[] tmpValues = new StreamDelegate[this.keys.length + 1];
        tmpKeys[this.keys.length] = bytes;
        tmpValues[this.keys.length] = scope;
        int i;
        for (i = 0; i < this.keys.length; ++i) {
            final byte[] key = this.keys[i];
            if (key.length >= bytes.length) {
                tmpKeys[i] = bytes;
                tmpValues[i] = scope;
                break;
            }
            tmpKeys[i] = key;
            tmpValues[i] = this.values[i];
            maxSize = Math.max(maxSize, key.length);
        }
        while (i < this.keys.length) {
            final byte[] key = this.keys[i];
            tmpKeys[i + 1] = key;
            tmpValues[i + 1] = this.values[i];
            maxSize = Math.max(maxSize, key.length);
            ++i;
        }
        this.keys = tmpKeys;
        this.values = tmpValues;
        if (this.buffer == null || this.buffer.length < maxSize) {
            this.buffer = new byte[maxSize];
        }
        return scope;
    }
    
    public StreamDelegate get0() {
        if (this.keys.length > 0 && this.keys[0].length == 0) {
            return this.values[0];
        }
        return null;
    }
    
    public StreamDelegate get(final DataInputStream is) throws IOException {
        int nameLength = is.readShort() & 0xFFFF;
        if (nameLength == 0 && this.keys.length > 0 && this.keys[0].length == 0) {
            return this.values[0];
        }
        if (nameLength > this.buffer.length) {
            is.skipBytes(nameLength);
            return null;
        }
        int index = 0;
        Label_0335: {
            byte[] key;
            int max;
            byte[] key2;
            int i;
            byte[] key3;
            switch (this.keys.length) {
                case 0: {
                    break;
                }
                default:
                    Label_0266: {
                        while (index < this.keys.length) {
                            key = this.keys[index];
                            if (key.length < nameLength) {
                                ++index;
                            }
                            else {
                                if (key.length == nameLength) {
                                    break;
                                }
                                break Label_0335;
                            }
                        }
                        if (index == this.keys.length - 1) {
                            break Label_0266;
                        }
                        for (max = index + 1; max < this.keys.length; ++max) {
                            key2 = this.keys[max];
                            if (key2.length != nameLength) {
                                break;
                            }
                        }
                        if (index != max) {
                            is.readFully(this.buffer, 0, nameLength);
                            i = index;
                        Label_0201:
                            while (i < max) {
                                key3 = this.keys[i];
                                for (int j = 0; j < nameLength; ++j) {
                                    if (this.buffer[j] != key3[j]) {
                                        ++i;
                                        continue Label_0201;
                                    }
                                }
                                return this.values[i];
                            }
                            return null;
                        }
                        break Label_0266;
                    }
                case 1: {
                    key = this.keys[index];
                    if (key.length == nameLength) {
                        for (int i = 0; nameLength > 0; --nameLength, ++i) {
                            final byte b = is.readByte();
                            if ((this.buffer[i] = b) != key[i]) {
                                --nameLength;
                                break Label_0335;
                            }
                        }
                        return this.values[index];
                    }
                    break;
                }
            }
        }
        is.skipBytes(nameLength);
        return null;
    }
    
    public StreamDelegate withLong(final LongValueReader valueReader) {
        return this.withElem(valueReader);
    }
    
    public StreamDelegate withInt(final IntValueReader valueReader) {
        return this.withElem(valueReader);
    }
    
    public StreamDelegate withValue(final ValueReader valueReader) {
        if (this.keys.length != 0) {
            StreamDelegate.LOGGER.warn("Reader {} may not run, as the stream is only read once, and a value reader is already set", (Object)valueReader);
        }
        this.valueReader = valueReader;
        return this;
    }
    
    public StreamDelegate withStream(final LazyReader lazyReader) {
        this.lazyReader = lazyReader;
        return this;
    }
    
    public StreamDelegate withElem(final ValueReader elemReader) {
        this.elemReader = elemReader;
        return this;
    }
    
    public StreamDelegate withInfo(final InfoReader infoReader) {
        this.infoReader = infoReader;
        return this;
    }
    
    public void acceptRoot(final NBTInputStream is, final int type, final int depth) throws IOException {
        if (this.lazyReader != null) {
            this.lazyReader.apply(0, is);
        }
        else if (this.elemReader != null) {
            final Object raw = is.readTagPayloadRaw(type, depth);
            this.elemReader.apply(0, raw);
        }
        else if (this.valueReader != null) {
            final Object raw = is.readTagPayloadRaw(type, depth);
            this.valueReader.apply(0, raw);
        }
        else {
            is.readTagPayloadLazy(type, depth + 1, this);
        }
    }
    
    public ValueReader getValueReader() {
        return this.valueReader;
    }
    
    public ValueReader getElemReader() {
        return this.elemReader;
    }
    
    public void acceptInfo(final int length, final int type) throws IOException {
        if (this.infoReader != null) {
            this.infoReader.apply(length, type);
        }
    }
    
    public boolean acceptLazy(final int length, final NBTInputStream is) throws IOException {
        if (this.lazyReader != null) {
            this.lazyReader.apply(length, is);
            return true;
        }
        return false;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        ZERO_KEYS = new byte[0][];
        ZERO_VALUES = new StreamDelegate[0];
    }
}
