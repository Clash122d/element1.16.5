// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.nio.ByteBuffer;
import java.io.OutputStream;

public final class ProtostuffOutput extends WriteSession implements Output
{
    public ProtostuffOutput(final LinkedBuffer linkedBuffer) {
        super(linkedBuffer);
    }
    
    public ProtostuffOutput(final LinkedBuffer linkedBuffer, final OutputStream outputStream) {
        super(linkedBuffer, outputStream);
    }
    
    public ProtostuffOutput(final LinkedBuffer linkedBuffer, final OutputStream outputStream, final WriteSession$FlushHandler writeSession$FlushHandler, final int n) {
        super(linkedBuffer, outputStream, writeSession$FlushHandler, n);
    }
    
    @Override
    public ProtostuffOutput clear() {
        super.clear();
        return this;
    }
    
    @Override
    public void writeInt32(final int n, final int n2, final boolean b) {
        if (n2 < 0) {
            this.tail = this.sink.writeVarInt64(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
        }
        else {
            this.tail = this.sink.writeVarInt32(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
        }
    }
    
    @Override
    public void writeUInt32(final int n, final int n2, final boolean b) {
        this.tail = this.sink.writeVarInt32(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
    }
    
    @Override
    public void writeSInt32(final int n, final int n2, final boolean b) {
        this.tail = this.sink.writeVarInt32(ProtobufOutput.encodeZigZag32(n2), this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
    }
    
    @Override
    public void writeFixed32(final int n, final int n2, final boolean b) {
        this.tail = this.sink.writeInt32LE(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 5), this, this.tail));
    }
    
    @Override
    public void writeSFixed32(final int n, final int n2, final boolean b) {
        this.tail = this.sink.writeInt32LE(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 5), this, this.tail));
    }
    
    @Override
    public void writeInt64(final int n, final long n2, final boolean b) {
        this.tail = this.sink.writeVarInt64(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
    }
    
    @Override
    public void writeUInt64(final int n, final long n2, final boolean b) {
        this.tail = this.sink.writeVarInt64(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
    }
    
    @Override
    public void writeSInt64(final int n, final long n2, final boolean b) {
        this.tail = this.sink.writeVarInt64(ProtobufOutput.encodeZigZag64(n2), this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
    }
    
    @Override
    public void writeFixed64(final int n, final long n2, final boolean b) {
        this.tail = this.sink.writeInt64LE(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 1), this, this.tail));
    }
    
    @Override
    public void writeSFixed64(final int n, final long n2, final boolean b) {
        this.tail = this.sink.writeInt64LE(n2, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 1), this, this.tail));
    }
    
    @Override
    public void writeFloat(final int n, final float n2, final boolean b) {
        this.tail = this.sink.writeInt32LE(Float.floatToRawIntBits(n2), this, this.sink.writeVarInt32(WireFormat.makeTag(n, 5), this, this.tail));
    }
    
    @Override
    public void writeDouble(final int n, final double n2, final boolean b) {
        this.tail = this.sink.writeInt64LE(Double.doubleToRawLongBits(n2), this, this.sink.writeVarInt32(WireFormat.makeTag(n, 1), this, this.tail));
    }
    
    @Override
    public void writeBool(final int n, final boolean b, final boolean b2) {
        this.tail = this.sink.writeByte((byte)(b ? 1 : 0), this, this.sink.writeVarInt32(WireFormat.makeTag(n, 0), this, this.tail));
    }
    
    @Override
    public void writeEnum(final int n, final int n2, final boolean b) {
        this.writeInt32(n, n2, b);
    }
    
    @Override
    public void writeString(final int n, final CharSequence charSequence, final boolean b) {
        this.tail = this.sink.writeStrUTF8VarDelimited(charSequence, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 2), this, this.tail));
    }
    
    @Override
    public void writeBytes(final int n, final ByteString byteString, final boolean b) {
        this.writeByteArray(n, byteString.getBytes(), b);
    }
    
    @Override
    public void writeByteArray(final int n, final byte[] array, final boolean b) {
        this.tail = this.sink.writeByteArray(array, 0, array.length, this, this.sink.writeVarInt32(array.length, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 2), this, this.tail)));
    }
    
    @Override
    public void writeByteRange(final boolean b, final int n, final byte[] array, final int n2, final int n3, final boolean b2) {
        this.tail = this.sink.writeByteArray(array, n2, n3, this, this.sink.writeVarInt32(n3, this, this.sink.writeVarInt32(WireFormat.makeTag(n, 2), this, this.tail)));
    }
    
    @Override
    public <T> void writeObject(final int n, final T t, final Schema<T> schema, final boolean b) {
        this.tail = this.sink.writeVarInt32(WireFormat.makeTag(n, 3), this, this.tail);
        schema.writeTo(this, t);
        this.tail = this.sink.writeVarInt32(WireFormat.makeTag(n, 4), this, this.tail);
    }
    
    @Override
    public void writeBytes(final int n, final ByteBuffer byteBuffer, final boolean b) {
        this.writeByteRange(false, n, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), b);
    }
}
