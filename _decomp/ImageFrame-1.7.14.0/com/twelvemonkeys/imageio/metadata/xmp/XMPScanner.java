// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.xmp;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import com.twelvemonkeys.imageio.util.IIOUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;
import java.io.Reader;

public final class XMPScanner
{
    private static final byte[] XMP_PACKET_BEGIN;
    private static final byte[] XMP_PACKET_END;
    
    public static Reader scanForXMPPacket(final Object input) throws IOException {
        final ImageInputStream imageInputStream = (ImageInputStream)((input instanceof ImageInputStream) ? input : ImageIO.createImageInputStream(input));
        if (scanForSequence(imageInputStream, XMPScanner.XMP_PACKET_BEGIN) >= 0L) {
            final byte byte1 = imageInputStream.readByte();
            if (byte1 == 39 || byte1 == 34) {
                Charset cs = null;
                final byte[] array = new byte[4];
                imageInputStream.readFully(array);
                if ((array[0] == -17 && array[1] == -69 && array[2] == -65 && array[3] == byte1) || array[0] == byte1) {
                    cs = StandardCharsets.UTF_8;
                }
                else if (array[0] == -2 && array[1] == -1 && array[2] == 0 && array[3] == byte1) {
                    cs = StandardCharsets.UTF_16BE;
                }
                else if (array[0] == 0 && array[1] == -1 && array[2] == -2 && array[3] == byte1) {
                    imageInputStream.skipBytes(1);
                    cs = StandardCharsets.UTF_16LE;
                }
                else if (array[0] == 0 && array[1] == 0 && array[2] == -2 && array[3] == -1) {
                    cs = Charset.forName("UTF-32BE");
                }
                else if (array[0] == 0 && array[1] == 0 && array[2] == 0 && array[3] == -1 && imageInputStream.read() == 254) {
                    imageInputStream.skipBytes(2);
                    cs = Charset.forName("UTF-32LE");
                }
                if (cs != null) {
                    imageInputStream.mark();
                    final long scanForSequence = scanForSequence(imageInputStream, XMPScanner.XMP_PACKET_END);
                    imageInputStream.reset();
                    final InputStreamReader inputStreamReader = new InputStreamReader(IIOUtil.createStreamAdapter(imageInputStream, scanForSequence - imageInputStream.getStreamPosition()), cs);
                    while (inputStreamReader.read() != 62) {}
                    return inputStreamReader;
                }
            }
        }
        return null;
    }
    
    private static long scanForSequence(final ImageInputStream imageInputStream, final byte[] array) throws IOException {
        long n = -1L;
        int n2 = 0;
        int n3 = 0;
        int read;
        while ((read = imageInputStream.read()) >= 0) {
            if (array[n2] == (byte)read) {
                if (n == -1L) {
                    n = imageInputStream.getStreamPosition() - 1L;
                }
                if (n3 == 1 || n3 == 3) {
                    imageInputStream.skipBytes(n3);
                }
                if (++n2 == array.length) {
                    return n;
                }
                continue;
            }
            else if (n2 == 1 && read == 0 && n3 < 3) {
                ++n3;
            }
            else {
                if (n2 == 0) {
                    continue;
                }
                n2 = 0;
                n = -1L;
                n3 = 0;
            }
        }
        return -1L;
    }
    
    public static void main(final String[] array) throws IOException {
        final ImageInputStream imageInputStream = ImageIO.createImageInputStream(new File(array[0]));
        Reader scanForXMPPacket;
        while ((scanForXMPPacket = scanForXMPPacket(imageInputStream)) != null) {
            String line;
            while ((line = new BufferedReader(scanForXMPPacket).readLine()) != null) {
                System.out.println(line);
            }
        }
        imageInputStream.close();
    }
    
    static {
        XMP_PACKET_BEGIN = new byte[] { 60, 63, 120, 112, 97, 99, 107, 101, 116, 32, 98, 101, 103, 105, 110, 61 };
        XMP_PACKET_END = new byte[] { 60, 63, 120, 112, 97, 99, 107, 101, 116, 32, 101, 110, 100, 61 };
    }
}
