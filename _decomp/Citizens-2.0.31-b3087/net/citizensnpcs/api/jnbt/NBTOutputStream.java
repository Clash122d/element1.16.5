// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.jnbt;

import java.util.List;
import java.util.Iterator;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.Closeable;

public final class NBTOutputStream implements Closeable
{
    private final DataOutputStream os;
    
    public NBTOutputStream(final OutputStream os) throws IOException {
        this.os = new DataOutputStream(new GZIPOutputStream(os));
    }
    
    @Override
    public void close() throws IOException {
        this.os.close();
    }
    
    private void writeByteArrayTagPayload(final ByteArrayTag tag) throws IOException {
        final byte[] bytes = tag.getValue();
        this.os.writeInt(bytes.length);
        this.os.write(bytes);
    }
    
    private void writeByteTagPayload(final ByteTag tag) throws IOException {
        this.os.writeByte(tag.getValue());
    }
    
    private void writeCompoundTagPayload(final CompoundTag tag) throws IOException {
        for (final Tag childTag : tag.getValue().values()) {
            this.writeTag(childTag);
        }
        this.os.writeByte(0);
    }
    
    private void writeDoubleTagPayload(final DoubleTag tag) throws IOException {
        this.os.writeDouble(tag.getValue());
    }
    
    private void writeEndTagPayload(final EndTag tag) {
    }
    
    private void writeFloatTagPayload(final FloatTag tag) throws IOException {
        this.os.writeFloat(tag.getValue());
    }
    
    private void writeIntArrayTagPayload(final IntArrayTag tag) throws IOException {
        final int[] data = tag.getValue();
        this.os.writeInt(data.length);
        for (final int element : data) {
            this.os.writeInt(element);
        }
    }
    
    private void writeIntTagPayload(final IntTag tag) throws IOException {
        this.os.writeInt(tag.getValue());
    }
    
    private void writeListTagPayload(final ListTag tag) throws IOException {
        final Class<? extends Tag> clazz = tag.getType();
        final List<Tag> tags = tag.getValue();
        final int size = tags.size();
        this.os.writeByte(NBTUtils.getTypeCode(clazz));
        this.os.writeInt(size);
        for (int i = 0; i < size; ++i) {
            this.writeTagPayload(tags.get(i));
        }
    }
    
    private void writeLongTagPayload(final LongTag tag) throws IOException {
        this.os.writeLong(tag.getValue());
    }
    
    private void writeShortTagPayload(final ShortTag tag) throws IOException {
        this.os.writeShort(tag.getValue());
    }
    
    private void writeStringTagPayload(final StringTag tag) throws IOException {
        final byte[] bytes = tag.getValue().getBytes(NBTConstants.CHARSET);
        this.os.writeShort(bytes.length);
        this.os.write(bytes);
    }
    
    public void writeTag(final Tag tag) throws IOException {
        final int type = NBTUtils.getTypeCode(tag.getClass());
        final String name = tag.getName();
        final byte[] nameBytes = name.getBytes(NBTConstants.CHARSET);
        this.os.writeByte(type);
        this.os.writeShort(nameBytes.length);
        this.os.write(nameBytes);
        if (type == 0) {
            throw new IOException("Named TAG_End not permitted.");
        }
        this.writeTagPayload(tag);
    }
    
    private void writeTagPayload(final Tag tag) throws IOException {
        final int type = NBTUtils.getTypeCode(tag.getClass());
        switch (type) {
            case 0: {
                this.writeEndTagPayload((EndTag)tag);
                return;
            }
            case 1: {
                this.writeByteTagPayload((ByteTag)tag);
                return;
            }
            case 2: {
                this.writeShortTagPayload((ShortTag)tag);
                return;
            }
            case 3: {
                this.writeIntTagPayload((IntTag)tag);
                return;
            }
            case 4: {
                this.writeLongTagPayload((LongTag)tag);
                return;
            }
            case 5: {
                this.writeFloatTagPayload((FloatTag)tag);
                return;
            }
            case 6: {
                this.writeDoubleTagPayload((DoubleTag)tag);
                return;
            }
            case 7: {
                this.writeByteArrayTagPayload((ByteArrayTag)tag);
                return;
            }
            case 8: {
                this.writeStringTagPayload((StringTag)tag);
                return;
            }
            case 9: {
                this.writeListTagPayload((ListTag)tag);
                return;
            }
            case 10: {
                this.writeCompoundTagPayload((CompoundTag)tag);
                return;
            }
            case 11: {
                this.writeIntArrayTagPayload((IntArrayTag)tag);
                break;
            }
        }
        throw new IOException("Invalid tag type: " + type + ".");
    }
}
