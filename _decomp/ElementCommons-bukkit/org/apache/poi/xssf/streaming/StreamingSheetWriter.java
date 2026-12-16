// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.streaming;

import org.apache.poi.util.POILogFactory;
import java.io.InputStream;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.io.File;
import java.io.OutputStream;
import java.io.IOException;
import org.apache.poi.util.POILogger;

public class StreamingSheetWriter extends SheetDataWriter
{
    private static final POILogger logger;
    
    public StreamingSheetWriter() throws IOException {
        throw new RuntimeException("StreamingSheetWriter requires OutputStream");
    }
    
    public StreamingSheetWriter(final OutputStream out) throws IOException {
        super(createWriter(out));
        StreamingSheetWriter.logger.log(1, "Preparing SSXSSF sheet writer");
    }
    
    @Override
    public File createTempFile() throws IOException {
        throw new RuntimeException("Not supported with StreamingSheetWriter");
    }
    
    @Override
    public Writer createWriter(final File fd) throws IOException {
        throw new RuntimeException("Not supported with StreamingSheetWriter");
    }
    
    protected static Writer createWriter(final OutputStream out) throws IOException {
        return new BufferedWriter(new OutputStreamWriter(out, "UTF-8"));
    }
    
    @Override
    public void close() throws IOException {
        this._out.flush();
    }
    
    @Override
    public InputStream getWorksheetXMLInputStream() throws IOException {
        throw new RuntimeException("Not supported with StreamingSheetWriter");
    }
    
    @Override
    boolean dispose() throws IOException {
        this._out.close();
        return true;
    }
    
    static {
        logger = POILogFactory.getLogger(StreamingSheetWriter.class);
    }
}
