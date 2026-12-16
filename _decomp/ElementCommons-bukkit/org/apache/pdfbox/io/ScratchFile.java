// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.InputStream;
import java.io.IOException;
import java.util.BitSet;
import java.io.RandomAccessFile;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.io.Closeable;

public class ScratchFile implements Closeable
{
    private static final Log LOG;
    private static final int ENLARGE_PAGE_COUNT = 16;
    private static final int INIT_UNRESTRICTED_MAINMEM_PAGECOUNT = 100000;
    private static final int PAGE_SIZE = 4096;
    private final Object ioLock;
    private final File scratchFileDirectory;
    private File file;
    private RandomAccessFile raf;
    private volatile int pageCount;
    private final BitSet freePages;
    private volatile byte[][] inMemoryPages;
    private final int inMemoryMaxPageCount;
    private final int maxPageCount;
    private final boolean useScratchFile;
    private final boolean maxMainMemoryIsRestricted;
    private volatile boolean isClosed;
    
    public ScratchFile(final File scratchFileDirectory) throws IOException {
        this(MemoryUsageSetting.setupTempFileOnly().setTempDir(scratchFileDirectory));
    }
    
    public ScratchFile(final MemoryUsageSetting memUsageSetting) throws IOException {
        this.ioLock = new Object();
        this.pageCount = 0;
        this.freePages = new BitSet();
        this.isClosed = false;
        this.maxMainMemoryIsRestricted = (!memUsageSetting.useMainMemory() || memUsageSetting.isMainMemoryRestricted());
        this.useScratchFile = (this.maxMainMemoryIsRestricted && memUsageSetting.useTempFile());
        this.scratchFileDirectory = (this.useScratchFile ? memUsageSetting.getTempDir() : null);
        if (this.scratchFileDirectory != null && !this.scratchFileDirectory.isDirectory()) {
            throw new IOException("Scratch file directory does not exist: " + this.scratchFileDirectory);
        }
        this.maxPageCount = (memUsageSetting.isStorageRestricted() ? ((int)Math.min(2147483647L, memUsageSetting.getMaxStorageBytes() / 4096L)) : Integer.MAX_VALUE);
        this.inMemoryMaxPageCount = (memUsageSetting.useMainMemory() ? (memUsageSetting.isMainMemoryRestricted() ? ((int)Math.min(2147483647L, memUsageSetting.getMaxMainMemoryBytes() / 4096L)) : Integer.MAX_VALUE) : 0);
        this.inMemoryPages = new byte[this.maxMainMemoryIsRestricted ? this.inMemoryMaxPageCount : 100000][];
        this.freePages.set(0, this.inMemoryPages.length);
    }
    
    public static ScratchFile getMainMemoryOnlyInstance() {
        try {
            return new ScratchFile(MemoryUsageSetting.setupMainMemoryOnly());
        }
        catch (final IOException ioe) {
            ScratchFile.LOG.error("Unexpected exception occurred creating main memory scratch file instance: " + ioe.getMessage());
            return null;
        }
    }
    
    int getNewPage() throws IOException {
        synchronized (this.freePages) {
            int idx = this.freePages.nextSetBit(0);
            if (idx < 0) {
                this.enlarge();
                idx = this.freePages.nextSetBit(0);
                if (idx < 0) {
                    throw new IOException("Maximum allowed scratch file memory exceeded.");
                }
            }
            this.freePages.clear(idx);
            if (idx >= this.pageCount) {
                this.pageCount = idx + 1;
            }
            return idx;
        }
    }
    
    private void enlarge() throws IOException {
        synchronized (this.ioLock) {
            this.checkClosed();
            if (this.pageCount >= this.maxPageCount) {
                return;
            }
            if (this.useScratchFile) {
                if (this.raf == null) {
                    this.file = File.createTempFile("PDFBox", ".tmp", this.scratchFileDirectory);
                    try {
                        this.raf = new RandomAccessFile(this.file, "rw");
                    }
                    catch (final IOException e) {
                        if (!this.file.delete()) {
                            ScratchFile.LOG.warn("Error deleting scratch file: " + this.file.getAbsolutePath());
                        }
                        throw e;
                    }
                }
                long fileLen = this.raf.length();
                final long expectedFileLen = (this.pageCount - (long)this.inMemoryMaxPageCount) * 4096L;
                if (expectedFileLen != fileLen) {
                    throw new IOException("Expected scratch file size of " + expectedFileLen + " but found " + fileLen + " in file " + this.file);
                }
                if (this.pageCount + 16 > this.pageCount) {
                    if (ScratchFile.LOG.isDebugEnabled()) {
                        ScratchFile.LOG.debug("file: " + this.file);
                        ScratchFile.LOG.debug("fileLen before: " + fileLen + ", raf length: " + this.raf.length() + ", file length: " + this.file.length());
                    }
                    fileLen += 65536L;
                    this.raf.setLength(fileLen);
                    if (ScratchFile.LOG.isDebugEnabled()) {
                        ScratchFile.LOG.debug("fileLen after1: " + fileLen + ", raf length: " + this.raf.length() + ", file length: " + this.file.length());
                    }
                    if (fileLen != this.raf.length()) {
                        final long origFilePointer = this.raf.getFilePointer();
                        this.raf.seek(fileLen - 1L);
                        this.raf.write(0);
                        this.raf.seek(origFilePointer);
                        ScratchFile.LOG.debug("fileLen after2:  " + fileLen + ", raf length: " + this.raf.length() + ", file length: " + this.file.length());
                    }
                    this.freePages.set(this.pageCount, this.pageCount + 16);
                }
            }
            else if (!this.maxMainMemoryIsRestricted) {
                final int oldSize = this.inMemoryPages.length;
                final int newSize = (int)Math.min(oldSize * 2L, 2147483647L);
                if (newSize > oldSize) {
                    final byte[][] newInMemoryPages = new byte[newSize][];
                    System.arraycopy(this.inMemoryPages, 0, newInMemoryPages, 0, oldSize);
                    this.inMemoryPages = newInMemoryPages;
                    this.freePages.set(oldSize, newSize);
                }
            }
        }
    }
    
    int getPageSize() {
        return 4096;
    }
    
    byte[] readPage(final int pageIdx) throws IOException {
        if (pageIdx < 0 || pageIdx >= this.pageCount) {
            this.checkClosed();
            throw new IOException("Page index out of range: " + pageIdx + ". Max value: " + (this.pageCount - 1));
        }
        if (pageIdx < this.inMemoryMaxPageCount) {
            final byte[] page = this.inMemoryPages[pageIdx];
            if (page == null) {
                this.checkClosed();
                throw new IOException("Requested page with index " + pageIdx + " was not written before.");
            }
            return page;
        }
        else {
            synchronized (this.ioLock) {
                if (this.raf == null) {
                    this.checkClosed();
                    throw new IOException("Missing scratch file to read page with index " + pageIdx + " from.");
                }
                final byte[] page2 = new byte[4096];
                this.raf.seek((pageIdx - (long)this.inMemoryMaxPageCount) * 4096L);
                this.raf.readFully(page2);
                return page2;
            }
        }
    }
    
    void writePage(final int pageIdx, final byte[] page) throws IOException {
        if (pageIdx < 0 || pageIdx >= this.pageCount) {
            this.checkClosed();
            throw new IOException("Page index out of range: " + pageIdx + ". Max value: " + (this.pageCount - 1));
        }
        if (page.length != 4096) {
            throw new IOException("Wrong page size to write: " + page.length + ". Expected: " + 4096);
        }
        if (pageIdx < this.inMemoryMaxPageCount) {
            if (this.maxMainMemoryIsRestricted) {
                this.inMemoryPages[pageIdx] = page;
            }
            else {
                synchronized (this.ioLock) {
                    this.inMemoryPages[pageIdx] = page;
                }
            }
            this.checkClosed();
        }
        else {
            synchronized (this.ioLock) {
                this.checkClosed();
                this.raf.seek((pageIdx - (long)this.inMemoryMaxPageCount) * 4096L);
                this.raf.write(page);
            }
        }
    }
    
    void checkClosed() throws IOException {
        if (this.isClosed) {
            throw new IOException("Scratch file already closed");
        }
    }
    
    public RandomAccess createBuffer() throws IOException {
        return new ScratchFileBuffer(this);
    }
    
    public RandomAccess createBuffer(final InputStream input) throws IOException {
        final ScratchFileBuffer buf = new ScratchFileBuffer(this);
        final byte[] byteBuffer = new byte[8192];
        int bytesRead;
        while ((bytesRead = input.read(byteBuffer)) > -1) {
            buf.write(byteBuffer, 0, bytesRead);
        }
        buf.seek(0L);
        return buf;
    }
    
    void markPagesAsFree(final int[] pageIndexes, final int off, final int count) {
        synchronized (this.freePages) {
            for (int aIdx = off; aIdx < count; ++aIdx) {
                final int pageIdx = pageIndexes[aIdx];
                if (pageIdx >= 0 && pageIdx < this.pageCount && !this.freePages.get(pageIdx)) {
                    this.freePages.set(pageIdx);
                    if (pageIdx < this.inMemoryMaxPageCount) {
                        this.inMemoryPages[pageIdx] = null;
                    }
                }
            }
        }
    }
    
    @Override
    public void close() throws IOException {
        IOException ioexc = null;
        synchronized (this.ioLock) {
            if (this.isClosed) {
                return;
            }
            this.isClosed = true;
            if (this.raf != null) {
                try {
                    this.raf.close();
                }
                catch (final IOException ioe) {
                    ioexc = ioe;
                }
            }
            if (this.file != null && !this.file.delete() && this.file.exists() && ioexc == null) {
                ioexc = new IOException("Error deleting scratch file: " + this.file.getAbsolutePath());
            }
        }
        synchronized (this.freePages) {
            this.freePages.clear();
            this.pageCount = 0;
        }
        if (ioexc != null) {
            throw ioexc;
        }
    }
    
    static {
        LOG = LogFactory.getLog(ScratchFile.class);
    }
}
