// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.serialize;

import java.util.UUID;
import org.by1337.bauction.api.serialize.SerializableToByteArray;
import java.util.ArrayList;
import java.util.List;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Collection;
import java.io.DataOutputStream;

public class SerializeUtils
{
    public static void writeCollectionToStream(final DataOutputStream data, final Collection<String> collection) throws IOException {
        data.writeInt(collection.size());
        for (final String element : collection) {
            data.writeUTF(element);
        }
    }
    
    public static List<String> readCollectionFromStream(final DataInputStream in) throws IOException {
        final int size = in.readInt();
        final List<String> result = new ArrayList<String>(size);
        for (int i = 0; i < size; ++i) {
            result.add(in.readUTF());
        }
        return result;
    }
    
    public static <T extends SerializableToByteArray> void writeSerializableCollection(final DataOutputStream data, final Collection<T> collection) throws IOException {
        data.writeInt(collection.size());
        for (final T element : collection) {
            final byte[] arr = element.getBytes();
            data.writeInt(arr.length);
            data.write(arr);
        }
    }
    
    public static <T> List<T> readSerializableCollection(final DataInputStream in, final Deserializable<T> deserializable) throws IOException {
        final int size = in.readInt();
        final List<T> result = new ArrayList<T>(size);
        for (int i = 0; i < size; ++i) {
            final int chunk = in.readInt();
            result.add(deserializable.deserialize(in.readNBytes(chunk)));
        }
        return result;
    }
    
    public static void writeUUID(final UUID uuid, final DataOutputStream data) throws IOException {
        data.writeLong(uuid.getMostSignificantBits());
        data.writeLong(uuid.getLeastSignificantBits());
    }
    
    public static UUID readUUID(final DataInputStream in) throws IOException {
        return new UUID(in.readLong(), in.readLong());
    }
}
