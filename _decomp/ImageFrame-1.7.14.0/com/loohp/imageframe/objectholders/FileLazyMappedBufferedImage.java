// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.io.IOException;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import java.lang.ref.WeakReference;
import java.awt.image.BufferedImage;
import java.io.File;

public class FileLazyMappedBufferedImage
{
    private File file;
    private BufferedImage strongReference;
    private WeakReference<BufferedImage> weakReference;
    
    public static FileLazyMappedBufferedImage fromFile(final File file) {
        return new FileLazyMappedBufferedImage(file, null, null);
    }
    
    public static FileLazyMappedBufferedImage fromImage(final BufferedImage image) {
        return new FileLazyMappedBufferedImage(null, image, null);
    }
    
    public static FileLazyMappedBufferedImage fromImageToFile(final File file, final BufferedImage image) throws IOException {
        ImageIO.write(image, "png", file);
        return new FileLazyMappedBufferedImage(file, null, new WeakReference<BufferedImage>(image));
    }
    
    private FileLazyMappedBufferedImage(final File file, final BufferedImage strongReference, final WeakReference<BufferedImage> weakReference) {
        if (file == null && strongReference == null) {
            throw new IllegalArgumentException("One of file and strongReference must not be null");
        }
        if (file != null && strongReference != null) {
            throw new IllegalArgumentException("File and strongReference cannot both be not null");
        }
        this.file = file;
        this.strongReference = strongReference;
        this.weakReference = weakReference;
    }
    
    public File getFile() {
        return this.file;
    }
    
    public boolean canSetFile(final File file) {
        if (this.file != null) {
            return this.file.equals(file);
        }
        return file != null;
    }
    
    public synchronized void setFile(final File file) {
        if (this.file != null) {
            if (this.file.equals(file)) {
                return;
            }
            throw new IllegalStateException("Cannot change file location");
        }
        else {
            if (file == null) {
                throw new IllegalArgumentException("Cannot set file to null");
            }
            try {
                ImageIO.write(this.strongReference, "png", file);
            }
            catch (final IOException e) {
                throw new RuntimeException(e);
            }
            this.file = file;
            this.weakReference = new WeakReference<BufferedImage>(this.strongReference);
            this.strongReference = null;
        }
    }
    
    public synchronized BufferedImage get() {
        if (this.strongReference != null) {
            return this.strongReference;
        }
        BufferedImage image;
        if (this.weakReference != null && (image = this.weakReference.get()) != null) {
            return image;
        }
        try {
            image = ImageIO.read(this.file);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        this.weakReference = new WeakReference<BufferedImage>(image);
        return image;
    }
    
    public synchronized BufferedImage getIfLoaded() {
        if (this.strongReference != null) {
            return this.strongReference;
        }
        return this.weakReference.get();
    }
}
