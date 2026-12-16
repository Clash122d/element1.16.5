// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import javax.imageio.ImageWriter;
import javax.imageio.ImageReader;
import javax.imageio.event.IIOWriteProgressListener;
import javax.imageio.event.IIOReadProgressListener;

public abstract class ProgressListenerBase implements IIOReadProgressListener, IIOWriteProgressListener
{
    protected ProgressListenerBase() {
    }
    
    @Override
    public void imageComplete(final ImageReader imageReader) {
    }
    
    @Override
    public void imageProgress(final ImageReader imageReader, final float n) {
    }
    
    @Override
    public void imageStarted(final ImageReader imageReader, final int n) {
    }
    
    @Override
    public void readAborted(final ImageReader imageReader) {
    }
    
    @Override
    public void sequenceComplete(final ImageReader imageReader) {
    }
    
    @Override
    public void sequenceStarted(final ImageReader imageReader, final int n) {
    }
    
    @Override
    public void thumbnailComplete(final ImageReader imageReader) {
    }
    
    @Override
    public void thumbnailProgress(final ImageReader imageReader, final float n) {
    }
    
    @Override
    public void thumbnailStarted(final ImageReader imageReader, final int n, final int n2) {
    }
    
    @Override
    public void imageComplete(final ImageWriter imageWriter) {
    }
    
    @Override
    public void imageProgress(final ImageWriter imageWriter, final float n) {
    }
    
    @Override
    public void imageStarted(final ImageWriter imageWriter, final int n) {
    }
    
    @Override
    public void thumbnailComplete(final ImageWriter imageWriter) {
    }
    
    @Override
    public void thumbnailProgress(final ImageWriter imageWriter, final float n) {
    }
    
    @Override
    public void thumbnailStarted(final ImageWriter imageWriter, final int n, final int n2) {
    }
    
    @Override
    public void writeAborted(final ImageWriter imageWriter) {
    }
}
