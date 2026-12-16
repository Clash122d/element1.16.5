// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.slf4j.LoggerFactory;
import java.security.Permission;
import java.io.OutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.security.SecurityPermission;
import org.slf4j.Logger;

public final class JavaUtils
{
    private static final Logger LOG;
    private static final SecurityPermission REGISTER_PERMISSION;
    
    private JavaUtils() {
    }
    
    public static byte[] getBytesFromFile(final String fileName) throws FileNotFoundException, IOException {
        byte[] refBytes = null;
        final InputStream inputStream = Files.newInputStream(Paths.get(fileName, new String[0]), new OpenOption[0]);
        Throwable x0 = null;
        try {
            final UnsyncByteArrayOutputStream baos = new UnsyncByteArrayOutputStream();
            Throwable x2 = null;
            try {
                final byte[] buf = new byte[1024];
                int len;
                while ((len = inputStream.read(buf)) > 0) {
                    baos.write(buf, 0, len);
                }
                refBytes = baos.toByteArray();
            }
            catch (final Throwable t) {
                x2 = t;
                throw t;
            }
            finally {
                $closeResource(x2, baos);
            }
        }
        catch (final Throwable t2) {
            x0 = t2;
            throw t2;
        }
        finally {
            if (inputStream != null) {
                $closeResource(x0, inputStream);
            }
        }
        return refBytes;
    }
    
    public static void writeBytesToFilename(final String filename, final byte[] bytes) {
        if (filename != null && bytes != null) {
            try {
                final OutputStream outputStream = Files.newOutputStream(Paths.get(filename, new String[0]), new OpenOption[0]);
                Throwable x0 = null;
                try {
                    outputStream.write(bytes);
                }
                catch (final Throwable t) {
                    x0 = t;
                    throw t;
                }
                finally {
                    if (outputStream != null) {
                        $closeResource(x0, outputStream);
                    }
                }
            }
            catch (final IOException ex) {
                JavaUtils.LOG.debug(ex.getMessage(), (Throwable)ex);
            }
        }
        else {
            JavaUtils.LOG.debug("writeBytesToFilename got null byte[] pointed");
        }
    }
    
    public static byte[] getBytesFromStream(final InputStream inputStream) throws IOException {
        final UnsyncByteArrayOutputStream baos = new UnsyncByteArrayOutputStream();
        Throwable x0 = null;
        try {
            final byte[] buf = new byte[4096];
            int len;
            while ((len = inputStream.read(buf)) > 0) {
                baos.write(buf, 0, len);
            }
            return baos.toByteArray();
        }
        catch (final Throwable t) {
            x0 = t;
            throw t;
        }
        finally {
            $closeResource(x0, baos);
        }
    }
    
    public static byte[] convertDsaASN1toXMLDSIG(final byte[] asn1Bytes, final int size) throws IOException {
        if (asn1Bytes[0] != 48 || asn1Bytes[1] != asn1Bytes.length - 2 || asn1Bytes[2] != 2) {
            throw new IOException("Invalid ASN.1 format of DSA signature");
        }
        int i;
        byte rLength;
        for (rLength = (byte)(i = asn1Bytes[3]); i > 0 && asn1Bytes[4 + rLength - i] == 0; --i) {}
        int j;
        byte sLength;
        for (sLength = (byte)(j = asn1Bytes[5 + rLength]); j > 0 && asn1Bytes[6 + rLength + sLength - j] == 0; --j) {}
        if (i > size || asn1Bytes[4 + rLength] != 2 || j > size) {
            throw new IOException("Invalid ASN.1 format of DSA signature");
        }
        final byte[] xmldsigBytes = new byte[size * 2];
        System.arraycopy(asn1Bytes, 4 + rLength - i, xmldsigBytes, size - i, i);
        System.arraycopy(asn1Bytes, 6 + rLength + sLength - j, xmldsigBytes, size * 2 - j, j);
        return xmldsigBytes;
    }
    
    public static byte[] convertDsaXMLDSIGtoASN1(final byte[] xmldsigBytes, final int size) throws IOException {
        final int totalSize = size * 2;
        if (xmldsigBytes.length != totalSize) {
            throw new IOException("Invalid XMLDSIG format of DSA signature");
        }
        int i;
        for (i = size; i > 0 && xmldsigBytes[size - i] == 0; --i) {}
        int j = i;
        if (xmldsigBytes[size - i] < 0) {
            ++j;
        }
        int k;
        for (k = size; k > 0 && xmldsigBytes[totalSize - k] == 0; --k) {}
        int l = k;
        if (xmldsigBytes[totalSize - k] < 0) {
            ++l;
        }
        final byte[] asn1Bytes = new byte[6 + j + l];
        asn1Bytes[0] = 48;
        asn1Bytes[1] = (byte)(4 + j + l);
        asn1Bytes[2] = 2;
        asn1Bytes[3] = (byte)j;
        System.arraycopy(xmldsigBytes, size - i, asn1Bytes, 4 + j - i, i);
        asn1Bytes[4 + j] = 2;
        asn1Bytes[5 + j] = (byte)l;
        System.arraycopy(xmldsigBytes, totalSize - k, asn1Bytes, 6 + j + l - k, k);
        return asn1Bytes;
    }
    
    public static void checkRegisterPermission() {
        final SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(JavaUtils.REGISTER_PERMISSION);
        }
    }
    
    private static /* synthetic */ void $closeResource(final Throwable x0, final AutoCloseable x1) {
        if (x0 != null) {
            try {
                x1.close();
            }
            catch (final Throwable exception) {
                x0.addSuppressed(exception);
            }
        }
        else {
            x1.close();
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)JavaUtils.class);
        REGISTER_PERMISSION = new SecurityPermission("org.apache.xml.security.register");
    }
}
