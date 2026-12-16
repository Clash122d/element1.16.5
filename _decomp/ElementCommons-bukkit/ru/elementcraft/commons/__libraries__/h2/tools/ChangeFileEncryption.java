// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt.FileEncrypt;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;
import java.io.OutputStream;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.concurrent.TimeUnit;
import java.nio.channels.WritableByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.Channels;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import java.io.IOException;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt.FilePathEncrypt;
import ru.elementcraft.commons.__libraries__.h2.store.FileLister;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class ChangeFileEncryption extends Tool
{
    private String directory;
    private String cipherType;
    private byte[] decryptKey;
    private byte[] encryptKey;
    
    public static void main(final String... array) {
        try {
            new ChangeFileEncryption().runTool(array);
        }
        catch (final SQLException ex) {
            ex.printStackTrace(System.err);
            System.exit(1);
        }
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = ".";
        String s2 = null;
        char[] charArray = null;
        char[] charArray2 = null;
        String s3 = null;
        boolean b = false;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s4 = array[n];
            if (s4.equals("-dir")) {
                s = array[++n];
            }
            else if (s4.equals("-cipher")) {
                s2 = array[++n];
            }
            else if (s4.equals("-db")) {
                s3 = array[++n];
            }
            else if (s4.equals("-decrypt")) {
                charArray = array[++n].toCharArray();
            }
            else if (s4.equals("-encrypt")) {
                charArray2 = array[++n].toCharArray();
            }
            else if (s4.equals("-quiet")) {
                b = true;
            }
            else {
                if (s4.equals("-help") || s4.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s4);
            }
        }
        if ((charArray2 == null && charArray == null) || s2 == null) {
            this.showUsage();
            throw new SQLException("Encryption or decryption password not set, or cipher not set");
        }
        try {
            this.process(s, s3, s2, charArray, charArray2, b);
        }
        catch (final Exception ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    public static void execute(final String s, final String s2, final String s3, final char[] array, final char[] array2, final boolean b) throws SQLException {
        try {
            new ChangeFileEncryption().process(s, s2, s3, array, array2, b);
        }
        catch (final Exception ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    private void process(String dir, final String s, final String cipherType, final char[] array, final char[] array2, final boolean b) throws SQLException {
        dir = FileLister.getDir(dir);
        final ChangeFileEncryption changeFileEncryption = new ChangeFileEncryption();
        if (array2 != null) {
            for (int length = array2.length, i = 0; i < length; ++i) {
                if (array2[i] == ' ') {
                    throw new SQLException("The file password may not contain spaces");
                }
            }
            changeFileEncryption.encryptKey = FilePathEncrypt.getPasswordBytes(array2);
        }
        if (array != null) {
            changeFileEncryption.decryptKey = FilePathEncrypt.getPasswordBytes(array);
        }
        changeFileEncryption.out = this.out;
        changeFileEncryption.directory = dir;
        changeFileEncryption.cipherType = cipherType;
        FileLister.tryUnlockDatabase(FileLister.getDatabaseFiles(dir, s, true), "encryption");
        final ArrayList<String> databaseFiles = FileLister.getDatabaseFiles(dir, s, false);
        if (databaseFiles.isEmpty() && !b) {
            this.printNoDatabaseFilesFound(dir, s);
        }
        for (final String s2 : databaseFiles) {
            final String string = dir + "/temp.db";
            FileUtils.delete(string);
            FileUtils.move(s2, string);
            FileUtils.move(string, s2);
        }
        for (final String s3 : databaseFiles) {
            if (!FileUtils.isDirectory(s3)) {
                changeFileEncryption.process(s3, b, array);
            }
        }
    }
    
    private void process(final String str, final boolean b, final char[] array) throws SQLException {
        if (str.endsWith(".mv.db")) {
            try {
                this.copyMvStore(str, b, array);
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, "Error encrypting / decrypting file " + str);
            }
        }
    }
    
    private void copyMvStore(final String s, final boolean b, final char[] array) throws IOException, SQLException {
        if (FileUtils.isDirectory(s)) {
            return;
        }
        try {
            new MVStore.Builder().fileName(s).readOnly().encryptionKey(array).open().close();
        }
        catch (final IllegalStateException cause) {
            throw new SQLException("error decrypting file " + s, cause);
        }
        final String string = this.directory + "/temp.db";
        try (final FileChannel fileChannel = getFileChannel(s, "r", this.decryptKey);
             final InputStream inputStream = Channels.newInputStream(fileChannel)) {
            FileUtils.delete(string);
            try (final OutputStream outputStream = Channels.newOutputStream(getFileChannel(string, "rw", this.encryptKey))) {
                final byte[] array2 = new byte[4096];
                final long size;
                long b2 = size = fileChannel.size();
                long n = System.nanoTime();
                while (b2 > 0L) {
                    if (!b && System.nanoTime() - n > TimeUnit.SECONDS.toNanos(1L)) {
                        this.out.println(s + ": " + (100L - 100L * b2 / size) + "%");
                        n = System.nanoTime();
                    }
                    final int read = inputStream.read(array2, 0, (int)Math.min(array2.length, b2));
                    outputStream.write(array2, 0, read);
                    b2 -= read;
                }
            }
        }
        FileUtils.delete(s);
        FileUtils.move(string, s);
    }
    
    private static FileChannel getFileChannel(final String s, final String s2, final byte[] array) throws IOException {
        FileChannel open = FilePath.get(s).open(s2);
        if (array != null) {
            open = new FileEncrypt(s, array, open);
        }
        return open;
    }
}
