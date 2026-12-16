// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.EOFException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

class ScratchFileBuffer implements RandomAccess
{
    private final int pageSize;
    private ScratchFile pageHandler;
    private long size;
    private int currentPagePositionInPageIndexes;
    private long currentPageOffset;
    private byte[] currentPage;
    private int positionInPage;
    private boolean currentPageContentChanged;
    private int[] pageIndexes;
    private int pageCount;
    private static final Log LOG;
    
    ScratchFileBuffer(final ScratchFile pageHandler) throws IOException {
        this.size = 0L;
        this.currentPageContentChanged = false;
        this.pageIndexes = new int[16];
        this.pageCount = 0;
        pageHandler.checkClosed();
        this.pageHandler = pageHandler;
        this.pageSize = this.pageHandler.getPageSize();
        this.addPage();
    }
    
    private void checkClosed() throws IOException {
        if (this.pageHandler == null) {
            throw new IOException("Buffer already closed");
        }
        this.pageHandler.checkClosed();
    }
    
    private void addPage() throws IOException {
        if (this.pageCount + 1 >= this.pageIndexes.length) {
            int newSize = this.pageIndexes.length * 2;
            if (newSize < this.pageIndexes.length) {
                if (this.pageIndexes.length == Integer.MAX_VALUE) {
                    throw new IOException("Maximum buffer size reached.");
                }
                newSize = Integer.MAX_VALUE;
            }
            final int[] newPageIndexes = new int[newSize];
            System.arraycopy(this.pageIndexes, 0, newPageIndexes, 0, this.pageCount);
            this.pageIndexes = newPageIndexes;
        }
        final int newPageIdx = this.pageHandler.getNewPage();
        this.pageIndexes[this.pageCount] = newPageIdx;
        this.currentPagePositionInPageIndexes = this.pageCount;
        this.currentPageOffset = this.pageCount * (long)this.pageSize;
        ++this.pageCount;
        this.currentPage = new byte[this.pageSize];
        this.positionInPage = 0;
    }
    
    @Override
    public long length() throws IOException {
        return this.size;
    }
    
    private boolean ensureAvailableBytesInPage(final boolean addNewPageIfNeeded) throws IOException {
        if (this.positionInPage >= this.pageSize) {
            if (this.currentPageContentChanged) {
                this.pageHandler.writePage(this.pageIndexes[this.currentPagePositionInPageIndexes], this.currentPage);
                this.currentPageContentChanged = false;
            }
            if (this.currentPagePositionInPageIndexes + 1 < this.pageCount) {
                this.currentPage = this.pageHandler.readPage(this.pageIndexes[++this.currentPagePositionInPageIndexes]);
                this.currentPageOffset = this.currentPagePositionInPageIndexes * (long)this.pageSize;
                this.positionInPage = 0;
            }
            else {
                if (!addNewPageIfNeeded) {
                    return false;
                }
                this.addPage();
            }
        }
        return true;
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.checkClosed();
        this.ensureAvailableBytesInPage(true);
        this.currentPage[this.positionInPage++] = (byte)b;
        this.currentPageContentChanged = true;
        if (this.currentPageOffset + this.positionInPage > this.size) {
            this.size = this.currentPageOffset + this.positionInPage;
        }
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.checkClosed();
        int remain = len;
        int bOff = off;
        while (remain > 0) {
            this.ensureAvailableBytesInPage(true);
            final int bytesToWrite = Math.min(remain, this.pageSize - this.positionInPage);
            System.arraycopy(b, bOff, this.currentPage, this.positionInPage, bytesToWrite);
            this.positionInPage += bytesToWrite;
            this.currentPageContentChanged = true;
            bOff += bytesToWrite;
            remain -= bytesToWrite;
        }
        if (this.currentPageOffset + this.positionInPage > this.size) {
            this.size = this.currentPageOffset + this.positionInPage;
        }
    }
    
    @Override
    public final void clear() throws IOException {
        this.checkClosed();
        this.pageHandler.markPagesAsFree(this.pageIndexes, 1, this.pageCount - 1);
        this.pageCount = 1;
        if (this.currentPagePositionInPageIndexes > 0) {
            this.currentPage = this.pageHandler.readPage(this.pageIndexes[0]);
            this.currentPagePositionInPageIndexes = 0;
            this.currentPageOffset = 0L;
        }
        this.positionInPage = 0;
        this.size = 0L;
        this.currentPageContentChanged = false;
    }
    
    @Override
    public long getPosition() throws IOException {
        this.checkClosed();
        return this.currentPageOffset + this.positionInPage;
    }
    
    @Override
    public void seek(final long seekToPosition) throws IOException {
        this.checkClosed();
        if (seekToPosition > this.size) {
            throw new EOFException();
        }
        if (seekToPosition < 0L) {
            throw new IOException("Negative seek offset: " + seekToPosition);
        }
        if (seekToPosition >= this.currentPageOffset && seekToPosition <= this.currentPageOffset + this.pageSize) {
            this.positionInPage = (int)(seekToPosition - this.currentPageOffset);
        }
        else {
            if (this.currentPageContentChanged) {
                this.pageHandler.writePage(this.pageIndexes[this.currentPagePositionInPageIndexes], this.currentPage);
                this.currentPageContentChanged = false;
            }
            int newPagePosition = (int)(seekToPosition / this.pageSize);
            if (seekToPosition % this.pageSize == 0L && seekToPosition == this.size) {
                --newPagePosition;
            }
            this.currentPage = this.pageHandler.readPage(this.pageIndexes[newPagePosition]);
            this.currentPagePositionInPageIndexes = newPagePosition;
            this.currentPageOffset = this.currentPagePositionInPageIndexes * (long)this.pageSize;
            this.positionInPage = (int)(seekToPosition - this.currentPageOffset);
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.pageHandler == null;
    }
    
    @Override
    public int peek() throws IOException {
        final int result = this.read();
        if (result != -1) {
            this.rewind(1);
        }
        return result;
    }
    
    @Override
    public void rewind(final int bytes) throws IOException {
        this.seek(this.currentPageOffset + this.positionInPage - bytes);
    }
    
    @Override
    public byte[] readFully(final int len) throws IOException {
        final byte[] b = new byte[len];
        int n = 0;
        do {
            final int count = this.read(b, n, len - n);
            if (count < 0) {
                throw new EOFException();
            }
            n += count;
        } while (n < len);
        return b;
    }
    
    @Override
    public boolean isEOF() throws IOException {
        this.checkClosed();
        return this.currentPageOffset + this.positionInPage >= this.size;
    }
    
    @Override
    public int available() throws IOException {
        this.checkClosed();
        return (int)Math.min(this.size - (this.currentPageOffset + this.positionInPage), 2147483647L);
    }
    
    @Override
    public int read() throws IOException {
        this.checkClosed();
        if (this.currentPageOffset + this.positionInPage >= this.size) {
            return -1;
        }
        if (!this.ensureAvailableBytesInPage(false)) {
            throw new IOException("Unexpectedly no bytes available for read in buffer.");
        }
        return this.currentPage[this.positionInPage++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        return this.read(b, 0, b.length);
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        this.checkClosed();
        if (this.currentPageOffset + this.positionInPage >= this.size) {
            return -1;
        }
        int remain = (int)Math.min(len, this.size - (this.currentPageOffset + this.positionInPage));
        int totalBytesRead = 0;
        int bOff = off;
        while (remain > 0) {
            if (!this.ensureAvailableBytesInPage(false)) {
                throw new IOException("Unexpectedly no bytes available for read in buffer.");
            }
            final int readBytes = Math.min(remain, this.pageSize - this.positionInPage);
            System.arraycopy(this.currentPage, this.positionInPage, b, bOff, readBytes);
            this.positionInPage += readBytes;
            totalBytesRead += readBytes;
            bOff += readBytes;
            remain -= readBytes;
        }
        return totalBytesRead;
    }
    
    @Override
    public void close() throws IOException {
        if (this.pageHandler != null) {
            this.pageHandler.markPagesAsFree(this.pageIndexes, 0, this.pageCount);
            this.pageHandler = null;
            this.pageIndexes = null;
            this.currentPage = null;
            this.currentPageOffset = 0L;
            this.currentPagePositionInPageIndexes = -1;
            this.positionInPage = 0;
            this.size = 0L;
        }
    }
    
    @Override
    protected void finalize() throws Throwable {
        try {
            if (this.pageHandler != null && ScratchFileBuffer.LOG.isDebugEnabled()) {
                ScratchFileBuffer.LOG.debug("ScratchFileBuffer not closed!");
            }
            this.close();
        }
        finally {
            super.finalize();
        }
    }
    
    static {
        LOG = LogFactory.getLog(ScratchFileBuffer.class);
    }
}
