// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp;

import java.util.Locale;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.ImageReader;
import java.nio.ByteOrder;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.imageio.spi.ReaderWriterProviderInfo;
import com.twelvemonkeys.imageio.spi.ImageReaderSpiBase;

public final class WebPImageReaderSpi extends ImageReaderSpiBase
{
    public WebPImageReaderSpi() {
        super(new WebPProviderInfo());
    }
    
    @Override
    public boolean canDecodeInput(final Object o) throws IOException {
        return o instanceof ImageInputStream && canDecode((ImageInputStream)o);
    }
    
    private static boolean canDecode(final ImageInputStream imageInputStream) throws IOException {
        final ByteOrder byteOrder = imageInputStream.getByteOrder();
        imageInputStream.mark();
        try {
            imageInputStream.setByteOrder(ByteOrder.LITTLE_ENDIAN);
            if (imageInputStream.readInt() != 1179011410) {
                return false;
            }
            imageInputStream.readInt();
            if (imageInputStream.readInt() != 1346520407) {
                return false;
            }
            switch (imageInputStream.readInt()) {
                case 540561494:
                case 1278758998:
                case 1480085590: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        finally {
            imageInputStream.setByteOrder(byteOrder);
            imageInputStream.reset();
        }
    }
    
    @Override
    public ImageReader createReaderInstance(final Object o) {
        return new WebPImageReader(this);
    }
    
    @Override
    public String getDescription(final Locale locale) {
        return "Google WebP File Format (WebP) Reader";
    }
}
