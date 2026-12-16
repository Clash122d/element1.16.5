// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import com.fastasyncworldedit.core.jnbt.streamer.ValueReader;
import java.util.AbstractMap;
import com.fastasyncworldedit.core.jnbt.streamer.StreamDelegate;
import java.io.IOException;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.Closeable;

@Deprecated(forRemoval = true)
public final class NBTInputStream implements Closeable
{
    private final DataInputStream is;
    private byte[] buf;
    
    public NBTInputStream(final InputStream is) {
        this.is = new DataInputStream(is);
    }
    
    public NBTInputStream(final DataInputStream dis) {
        this.is = dis;
    }
    
    public void mark(final int mark) {
        this.is.mark(mark);
    }
    
    public void reset() throws IOException {
        this.is.reset();
    }
    
    public NamedTag readNamedTag() throws IOException {
        return this.readNamedTag(0);
    }
    
    private NamedTag readNamedTag(final int depth) throws IOException {
        final int type = this.is.readByte() & 0xFF;
        return new NamedTag(this.readNamedTagName(type), this.readTagPayload(type, depth));
    }
    
    public Tag readTag() throws IOException {
        final int type = this.is.readByte();
        return this.readTagPayload(type, 0);
    }
    
    public void readNamedTagLazy(final StreamDelegate scope) throws IOException {
        try {
            final int type = this.is.readByte();
            if (type == 0) {
                return;
            }
            final StreamDelegate child = scope.get(this.is);
            if (child != null) {
                child.acceptRoot(this, type, 0);
            }
            else {
                this.readTagPayloadLazy(type, 0);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public String readNamedTagName(final int type) throws IOException {
        if (type != 0) {
            final int nameLength = this.is.readShort() & 0xFFFF;
            final byte[] nameBytes = new byte[nameLength];
            this.is.readFully(nameBytes);
            return new String(nameBytes, NBTConstants.CHARSET);
        }
        return "";
    }
    
    public void readTagPayloadLazy(final int type, int depth) throws IOException {
        switch (type) {
            case 0: {
                return;
            }
            case 1: {
                this.is.skipBytes(1);
                return;
            }
            case 2: {
                this.is.skipBytes(2);
                return;
            }
            case 3: {
                this.is.skipBytes(4);
                return;
            }
            case 4: {
                this.is.skipBytes(8);
                return;
            }
            case 5: {
                this.is.skipBytes(4);
                return;
            }
            case 6: {
                this.is.skipBytes(8);
                return;
            }
            case 8: {
                final int length = this.is.readShort() & 0xFFFF;
                this.is.skipBytes(length);
                return;
            }
            case 7: {
                this.is.skipBytes(this.is.readInt());
                return;
            }
            case 9: {
                final int childType = this.is.readByte();
                for (int length = this.is.readInt(), i = 0; i < length; ++i) {
                    this.readTagPayloadLazy(childType, depth + 1);
                }
                return;
            }
            case 10: {
                ++depth;
                while (true) {
                    final int childType = this.is.readByte();
                    if (childType == 0) {
                        break;
                    }
                    this.is.skipBytes(this.is.readShort() & 0xFFFF);
                    this.readTagPayloadLazy(childType, depth + 1);
                }
                return;
            }
            case 11: {
                this.is.skipBytes(this.is.readInt() << 2);
                return;
            }
            case 12: {
                this.is.skipBytes(this.is.readInt() << 3);
                return;
            }
            default: {
                throw new IOException("Invalid tag type: " + type);
            }
        }
    }
    
    public void readTagPayloadLazy(final int type, final int depth, final StreamDelegate scope) throws IOException {
        switch (type) {
            case 0: {
                return;
            }
            case 1: {
                ValueReader value = scope.getValueReader();
                if (value == null) {
                    value = scope.getElemReader();
                }
                if (value != null) {
                    value.applyInt(0, this.is.readByte());
                }
                else {
                    this.is.skipBytes(1);
                }
                return;
            }
            case 2: {
                ValueReader value = scope.getValueReader();
                if (value == null) {
                    value = scope.getElemReader();
                }
                if (value != null) {
                    value.applyInt(0, this.is.readShort());
                }
                else {
                    this.is.skipBytes(2);
                }
                return;
            }
            case 3: {
                ValueReader value = scope.getValueReader();
                if (value == null) {
                    value = scope.getElemReader();
                }
                if (value != null) {
                    value.applyInt(0, this.is.readInt());
                }
                else {
                    this.is.skipBytes(4);
                }
                return;
            }
            case 4: {
                ValueReader value = scope.getValueReader();
                if (value == null) {
                    value = scope.getElemReader();
                }
                if (value != null) {
                    value.applyLong(0, this.is.readLong());
                }
                else {
                    this.is.skipBytes(8);
                }
                return;
            }
            case 5: {
                ValueReader value = scope.getValueReader();
                if (value == null) {
                    value = scope.getElemReader();
                }
                if (value != null) {
                    value.applyFloat(0, this.is.readFloat());
                }
                else {
                    this.is.skipBytes(4);
                }
                return;
            }
            case 6: {
                ValueReader value = scope.getValueReader();
                if (value == null) {
                    value = scope.getElemReader();
                }
                if (value != null) {
                    value.applyDouble(0, this.is.readDouble());
                }
                else {
                    this.is.skipBytes(8);
                }
                return;
            }
            case 8: {
                ValueReader value = scope.getValueReader();
                if (value == null) {
                    value = scope.getElemReader();
                }
                final int length = this.is.readShort() & 0xFFFF;
                if (value != null) {
                    final byte[] bytes = new byte[length];
                    this.is.readFully(bytes);
                    value.apply(0, new String(bytes, NBTConstants.CHARSET));
                }
                else {
                    this.is.skipBytes(length);
                }
                return;
            }
            case 9: {
                final int childType = this.is.readByte();
                final int length = this.is.readInt();
                scope.acceptInfo(length, childType);
                ValueReader valueReader = scope.getValueReader();
                if (valueReader != null) {
                    final List<Object> tagList = this.readListRaw(depth, childType, length);
                    valueReader.apply(0, tagList);
                    return;
                }
                valueReader = scope.getElemReader();
                if (valueReader != null) {
                    for (int i = 0; i < length; ++i) {
                        valueReader.apply(i, this.readTagPayloadRaw(childType, depth + 1));
                    }
                    return;
                }
                final StreamDelegate child = scope.get0();
                if (child == null) {
                    for (int i = 0; i < length; ++i) {
                        this.readTagPayloadLazy(childType, depth + 1);
                    }
                }
                else {
                    for (int i = 0; i < length; ++i) {
                        this.readTagPayloadLazy(childType, depth + 1, child);
                    }
                }
                return;
            }
            case 10: {
                scope.acceptInfo(-1, 1);
                ValueReader valueReader2 = scope.getValueReader();
                if (valueReader2 != null) {
                    valueReader2.apply(0, this.readTagPayloadRaw(type, depth));
                    return;
                }
                valueReader2 = scope.getElemReader();
                if (valueReader2 != null) {
                    int j = 0;
                    while (true) {
                        final int childType2 = this.is.readByte();
                        if (childType2 == 0) {
                            break;
                        }
                        final String key = this.readNamedTagName(childType2);
                        final Object value2 = this.readTagPayloadRaw(childType2, depth + 1);
                        final AbstractMap.SimpleEntry<String, Object> entry = new AbstractMap.SimpleEntry<String, Object>(key, value2);
                        valueReader2.apply(j, entry);
                        ++j;
                    }
                    return;
                }
                while (true) {
                    final int childType3 = this.is.readByte();
                    if (childType3 == 0) {
                        break;
                    }
                    final StreamDelegate child = scope.get(this.is);
                    if (child == null) {
                        this.readTagPayloadLazy(childType3, depth + 1);
                    }
                    else {
                        this.readTagPayloadLazy(childType3, depth + 1, child);
                    }
                }
                return;
            }
            case 7: {
                final int length2 = this.is.readInt();
                scope.acceptInfo(length2, 1);
                if (scope.acceptLazy(length2, this)) {
                    return;
                }
                ValueReader valueReader3 = scope.getValueReader();
                if (valueReader3 != null) {
                    final byte[] arr = new byte[length2];
                    this.is.readFully(arr);
                    valueReader3.apply(0, arr);
                    return;
                }
                valueReader3 = scope.getElemReader();
                if (valueReader3 != null) {
                    int k = 0;
                    final DataInputStream dis = this.is;
                    if (length2 > 1024) {
                        if (this.buf == null) {
                            this.buf = new byte[1024];
                        }
                        for (int left = length2; left > 1024; left -= 1024) {
                            dis.readFully(this.buf);
                            for (final byte b : this.buf) {
                                valueReader3.applyInt(k++, b & 0xFF);
                            }
                        }
                    }
                    while (k < length2) {
                        valueReader3.applyInt(k, dis.read());
                        ++k;
                    }
                    return;
                }
                this.is.skipBytes(length2);
                return;
            }
            case 11: {
                final int length2 = this.is.readInt();
                scope.acceptInfo(length2, 3);
                if (scope.acceptLazy(length2, this)) {
                    return;
                }
                ValueReader valueReader3 = scope.getValueReader();
                if (valueReader3 != null) {
                    valueReader3.apply(0, this.readIntArrayRaw(length2));
                    return;
                }
                valueReader3 = scope.getElemReader();
                if (valueReader3 != null) {
                    for (int k = 0; k < length2; ++k) {
                        valueReader3.applyInt(k, this.is.readInt());
                    }
                    return;
                }
                this.is.skipBytes(length2 << 2);
                return;
            }
            case 12: {
                final int length2 = this.is.readInt();
                scope.acceptInfo(length2, 4);
                if (scope.acceptLazy(length2, this)) {
                    return;
                }
                ValueReader valueReader3 = scope.getValueReader();
                if (valueReader3 != null) {
                    valueReader3.apply(0, this.readLongArrayRaw(length2));
                    return;
                }
                valueReader3 = scope.getElemReader();
                if (valueReader3 != null) {
                    for (int k = 0; k < length2; ++k) {
                        valueReader3.applyLong(k, this.is.readLong());
                    }
                    return;
                }
                this.is.skipBytes(length2 << 3);
                return;
            }
            default: {
                throw new IOException("Invalid tag type: " + type);
            }
        }
    }
    
    private List<Object> readListRaw(final int depth, final int childType, final int length) throws IOException {
        final List<Object> tagList = new ArrayList<Object>(length);
        for (int i = 0; i < length; ++i) {
            final Object tag = this.readTagPayloadRaw(childType, depth + 1);
            if (tag == null) {
                throw new IOException("TAG_End not permitted in a list.");
            }
            tagList.add(tag);
        }
        return tagList;
    }
    
    public static int getSize(final int type) {
        switch (type) {
            default: {
                return 1;
            }
            case 2:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12: {
                return 2;
            }
            case 3:
            case 5: {
                return 4;
            }
            case 4:
            case 6: {
                return 8;
            }
        }
    }
    
    public Object readTagPayloadRaw(final int type, final int depth) throws IOException {
        switch (type) {
            case 0: {
                if (depth == 0) {
                    throw new IOException("TAG_End found without a TAG_Compound/TAG_List tag preceding it.");
                }
                return null;
            }
            case 1: {
                return this.is.readByte();
            }
            case 2: {
                return this.is.readShort();
            }
            case 3: {
                return this.is.readInt();
            }
            case 4: {
                return this.is.readLong();
            }
            case 5: {
                return this.is.readFloat();
            }
            case 6: {
                return this.is.readDouble();
            }
            case 7: {
                final int length = this.is.readInt();
                final byte[] bytes = new byte[length];
                this.is.readFully(bytes);
                return bytes;
            }
            case 8: {
                final int length = this.is.readShort() & 0xFFFF;
                final byte[] bytes = new byte[length];
                this.is.readFully(bytes);
                return new String(bytes, NBTConstants.CHARSET);
            }
            case 9: {
                final int childType = this.is.readByte();
                final int length = this.is.readInt();
                return this.readListRaw(depth, childType, length);
            }
            case 10: {
                final Map<String, Object> tagMap = new HashMap<String, Object>();
                while (true) {
                    final int childType2 = this.is.readByte();
                    if (childType2 == 0) {
                        break;
                    }
                    final String name = this.readNamedTagName(childType2);
                    final Object value = this.readTagPayloadRaw(childType2, depth + 1);
                    tagMap.put(name, value);
                }
                return tagMap;
            }
            case 11: {
                final int length = this.is.readInt();
                return this.readIntArrayRaw(length);
            }
            case 12: {
                final int length = this.is.readInt();
                return this.readLongArrayRaw(length);
            }
            default: {
                throw new IOException("Invalid tag type: " + type);
            }
        }
    }
    
    private int[] readIntArrayRaw(int length) throws IOException {
        final int[] data = new int[length];
        if (this.buf == null) {
            this.buf = new byte[1024];
        }
        int index = 0;
        while (length > 0) {
            final int toRead = Math.min(length << 2, this.buf.length);
            this.is.readFully(this.buf, 0, toRead);
            for (int i = 0; i < toRead; i += 4, ++index) {
                data[index] = ((this.buf[i] & 0xFF) << 24) + ((this.buf[i + 1] & 0xFF) << 16) + ((this.buf[i + 2] & 0xFF) << 8) + (this.buf[i + 3] & 0xFF);
            }
            length -= toRead;
        }
        return data;
    }
    
    private long[] readLongArrayRaw(int length) throws IOException {
        final long[] data = new long[length];
        if (this.buf == null) {
            this.buf = new byte[1024];
        }
        int index = 0;
        while (length > 0) {
            final int toRead = Math.min(length << 3, this.buf.length);
            this.is.readFully(this.buf, 0, toRead);
            for (int i = 0; i < toRead; i += 8, ++index) {
                data[index] = ((long)this.buf[i] << 56 | (long)(this.buf[i + 1] & 0xFF) << 48 | (long)(this.buf[i + 2] & 0xFF) << 40 | (long)(this.buf[i + 3] & 0xFF) << 32 | (long)(this.buf[i + 4] & 0xFF) << 24 | (long)((this.buf[i + 5] & 0xFF) << 16) | (long)((this.buf[i + 6] & 0xFF) << 8) | (long)(this.buf[i + 7] & 0xFF));
            }
            length -= toRead;
        }
        return data;
    }
    
    private Tag readTagPayload(final int type, final int depth) throws IOException {
        switch (type) {
            case 0: {
                if (depth == 0) {
                    throw new IOException("TAG_End found without a TAG_Compound/TAG_List tag preceding it.");
                }
                return new EndTag();
            }
            case 1: {
                return new ByteTag(this.is.readByte());
            }
            case 2: {
                return new ShortTag(this.is.readShort());
            }
            case 3: {
                return new IntTag(this.is.readInt());
            }
            case 4: {
                return new LongTag(this.is.readLong());
            }
            case 5: {
                return new FloatTag(this.is.readFloat());
            }
            case 6: {
                return new DoubleTag(this.is.readDouble());
            }
            case 7: {
                final int length = this.is.readInt();
                final byte[] bytes = new byte[length];
                this.is.readFully(bytes);
                return new ByteArrayTag(bytes);
            }
            case 8: {
                final int length = this.is.readShort() & 0xFFFF;
                final byte[] bytes = new byte[length];
                this.is.readFully(bytes);
                return new StringTag(new String(bytes, NBTConstants.CHARSET));
            }
            case 9: {
                final int childType = this.is.readByte();
                final int length = this.is.readInt();
                final List<Tag> tagList = new ArrayList<Tag>();
                for (int i = 0; i < length; ++i) {
                    final Tag tag = this.readTagPayload(childType, depth + 1);
                    if (tag instanceof EndTag) {
                        throw new IOException("TAG_End not permitted in a list.");
                    }
                    tagList.add(tag);
                }
                return new ListTag(NBTUtils.getTypeClass(childType), tagList);
            }
            case 10: {
                final Map<String, Tag> tagMap = new HashMap<String, Tag>();
                while (true) {
                    final NamedTag namedTag = this.readNamedTag(depth + 1);
                    final Tag tag2 = namedTag.getTag();
                    if (tag2 instanceof EndTag) {
                        break;
                    }
                    tagMap.put(namedTag.getName(), tag2);
                }
                return new CompoundTag(tagMap);
            }
            case 11: {
                final int length = this.is.readInt();
                final int[] data = new int[length];
                for (int j = 0; j < length; ++j) {
                    data[j] = this.is.readInt();
                }
                return new IntArrayTag(data);
            }
            case 12: {
                final int length = this.is.readInt();
                final long[] longData = new long[length];
                for (int k = 0; k < length; ++k) {
                    longData[k] = this.is.readLong();
                }
                return new LongArrayTag(longData);
            }
            default: {
                throw new IOException("Invalid tag type: " + type);
            }
        }
    }
    
    @Override
    public void close() throws IOException {
        this.is.close();
    }
    
    public Iterator<CompoundTag> toIterator() {
        return new Iterator<CompoundTag>() {
            private CompoundTag last = this.read();
            
            public CompoundTag read() {
                try {
                    return (CompoundTag)NBTInputStream.this.readTag();
                }
                catch (final Exception ex) {
                    try {
                        NBTInputStream.this.is.close();
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    return null;
                }
            }
            
            @Override
            public boolean hasNext() {
                return this.last != null || (this.last = this.read()) != null;
            }
            
            @Override
            public CompoundTag next() {
                CompoundTag tmp = this.last;
                if (tmp == null) {
                    tmp = this.read();
                }
                this.last = null;
                return tmp;
            }
            
            @Override
            public void remove() {
                throw new IllegalArgumentException("CANNOT REMOVE");
            }
        };
    }
}
