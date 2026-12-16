// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.uri;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.Reader;
import java.io.StringReader;
import java.net.URLDecoder;
import javax.xml.transform.stream.StreamSource;
import java.io.InputStream;
import org.apache.xmlgraphics.util.io.Base64DecodeStream;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.Source;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import javax.xml.transform.URIResolver;

public class DataURIResolver implements URIResolver
{
    private static final Log LOG;
    
    @Override
    public Source resolve(final String href, final String base) throws TransformerException {
        if (href.startsWith("data:")) {
            return this.parseDataURI(href);
        }
        return null;
    }
    
    private Source parseDataURI(final String href) {
        final int commaPos = href.indexOf(44);
        final String header = href.substring(0, commaPos);
        final String data = href.substring(commaPos + 1);
        if (header.endsWith(";base64")) {
            byte[] bytes = new byte[0];
            try {
                bytes = data.getBytes("UTF-8");
            }
            catch (final UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            final ByteArrayInputStream encodedStream = new ByteArrayInputStream(bytes);
            final Base64DecodeStream decodedStream = new Base64DecodeStream(encodedStream);
            return new StreamSource(decodedStream, href);
        }
        String encoding = "UTF-8";
        final int charsetpos = header.indexOf(";charset=");
        if (charsetpos > 0) {
            encoding = header.substring(charsetpos + 9);
        }
        try {
            final String unescapedString = URLDecoder.decode(data, encoding);
            return new StreamSource(new StringReader(unescapedString), href);
        }
        catch (final IllegalArgumentException e2) {
            DataURIResolver.LOG.warn(e2.getMessage());
        }
        catch (final UnsupportedEncodingException e3) {
            DataURIResolver.LOG.warn(e3.getMessage());
        }
        return null;
    }
    
    static {
        LOG = LogFactory.getLog(URIResolver.class);
    }
}
