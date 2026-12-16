// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.compressors.pack200;

import java.util.jar.JarOutputStream;
import java.io.OutputStream;
import java.util.jar.Pack200;
import java.util.jar.JarFile;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.io.IOException;
import java.util.Map;
import java.io.File;

public class Pack200Utils
{
    private Pack200Utils() {
    }
    
    public static void normalize(final File jar) throws IOException {
        normalize(jar, jar, null);
    }
    
    public static void normalize(final File jar, final Map<String, String> props) throws IOException {
        normalize(jar, jar, props);
    }
    
    public static void normalize(final File from, final File to) throws IOException {
        normalize(from, to, null);
    }
    
    public static void normalize(final File from, final File to, Map<String, String> props) throws IOException {
        if (props == null) {
            props = new HashMap<String, String>();
        }
        props.put("pack.segment.limit", "-1");
        final File tempFile = File.createTempFile("commons-compress", "pack200normalize");
        try {
            try (final FileOutputStream fos = new FileOutputStream(tempFile);
                 final JarFile jarFile = new JarFile(from)) {
                final Pack200.Packer packer = Pack200.newPacker();
                packer.properties().putAll(props);
                packer.pack(jarFile, (OutputStream)fos);
            }
            final Pack200.Unpacker unpacker = Pack200.newUnpacker();
            try (final JarOutputStream jos = new JarOutputStream(new FileOutputStream(to))) {
                unpacker.unpack(tempFile, jos);
            }
        }
        finally {
            if (!tempFile.delete()) {
                tempFile.deleteOnExit();
            }
        }
    }
}
