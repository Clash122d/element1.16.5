// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.util.EventListener;
import java.lang.reflect.Array;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Iterator;
import java.awt.Color;
import java.awt.image.ImageConsumer;
import java.awt.image.ImageFilter;
import java.awt.image.FilteredImageSource;
import java.awt.Rectangle;
import com.twelvemonkeys.lang.Validate;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.Hashtable;
import java.awt.image.ColorModel;
import java.awt.image.ImageProducer;
import java.util.List;

public final class BufferedImageFactory
{
    private List<ProgressListener> listeners;
    private int percentageDone;
    private ImageProducer producer;
    private ImageConversionException consumerException;
    private volatile boolean fetching;
    private boolean readColorModelOnly;
    private int x;
    private int y;
    private int width;
    private int height;
    private int xSub;
    private int ySub;
    private int offset;
    private int scanSize;
    private ColorModel sourceColorModel;
    private Hashtable<?, ?> sourceProperties;
    private Object sourcePixels;
    private BufferedImage buffered;
    private ColorModel colorModel;
    private final Consumer consumer;
    
    public BufferedImageFactory(final Image image) {
        this((image != null) ? image.getSource() : null);
    }
    
    public BufferedImageFactory(final ImageProducer producer) {
        this.x = 0;
        this.y = 0;
        this.width = -1;
        this.height = -1;
        this.xSub = 1;
        this.ySub = 1;
        this.consumer = new Consumer();
        Validate.notNull(producer, "source");
        this.producer = producer;
    }
    
    public BufferedImage getBufferedImage() throws ImageConversionException {
        this.doFetch(false);
        return this.buffered;
    }
    
    public ColorModel getColorModel() throws ImageConversionException {
        this.doFetch(true);
        return (this.buffered != null) ? this.buffered.getColorModel() : this.colorModel;
    }
    
    public void dispose() {
        this.freeResources();
        this.buffered = null;
        this.colorModel = null;
    }
    
    public void abort() {
        this.consumer.imageComplete(4);
    }
    
    public void setSourceRegion(final Rectangle rectangle) {
        if (this.x != rectangle.x || this.y != rectangle.y || this.width != rectangle.width || this.height != rectangle.height) {
            this.dispose();
        }
        this.x = rectangle.x;
        this.y = rectangle.y;
        this.width = rectangle.width;
        this.height = rectangle.height;
    }
    
    public void setSourceSubsampling(final int xSub, final int ySub) {
        if (this.xSub != xSub || this.ySub != ySub) {
            this.dispose();
        }
        if (xSub > 1) {
            this.xSub = xSub;
        }
        if (ySub > 1) {
            this.ySub = ySub;
        }
    }
    
    private synchronized void doFetch(final boolean readColorModelOnly) throws ImageConversionException {
        if (!this.fetching && ((!readColorModelOnly && this.buffered == null) || (this.buffered == null && this.sourceColorModel == null))) {
            if (!readColorModelOnly && (this.xSub > 1 || this.ySub > 1)) {
                if (this.width > 0 && this.height > 0) {
                    this.width = (this.width + this.xSub - 1) / this.xSub;
                    this.height = (this.height + this.ySub - 1) / this.ySub;
                    this.x = (this.x + this.xSub - 1) / this.xSub;
                    this.y = (this.y + this.ySub - 1) / this.ySub;
                }
                this.producer = new FilteredImageSource(this.producer, new SubsamplingFilter(this.xSub, this.ySub));
            }
            this.fetching = true;
            this.readColorModelOnly = readColorModelOnly;
            this.producer.startProduction(this.consumer);
            while (this.fetching) {
                try {
                    this.wait(200L);
                    continue;
                }
                catch (final InterruptedException ex) {
                    throw new ImageConversionException("Image conversion aborted: " + ex.getMessage(), ex);
                }
                break;
            }
            try {
                if (this.consumerException != null) {
                    throw new ImageConversionException("Image conversion failed: " + this.consumerException.getMessage(), this.consumerException);
                }
                if (readColorModelOnly) {
                    this.createColorModel();
                }
                else {
                    this.createBuffered();
                }
            }
            finally {
                this.freeResources();
            }
        }
    }
    
    private void createColorModel() {
        this.colorModel = this.sourceColorModel;
    }
    
    private void createBuffered() {
        if (this.width > 0 && this.height > 0) {
            if (this.sourceColorModel != null && this.sourcePixels != null) {
                this.buffered = new BufferedImage(this.sourceColorModel, ImageUtil.createRaster(this.width, this.height, this.sourcePixels, this.sourceColorModel), this.sourceColorModel.isAlphaPremultiplied(), this.sourceProperties);
            }
            else {
                this.buffered = ImageUtil.createClear(this.width, this.height, null);
            }
        }
        if (this.buffered == null) {
            throw new ImageConversionException("Could not create BufferedImage");
        }
    }
    
    private void freeResources() {
        this.sourceColorModel = null;
        this.sourcePixels = null;
        this.sourceProperties = null;
    }
    
    private void processProgress(final int n) {
        if (this.listeners != null) {
            final int percentageDone = 100 * n / this.height;
            if (percentageDone > this.percentageDone) {
                this.percentageDone = percentageDone;
                final Iterator<ProgressListener> iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    iterator.next().progress(this, (float)percentageDone);
                }
            }
        }
    }
    
    public void addProgressListener(final ProgressListener progressListener) {
        if (progressListener == null) {
            return;
        }
        if (this.listeners == null) {
            this.listeners = new CopyOnWriteArrayList<ProgressListener>();
        }
        this.listeners.add(progressListener);
    }
    
    public void removeProgressListener(final ProgressListener progressListener) {
        if (progressListener == null) {
            return;
        }
        if (this.listeners == null) {
            return;
        }
        this.listeners.remove(progressListener);
    }
    
    public void removeAllProgressListeners() {
        if (this.listeners != null) {
            this.listeners.clear();
        }
    }
    
    private static short[] toShortPixels(final int[] array) {
        final short[] array2 = new short[array.length];
        for (int i = 0; i < array2.length; ++i) {
            array2[i] = (short)(array[i] & 0xFFFF);
        }
        return array2;
    }
    
    private class Consumer implements ImageConsumer
    {
        private void setPixelsImpl(int n, int n2, int n3, int n4, final ColorModel colorModelOnce, final Object o, int n5, final int n6) {
            this.setColorModelOnce(colorModelOnce);
            if (o == null) {
                return;
            }
            if (BufferedImageFactory.this.sourcePixels == null) {
                BufferedImageFactory.this.sourcePixels = Array.newInstance(o.getClass().getComponentType(), BufferedImageFactory.this.width * BufferedImageFactory.this.height);
                BufferedImageFactory.this.scanSize = BufferedImageFactory.this.width;
                BufferedImageFactory.this.offset = 0;
            }
            else if (BufferedImageFactory.this.sourcePixels.getClass() != o.getClass()) {
                throw new IllegalStateException("Only one pixel type allowed");
            }
            if (n2 < BufferedImageFactory.this.y) {
                final int n7 = BufferedImageFactory.this.y - n2;
                if (n7 >= n4) {
                    return;
                }
                n5 += n6 * n7;
                n2 += n7;
                n4 -= n7;
            }
            if (n2 + n4 > BufferedImageFactory.this.y + BufferedImageFactory.this.height) {
                n4 = BufferedImageFactory.this.y + BufferedImageFactory.this.height - n2;
                if (n4 <= 0) {
                    return;
                }
            }
            if (n < BufferedImageFactory.this.x) {
                final int n8 = BufferedImageFactory.this.x - n;
                if (n8 >= n3) {
                    return;
                }
                n5 += n8;
                n += n8;
                n3 -= n8;
            }
            if (n + n3 > BufferedImageFactory.this.x + BufferedImageFactory.this.width) {
                n3 = BufferedImageFactory.this.x + BufferedImageFactory.this.width - n;
                if (n3 <= 0) {
                    return;
                }
            }
            int n9 = BufferedImageFactory.this.offset + (n2 - BufferedImageFactory.this.y) * BufferedImageFactory.this.scanSize + (n - BufferedImageFactory.this.x);
            for (int i = n4; i > 0; --i) {
                System.arraycopy(o, n5, BufferedImageFactory.this.sourcePixels, n9, n3);
                n5 += n6;
                n9 += BufferedImageFactory.this.scanSize;
            }
            BufferedImageFactory.this.processProgress(n2 + n4);
        }
        
        public void setPixels(final int n, final int n2, final int n3, final int n4, final ColorModel colorModel, final short[] array, final int n5, final int n6) {
            this.setPixelsImpl(n, n2, n3, n4, colorModel, array, n5, n6);
        }
        
        private void setColorModelOnce(final ColorModel colorModel) {
            if (BufferedImageFactory.this.sourceColorModel != colorModel) {
                if (BufferedImageFactory.this.sourcePixels != null) {
                    throw new IllegalStateException("Change of ColorModel after pixel delivery not supported");
                }
                BufferedImageFactory.this.sourceColorModel = colorModel;
            }
            if (BufferedImageFactory.this.readColorModelOnly) {
                BufferedImageFactory.this.consumer.imageComplete(4);
            }
        }
        
        @Override
        public void imageComplete(final int n) {
            BufferedImageFactory.this.fetching = false;
            if (BufferedImageFactory.this.producer != null) {
                BufferedImageFactory.this.producer.removeConsumer(this);
            }
            if (n == 1) {
                BufferedImageFactory.this.consumerException = new ImageConversionException("ImageConsumer.IMAGEERROR");
            }
            synchronized (BufferedImageFactory.this) {
                BufferedImageFactory.this.notifyAll();
            }
        }
        
        @Override
        public void setColorModel(final ColorModel colorModelOnce) {
            this.setColorModelOnce(colorModelOnce);
        }
        
        @Override
        public void setDimensions(final int n, final int n2) {
            if (BufferedImageFactory.this.width < 0) {
                BufferedImageFactory.this.width = n - BufferedImageFactory.this.x;
            }
            if (BufferedImageFactory.this.height < 0) {
                BufferedImageFactory.this.height = n2 - BufferedImageFactory.this.y;
            }
            if (BufferedImageFactory.this.width <= 0 || BufferedImageFactory.this.height <= 0) {
                this.imageComplete(3);
            }
        }
        
        @Override
        public void setHints(final int n) {
        }
        
        @Override
        public void setPixels(final int n, final int n2, final int n3, final int n4, final ColorModel colorModel, final byte[] array, final int n5, final int n6) {
            this.setPixelsImpl(n, n2, n3, n4, colorModel, array, n5, n6);
        }
        
        @Override
        public void setPixels(final int n, final int n2, final int n3, final int n4, final ColorModel colorModel, final int[] array, final int n5, final int n6) {
            if (colorModel.getTransferType() == 1) {
                this.setPixelsImpl(n, n2, n3, n4, colorModel, toShortPixels(array), n5, n6);
            }
            else {
                this.setPixelsImpl(n, n2, n3, n4, colorModel, array, n5, n6);
            }
        }
        
        @Override
        public void setProperties(final Hashtable hashtable) {
            BufferedImageFactory.this.sourceProperties = hashtable;
        }
    }
    
    public interface ProgressListener extends EventListener
    {
        void progress(final BufferedImageFactory p0, final float p1);
    }
}
