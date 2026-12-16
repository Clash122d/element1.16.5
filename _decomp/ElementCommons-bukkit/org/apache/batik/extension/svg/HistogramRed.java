// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.util.Map;
import org.apache.batik.ext.awt.image.rendered.CachableRed;
import org.apache.batik.ext.awt.image.rendered.AbstractRed;

public class HistogramRed extends AbstractRed
{
    boolean[] computed;
    int tallied;
    int[] bins;
    
    public HistogramRed(final CachableRed src) {
        super(src, null);
        this.tallied = 0;
        this.bins = new int[256];
        final int tiles = this.getNumXTiles() * this.getNumYTiles();
        this.computed = new boolean[tiles];
    }
    
    public void tallyTile(final Raster r) {
        final int minX = r.getMinX();
        final int minY = r.getMinY();
        final int w = r.getWidth();
        final int h = r.getHeight();
        int[] samples = null;
        for (int y = minY; y < minY + h; ++y) {
            samples = r.getPixels(minX, y, w, 1, samples);
            int val;
            int[] bins;
            int n;
            for (int x = 0; x < 3 * w; val = samples[x++] * 5, val += samples[x++] * 9, val += samples[x++] * 2, bins = this.bins, n = val >> 4, ++bins[n], ++x) {}
        }
        ++this.tallied;
    }
    
    public int[] getHistogram() {
        if (this.tallied == this.computed.length) {
            return this.bins;
        }
        final CachableRed src = this.getSources().get(0);
        final int yt0 = src.getMinTileY();
        final int xtiles = src.getNumXTiles();
        final int xt0 = src.getMinTileX();
        for (int y = 0; y < src.getNumYTiles(); ++y) {
            for (int x = 0; x < xtiles; ++x) {
                final int idx = x + xt0 + y * xtiles;
                if (!this.computed[idx]) {
                    final Raster r = src.getTile(x + xt0, y + yt0);
                    this.tallyTile(r);
                    this.computed[idx] = true;
                }
            }
        }
        return this.bins;
    }
    
    @Override
    public WritableRaster copyData(final WritableRaster wr) {
        this.copyToRaster(wr);
        return wr;
    }
    
    @Override
    public Raster getTile(final int tileX, final int tileY) {
        final int yt = tileY - this.getMinTileY();
        final int xt = tileX - this.getMinTileX();
        final CachableRed src = this.getSources().get(0);
        final Raster r = src.getTile(tileX, tileY);
        final int idx = xt + yt * this.getNumXTiles();
        if (this.computed[idx]) {
            return r;
        }
        this.tallyTile(r);
        this.computed[idx] = true;
        return r;
    }
}
