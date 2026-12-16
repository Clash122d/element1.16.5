// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.filter.FilterFactory;
import java.util.ArrayList;
import org.apache.pdfbox.filter.Filter;
import java.util.List;
import java.io.FilterOutputStream;
import org.apache.pdfbox.io.RandomAccessWrite;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import org.apache.pdfbox.io.IOUtils;
import java.io.OutputStream;
import org.apache.pdfbox.filter.DecodeOptions;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessInputStream;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.io.ScratchFile;
import org.apache.pdfbox.io.RandomAccess;
import java.io.Closeable;

public class COSStream extends COSDictionary implements Closeable
{
    private RandomAccess randomAccess;
    private final ScratchFile scratchFile;
    private boolean isWriting;
    private static final Log LOG;
    
    public COSStream() {
        this(ScratchFile.getMainMemoryOnlyInstance());
    }
    
    public COSStream(final ScratchFile scratchFile) {
        this.setInt(COSName.LENGTH, 0);
        this.scratchFile = ((scratchFile != null) ? scratchFile : ScratchFile.getMainMemoryOnlyInstance());
    }
    
    private void checkClosed() throws IOException {
        if (this.randomAccess != null && this.randomAccess.isClosed()) {
            throw new IOException("COSStream has been closed and cannot be read. Perhaps its enclosing PDDocument has been closed?");
        }
    }
    
    @Deprecated
    public InputStream getFilteredStream() throws IOException {
        return this.createRawInputStream();
    }
    
    private void ensureRandomAccessExists(final boolean forInputStream) throws IOException {
        if (this.randomAccess == null) {
            if (forInputStream && COSStream.LOG.isDebugEnabled()) {
                COSStream.LOG.debug("Create InputStream called without data being written before to stream.");
            }
            this.randomAccess = this.scratchFile.createBuffer();
        }
    }
    
    public InputStream createRawInputStream() throws IOException {
        this.checkClosed();
        if (this.isWriting) {
            throw new IllegalStateException("Cannot read while there is an open stream writer");
        }
        this.ensureRandomAccessExists(true);
        return new RandomAccessInputStream(this.randomAccess);
    }
    
    @Deprecated
    public InputStream getUnfilteredStream() throws IOException {
        return this.createInputStream();
    }
    
    public COSInputStream createInputStream() throws IOException {
        return this.createInputStream(DecodeOptions.DEFAULT);
    }
    
    public COSInputStream createInputStream(final DecodeOptions options) throws IOException {
        this.checkClosed();
        if (this.isWriting) {
            throw new IllegalStateException("Cannot read while there is an open stream writer");
        }
        this.ensureRandomAccessExists(true);
        final InputStream input = new RandomAccessInputStream(this.randomAccess);
        return COSInputStream.create(this.getFilterList(), this, input, this.scratchFile, options);
    }
    
    @Deprecated
    public OutputStream createUnfilteredStream() throws IOException {
        return this.createOutputStream();
    }
    
    public OutputStream createOutputStream() throws IOException {
        return this.createOutputStream(null);
    }
    
    public OutputStream createOutputStream(final COSBase filters) throws IOException {
        this.checkClosed();
        if (this.isWriting) {
            throw new IllegalStateException("Cannot have more than one open stream writer.");
        }
        if (filters != null) {
            this.setItem(COSName.FILTER, filters);
        }
        IOUtils.closeQuietly(this.randomAccess);
        this.randomAccess = this.scratchFile.createBuffer();
        final OutputStream randomOut = new RandomAccessOutputStream(this.randomAccess);
        final OutputStream cosOut = new COSOutputStream(this.getFilterList(), this, randomOut, this.scratchFile);
        this.isWriting = true;
        return new FilterOutputStream(cosOut) {
            @Override
            public void write(final byte[] b, final int off, final int len) throws IOException {
                this.out.write(b, off, len);
            }
            
            @Override
            public void close() throws IOException {
                super.close();
                COSStream.this.setInt(COSName.LENGTH, (int)COSStream.this.randomAccess.length());
                COSStream.this.isWriting = false;
            }
        };
    }
    
    @Deprecated
    public OutputStream createFilteredStream() throws IOException {
        return this.createRawOutputStream();
    }
    
    public OutputStream createRawOutputStream() throws IOException {
        this.checkClosed();
        if (this.isWriting) {
            throw new IllegalStateException("Cannot have more than one open stream writer.");
        }
        IOUtils.closeQuietly(this.randomAccess);
        this.randomAccess = this.scratchFile.createBuffer();
        final OutputStream out = new RandomAccessOutputStream(this.randomAccess);
        this.isWriting = true;
        return new FilterOutputStream(out) {
            @Override
            public void write(final byte[] b, final int off, final int len) throws IOException {
                this.out.write(b, off, len);
            }
            
            @Override
            public void close() throws IOException {
                super.close();
                COSStream.this.setInt(COSName.LENGTH, (int)COSStream.this.randomAccess.length());
                COSStream.this.isWriting = false;
            }
        };
    }
    
    private List<Filter> getFilterList() throws IOException {
        final List<Filter> filterList = new ArrayList<Filter>();
        final COSBase filters = this.getFilters();
        if (filters instanceof COSName) {
            filterList.add(FilterFactory.INSTANCE.getFilter((COSName)filters));
        }
        else if (filters instanceof COSArray) {
            final COSArray filterArray = (COSArray)filters;
            for (int i = 0; i < filterArray.size(); ++i) {
                final COSName filterName = (COSName)filterArray.get(i);
                filterList.add(FilterFactory.INSTANCE.getFilter(filterName));
            }
        }
        return filterList;
    }
    
    public long getLength() {
        if (this.isWriting) {
            throw new IllegalStateException("There is an open OutputStream associated with this COSStream. It must be closed before queryinglength of this COSStream.");
        }
        return this.getInt(COSName.LENGTH, 0);
    }
    
    public COSBase getFilters() {
        return this.getDictionaryObject(COSName.FILTER);
    }
    
    @Deprecated
    public void setFilters(final COSBase filters) throws IOException {
        this.setItem(COSName.FILTER, filters);
    }
    
    @Deprecated
    public String getString() {
        return this.toTextString();
    }
    
    public String toTextString() {
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        InputStream input = null;
        try {
            input = this.createInputStream();
            IOUtils.copy(input, out);
        }
        catch (final IOException e) {
            return "";
        }
        finally {
            IOUtils.closeQuietly(input);
        }
        final COSString string = new COSString(out.toByteArray());
        return string.getString();
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return visitor.visitFromStream(this);
    }
    
    @Override
    public void close() throws IOException {
        if (this.randomAccess != null) {
            this.randomAccess.close();
        }
    }
    
    static {
        LOG = LogFactory.getLog(COSStream.class);
    }
}
