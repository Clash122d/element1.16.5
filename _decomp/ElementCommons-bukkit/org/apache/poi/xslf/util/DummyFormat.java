// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.util;

import java.io.FileOutputStream;
import java.io.File;
import java.io.IOException;
import java.awt.Graphics2D;
import java.io.UnsupportedEncodingException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayOutputStream;

public class DummyFormat implements OutputFormat
{
    private final ByteArrayOutputStream bos;
    private final DummyGraphics2d dummy2d;
    
    public DummyFormat() {
        try {
            this.bos = new ByteArrayOutputStream();
            this.dummy2d = new DummyGraphics2d(new PrintStream(this.bos, true, StandardCharsets.UTF_8.name()));
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public Graphics2D addSlide(final double width, final double height) throws IOException {
        this.bos.reset();
        return this.dummy2d;
    }
    
    @Override
    public void writeSlide(final MFProxy proxy, final File outFile) throws IOException {
        try (final FileOutputStream fos = new FileOutputStream(outFile)) {
            this.bos.writeTo(fos);
            this.bos.reset();
        }
    }
    
    @Override
    public void writeDocument(final MFProxy proxy, final File outFile) throws IOException {
    }
    
    @Override
    public void close() throws IOException {
        this.bos.reset();
    }
}
