// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.util.zip.ZipEntry;
import ru.elementcraft.commons.__libraries__.h2.command.dml.BackupCommand;
import java.util.zip.ZipOutputStream;
import ru.elementcraft.commons.__libraries__.h2.store.FileLister;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class Backup extends Tool
{
    public static void main(final String... array) throws SQLException {
        new Backup().runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = "backup.zip";
        String s2 = ".";
        String s3 = null;
        boolean b = false;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s4 = array[n];
            if (s4.equals("-dir")) {
                s2 = array[++n];
            }
            else if (s4.equals("-db")) {
                s3 = array[++n];
            }
            else if (s4.equals("-quiet")) {
                b = true;
            }
            else if (s4.equals("-file")) {
                s = array[++n];
            }
            else {
                if (s4.equals("-help") || s4.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s4);
            }
        }
        try {
            this.process(s, s2, s3, b);
        }
        catch (final Exception ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    public static void execute(final String s, final String s2, final String s3, final boolean b) throws SQLException {
        try {
            new Backup().process(s, s2, s3, b);
        }
        catch (final Exception ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    private void process(String realPath, final String s, final String s2, final boolean b) throws SQLException {
        final boolean b2 = s2 != null && s2.isEmpty();
        List<String> list;
        if (b2) {
            list = FileUtils.newDirectoryStream(s);
        }
        else {
            list = FileLister.getDatabaseFiles(s, s2, true);
        }
        if (list.isEmpty()) {
            if (!b) {
                this.printNoDatabaseFilesFound(s, s2);
            }
            return;
        }
        if (!b) {
            FileLister.tryUnlockDatabase(list, "backup");
        }
        realPath = FileUtils.toRealPath(realPath);
        FileUtils.delete(realPath);
        OutputStream outputStream = null;
        try {
            outputStream = FileUtils.newOutputStream(realPath, false);
            try (final ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream)) {
                String parent = "";
                for (final String s3 : list) {
                    if (b2 || s3.endsWith(".mv.db")) {
                        parent = FileUtils.getParent(s3);
                        break;
                    }
                }
                for (final String str : list) {
                    final String realPath2 = FileUtils.toRealPath(str);
                    if (!realPath2.startsWith(parent)) {
                        throw DbException.getInternalError(realPath2 + " does not start with " + parent);
                    }
                    if (realPath2.endsWith(realPath)) {
                        continue;
                    }
                    if (FileUtils.isDirectory(str)) {
                        continue;
                    }
                    zipOutputStream.putNextEntry(new ZipEntry(BackupCommand.correctFileName(realPath2.substring(parent.length()))));
                    InputStream inputStream = null;
                    try {
                        inputStream = FileUtils.newInputStream(str);
                        IOUtils.copyAndCloseInput(inputStream, zipOutputStream);
                    }
                    catch (final FileNotFoundException ex) {}
                    finally {
                        IOUtils.closeSilently(inputStream);
                    }
                    zipOutputStream.closeEntry();
                    if (b) {
                        continue;
                    }
                    this.out.println("Processed: " + str);
                }
            }
        }
        catch (final IOException ex2) {
            throw DbException.convertIOException(ex2, realPath);
        }
        finally {
            IOUtils.closeSilently(outputStream);
        }
    }
}
