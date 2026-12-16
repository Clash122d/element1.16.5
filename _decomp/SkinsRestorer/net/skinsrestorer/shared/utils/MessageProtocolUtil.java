// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.Iterator;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import java.util.Map;

public class MessageProtocolUtil
{
    public static Map<String, String> convertToMap(final byte[] byteArr) {
        try {
            final DataInputStream ois = new DataInputStream(new GZIPInputStream(new ByteArrayInputStream(byteArr)));
            final int size = ois.readInt();
            final Map<String, String> map = new LinkedHashMap<String, String>(size);
            for (int i = 0; i < size; ++i) {
                final String key = ois.readUTF();
                final String value = ois.readUTF();
                map.put(key, value);
            }
            return map;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return Collections.emptyMap();
        }
    }
    
    public static byte[] convertToByteArray(final Map<String, String> map) {
        final ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (final GZIPOutputStream gzipOut = new GZIPOutputStream(byteOut)) {
            final DataOutputStream dataOut = new DataOutputStream(gzipOut);
            dataOut.writeInt(map.size());
            for (final Map.Entry<String, String> entry : map.entrySet()) {
                dataOut.writeUTF(entry.getKey());
                dataOut.writeUTF(entry.getValue());
            }
            dataOut.flush();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return byteOut.toByteArray();
    }
}
