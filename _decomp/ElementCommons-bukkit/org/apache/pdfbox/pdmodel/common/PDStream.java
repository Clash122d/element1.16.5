// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import java.util.Map;
import org.apache.pdfbox.filter.Filter;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.filter.FilterFactory;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.filter.DecodeOptions;
import org.apache.pdfbox.cos.COSInputStream;
import java.util.List;
import java.util.ArrayList;
import java.io.Closeable;
import java.io.OutputStream;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSStream;

public class PDStream implements COSObjectable
{
    private final COSStream stream;
    
    public PDStream(final PDDocument document) {
        this.stream = document.getDocument().createCOSStream();
    }
    
    public PDStream(final COSDocument document) {
        this.stream = document.createCOSStream();
    }
    
    public PDStream(final COSStream str) {
        this.stream = str;
    }
    
    public PDStream(final PDDocument doc, final InputStream input) throws IOException {
        this(doc, input, (COSBase)null);
    }
    
    public PDStream(final PDDocument doc, final InputStream input, final COSName filter) throws IOException {
        this(doc, input, (COSBase)filter);
    }
    
    public PDStream(final PDDocument doc, final InputStream input, final COSArray filters) throws IOException {
        this(doc, input, (COSBase)filters);
    }
    
    private PDStream(final PDDocument doc, final InputStream input, final COSBase filters) throws IOException {
        OutputStream output = null;
        try {
            this.stream = doc.getDocument().createCOSStream();
            output = this.stream.createOutputStream(filters);
            IOUtils.copy(input, output);
        }
        finally {
            if (output != null) {
                output.close();
            }
            if (input != null) {
                input.close();
            }
        }
    }
    
    @Deprecated
    public void addCompression() {
        List<COSName> filters = this.getFilters();
        if (filters == null) {
            if (this.stream.getLength() > 0L) {
                OutputStream out = null;
                try {
                    final byte[] bytes = IOUtils.toByteArray(this.stream.createInputStream());
                    out = this.stream.createOutputStream(COSName.FLATE_DECODE);
                    out.write(bytes);
                }
                catch (final IOException e) {
                    throw new RuntimeException(e);
                }
                finally {
                    IOUtils.closeQuietly(out);
                }
            }
            else {
                filters = new ArrayList<COSName>();
                filters.add(COSName.FLATE_DECODE);
                this.setFilters(filters);
            }
        }
    }
    
    @Override
    public COSStream getCOSObject() {
        return this.stream;
    }
    
    public OutputStream createOutputStream() throws IOException {
        return this.stream.createOutputStream();
    }
    
    public OutputStream createOutputStream(final COSName filter) throws IOException {
        return this.stream.createOutputStream(filter);
    }
    
    public COSInputStream createInputStream() throws IOException {
        return this.stream.createInputStream();
    }
    
    public COSInputStream createInputStream(final DecodeOptions options) throws IOException {
        return this.stream.createInputStream(options);
    }
    
    public InputStream createInputStream(final List<String> stopFilters) throws IOException {
        InputStream is = this.stream.createRawInputStream();
        final ByteArrayOutputStream os = new ByteArrayOutputStream();
        final List<COSName> filters = this.getFilters();
        if (filters != null) {
            for (int i = 0; i < filters.size(); ++i) {
                final COSName nextFilter = filters.get(i);
                if (stopFilters != null && stopFilters.contains(nextFilter.getName())) {
                    break;
                }
                final Filter filter = FilterFactory.INSTANCE.getFilter(nextFilter);
                filter.decode(is, os, this.stream, i);
                IOUtils.closeQuietly(is);
                is = new ByteArrayInputStream(os.toByteArray());
                os.reset();
            }
        }
        return is;
    }
    
    @Deprecated
    public COSStream getStream() {
        return this.stream;
    }
    
    public int getLength() {
        return this.stream.getInt(COSName.LENGTH, 0);
    }
    
    public List<COSName> getFilters() {
        List<COSName> retval = null;
        final COSBase filters = this.stream.getFilters();
        if (filters instanceof COSName) {
            final COSName name = (COSName)filters;
            retval = new COSArrayList<COSName>(name, name, this.stream, COSName.FILTER);
        }
        else if (filters instanceof COSArray) {
            retval = (List<COSName>)((COSArray)filters).toList();
        }
        return retval;
    }
    
    public void setFilters(final List<COSName> filters) {
        final COSBase obj = COSArrayList.converterToCOSArray(filters);
        this.stream.setItem(COSName.FILTER, obj);
    }
    
    public List<Object> getDecodeParms() throws IOException {
        List<Object> retval = null;
        COSBase dp = this.stream.getDictionaryObject(COSName.DECODE_PARMS);
        if (dp == null) {
            dp = this.stream.getDictionaryObject(COSName.DP);
        }
        if (dp instanceof COSDictionary) {
            final Map<?, ?> map = COSDictionaryMap.convertBasicTypesToMap((COSDictionary)dp);
            retval = new COSArrayList<Object>(map, dp, this.stream, COSName.DECODE_PARMS);
        }
        else if (dp instanceof COSArray) {
            final COSArray array = (COSArray)dp;
            final List<Object> actuals = new ArrayList<Object>();
            for (int i = 0; i < array.size(); ++i) {
                actuals.add(COSDictionaryMap.convertBasicTypesToMap((COSDictionary)array.getObject(i)));
            }
            retval = new COSArrayList<Object>(actuals, array);
        }
        return retval;
    }
    
    public void setDecodeParms(final List<?> decodeParams) {
        this.stream.setItem(COSName.DECODE_PARMS, COSArrayList.converterToCOSArray(decodeParams));
    }
    
    public PDFileSpecification getFile() throws IOException {
        final COSBase f = this.stream.getDictionaryObject(COSName.F);
        return PDFileSpecification.createFS(f);
    }
    
    public void setFile(final PDFileSpecification f) {
        this.stream.setItem(COSName.F, f);
    }
    
    public List<String> getFileFilters() {
        List<String> retval = null;
        final COSBase filters = this.stream.getDictionaryObject(COSName.F_FILTER);
        if (filters instanceof COSName) {
            final COSName name = (COSName)filters;
            retval = new COSArrayList<String>(name.getName(), name, this.stream, COSName.F_FILTER);
        }
        else if (filters instanceof COSArray) {
            retval = COSArrayList.convertCOSNameCOSArrayToList((COSArray)filters);
        }
        return retval;
    }
    
    public void setFileFilters(final List<String> filters) {
        final COSBase obj = COSArrayList.convertStringListToCOSNameCOSArray(filters);
        this.stream.setItem(COSName.F_FILTER, obj);
    }
    
    public List<Object> getFileDecodeParams() throws IOException {
        List<Object> retval = null;
        final COSBase dp = this.stream.getDictionaryObject(COSName.F_DECODE_PARMS);
        if (dp instanceof COSDictionary) {
            final Map<?, ?> map = COSDictionaryMap.convertBasicTypesToMap((COSDictionary)dp);
            retval = new COSArrayList<Object>(map, dp, this.stream, COSName.F_DECODE_PARMS);
        }
        else if (dp instanceof COSArray) {
            final COSArray array = (COSArray)dp;
            final List<Object> actuals = new ArrayList<Object>();
            for (int i = 0; i < array.size(); ++i) {
                actuals.add(COSDictionaryMap.convertBasicTypesToMap((COSDictionary)array.getObject(i)));
            }
            retval = new COSArrayList<Object>(actuals, array);
        }
        return retval;
    }
    
    public void setFileDecodeParams(final List<?> decodeParams) {
        this.stream.setItem("FDecodeParams", COSArrayList.converterToCOSArray(decodeParams));
    }
    
    public byte[] toByteArray() throws IOException {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        InputStream is = null;
        try {
            is = this.createInputStream();
            IOUtils.copy(is, output);
        }
        finally {
            if (is != null) {
                is.close();
            }
        }
        return output.toByteArray();
    }
    
    public PDMetadata getMetadata() {
        PDMetadata retval = null;
        final COSBase mdStream = this.stream.getDictionaryObject(COSName.METADATA);
        if (mdStream != null) {
            if (mdStream instanceof COSStream) {
                retval = new PDMetadata((COSStream)mdStream);
            }
            else if (!(mdStream instanceof COSNull)) {
                throw new IllegalStateException("Expected a COSStream but was a " + mdStream.getClass().getSimpleName());
            }
        }
        return retval;
    }
    
    public void setMetadata(final PDMetadata meta) {
        this.stream.setItem(COSName.METADATA, meta);
    }
    
    public int getDecodedStreamLength() {
        return this.stream.getInt(COSName.DL);
    }
    
    public void setDecodedStreamLength(final int decodedStreamLength) {
        this.stream.setInt(COSName.DL, decodedStreamLength);
    }
}
