// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.util.Locale;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import javax.imageio.stream.ImageInputStream;
import java.io.File;
import java.net.URL;
import com.twelvemonkeys.imageio.spi.ProviderInfo;
import javax.imageio.spi.ImageInputStreamSpi;

public final class URLImageInputStreamSpi extends ImageInputStreamSpi
{
    public URLImageInputStreamSpi() {
        this(new StreamProviderInfo());
    }
    
    private URLImageInputStreamSpi(final ProviderInfo providerInfo) {
        super(providerInfo.getVendorName(), providerInfo.getVersion(), URL.class);
    }
    
    @Override
    public ImageInputStream createInputStreamInstance(final Object obj, final boolean b, final File file) throws IOException {
        if (obj instanceof URL) {
            final URL url = (URL)obj;
            if ("file".equals(url.getProtocol())) {
                try {
                    return new BufferedChannelImageInputStream(new File(url.toURI()));
                }
                catch (final URISyntaxException ex) {
                    ex.printStackTrace();
                }
            }
            final InputStream openStream = url.openStream();
            return new BufferedChannelImageInputStream(b ? new FileCache(openStream, file) : new MemoryCache(openStream));
        }
        throw new IllegalArgumentException("Expected input of type URL: " + obj);
    }
    
    @Override
    public boolean canUseCacheFile() {
        return true;
    }
    
    @Override
    public String getDescription(final Locale locale) {
        return "Service provider that instantiates an ImageInputStream from a URL";
    }
}
