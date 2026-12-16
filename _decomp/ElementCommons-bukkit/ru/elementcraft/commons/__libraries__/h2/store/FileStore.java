// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.security.SecureFileStore;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.nio.channels.FileLock;
import java.lang.ref.Reference;
import java.nio.channels.FileChannel;

public class FileStore
{
    public static final int HEADER_LENGTH = 48;
    private static final String HEADER;
    private static final boolean ASSERT;
    protected String name;
    private final DataHandler handler;
    private FileChannel file;
    private long filePos;
    private long fileLength;
    private Reference<?> autoDeleteReference;
    private boolean checkedWriting;
    private final String mode;
    private FileLock lock;
    
    protected FileStore(final DataHandler handler, final String s, String s2) {
        this.checkedWriting = true;
        this.handler = handler;
        this.name = s;
        try {
            final boolean exists = FileUtils.exists(s);
            if (exists && !FileUtils.canWrite(s)) {
                s2 = "r";
            }
            else {
                FileUtils.createDirectories(FileUtils.getParent(s));
            }
            this.file = FileUtils.open(s, s2);
            if (exists) {
                this.fileLength = this.file.size();
            }
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, "name: " + s + " mode: " + s2);
        }
        this.mode = s2;
    }
    
    public static FileStore open(final DataHandler dataHandler, final String s, final String s2) {
        return open(dataHandler, s, s2, null, null, 0);
    }
    
    public static FileStore open(final DataHandler dataHandler, final String s, final String s2, final String s3, final byte[] array) {
        return open(dataHandler, s, s2, s3, array, 1024);
    }
    
    public static FileStore open(final DataHandler dataHandler, final String s, final String s2, final String s3, final byte[] array, final int n) {
        FileStore fileStore;
        if (s3 == null) {
            fileStore = new FileStore(dataHandler, s, s2);
        }
        else {
            fileStore = new SecureFileStore(dataHandler, s, s2, s3, array, n);
        }
        return fileStore;
    }
    
    protected byte[] generateSalt() {
        return FileStore.HEADER.getBytes(StandardCharsets.UTF_8);
    }
    
    protected void initKey(final byte[] array) {
    }
    
    public void setCheckedWriting(final boolean checkedWriting) {
        this.checkedWriting = checkedWriting;
    }
    
    private void checkWritingAllowed() {
        if (this.handler != null && this.checkedWriting) {
            this.handler.checkWritingAllowed();
        }
    }
    
    private void checkPowerOff() {
        if (this.handler != null) {
            this.handler.checkPowerOff();
        }
    }
    
    public void init() {
        final int n = 16;
        final byte[] bytes = FileStore.HEADER.getBytes(StandardCharsets.UTF_8);
        if (this.length() < 48L) {
            this.checkedWriting = false;
            this.writeDirect(bytes, 0, n);
            final byte[] generateSalt = this.generateSalt();
            this.writeDirect(generateSalt, 0, n);
            this.initKey(generateSalt);
            this.write(bytes, 0, n);
            this.checkedWriting = true;
        }
        else {
            this.seek(0L);
            final byte[] array = new byte[n];
            this.readFullyDirect(array, 0, n);
            if (!Arrays.equals(array, bytes)) {
                throw DbException.get(90048, this.name);
            }
            final byte[] array2 = new byte[n];
            this.readFullyDirect(array2, 0, n);
            this.initKey(array2);
            this.readFully(array, 0, 16);
            if (!Arrays.equals(array, bytes)) {
                throw DbException.get(90049, this.name);
            }
        }
    }
    
    public void close() {
        if (this.file != null) {
            try {
                trace("close", this.name, this.file);
                this.file.close();
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, this.name);
            }
            finally {
                this.file = null;
            }
        }
    }
    
    public void closeSilently() {
        try {
            this.close();
        }
        catch (final Exception ex) {}
    }
    
    public void closeAndDeleteSilently() {
        if (this.file != null) {
            this.closeSilently();
            this.handler.getTempFileDeleter().deleteFile(this.autoDeleteReference, this.name);
            this.name = null;
        }
    }
    
    public void readFullyDirect(final byte[] array, final int n, final int n2) {
        this.readFully(array, n, n2);
    }
    
    public void readFully(final byte[] array, final int offset, final int n) {
        if (n < 0 || n % 16 != 0) {
            throw DbException.getInternalError("unaligned read " + this.name + " len " + n);
        }
        this.checkPowerOff();
        try {
            FileUtils.readFully(this.file, ByteBuffer.wrap(array, offset, n));
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, this.name);
        }
        this.filePos += n;
    }
    
    public void seek(final long n) {
        if (n % 16L != 0L) {
            throw DbException.getInternalError("unaligned seek " + this.name + " pos " + n);
        }
        try {
            if (n != this.filePos) {
                this.file.position(n);
                this.filePos = n;
            }
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, this.name);
        }
    }
    
    protected void writeDirect(final byte[] array, final int n, final int n2) {
        this.write(array, n, n2);
    }
    
    public void write(final byte[] array, final int offset, final int n) {
        if (n < 0 || n % 16 != 0) {
            throw DbException.getInternalError("unaligned write " + this.name + " len " + n);
        }
        this.checkWritingAllowed();
        this.checkPowerOff();
        try {
            FileUtils.writeFully(this.file, ByteBuffer.wrap(array, offset, n));
        }
        catch (final IOException ex) {
            this.closeFileSilently();
            throw DbException.convertIOException(ex, this.name);
        }
        this.filePos += n;
        this.fileLength = Math.max(this.filePos, this.fileLength);
    }
    
    public void setLength(final long n) {
        if (n % 16L != 0L) {
            throw DbException.getInternalError("unaligned setLength " + this.name + " pos " + n);
        }
        this.checkPowerOff();
        this.checkWritingAllowed();
        try {
            if (n > this.fileLength) {
                final long filePos = this.filePos;
                this.file.position(n - 1L);
                FileUtils.writeFully(this.file, ByteBuffer.wrap(new byte[1]));
                this.file.position(filePos);
            }
            else {
                this.file.truncate(n);
            }
            this.fileLength = n;
        }
        catch (final IOException ex) {
            this.closeFileSilently();
            throw DbException.convertIOException(ex, this.name);
        }
    }
    
    public long length() {
        long n = this.fileLength;
        if (FileStore.ASSERT) {
            try {
                n = this.file.size();
                if (n != this.fileLength) {
                    throw DbException.getInternalError("file " + this.name + " length " + n + " expected " + this.fileLength);
                }
                if (n % 16L != 0L) {
                    final long fileLength = n + 16L - n % 16L;
                    this.file.truncate(fileLength);
                    this.fileLength = fileLength;
                    throw DbException.getInternalError("unaligned file length " + this.name + " len " + n);
                }
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, this.name);
            }
        }
        return n;
    }
    
    public long getFilePointer() {
        if (FileStore.ASSERT) {
            try {
                if (this.file.position() != this.filePos) {
                    throw DbException.getInternalError(this.file.position() + " " + this.filePos);
                }
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, this.name);
            }
        }
        return this.filePos;
    }
    
    public void sync() {
        try {
            this.file.force(true);
        }
        catch (final IOException ex) {
            this.closeFileSilently();
            throw DbException.convertIOException(ex, this.name);
        }
    }
    
    public void autoDelete() {
        if (this.autoDeleteReference == null) {
            this.autoDeleteReference = this.handler.getTempFileDeleter().addFile(this.name, this);
        }
    }
    
    public void stopAutoDelete() {
        this.handler.getTempFileDeleter().stopAutoDelete(this.autoDeleteReference, this.name);
        this.autoDeleteReference = null;
    }
    
    public void closeFile() throws IOException {
        this.file.close();
        this.file = null;
    }
    
    private void closeFileSilently() {
        try {
            this.file.close();
        }
        catch (final IOException ex) {}
    }
    
    public void openFile() throws IOException {
        if (this.file == null) {
            (this.file = FileUtils.open(this.name, this.mode)).position(this.filePos);
        }
    }
    
    private static void trace(final String str, final String str2, final Object obj) {
        if (SysProperties.TRACE_IO) {
            System.out.println("FileStore." + str + " " + str2 + " " + obj);
        }
    }
    
    public synchronized boolean tryLock() {
        try {
            this.lock = this.file.tryLock();
            return this.lock != null;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public synchronized void releaseLock() {
        if (this.file != null && this.lock != null) {
            try {
                this.lock.release();
            }
            catch (final Exception ex) {}
            this.lock = null;
        }
    }
    
    static {
        HEADER = "-- H2 0.5/B --      ".substring(0, 15) + "\n";
        boolean assert1 = false;
        assert assert1 = true;
        ASSERT = assert1;
    }
}
