// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.io;

import java.io.IOException;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import javax.imageio.stream.ImageInputStream;
import org.xml.sax.InputSource;
import java.io.Reader;
import org.apache.xmlgraphics.image.loader.util.ImageInputStreamAdapter;
import org.apache.xmlgraphics.image.loader.ImageSource;
import javax.xml.transform.sax.SAXSource;
import java.io.ByteArrayInputStream;
import javax.xml.transform.Result;
import javax.xml.transform.TransformerFactory;
import java.io.OutputStream;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayOutputStream;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamSource;
import java.io.InputStream;
import javax.xml.transform.Source;

public final class XmlSourceUtil
{
    private XmlSourceUtil() {
    }
    
    public static InputStream getInputStream(final Source src) {
        try {
            if (src instanceof StreamSource) {
                return ((StreamSource)src).getInputStream();
            }
            if (src instanceof DOMSource) {
                final ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                final StreamResult xmlSource = new StreamResult(outStream);
                TransformerFactory.newInstance().newTransformer().transform(src, xmlSource);
                return new ByteArrayInputStream(outStream.toByteArray());
            }
            if (src instanceof SAXSource) {
                return ((SAXSource)src).getInputSource().getByteStream();
            }
            if (src instanceof ImageSource) {
                return new ImageInputStreamAdapter(((ImageSource)src).getImageInputStream());
            }
        }
        catch (final Exception ex) {}
        return null;
    }
    
    public static InputStream needInputStream(final Source src) {
        final InputStream in = getInputStream(src);
        if (in != null) {
            return in;
        }
        throw new IllegalArgumentException("Source must be a StreamSource with an InputStream or an ImageSource");
    }
    
    public static boolean hasReader(final Source src) {
        if (src instanceof StreamSource) {
            final Reader reader = ((StreamSource)src).getReader();
            return reader != null;
        }
        if (src instanceof SAXSource) {
            final InputSource is = ((SAXSource)src).getInputSource();
            if (is != null) {
                return is.getCharacterStream() != null;
            }
        }
        return false;
    }
    
    public static void removeStreams(final Source src) {
        if (src instanceof ImageSource) {
            final ImageSource isrc = (ImageSource)src;
            isrc.setImageInputStream(null);
        }
        else if (src instanceof StreamSource) {
            final StreamSource ssrc = (StreamSource)src;
            ssrc.setInputStream(null);
            ssrc.setReader(null);
        }
        else if (src instanceof SAXSource) {
            final InputSource is = ((SAXSource)src).getInputSource();
            if (is != null) {
                is.setByteStream(null);
                is.setCharacterStream(null);
            }
        }
    }
    
    public static void closeQuietly(final Source src) {
        if (src instanceof StreamSource) {
            final StreamSource streamSource = (StreamSource)src;
            IOUtils.closeQuietly(streamSource.getReader());
        }
        else if (src instanceof ImageSource) {
            if (ImageUtil.getImageInputStream(src) != null) {
                try {
                    ImageUtil.getImageInputStream(src).close();
                }
                catch (final IOException ex) {}
            }
        }
        else if (src instanceof SAXSource) {
            final InputSource is = ((SAXSource)src).getInputSource();
            if (is != null) {
                IOUtils.closeQuietly(is.getByteStream());
                IOUtils.closeQuietly(is.getCharacterStream());
            }
        }
        removeStreams(src);
    }
    
    public static boolean hasInputStream(final Source src) {
        return getInputStream(src) != null;
    }
}
