// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.io.IOException;
import java.nio.channels.OverlappingFileLockException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;
import ru.elementcraft.commons.__libraries__.h2.mvstore.cache.FilePathCache;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt.FileEncrypt;
import ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt.FilePathEncrypt;
import java.nio.ByteBuffer;
import java.nio.channels.FileLock;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicLong;

public class FileStore
{
    protected final AtomicLong readCount;
    protected final AtomicLong readBytes;
    protected final AtomicLong writeCount;
    protected final AtomicLong writeBytes;
    protected final FreeSpaceBitSet freeSpace;
    private String fileName;
    private boolean readOnly;
    protected long fileSize;
    private FileChannel file;
    private FileChannel encryptedFile;
    private FileLock fileLock;
    
    public FileStore() {
        this.readCount = new AtomicLong();
        this.readBytes = new AtomicLong();
        this.writeCount = new AtomicLong();
        this.writeBytes = new AtomicLong();
        this.freeSpace = new FreeSpaceBitSet(2, 4096);
    }
    
    @Override
    public String toString() {
        return this.fileName;
    }
    
    public ByteBuffer readFully(final long n, final int capacity) {
        final ByteBuffer allocate = ByteBuffer.allocate(capacity);
        DataUtils.readFully(this.file, n, allocate);
        this.readCount.incrementAndGet();
        this.readBytes.addAndGet(capacity);
        return allocate;
    }
    
    public void writeFully(final long n, final ByteBuffer byteBuffer) {
        final int remaining = byteBuffer.remaining();
        this.fileSize = Math.max(this.fileSize, n + remaining);
        DataUtils.writeFully(this.file, n, byteBuffer);
        this.writeCount.incrementAndGet();
        this.writeBytes.addAndGet(remaining);
    }
    
    public void open(final String s, final boolean b, final char[] array) {
        this.open(s, b, (Function<FileChannel, FileChannel>)((array == null) ? null : (fileChannel2 -> new FileEncrypt(s2, FilePathEncrypt.getPasswordBytes(array2), fileChannel2))));
    }
    
    public FileStore open(final String s, final boolean b) {
        final FileStore fileStore = new FileStore();
        fileStore.open(s, b, (Function<FileChannel, FileChannel>)((this.encryptedFile == null) ? null : (fileChannel2 -> new FileEncrypt(s2, (FileEncrypt)this.file, fileChannel2))));
        return fileStore;
    }
    
    private void open(final String fileName, boolean readOnly, final Function<FileChannel, FileChannel> function) {
        if (this.file != null) {
            return;
        }
        FilePathCache.INSTANCE.getScheme();
        this.fileName = fileName;
        final FilePath value = FilePath.get(fileName);
        final FilePath parent = value.getParent();
        if (parent != null && !parent.exists()) {
            throw DataUtils.newIllegalArgumentException("Directory does not exist: {0}", parent);
        }
        if (value.exists() && !value.canWrite()) {
            readOnly = true;
        }
        this.readOnly = readOnly;
        try {
            this.file = value.open(readOnly ? "r" : "rw");
            if (function != null) {
                this.encryptedFile = this.file;
                this.file = function.apply(this.file);
            }
            try {
                if (readOnly) {
                    this.fileLock = this.file.tryLock(0L, Long.MAX_VALUE, true);
                }
                else {
                    this.fileLock = this.file.tryLock();
                }
            }
            catch (final OverlappingFileLockException ex) {
                throw DataUtils.newMVStoreException(7, "The file is locked: {0}", fileName, ex);
            }
            if (this.fileLock == null) {
                try {
                    this.close();
                }
                catch (final Exception ex2) {}
                throw DataUtils.newMVStoreException(7, "The file is locked: {0}", fileName);
            }
            this.fileSize = this.file.size();
        }
        catch (final IOException ex3) {
            try {
                this.close();
            }
            catch (final Exception ex4) {}
            throw DataUtils.newMVStoreException(1, "Could not open file {0}", fileName, ex3);
        }
    }
    
    public void close() {
        try {
            if (this.file != null && this.file.isOpen()) {
                if (this.fileLock != null) {
                    this.fileLock.release();
                }
                this.file.close();
            }
        }
        catch (final Exception ex) {
            throw DataUtils.newMVStoreException(2, "Closing failed for file {0}", this.fileName, ex);
        }
        finally {
            this.fileLock = null;
            this.file = null;
        }
    }
    
    public void sync() {
        if (this.file != null) {
            try {
                this.file.force(true);
            }
            catch (final IOException ex) {
                throw DataUtils.newMVStoreException(2, "Could not sync file {0}", this.fileName, ex);
            }
        }
    }
    
    public long size() {
        return this.fileSize;
    }
    
    public void truncate(final long n) {
        int n2 = 0;
        while (true) {
            try {
                this.writeCount.incrementAndGet();
                this.file.truncate(n);
                this.fileSize = Math.min(this.fileSize, n);
            }
            catch (final IOException ex) {
                if (++n2 == 10) {
                    throw DataUtils.newMVStoreException(2, "Could not truncate file {0} to size {1}", this.fileName, n, ex);
                }
                System.gc();
                Thread.yield();
                continue;
            }
            break;
        }
    }
    
    public FileChannel getFile() {
        return this.file;
    }
    
    public FileChannel getEncryptedFile() {
        return this.encryptedFile;
    }
    
    public long getWriteCount() {
        return this.writeCount.get();
    }
    
    public long getWriteBytes() {
        return this.writeBytes.get();
    }
    
    public long getReadCount() {
        return this.readCount.get();
    }
    
    public long getReadBytes() {
        return this.readBytes.get();
    }
    
    public boolean isReadOnly() {
        return this.readOnly;
    }
    
    public int getDefaultRetentionTime() {
        return 45000;
    }
    
    public void markUsed(final long n, final int n2) {
        this.freeSpace.markUsed(n, n2);
    }
    
    long allocate(final int n, final long n2, final long n3) {
        return this.freeSpace.allocate(n, n2, n3);
    }
    
    long predictAllocation(final int n, final long n2, final long n3) {
        return this.freeSpace.predictAllocation(n, n2, n3);
    }
    
    boolean isFragmented() {
        return this.freeSpace.isFragmented();
    }
    
    public void free(final long n, final int n2) {
        this.freeSpace.free(n, n2);
    }
    
    public int getFillRate() {
        return this.freeSpace.getFillRate();
    }
    
    public int getProjectedFillRate(final int n) {
        return this.freeSpace.getProjectedFillRate(n);
    }
    
    long getFirstFree() {
        return this.freeSpace.getFirstFree();
    }
    
    long getFileLengthInUse() {
        return this.freeSpace.getLastFree();
    }
    
    int getMovePriority(final int n) {
        return this.freeSpace.getMovePriority(n);
    }
    
    long getAfterLastBlock() {
        return this.freeSpace.getAfterLastBlock();
    }
    
    public void clear() {
        this.freeSpace.clear();
    }
    
    public String getFileName() {
        return this.fileName;
    }
}
