// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.uri;

import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import java.io.OutputStream;
import org.apache.xmlgraphics.util.io.Base64EncodeStream;
import org.apache.xmlgraphics.util.WriterOutputStream;
import java.io.IOException;
import java.io.Writer;
import java.io.StringWriter;
import java.io.InputStream;

public final class DataURLUtil
{
    private DataURLUtil() {
    }
    
    public static String createDataURL(final InputStream in, final String mediatype) throws IOException {
        final StringWriter writer = new StringWriter();
        writeDataURL(in, mediatype, writer);
        return writer.toString();
    }
    
    public static void writeDataURL(final InputStream in, final String mediatype, final Writer writer) throws IOException {
        writer.write("data:");
        if (mediatype != null) {
            writer.write(mediatype);
        }
        writer.write(";base64,");
        final Base64EncodeStream out = new Base64EncodeStream(new WriterOutputStream(writer, "US-ASCII"), false);
        IOUtils.copy(in, out);
        out.close();
    }
}
