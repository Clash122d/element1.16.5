// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc;

import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import com.google.common.io.ByteArrayDataOutput;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import com.google.common.io.ByteArrayDataInput;
import java.io.Serializable;

public abstract class SerializablePacket<T extends Serializable> implements Packet
{
    private T object;
    
    @Override
    public void read(final ByteArrayDataInput input) {
        try {
            final byte[] data = new byte[input.readInt()];
            input.readFully(data);
            try (final ByteArrayInputStream bis = new ByteArrayInputStream(data);
                 final ObjectInputStream ois = new ObjectInputStream(bis)) {
                this.object = (T)ois.readObject();
            }
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    @Override
    public void write(final ByteArrayDataOutput output) {
        try (final ByteArrayOutputStream bos = new ByteArrayOutputStream();
             final ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(this.object);
            final byte[] bytes = bos.toByteArray();
            output.writeInt(bytes.length);
            output.write(bytes);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    public T getObject() {
        return this.object;
    }
    
    public void setObject(final T object) {
        this.object = object;
    }
    
    public SerializablePacket() {
    }
    
    public SerializablePacket(final T object) {
        this.object = object;
    }
}
