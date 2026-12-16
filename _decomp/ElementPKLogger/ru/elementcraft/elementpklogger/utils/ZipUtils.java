// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger.utils;

import lombok.Generated;
import java.util.zip.ZipEntry;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.zip.ZipOutputStream;
import java.io.FileOutputStream;
import java.io.File;

public final class ZipUtils
{
    public static void zipFile(final File source, final File zip) {
        try (final ZipOutputStream zOut = new ZipOutputStream(new FileOutputStream(zip));
             final FileInputStream fis = new FileInputStream(source)) {
            final ZipEntry zipEntry = new ZipEntry(source.getName());
            zOut.putNextEntry(zipEntry);
            final byte[] buffer = new byte[fis.available()];
            fis.read(buffer);
            zOut.write(buffer);
            zOut.closeEntry();
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    @Generated
    private ZipUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
