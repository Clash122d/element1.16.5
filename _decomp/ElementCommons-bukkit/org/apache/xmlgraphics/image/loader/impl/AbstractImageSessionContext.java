// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.io.FileInputStream;
import java.net.MalformedURLException;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import javax.xml.transform.dom.DOMSource;
import org.apache.xmlgraphics.image.loader.ImageSource;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.io.File;
import java.net.URL;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;
import java.io.InputStream;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.Source;
import org.apache.xmlgraphics.image.loader.util.SoftMapCache;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;

public abstract class AbstractImageSessionContext implements ImageSessionContext
{
    private static final Log log;
    private static boolean noSourceReuse;
    private final FallbackResolver fallbackResolver;
    private SoftMapCache sessionSources;
    
    public AbstractImageSessionContext() {
        this.sessionSources = new SoftMapCache(false);
        this.fallbackResolver = new UnrestrictedFallbackResolver();
    }
    
    public AbstractImageSessionContext(final FallbackResolver fallbackResolver) {
        this.sessionSources = new SoftMapCache(false);
        this.fallbackResolver = fallbackResolver;
    }
    
    protected abstract Source resolveURI(final String p0);
    
    @Override
    public Source newSource(final String uri) {
        final Source source = this.resolveURI(uri);
        if (source instanceof StreamSource || source instanceof SAXSource) {
            return this.fallbackResolver.createSource(source, uri);
        }
        return source;
    }
    
    protected static ImageInputStream createImageInputStream(final InputStream in) throws IOException {
        final ImageInputStream iin = ImageIO.createImageInputStream(in);
        return (ImageInputStream)Proxy.newProxyInstance(ImageInputStream.class.getClassLoader(), new Class[] { ImageInputStream.class }, new ObservingImageInputStreamInvocationHandler(iin, in));
    }
    
    public static File toFile(final URL url) {
        if (url == null || !url.getProtocol().equals("file")) {
            return null;
        }
        try {
            String filename = "";
            if (url.getHost() != null && url.getHost().length() > 0) {
                filename = filename + Character.toString(File.separatorChar) + Character.toString(File.separatorChar) + url.getHost();
            }
            filename += url.getFile().replace('/', File.separatorChar);
            filename = URLDecoder.decode(filename, "UTF-8");
            final File f = new File(filename);
            if (!f.isFile()) {
                return null;
            }
            return f;
        }
        catch (final UnsupportedEncodingException uee) {
            assert false;
            return null;
        }
    }
    
    @Override
    public Source getSource(final String uri) {
        return (Source)this.sessionSources.remove(uri);
    }
    
    @Override
    public Source needSource(final String uri) throws FileNotFoundException {
        Source src = this.getSource(uri);
        if (src == null) {
            if (AbstractImageSessionContext.log.isDebugEnabled()) {
                AbstractImageSessionContext.log.debug("Creating new Source for " + uri);
            }
            src = this.newSource(uri);
            if (src == null) {
                throw new FileNotFoundException("Image not found: " + uri);
            }
        }
        else if (AbstractImageSessionContext.log.isDebugEnabled()) {
            AbstractImageSessionContext.log.debug("Reusing Source for " + uri);
        }
        return src;
    }
    
    @Override
    public void returnSource(final String uri, final Source src) {
        final ImageInputStream in = ImageUtil.getImageInputStream(src);
        try {
            if (in != null && in.getStreamPosition() != 0L) {
                throw new IllegalStateException("ImageInputStream is not reset for: " + uri);
            }
        }
        catch (final IOException ioe) {
            XmlSourceUtil.closeQuietly(src);
        }
        if (this.isReusable(src)) {
            AbstractImageSessionContext.log.debug("Returning Source for " + uri);
            this.sessionSources.put(uri, src);
        }
        else {
            XmlSourceUtil.closeQuietly(src);
        }
    }
    
    protected boolean isReusable(final Source src) {
        if (AbstractImageSessionContext.noSourceReuse) {
            return false;
        }
        if (src instanceof ImageSource) {
            final ImageSource is = (ImageSource)src;
            if (is.getImageInputStream() != null) {
                return true;
            }
        }
        return src instanceof DOMSource;
    }
    
    private static ImageSource createImageSource(final InputStream in, final Source source) {
        try {
            return new ImageSource(createImageInputStream(ImageUtil.autoDecorateInputStream(in)), source.getSystemId(), false);
        }
        catch (final IOException ioe) {
            AbstractImageSessionContext.log.error("Unable to create ImageInputStream for InputStream from system identifier '" + source.getSystemId() + "' (" + ioe.getMessage() + ")");
            return null;
        }
    }
    
    static {
        log = LogFactory.getLog(AbstractImageSessionContext.class);
        final String noSourceReuseString = System.getProperty(AbstractImageSessionContext.class.getName() + ".no-source-reuse");
        AbstractImageSessionContext.noSourceReuse = Boolean.valueOf(noSourceReuseString);
    }
    
    private static class ObservingImageInputStreamInvocationHandler implements InvocationHandler
    {
        private ImageInputStream iin;
        private InputStream in;
        
        public ObservingImageInputStreamInvocationHandler(final ImageInputStream iin, final InputStream underlyingStream) {
            this.iin = iin;
            this.in = underlyingStream;
        }
        
        @Override
        public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
            try {
                if ("close".equals(method.getName())) {
                    try {
                        return method.invoke(this.iin, args);
                    }
                    finally {
                        IOUtils.closeQuietly(this.in);
                        this.in = null;
                    }
                }
                return method.invoke(this.iin, args);
            }
            catch (final InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }
    
    public static final class UnrestrictedFallbackResolver implements FallbackResolver
    {
        @Override
        public Source createSource(final Source source, final String uri) {
            if (source == null) {
                if (AbstractImageSessionContext.log.isDebugEnabled()) {
                    AbstractImageSessionContext.log.debug("URI could not be resolved: " + uri);
                }
                return null;
            }
            ImageSource imageSource = null;
            final String resolvedURI = source.getSystemId();
            URL url;
            try {
                url = new URL(resolvedURI);
            }
            catch (final MalformedURLException e) {
                url = null;
            }
            final File f = AbstractImageSessionContext.toFile(url);
            if (f != null) {
                boolean directFileAccess = true;
                assert source instanceof StreamSource || source instanceof SAXSource;
                InputStream in = XmlSourceUtil.getInputStream(source);
                if (in == null) {
                    try {
                        in = new FileInputStream(f);
                    }
                    catch (final FileNotFoundException fnfe) {
                        AbstractImageSessionContext.log.error("Error while opening file. Could not load image from system identifier '" + source.getSystemId() + "' (" + fnfe.getMessage() + ")");
                        return null;
                    }
                }
                in = ImageUtil.decorateMarkSupported(in);
                try {
                    if (ImageUtil.isGZIPCompressed(in)) {
                        directFileAccess = false;
                    }
                }
                catch (final IOException ioe) {
                    AbstractImageSessionContext.log.error("Error while checking the InputStream for GZIP compression. Could not load image from system identifier '" + source.getSystemId() + "' (" + ioe.getMessage() + ")");
                    return null;
                }
                if (directFileAccess) {
                    IOUtils.closeQuietly(in);
                    try {
                        final ImageInputStream newInputStream = ImageIO.createImageInputStream(f);
                        if (newInputStream == null) {
                            AbstractImageSessionContext.log.error("Unable to create ImageInputStream for local file " + f + " from system identifier '" + source.getSystemId() + "'");
                            return null;
                        }
                        imageSource = new ImageSource(newInputStream, resolvedURI, true);
                    }
                    catch (final IOException ioe) {
                        AbstractImageSessionContext.log.error("Unable to create ImageInputStream for local file from system identifier '" + source.getSystemId() + "' (" + ioe.getMessage() + ")");
                    }
                }
            }
            if (imageSource != null) {
                return imageSource;
            }
            if (XmlSourceUtil.hasReader(source) && !ImageUtil.hasInputStream(source)) {
                return source;
            }
            InputStream in2 = XmlSourceUtil.getInputStream(source);
            if (in2 == null && url != null) {
                try {
                    in2 = url.openStream();
                }
                catch (final Exception ex) {
                    AbstractImageSessionContext.log.error("Unable to obtain stream from system identifier '" + source.getSystemId() + "'");
                }
            }
            if (in2 == null) {
                AbstractImageSessionContext.log.error("The Source that was returned from URI resolution didn't contain an InputStream for URI: " + uri);
                return null;
            }
            return createImageSource(in2, source);
        }
    }
    
    public static final class RestrictedFallbackResolver implements FallbackResolver
    {
        @Override
        public Source createSource(final Source source, final String uri) {
            if (source == null) {
                if (AbstractImageSessionContext.log.isDebugEnabled()) {
                    AbstractImageSessionContext.log.debug("URI could not be resolved: " + uri);
                }
                return null;
            }
            if (ImageUtil.hasInputStream(source)) {
                return createImageSource(XmlSourceUtil.getInputStream(source), source);
            }
            throw new UnsupportedOperationException("There are no contingency mechanisms for I/O.");
        }
    }
    
    public interface FallbackResolver
    {
        Source createSource(final Source p0, final String p1);
    }
}
