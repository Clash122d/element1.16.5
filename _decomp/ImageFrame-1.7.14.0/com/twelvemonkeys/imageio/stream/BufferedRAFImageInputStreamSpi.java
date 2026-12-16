// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.util.Locale;
import javax.imageio.stream.ImageInputStream;
import java.io.File;
import java.util.Iterator;
import javax.imageio.spi.ServiceRegistry;
import java.io.RandomAccessFile;
import com.twelvemonkeys.imageio.spi.ProviderInfo;
import javax.imageio.spi.ImageInputStreamSpi;

public final class BufferedRAFImageInputStreamSpi extends ImageInputStreamSpi
{
    public BufferedRAFImageInputStreamSpi() {
        this(new StreamProviderInfo());
    }
    
    private BufferedRAFImageInputStreamSpi(final ProviderInfo providerInfo) {
        super(providerInfo.getVendorName(), providerInfo.getVersion(), RandomAccessFile.class);
    }
    
    @Override
    public void onRegistration(final ServiceRegistry serviceRegistry, final Class<?> clazz) {
        final Iterator<ImageInputStreamSpi> serviceProviders = serviceRegistry.getServiceProviders(ImageInputStreamSpi.class, new RAFInputFilter(), true);
        while (serviceProviders.hasNext()) {
            final ImageInputStreamSpi secondProvider = serviceProviders.next();
            if (secondProvider != this) {
                serviceRegistry.setOrdering(ImageInputStreamSpi.class, this, secondProvider);
            }
        }
    }
    
    @Override
    public ImageInputStream createInputStreamInstance(final Object obj, final boolean b, final File file) {
        if (obj instanceof RandomAccessFile) {
            return new BufferedChannelImageInputStream((RandomAccessFile)obj);
        }
        throw new IllegalArgumentException("Expected input of type RandomAccessFile: " + obj);
    }
    
    @Override
    public boolean canUseCacheFile() {
        return false;
    }
    
    @Override
    public String getDescription(final Locale locale) {
        return "Service provider that instantiates an ImageInputStream from a RandomAccessFile";
    }
    
    private static class RAFInputFilter implements ServiceRegistry.Filter
    {
        @Override
        public boolean filter(final Object o) {
            return ((ImageInputStreamSpi)o).getInputClass() == RandomAccessFile.class;
        }
    }
}
