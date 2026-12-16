// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.util.ArrayList;
import java.awt.image.ImageConsumer;
import java.util.List;
import java.awt.image.ImageProducer;

public abstract class AbstractImageSource implements ImageProducer
{
    private List<ImageConsumer> consumers;
    protected int width;
    protected int height;
    protected int xOff;
    protected int yOff;
    
    public AbstractImageSource() {
        this.consumers = new ArrayList<ImageConsumer>();
    }
    
    @Override
    public void addConsumer(final ImageConsumer imageConsumer) {
        if (this.consumers.contains(imageConsumer)) {
            return;
        }
        this.consumers.add(imageConsumer);
        try {
            this.initConsumer(imageConsumer);
            this.sendPixels(imageConsumer);
            if (this.isConsumer(imageConsumer)) {
                imageConsumer.imageComplete(3);
                if (this.isConsumer(imageConsumer)) {
                    imageConsumer.imageComplete(1);
                    this.removeConsumer(imageConsumer);
                }
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            if (this.isConsumer(imageConsumer)) {
                imageConsumer.imageComplete(1);
            }
        }
    }
    
    @Override
    public void removeConsumer(final ImageConsumer imageConsumer) {
        this.consumers.remove(imageConsumer);
    }
    
    @Override
    public void requestTopDownLeftRightResend(final ImageConsumer imageConsumer) {
    }
    
    @Override
    public void startProduction(final ImageConsumer imageConsumer) {
        this.addConsumer(imageConsumer);
    }
    
    @Override
    public boolean isConsumer(final ImageConsumer imageConsumer) {
        return this.consumers.contains(imageConsumer);
    }
    
    protected abstract void initConsumer(final ImageConsumer p0);
    
    protected abstract void sendPixels(final ImageConsumer p0);
}
