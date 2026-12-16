// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.File;
import java.util.zip.ZipEntry;
import java.nio.file.attribute.FileTime;
import java.util.Random;

public class qk
{
    private static final byte[] QZ;
    private static final byte[] Ra;
    private static final byte[] Rb;
    private static final byte[] Rc;
    private static final byte[] Rd;
    private static final byte[] Re;
    public static Random ql;
    private static final FileTime Rf;
    
    public static void a(final ZipEntry zipEntry) {
        zipEntry.setCrc(0L);
        zipEntry.setLastAccessTime(qk.Rf);
        zipEntry.setCreationTime(qk.Rf);
        zipEntry.setLastModifiedTime(qk.Rf);
        if (zipEntry.getName().toLowerCase().endsWith(".ogg")) {
            zipEntry.setSize(a(9000, 15000));
        }
        else {
            zipEntry.setSize(1337L);
        }
    }
    
    public static int a(final int n, final int n2) {
        if (n2 == n) {
            return n2;
        }
        return qk.ql.nextInt(n2 - n + 1) + n;
    }
    
    private static byte[] ab(final int n) {
        final byte[] array = new byte[n];
        for (int i = 0; i < n; ++i) {
            array[i] = 92;
        }
        if (n > 4) {
            array[1] = (array[0] = 46);
            array[2] = 47;
        }
        return array;
    }
    
    public static void o(final File file) {
        RandomAccessFile randomAccessFile = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            final byte[] b = new byte[8192];
            final byte[] b2 = new byte[2];
            int n = 0;
            while (n < randomAccessFile.length()) {
                final int read = randomAccessFile.read(b);
                n += read;
                final long n2 = randomAccessFile.getFilePointer() - read;
                for (int i = 0; i < read - 3; ++i) {
                    if (b[i] == qk.QZ[0] && b[i + 1] == qk.QZ[1] && b[i + 2] == qk.QZ[2] && b[i + 3] == qk.QZ[3]) {
                        randomAccessFile.seek(n2 + i + 18L);
                        randomAccessFile.write(qk.Rd);
                        randomAccessFile.seek(n2 + i + 22L);
                        randomAccessFile.write(qk.Rd);
                        randomAccessFile.seek(n2 + i + 26L);
                        randomAccessFile.read(b2);
                        final int len = (b2[0] & 0xFF) | (b2[1] & 0xFF) << 8;
                        randomAccessFile.seek(n2 + i + 30L);
                        randomAccessFile.write(qk.Re, 0, len);
                        i += 98;
                    }
                    else if (b[i] == qk.Ra[0] && b[i + 1] == qk.Ra[1] && b[i + 2] == qk.Ra[2] && b[i + 3] == qk.Ra[3]) {
                        randomAccessFile.seek(n2 + i + 34L);
                        randomAccessFile.write(qk.Rc);
                        i += 34;
                    }
                }
                randomAccessFile.seek(n2 + read - 4L);
            }
        }
        catch (final Throwable t) {
            ru.a("Failed to protect zip file.", t);
            try {
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            }
            catch (final IOException ex) {
                ru.a("Failed to close zip file after protection.", ex);
            }
        }
        finally {
            try {
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            }
            catch (final IOException ex2) {
                ru.a("Failed to close zip file after protection.", ex2);
            }
        }
    }
    
    static {
        QZ = new byte[] { 80, 75, 3, 4 };
        Ra = new byte[] { 80, 75, 1, 2 };
        Rb = new byte[] { 80, 75, 5, 6 };
        Rc = new byte[] { 5, 57 };
        Rd = new byte[] { 0, 0, 0, 0 };
        Re = ab(255);
        qk.ql = new Random();
        Rf = FileTime.fromMillis(0L);
    }
}
