// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.util.Locale;
import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.Channels;
import javax.imageio.stream.ImageInputStream;
import java.io.File;
import java.util.Iterator;
import javax.imageio.spi.ServiceRegistry;
import java.io.InputStream;
import com.twelvemonkeys.imageio.spi.ProviderInfo;
import javax.imageio.spi.ImageInputStreamSpi;

public final class BufferedInputStreamImageInputStreamSpi extends ImageInputStreamSpi
{
    public BufferedInputStreamImageInputStreamSpi() {
        this(new StreamProviderInfo());
    }
    
    private BufferedInputStreamImageInputStreamSpi(final ProviderInfo providerInfo) {
        super(providerInfo.getVendorName(), providerInfo.getVersion(), InputStream.class);
    }
    
    @Override
    public void onRegistration(final ServiceRegistry serviceRegistry, final Class<?> clazz) {
        final Iterator<ImageInputStreamSpi> serviceProviders = serviceRegistry.getServiceProviders(ImageInputStreamSpi.class, new InputStreamFilter(), true);
        while (serviceProviders.hasNext()) {
            final ImageInputStreamSpi secondProvider = serviceProviders.next();
            if (secondProvider != this) {
                serviceRegistry.setOrdering(ImageInputStreamSpi.class, this, secondProvider);
            }
        }
    }
    
    @Override
    public ImageInputStream createInputStreamInstance(final Object obj, final boolean b, final File file) throws IOException {
        if (!(obj instanceof InputStream)) {
            throw new IllegalArgumentException("Expected input of type InputStream: " + obj);
        }
        final ReadableByteChannel channel = Channels.newChannel((InputStream)obj);
        if (channel instanceof SeekableByteChannel) {
            return new BufferedChannelImageInputStream((SeekableByteChannel)channel);
        }
        return new BufferedChannelImageInputStream(b ? new FileCache(channel, file) : new MemoryCache(channel));
    }
    
    @Override
    public boolean canUseCacheFile() {
        return true;
    }
    
    @Override
    public String getDescription(final Locale locale) {
        return "Service provider that instantiates an ImageInputStream from an InputStream";
    }
    
    private static class InputStreamFilter implements ServiceRegistry.Filter
    {
        @Override
        public boolean filter(final Object o) {
            return ((ImageInputStreamSpi)o).getInputClass() == InputStream.class;
        }
    }
}
