// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.responsable;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteArrayDataInput;
import ru.cwcode.tkach.ipmc.Packet;

public class ResponsePacketWrapper implements Packet
{
    long uid;
    String targetChannel;
    byte[] responseBytes;
    
    public ResponsePacketWrapper(final Packet response, final long uid) {
        this.responseBytes = response.asByteArray();
        this.targetChannel = response.channel();
        this.uid = uid;
    }
    
    @Override
    public void read(final ByteArrayDataInput inputStream) {
        this.uid = inputStream.readLong();
        this.targetChannel = inputStream.readUTF();
        final int size = inputStream.readInt();
        if (size < 0) {
            return;
        }
        inputStream.readFully(this.responseBytes = new byte[size]);
    }
    
    @Override
    public void write(final ByteArrayDataOutput outputStream) {
        outputStream.writeLong(this.uid);
        outputStream.writeUTF(this.targetChannel);
        if (this.responseBytes == null) {
            outputStream.writeInt(-1);
            return;
        }
        outputStream.writeInt(this.responseBytes.length);
        outputStream.write(this.responseBytes);
    }
    
    @Override
    public String channel() {
        return "ipmc:response";
    }
    
    public ResponsePacketWrapper() {
    }
}
