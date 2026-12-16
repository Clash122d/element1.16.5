// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.io.Flushable;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import com.google.common.base.Preconditions;
import com.fastasyncworldedit.core.internal.io.LittleEndianOutputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.io.DataOutput;
import java.io.Closeable;
import java.io.OutputStream;

@Deprecated(forRemoval = true)
public final class NBTOutputStream extends OutputStream implements Closeable, DataOutput
{
    private final DataOutput os;
    
    public NBTOutputStream(final OutputStream os) throws IOException {
        this((DataOutput)((os instanceof DataOutput) ? os : new DataOutputStream(os)));
    }
    
    public NBTOutputStream(final DataOutput os) {
        this.os = os;
    }
    
    public NBTOutputStream(final DataOutputStream os) {
        this.os = os;
    }
    
    public NBTOutputStream(final OutputStream os, final boolean littleEndian) throws IOException {
        this(littleEndian ? new LittleEndianOutputStream(os) : os);
    }
    
    public DataOutput getOutputStream() {
        return this.os;
    }
    
    public void writeNamedTag(final String name, final Tag tag) throws IOException {
        Preconditions.checkNotNull((Object)name);
        Preconditions.checkNotNull((Object)tag);
        final int type = NBTUtils.getTypeCode(tag.getClass());
        this.writeNamedTagName(name, type);
        if (type == 0) {
            throw new IOException("Named TAG_End not permitted.");
        }
        this.writeTagPayload(tag);
    }
    
    public void writeNamedTag(final String name, final String value) throws IOException {
        Preconditions.checkNotNull((Object)name);
        Preconditions.checkNotNull((Object)value);
        final int type = 8;
        this.writeNamedTagName(name, type);
        final byte[] bytes = value.getBytes(NBTConstants.CHARSET);
        this.os.writeShort(bytes.length);
        this.os.write(bytes);
    }
    
    public void writeNamedTag(final String name, final int value) throws IOException {
        Preconditions.checkNotNull((Object)name);
        final int type = 3;
        this.writeNamedTagName(name, type);
        this.os.writeInt(value);
    }
    
    public void writeNamedTag(final String name, final byte value) throws IOException {
        Preconditions.checkNotNull((Object)name);
        final int type = 1;
        this.writeNamedTagName(name, type);
        this.os.writeByte(value);
    }
    
    public void writeNamedTag(final String name, final short value) throws IOException {
        Preconditions.checkNotNull((Object)name);
        final int type = 2;
        this.writeNamedTagName(name, type);
        this.os.writeShort(value);
    }
    
    public void writeNamedTag(final String name, final long value) throws IOException {
        Preconditions.checkNotNull((Object)name);
        final int type = 4;
        this.writeNamedTagName(name, type);
        this.os.writeLong(value);
    }
    
    public void writeNamedTag(final String name, final byte[] bytes) throws IOException {
        Preconditions.checkNotNull((Object)name);
        final int type = 7;
        this.writeNamedTagName(name, type);
        this.os.writeInt(bytes.length);
        this.os.write(bytes);
    }
    
    public void writeNamedTag(final String name, final int[] data) throws IOException {
        Preconditions.checkNotNull((Object)name);
        final int type = 11;
        this.writeNamedTagName(name, type);
        this.os.writeInt(data.length);
        for (final int aData : data) {
            this.os.writeInt(aData);
        }
    }
    
    public void writeNamedEmptyList(final String name) throws IOException {
        this.writeNamedEmptyList(name, 10);
    }
    
    private void writeNamedEmptyList(final String name, final int type) throws IOException {
        this.writeNamedTagName(name, 9);
        this.os.writeByte(type);
        this.os.writeInt(0);
    }
    
    public void writeNamedTagName(final String name, final int type) throws IOException {
        this.os.writeByte(type);
        this.os.writeUTF(name);
    }
    
    public void writeLazyCompoundTag(final String name, final LazyWrite next) throws IOException {
        final byte[] nameBytes = name.getBytes(NBTConstants.CHARSET);
        this.os.writeByte(10);
        this.os.writeShort(nameBytes.length);
        this.os.write(nameBytes);
        next.write(this);
        this.os.writeByte(0);
    }
    
    public void writeTag(final Tag tag) throws IOException {
        final int type = NBTUtils.getTypeCode(tag.getClass());
        this.os.writeByte(type);
        this.writeTagPayload(tag);
    }
    
    public void writeEndTag() throws IOException {
        this.os.writeByte(0);
    }
    
    public void writeTagPayload(final Tag tag) throws IOException {
        final int type = NBTUtils.getTypeCode(tag.getClass());
        switch (type) {
            case 0: {
                this.writeEndTagPayload((EndTag)tag);
                break;
            }
            case 1: {
                this.writeByteTagPayload((ByteTag)tag);
                break;
            }
            case 2: {
                this.writeShortTagPayload((ShortTag)tag);
                break;
            }
            case 3: {
                this.writeIntTagPayload((IntTag)tag);
                break;
            }
            case 4: {
                this.writeLongTagPayload((LongTag)tag);
                break;
            }
            case 5: {
                this.writeFloatTagPayload((FloatTag)tag);
                break;
            }
            case 6: {
                this.writeDoubleTagPayload((DoubleTag)tag);
                break;
            }
            case 7: {
                this.writeByteArrayTagPayload((ByteArrayTag)tag);
                break;
            }
            case 8: {
                this.writeStringTagPayload((StringTag)tag);
                break;
            }
            case 9: {
                this.writeListTagPayload((ListTag)tag);
                break;
            }
            case 10: {
                this.writeCompoundTagPayload((CompoundTag)tag);
                break;
            }
            case 11: {
                this.writeIntArrayTagPayload((IntArrayTag)tag);
                break;
            }
            case 12: {
                this.writeLongArrayTagPayload((LongArrayTag)tag);
                break;
            }
            default: {
                throw new IOException("Invalid tag type: " + type);
            }
        }
    }
    
    private void writeByteTagPayload(final ByteTag tag) throws IOException {
        this.os.writeByte(tag.getValue());
    }
    
    private void writeByteArrayTagPayload(final ByteArrayTag tag) throws IOException {
        final byte[] bytes = tag.getValue();
        this.os.writeInt(bytes.length);
        this.os.write(bytes);
    }
    
    private void writeCompoundTagPayload(final CompoundTag tag) throws IOException {
        for (final Map.Entry<String, Tag> entry : tag.getValue().entrySet()) {
            this.writeNamedTag(entry.getKey(), entry.getValue());
        }
        this.os.writeByte(0);
    }
    
    private void writeListTagPayload(final ListTag tag) throws IOException {
        Class<? extends Tag> clazz = tag.getType();
        if (clazz == null) {
            clazz = CompoundTag.class;
        }
        final List<Tag> tags = tag.getValue();
        final int size = tags.size();
        if (!tags.isEmpty()) {
            final Tag tag2 = tags.get(0);
            this.os.writeByte(tag2.getTypeCode());
        }
        else {
            this.os.writeByte(NBTUtils.getTypeCode(clazz));
        }
        this.os.writeInt(size);
        for (final Tag tag3 : tags) {
            this.writeTagPayload(tag3);
        }
    }
    
    private void writeStringTagPayload(final StringTag tag) throws IOException {
        final byte[] bytes = tag.getValue().getBytes(NBTConstants.CHARSET);
        this.os.writeShort(bytes.length);
        this.os.write(bytes);
    }
    
    private void writeDoubleTagPayload(final DoubleTag tag) throws IOException {
        this.os.writeDouble(tag.getValue());
    }
    
    private void writeFloatTagPayload(final FloatTag tag) throws IOException {
        this.os.writeFloat(tag.getValue());
    }
    
    private void writeLongTagPayload(final LongTag tag) throws IOException {
        this.os.writeLong(tag.getValue());
    }
    
    private void writeIntTagPayload(final IntTag tag) throws IOException {
        this.os.writeInt(tag.getValue());
    }
    
    private void writeShortTagPayload(final ShortTag tag) throws IOException {
        this.os.writeShort(tag.getValue());
    }
    
    private void writeEndTagPayload(final EndTag tag) {
    }
    
    private void writeIntArrayTagPayload(final IntArrayTag tag) throws IOException {
        final int[] data = tag.getValue();
        this.os.writeInt(data.length);
        for (final int aData : data) {
            this.os.writeInt(aData);
        }
    }
    
    private void writeLongArrayTagPayload(final LongArrayTag tag) throws IOException {
        final long[] data = tag.getValue();
        this.os.writeInt(data.length);
        for (final long aData : data) {
            this.os.writeLong(aData);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (this.os instanceof final Closeable closeable) {
            closeable.close();
        }
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.os.write(b);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.os.write(b);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.os.write(b, off, len);
    }
    
    @Override
    public void writeBoolean(final boolean v) throws IOException {
        this.os.writeBoolean(v);
    }
    
    @Override
    public void writeByte(final int v) throws IOException {
        this.os.writeByte(v);
    }
    
    @Override
    public void writeShort(final int v) throws IOException {
        this.os.writeShort(v);
    }
    
    @Override
    public void writeChar(final int v) throws IOException {
        this.os.writeChar(v);
    }
    
    @Override
    public void writeInt(final int v) throws IOException {
        this.os.writeInt(v);
    }
    
    @Override
    public void writeLong(final long v) throws IOException {
        this.os.writeLong(v);
    }
    
    @Override
    public void writeFloat(final float v) throws IOException {
        this.os.writeFloat(v);
    }
    
    @Override
    public void writeDouble(final double v) throws IOException {
        this.os.writeDouble(v);
    }
    
    @Override
    public void writeBytes(final String s) throws IOException {
        this.os.writeBytes(s);
    }
    
    @Override
    public void writeChars(final String s) throws IOException {
        this.os.writeChars(s);
    }
    
    @Override
    public void writeUTF(final String s) throws IOException {
        this.os.writeUTF(s);
    }
    
    @Override
    public void flush() throws IOException {
        if (this.os instanceof final Flushable flushable) {
            flushable.flush();
        }
    }
    
    public interface LazyWrite
    {
        void write(final NBTOutputStream out) throws IOException;
    }
}
