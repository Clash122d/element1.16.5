// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.File;
import java.util.zip.ZipEntry;
import java.io.InputStream;
import java.io.IOException;
import java.util.zip.ZipInputStream;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class Restore extends Tool
{
    public static void main(final String... array) throws SQLException {
        new Restore().runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = "backup.zip";
        String s2 = ".";
        String s3 = null;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s4 = array[n];
            if (s4.equals("-dir")) {
                s2 = array[++n];
            }
            else if (s4.equals("-file")) {
                s = array[++n];
            }
            else if (s4.equals("-db")) {
                s3 = array[++n];
            }
            else if (!s4.equals("-quiet")) {
                if (s4.equals("-help") || s4.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s4);
            }
        }
        execute(s, s2, s3);
    }
    
    private static String getOriginalDbName(final String s, final String str) throws IOException {
        try (final InputStream inputStream = FileUtils.newInputStream(s)) {
            final ZipInputStream zipInputStream = new ZipInputStream(inputStream);
            String anObject = null;
            boolean b = false;
            while (true) {
                final ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    break;
                }
                final String name = nextEntry.getName();
                zipInputStream.closeEntry();
                final String databaseNameFromFileName = getDatabaseNameFromFileName(name);
                if (databaseNameFromFileName == null) {
                    continue;
                }
                if (str.equals(databaseNameFromFileName)) {
                    anObject = databaseNameFromFileName;
                    break;
                }
                if (anObject == null) {
                    anObject = databaseNameFromFileName;
                }
                else {
                    b = true;
                }
            }
            zipInputStream.close();
            if (b && !str.equals(anObject)) {
                throw new IOException("Multiple databases found, but not " + str);
            }
            return anObject;
        }
    }
    
    private static String getDatabaseNameFromFileName(final String s) {
        if (s.endsWith(".mv.db")) {
            return s.substring(0, s.length() - ".mv.db".length());
        }
        return null;
    }
    
    public static void execute(final String str, final String str2, final String s) {
        InputStream inputStream = null;
        try {
            if (!FileUtils.exists(str)) {
                throw new IOException("File not found: " + str);
            }
            String str3 = null;
            int length = 0;
            if (s != null) {
                str3 = getOriginalDbName(str, s);
                if (str3 == null) {
                    throw new IOException("No database named " + s + " found");
                }
                if (str3.startsWith(File.separator)) {
                    str3 = str3.substring(1);
                }
                length = str3.length();
            }
            inputStream = FileUtils.newInputStream(str);
            try (final ZipInputStream zipInputStream = new ZipInputStream(inputStream)) {
                while (true) {
                    final ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    String str4 = IOUtils.nameSeparatorsToNative(nextEntry.getName());
                    if (str4.startsWith(File.separator)) {
                        str4 = str4.substring(1);
                    }
                    boolean b = false;
                    if (s == null) {
                        b = true;
                    }
                    else if (str4.startsWith(str3 + ".")) {
                        str4 = s + str4.substring(length);
                        b = true;
                    }
                    if (b) {
                        OutputStream outputStream = null;
                        try {
                            outputStream = FileUtils.newOutputStream(str2 + File.separatorChar + str4, false);
                            IOUtils.copy(zipInputStream, outputStream);
                            outputStream.close();
                        }
                        finally {
                            IOUtils.closeSilently(outputStream);
                        }
                    }
                    zipInputStream.closeEntry();
                }
                zipInputStream.closeEntry();
            }
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, str);
        }
        finally {
            IOUtils.closeSilently(inputStream);
        }
    }
}
