// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.responsable;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteArrayDataInput;
import java.util.concurrent.atomic.AtomicInteger;
import ru.cwcode.tkach.ipmc.Packet;

public class CallPacketWrapper implements Packet
{
    private static final AtomicInteger counter;
    long uid;
    String targetChannel;
    public byte[] callPacketBytes;
    
    public CallPacketWrapper(final Packet origin) {
        this.targetChannel = origin.channel();
        this.callPacketBytes = origin.asByteArray();
        this.uid = CallPacketWrapper.counter.getAndIncrement();
    }
    
    @Override
    public void read(final ByteArrayDataInput inputStream) {
        this.uid = inputStream.readLong();
        this.targetChannel = inputStream.readUTF();
        final int size = inputStream.readInt();
        if (size < 0) {
            return;
        }
        inputStream.readFully(this.callPacketBytes = new byte[size]);
    }
    
    @Override
    public void write(final ByteArrayDataOutput outputStream) {
        outputStream.writeLong(this.uid);
        outputStream.writeUTF(this.targetChannel);
        if (this.callPacketBytes == null) {
            outputStream.writeInt(-1);
            return;
        }
        outputStream.writeInt(this.callPacketBytes.length);
        outputStream.write(this.callPacketBytes);
    }
    
    @Override
    public String channel() {
        return "ipmc:call";
    }
    
    public CallPacketWrapper() {
    }
    
    public long getUid() {
        return this.uid;
    }
    
    static {
        counter = new AtomicInteger(0);
    }
}
