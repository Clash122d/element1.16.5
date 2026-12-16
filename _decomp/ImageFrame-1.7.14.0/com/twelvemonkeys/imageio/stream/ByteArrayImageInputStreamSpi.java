// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.util.Locale;
import javax.imageio.stream.ImageInputStream;
import java.io.File;
import com.twelvemonkeys.imageio.spi.ProviderInfo;
import javax.imageio.spi.ImageInputStreamSpi;

public final class ByteArrayImageInputStreamSpi extends ImageInputStreamSpi
{
    public ByteArrayImageInputStreamSpi() {
        this(new StreamProviderInfo());
    }
    
    private ByteArrayImageInputStreamSpi(final ProviderInfo providerInfo) {
        super(providerInfo.getVendorName(), providerInfo.getVersion(), byte[].class);
    }
    
    @Override
    public ImageInputStream createInputStreamInstance(final Object obj, final boolean b, final File file) {
        if (obj instanceof byte[]) {
            return new ByteArrayImageInputStream((byte[])obj);
        }
        throw new IllegalArgumentException("Expected input of type byte[]: " + obj);
    }
    
    @Override
    public String getDescription(final Locale locale) {
        return "Service provider that instantiates an ImageInputStream from a byte array";
    }
}
