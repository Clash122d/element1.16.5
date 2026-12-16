// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.io.File;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class ArchiveHelper
{
    private static final Logger log;
    
    public static URL getJarURLFromURLEntry(final URL url, String entry) throws IllegalArgumentException {
        String file = url.getFile();
        if (!entry.startsWith("/")) {
            entry = "/" + entry;
        }
        file = file.substring(0, file.length() - entry.length());
        if (file.endsWith("!")) {
            file = file.substring(0, file.length() - 1);
        }
        URL jarUrl;
        try {
            final String protocol = url.getProtocol();
            if ("jar".equals(protocol) || "wsjar".equals(protocol)) {
                jarUrl = new URL(file);
                if ("file".equals(jarUrl.getProtocol()) && file.indexOf(32) != -1) {
                    jarUrl = new File(jarUrl.getFile()).toURI().toURL();
                }
            }
            else if ("zip".equals(protocol) || "code-source".equals(url.getProtocol()) || "file".equals(protocol)) {
                if (file.indexOf(32) != -1) {
                    jarUrl = new File(file).toURI().toURL();
                }
                else {
                    jarUrl = new File(file).toURL();
                }
            }
            else {
                try {
                    jarUrl = new URL(protocol, url.getHost(), url.getPort(), file);
                }
                catch (final MalformedURLException e) {
                    jarUrl = url;
                }
            }
        }
        catch (final MalformedURLException e2) {
            throw new IllegalArgumentException("Unable to determine JAR Url from " + url + ". Cause: " + e2.getMessage());
        }
        ArchiveHelper.log.tracef("JAR URL from URL Entry: %s >> %s", url, jarUrl);
        return jarUrl;
    }
    
    public static URL getURLFromPath(final String jarPath) {
        URL jarUrl;
        try {
            jarUrl = new URL(jarPath);
        }
        catch (final MalformedURLException e) {
            try {
                jarUrl = new URL("file:" + jarPath);
            }
            catch (final MalformedURLException ee) {
                throw new IllegalArgumentException("Unable to find jar: " + jarPath, (Throwable)ee);
            }
        }
        return jarUrl;
    }
    
    public static byte[] getBytesFromInputStreamSafely(final InputStream inputStream) throws ArchiveException {
        try {
            return getBytesFromInputStream(inputStream);
        }
        catch (final IOException e) {
            throw new ArchiveException("Unable to extract bytes from InputStream", e);
        }
    }
    
    public static byte[] getBytesFromInputStream(final InputStream inputStream) throws IOException {
        final List<byte[]> data = new LinkedList<byte[]>();
        final int bufferSize = 4096;
        byte[] tmpByte = new byte[4096];
        int offset = 0;
        int total = 0;
        while (true) {
            final int size = inputStream.read(tmpByte, offset, 4096 - offset);
            if (size == -1) {
                break;
            }
            offset += size;
            if (offset != tmpByte.length) {
                continue;
            }
            data.add(tmpByte);
            tmpByte = new byte[4096];
            offset = 0;
            total += tmpByte.length;
        }
        final byte[] result = new byte[total + offset];
        int count = 0;
        for (final byte[] arr : data) {
            System.arraycopy(arr, 0, result, count * arr.length, arr.length);
            ++count;
        }
        System.arraycopy(tmpByte, 0, result, count * tmpByte.length, offset);
        return result;
    }
    
    private ArchiveHelper() {
    }
    
    static {
        log = Logger.getLogger(ArchiveHelper.class);
    }
}
