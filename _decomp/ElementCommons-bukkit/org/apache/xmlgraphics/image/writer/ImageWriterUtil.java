// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer;

import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.File;
import java.awt.image.RenderedImage;

public final class ImageWriterUtil
{
    private ImageWriterUtil() {
    }
    
    public static void saveAsPNG(final RenderedImage bitmap, final File outputFile) throws IOException {
        saveAsPNG(bitmap, 96, outputFile);
    }
    
    public static void saveAsPNG(final RenderedImage bitmap, final int resolution, final File outputFile) throws IOException {
        saveAsFile(bitmap, resolution, outputFile, "image/png");
    }
    
    public static void saveAsFile(final RenderedImage bitmap, final int resolution, final File outputFile, final String mime) throws IOException {
        final OutputStream out = new FileOutputStream(outputFile);
        try {
            final ImageWriter writer = ImageWriterRegistry.getInstance().getWriterFor(mime);
            final ImageWriterParams params = new ImageWriterParams();
            params.setResolution(resolution);
            writer.writeImage(bitmap, out, params);
        }
        finally {
            IOUtils.closeQuietly(out);
        }
    }
}
