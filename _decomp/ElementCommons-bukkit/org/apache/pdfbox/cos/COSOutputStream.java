// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessWrite;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessInputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.io.RandomAccess;
import org.apache.pdfbox.io.ScratchFile;
import org.apache.pdfbox.filter.Filter;
import java.util.List;
import java.io.FilterOutputStream;

public final class COSOutputStream extends FilterOutputStream
{
    private final List<Filter> filters;
    private final COSDictionary parameters;
    private final ScratchFile scratchFile;
    private RandomAccess buffer;
    
    COSOutputStream(final List<Filter> filters, final COSDictionary parameters, final OutputStream output, final ScratchFile scratchFile) throws IOException {
        super(output);
        this.filters = filters;
        this.parameters = parameters;
        this.scratchFile = scratchFile;
        if (filters.isEmpty()) {
            this.buffer = null;
        }
        else {
            this.buffer = scratchFile.createBuffer();
        }
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        if (this.buffer != null) {
            this.buffer.write(b);
        }
        else {
            super.write(b);
        }
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        if (this.buffer != null) {
            this.buffer.write(b, off, len);
        }
        else {
            super.write(b, off, len);
        }
    }
    
    @Override
    public void write(final int b) throws IOException {
        if (this.buffer != null) {
            this.buffer.write(b);
        }
        else {
            super.write(b);
        }
    }
    
    @Override
    public void flush() throws IOException {
    }
    
    @Override
    public void close() throws IOException {
        try {
            if (this.buffer != null) {
                try {
                    for (int i = this.filters.size() - 1; i >= 0; --i) {
                        final InputStream unfilteredIn = new RandomAccessInputStream(this.buffer);
                        try {
                            if (i == 0) {
                                this.filters.get(i).encode(unfilteredIn, this.out, this.parameters, i);
                            }
                            else {
                                RandomAccess filteredBuffer = this.scratchFile.createBuffer();
                                try {
                                    final OutputStream filteredOut = new RandomAccessOutputStream(filteredBuffer);
                                    try {
                                        this.filters.get(i).encode(unfilteredIn, filteredOut, this.parameters, i);
                                    }
                                    finally {
                                        filteredOut.close();
                                    }
                                    final RandomAccess tmpSwap = filteredBuffer;
                                    filteredBuffer = this.buffer;
                                    this.buffer = tmpSwap;
                                }
                                finally {
                                    filteredBuffer.close();
                                }
                            }
                        }
                        finally {
                            unfilteredIn.close();
                        }
                    }
                }
                finally {
                    this.buffer.close();
                    this.buffer = null;
                }
            }
        }
        finally {
            super.close();
        }
    }
}
