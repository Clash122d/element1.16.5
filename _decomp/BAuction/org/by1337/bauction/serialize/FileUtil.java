// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.serialize;

import java.io.FileNotFoundException;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.util.Iterator;
import org.by1337.bauction.Main;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import org.by1337.bauction.api.serialize.SerializableToByteArray;
import java.util.Collection;
import java.io.File;

public class FileUtil
{
    public static void write(final File file, final Collection<? extends SerializableToByteArray> source) throws IOException {
        try (final FileOutputStream fos = new FileOutputStream(file);
             final DataOutputStream dos = new DataOutputStream(fos)) {
            for (final SerializableToByteArray serializable : source) {
                try {
                    final byte[] byteArray = serializable.getBytes();
                    dos.writeInt(byteArray.length);
                    dos.write(byteArray);
                }
                catch (final Exception e) {
                    Main.getMessage().error("failed to save %s", (Throwable)e, new Object[] { source });
                }
            }
        }
    }
    
    public static <T> List<T> read(final File file, final Deserializable<T> deserializeProvider) throws IOException {
        final List<T> list = new ArrayList<T>();
        try (final BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));
             final DataInputStream dis = new DataInputStream(bis)) {
            while (dis.available() > 0) {
                final int dynamicChunkSize = dis.readInt();
                final byte[] buffer = new byte[dynamicChunkSize];
                dis.readFully(buffer);
                list.add(deserializeProvider.deserialize(buffer));
            }
        }
        return list;
    }
    
    public static File createNewFile(final File file) throws IOException {
        if (!file.createNewFile()) {
            throw new FileCreateException("failed to create file: " + String.valueOf(file));
        }
        return file;
    }
    
    public static File createNewInDataFolderIfNotExist(String file) throws IOException {
        if (file.startsWith("/") || file.startsWith("\\")) {
            file = file.substring(1);
        }
        final File f = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/" + file);
        if (!f.exists()) {
            return createNewFile(f);
        }
        return f;
    }
    
    public static File createNewInDataFolder(String file) throws IOException {
        if (file.startsWith("/") || file.startsWith("\\")) {
            file = file.substring(1);
        }
        final File f = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/" + file);
        return createNewFile(f);
    }
    
    public static void deleteFile(final File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.getPath());
        }
        if (file.isDirectory()) {
            deleteInFolder(file);
        }
        if (!file.delete()) {
            throw new FileDeleteException("failed to delete file: " + String.valueOf(file));
        }
    }
    
    private static void deleteInFolder(final File folder) {
        if (folder.exists()) {
            final File[] files = folder.listFiles();
            if (files != null) {
                for (final File file : files) {
                    if (file.isDirectory()) {
                        deleteInFolder(file);
                    }
                    else {
                        file.delete();
                    }
                }
            }
        }
    }
    
    public static void deleteFileInDataFolder(String file) throws IOException {
        if (file.startsWith("/") || file.startsWith("\\")) {
            file = file.substring(1);
        }
        final File f = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/" + file);
        deleteFile(f);
    }
    
    public static void deleteFileInDataFolderIfExist(String file) throws IOException {
        if (file.startsWith("/") || file.startsWith("\\")) {
            file = file.substring(1);
        }
        final File f = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/" + file);
        if (f.exists()) {
            deleteFile(f);
        }
    }
    
    private static int byteToInt(final byte[] bytes) {
        int value = 0;
        for (final byte b : bytes) {
            value = (value << 8) + (b & 0xFF);
        }
        return value;
    }
}
