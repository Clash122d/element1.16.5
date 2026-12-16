// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import java.io.UnsupportedEncodingException;
import javax.xml.transform.TransformerException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.output.ByteArrayOutputStream;
import java.io.IOException;
import java.io.BufferedInputStream;
import java.io.InputStream;

public final class XMPPacketParser
{
    private static final byte[] PACKET_HEADER;
    private static final byte[] PACKET_HEADER_END;
    private static final byte[] PACKET_TRAILER;
    
    private XMPPacketParser() {
    }
    
    public static Metadata parse(InputStream in) throws IOException, TransformerException {
        if (!in.markSupported()) {
            in = new BufferedInputStream(in);
        }
        final boolean foundXMP = skipAfter(in, XMPPacketParser.PACKET_HEADER);
        if (!foundXMP) {
            return null;
        }
        if (!skipAfter(in, XMPPacketParser.PACKET_HEADER_END)) {
            throw new IOException("Invalid XMP packet header!");
        }
        ByteArrayOutputStream baout = null;
        Metadata metadata;
        try {
            baout = new ByteArrayOutputStream();
            if (!skipAfter(in, XMPPacketParser.PACKET_TRAILER, baout)) {
                throw new IOException("XMP packet not properly terminated!");
            }
            metadata = XMPParser.parseXMP(new StreamSource(new ByteArrayInputStream(baout.toByteArray())));
        }
        finally {
            IOUtils.closeQuietly(baout);
        }
        return metadata;
    }
    
    private static boolean skipAfter(final InputStream in, final byte[] match) throws IOException {
        return skipAfter(in, match, null);
    }
    
    private static boolean skipAfter(final InputStream in, final byte[] match, final OutputStream out) throws IOException {
        int found = 0;
        final int len = match.length;
        int b;
        while ((b = in.read()) >= 0) {
            if (b == match[found]) {
                if (++found == len) {
                    return true;
                }
                continue;
            }
            else {
                if (out != null) {
                    if (found > 0) {
                        out.write(match, 0, found);
                    }
                    out.write(b);
                }
                found = 0;
            }
        }
        return false;
    }
    
    static {
        try {
            PACKET_HEADER = "<?xpacket begin=".getBytes("US-ASCII");
            PACKET_HEADER_END = "?>".getBytes("US-ASCII");
            PACKET_TRAILER = "<?xpacket".getBytes("US-ASCII");
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException("Incompatible JVM! US-ASCII encoding not supported.");
        }
    }
}
