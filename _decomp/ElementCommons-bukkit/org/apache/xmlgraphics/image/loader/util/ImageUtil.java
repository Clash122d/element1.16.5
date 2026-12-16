// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.util;

import java.net.URISyntaxException;
import java.net.URI;
import org.apache.xmlgraphics.image.loader.ImageProcessingHints;
import java.util.HashMap;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.zip.GZIPInputStream;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;
import org.apache.xmlgraphics.image.loader.ImageSource;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import java.io.InputStream;
import javax.xml.transform.Source;

public final class ImageUtil
{
    private static final byte[] GZIP_MAGIC;
    private static final String PAGE_INDICATOR = "page=";
    
    private ImageUtil() {
    }
    
    @Deprecated
    public static InputStream getInputStream(final Source src) {
        return XmlSourceUtil.getInputStream(src);
    }
    
    public static ImageInputStream getImageInputStream(final Source src) {
        if (src instanceof ImageSource) {
            return ((ImageSource)src).getImageInputStream();
        }
        return null;
    }
    
    @Deprecated
    public static InputStream needInputStream(final Source src) {
        return XmlSourceUtil.needInputStream(src);
    }
    
    public static ImageInputStream needImageInputStream(final Source src) {
        if (!(src instanceof ImageSource)) {
            throw new IllegalArgumentException("Source must be an ImageSource");
        }
        final ImageSource isrc = (ImageSource)src;
        if (isrc.getImageInputStream() == null) {
            throw new IllegalArgumentException("ImageInputStream is null/cleared on ImageSource");
        }
        return isrc.getImageInputStream();
    }
    
    public static boolean hasInputStream(final Source src) {
        return XmlSourceUtil.hasInputStream(src) || hasImageInputStream(src);
    }
    
    @Deprecated
    public static boolean hasReader(final Source src) {
        return XmlSourceUtil.hasReader(src);
    }
    
    public static boolean hasImageInputStream(final Source src) {
        return getImageInputStream(src) != null;
    }
    
    @Deprecated
    public static void removeStreams(final Source src) {
        XmlSourceUtil.removeStreams(src);
    }
    
    @Deprecated
    public static void closeQuietly(final Source src) {
        XmlSourceUtil.closeQuietly(src);
    }
    
    public static ImageInputStream ignoreFlushing(final ImageInputStream in) {
        return (ImageInputStream)Proxy.newProxyInstance(in.getClass().getClassLoader(), new Class[] { ImageInputStream.class }, new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
                final String methodName = method.getName();
                if (!methodName.startsWith("flush")) {
                    try {
                        return method.invoke(in, args);
                    }
                    catch (final InvocationTargetException ite) {
                        throw ite.getCause();
                    }
                }
                return null;
            }
        });
    }
    
    public static boolean isGZIPCompressed(final InputStream in) throws IOException {
        if (!in.markSupported()) {
            throw new IllegalArgumentException("InputStream must support mark()!");
        }
        final byte[] data = new byte[2];
        in.mark(2);
        in.read(data);
        in.reset();
        return data[0] == ImageUtil.GZIP_MAGIC[0] && data[1] == ImageUtil.GZIP_MAGIC[1];
    }
    
    public static InputStream decorateMarkSupported(final InputStream in) {
        if (in.markSupported()) {
            return in;
        }
        return new BufferedInputStream(in);
    }
    
    public static InputStream autoDecorateInputStream(InputStream in) throws IOException {
        in = decorateMarkSupported(in);
        if (isGZIPCompressed(in)) {
            return new GZIPInputStream(in);
        }
        return in;
    }
    
    public static Map getDefaultHints(final ImageSessionContext session) {
        final Map hints = new HashMap();
        hints.put(ImageProcessingHints.SOURCE_RESOLUTION, session.getParentContext().getSourceResolution());
        hints.put(ImageProcessingHints.TARGET_RESOLUTION, session.getTargetResolution());
        hints.put(ImageProcessingHints.IMAGE_SESSION_CONTEXT, session);
        return hints;
    }
    
    public static Integer getPageIndexFromURI(final String uri) {
        if (uri.indexOf(35) < 0) {
            return null;
        }
        try {
            final URI u = new URI(uri);
            final String fragment = u.getFragment();
            if (fragment != null) {
                int pos = fragment.indexOf("page=");
                if (pos >= 0) {
                    pos += "page=".length();
                    final StringBuffer sb = new StringBuffer();
                    while (pos < fragment.length()) {
                        final char c = fragment.charAt(pos);
                        if (c < '0' || c > '9') {
                            break;
                        }
                        sb.append(c);
                        ++pos;
                    }
                    if (sb.length() > 0) {
                        int pageIndex = Integer.parseInt(sb.toString()) - 1;
                        pageIndex = Math.max(0, pageIndex);
                        return pageIndex;
                    }
                }
            }
        }
        catch (final URISyntaxException e) {
            throw new IllegalArgumentException("URI is invalid: " + e.getLocalizedMessage());
        }
        return null;
    }
    
    public static int needPageIndexFromURI(final String uri) {
        final Integer res = getPageIndexFromURI(uri);
        if (res != null) {
            return res;
        }
        return 0;
    }
    
    static {
        GZIP_MAGIC = new byte[] { 31, -117 };
    }
}
