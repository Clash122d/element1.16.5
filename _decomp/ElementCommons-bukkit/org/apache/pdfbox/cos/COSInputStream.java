// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.util.Set;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccess;
import org.apache.pdfbox.io.RandomAccessInputStream;
import java.io.OutputStream;
import org.apache.pdfbox.io.RandomAccessWrite;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import java.util.Collection;
import java.util.HashSet;
import java.util.ArrayList;
import java.io.IOException;
import org.apache.pdfbox.filter.DecodeOptions;
import org.apache.pdfbox.io.ScratchFile;
import java.io.InputStream;
import org.apache.pdfbox.filter.Filter;
import org.apache.pdfbox.filter.DecodeResult;
import java.util.List;
import java.io.FilterInputStream;

public final class COSInputStream extends FilterInputStream
{
    private final List<DecodeResult> decodeResults;
    
    static COSInputStream create(final List<Filter> filters, final COSDictionary parameters, final InputStream in, final ScratchFile scratchFile) throws IOException {
        return create(filters, parameters, in, scratchFile, DecodeOptions.DEFAULT);
    }
    
    static COSInputStream create(final List<Filter> filters, final COSDictionary parameters, final InputStream in, final ScratchFile scratchFile, final DecodeOptions options) throws IOException {
        final List<DecodeResult> results = new ArrayList<DecodeResult>();
        InputStream input = in;
        if (!filters.isEmpty()) {
            final Set<Filter> filterSet = new HashSet<Filter>(filters);
            if (filterSet.size() != filters.size()) {
                throw new IOException("Duplicate");
            }
            for (int i = 0; i < filters.size(); ++i) {
                if (scratchFile != null) {
                    final RandomAccess buffer = scratchFile.createBuffer();
                    final DecodeResult result = filters.get(i).decode(input, new RandomAccessOutputStream(buffer), parameters, i, options);
                    results.add(result);
                    input = new RandomAccessInputStream(buffer) {
                        @Override
                        public void close() throws IOException {
                            buffer.close();
                        }
                    };
                }
                else {
                    final ByteArrayOutputStream output = new ByteArrayOutputStream();
                    final DecodeResult result = filters.get(i).decode(input, output, parameters, i, options);
                    results.add(result);
                    input = new ByteArrayInputStream(output.toByteArray());
                }
            }
        }
        return new COSInputStream(input, results);
    }
    
    private COSInputStream(final InputStream input, final List<DecodeResult> decodeResults) {
        super(input);
        this.decodeResults = decodeResults;
    }
    
    public DecodeResult getDecodeResult() {
        if (this.decodeResults.isEmpty()) {
            return DecodeResult.DEFAULT;
        }
        return this.decodeResults.get(this.decodeResults.size() - 1);
    }
}
