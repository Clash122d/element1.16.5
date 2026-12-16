// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.com.madgag.gif.fmsware;

import java.awt.Graphics2D;
import java.awt.image.DataBufferByte;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.io.OutputStream;
import java.awt.Color;

public class AnimatedGifEncoder
{
    protected int width;
    protected int height;
    protected Color transparent;
    protected boolean transparentExactMatch;
    protected Color background;
    protected int transIndex;
    protected int repeat;
    protected int delay;
    protected boolean started;
    protected OutputStream out;
    protected BufferedImage image;
    protected byte[] pixels;
    protected byte[] indexedPixels;
    protected int colorDepth;
    protected byte[] colorTab;
    protected boolean[] usedEntry;
    protected int palSize;
    protected int dispose;
    protected boolean closeStream;
    protected boolean firstFrame;
    protected boolean sizeSet;
    protected int sample;
    
    public AnimatedGifEncoder() {
        this.transparent = null;
        this.transparentExactMatch = false;
        this.background = null;
        this.repeat = -1;
        this.delay = 0;
        this.started = false;
        this.usedEntry = new boolean[256];
        this.palSize = 7;
        this.dispose = -1;
        this.closeStream = false;
        this.firstFrame = true;
        this.sizeSet = false;
        this.sample = 10;
    }
    
    public void setDelay(final int ms) {
        this.delay = Math.round(ms / 10.0f);
    }
    
    public void setDispose(final int code) {
        if (code >= 0) {
            this.dispose = code;
        }
    }
    
    public void setRepeat(final int iter) {
        if (iter >= 0) {
            this.repeat = iter;
        }
    }
    
    public void setTransparent(final Color c) {
        this.setTransparent(c, false);
    }
    
    public void setTransparent(final Color c, final boolean exactMatch) {
        this.transparent = c;
        this.transparentExactMatch = exactMatch;
    }
    
    public void setBackground(final Color c) {
        this.background = c;
    }
    
    public boolean addFrame(final BufferedImage im) {
        if (im == null || !this.started) {
            return false;
        }
        boolean ok = true;
        try {
            if (!this.sizeSet) {
                this.setSize(im.getWidth(), im.getHeight());
            }
            this.image = im;
            this.getImagePixels();
            this.analyzePixels();
            if (this.firstFrame) {
                this.writeLSD();
                this.writePalette();
                if (this.repeat >= 0) {
                    this.writeNetscapeExt();
                }
            }
            this.writeGraphicCtrlExt();
            this.writeImageDesc();
            if (!this.firstFrame) {
                this.writePalette();
            }
            this.writePixels();
            this.firstFrame = false;
        }
        catch (final IOException e) {
            ok = false;
        }
        return ok;
    }
    
    public boolean finish() {
        if (!this.started) {
            return false;
        }
        boolean ok = true;
        this.started = false;
        try {
            this.out.write(59);
            this.out.flush();
            if (this.closeStream) {
                this.out.close();
            }
        }
        catch (final IOException e) {
            ok = false;
        }
        this.transIndex = 0;
        this.out = null;
        this.image = null;
        this.pixels = null;
        this.indexedPixels = null;
        this.colorTab = null;
        this.closeStream = false;
        this.firstFrame = true;
        return ok;
    }
    
    public void setFrameRate(final float fps) {
        if (fps != 0.0f) {
            this.delay = Math.round(100.0f / fps);
        }
    }
    
    public void setQuality(int quality) {
        if (quality < 1) {
            quality = 1;
        }
        this.sample = quality;
    }
    
    public void setSize(final int w, final int h) {
        if (this.started && !this.firstFrame) {
            return;
        }
        this.width = w;
        this.height = h;
        if (this.width < 1) {
            this.width = 320;
        }
        if (this.height < 1) {
            this.height = 240;
        }
        this.sizeSet = true;
    }
    
    public boolean start(final OutputStream os) {
        if (os == null) {
            return false;
        }
        boolean ok = true;
        this.closeStream = false;
        this.out = os;
        try {
            this.writeString("GIF89a");
        }
        catch (final IOException e) {
            ok = false;
        }
        return this.started = ok;
    }
    
    public boolean start(final String file) {
        boolean ok = true;
        try {
            this.out = new BufferedOutputStream(new FileOutputStream(file));
            ok = this.start(this.out);
            this.closeStream = true;
        }
        catch (final IOException e) {
            ok = false;
        }
        return this.started = ok;
    }
    
    public boolean isStarted() {
        return this.started;
    }
    
    protected void analyzePixels() {
        final int len = this.pixels.length;
        final int nPix = len / 3;
        this.indexedPixels = new byte[nPix];
        final NeuQuant nq = new NeuQuant(this.pixels, len, this.sample);
        this.colorTab = nq.process();
        for (int i = 0; i < this.colorTab.length; i += 3) {
            final byte temp = this.colorTab[i];
            this.colorTab[i] = this.colorTab[i + 2];
            this.colorTab[i + 2] = temp;
            this.usedEntry[i / 3] = false;
        }
        int k = 0;
        for (int j = 0; j < nPix; ++j) {
            final int index = nq.map(this.pixels[k++] & 0xFF, this.pixels[k++] & 0xFF, this.pixels[k++] & 0xFF);
            this.usedEntry[index] = true;
            this.indexedPixels[j] = (byte)index;
        }
        this.pixels = null;
        this.colorDepth = 8;
        this.palSize = 7;
        if (this.transparent != null) {
            this.transIndex = (this.transparentExactMatch ? this.findExact(this.transparent) : this.findClosest(this.transparent));
        }
    }
    
    protected int findClosest(final Color c) {
        if (this.colorTab == null) {
            return -1;
        }
        final int r = c.getRed();
        final int g = c.getGreen();
        final int b = c.getBlue();
        int minpos = 0;
        int dmin = 16777216;
        for (int len = this.colorTab.length, i = 0; i < len; ++i) {
            final int dr = r - (this.colorTab[i++] & 0xFF);
            final int dg = g - (this.colorTab[i++] & 0xFF);
            final int db = b - (this.colorTab[i] & 0xFF);
            final int d = dr * dr + dg * dg + db * db;
            final int index = i / 3;
            if (this.usedEntry[index] && d < dmin) {
                dmin = d;
                minpos = index;
            }
        }
        return minpos;
    }
    
    boolean isColorUsed(final Color c) {
        return this.findExact(c) != -1;
    }
    
    protected int findExact(final Color c) {
        if (this.colorTab == null) {
            return -1;
        }
        final int r = c.getRed();
        final int g = c.getGreen();
        final int b = c.getBlue();
        for (int len = this.colorTab.length / 3, index = 0; index < len; ++index) {
            final int i = index * 3;
            if (this.usedEntry[index] && r == (this.colorTab[i] & 0xFF) && g == (this.colorTab[i + 1] & 0xFF) && b == (this.colorTab[i + 2] & 0xFF)) {
                return index;
            }
        }
        return -1;
    }
    
    protected void getImagePixels() {
        final int w = this.image.getWidth();
        final int h = this.image.getHeight();
        final int type = this.image.getType();
        if (w != this.width || h != this.height || type != 5) {
            final BufferedImage temp = new BufferedImage(this.width, this.height, 5);
            final Graphics2D g = temp.createGraphics();
            g.setColor(this.background);
            g.fillRect(0, 0, this.width, this.height);
            g.drawImage(this.image, 0, 0, null);
            this.image = temp;
        }
        this.pixels = ((DataBufferByte)this.image.getRaster().getDataBuffer()).getData();
    }
    
    protected void writeGraphicCtrlExt() throws IOException {
        this.out.write(33);
        this.out.write(249);
        this.out.write(4);
        int transp;
        int disp;
        if (this.transparent == null) {
            transp = 0;
            disp = 0;
        }
        else {
            transp = 1;
            disp = 2;
        }
        if (this.dispose >= 0) {
            disp = (this.dispose & 0x7);
        }
        disp <<= 2;
        this.out.write(0x0 | disp | 0x0 | transp);
        this.writeShort(this.delay);
        this.out.write(this.transIndex);
        this.out.write(0);
    }
    
    protected void writeImageDesc() throws IOException {
        this.out.write(44);
        this.writeShort(0);
        this.writeShort(0);
        this.writeShort(this.width);
        this.writeShort(this.height);
        if (this.firstFrame) {
            this.out.write(0);
        }
        else {
            this.out.write(0x80 | this.palSize);
        }
    }
    
    protected void writeLSD() throws IOException {
        this.writeShort(this.width);
        this.writeShort(this.height);
        this.out.write(0xF0 | this.palSize);
        this.out.write(0);
        this.out.write(0);
    }
    
    protected void writeNetscapeExt() throws IOException {
        this.out.write(33);
        this.out.write(255);
        this.out.write(11);
        this.writeString("NETSCAPE2.0");
        this.out.write(3);
        this.out.write(1);
        this.writeShort(this.repeat);
        this.out.write(0);
    }
    
    protected void writePalette() throws IOException {
        this.out.write(this.colorTab, 0, this.colorTab.length);
        for (int n = 768 - this.colorTab.length, i = 0; i < n; ++i) {
            this.out.write(0);
        }
    }
    
    protected void writePixels() throws IOException {
        final LZWEncoder encoder = new LZWEncoder(this.width, this.height, this.indexedPixels, this.colorDepth);
        encoder.encode(this.out);
    }
    
    protected void writeShort(final int value) throws IOException {
        this.out.write(value & 0xFF);
        this.out.write(value >> 8 & 0xFF);
    }
    
    protected void writeString(final String s) throws IOException {
        for (int i = 0; i < s.length(); ++i) {
            this.out.write((byte)s.charAt(i));
        }
    }
}
