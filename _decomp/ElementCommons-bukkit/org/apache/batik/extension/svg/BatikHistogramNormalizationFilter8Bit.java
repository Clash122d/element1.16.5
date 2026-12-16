// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import java.awt.image.SampleModel;
import java.awt.RenderingHints;
import org.apache.batik.ext.awt.image.rendered.ComponentTransferRed;
import org.apache.batik.ext.awt.image.LinearTransfer;
import org.apache.batik.ext.awt.image.TransferFunction;
import java.awt.image.RenderedImage;
import java.awt.geom.AffineTransform;
import java.awt.image.renderable.RenderContext;
import java.util.Map;
import org.apache.batik.ext.awt.image.renderable.Filter;
import org.apache.batik.ext.awt.image.renderable.AbstractColorInterpolationRable;

public class BatikHistogramNormalizationFilter8Bit extends AbstractColorInterpolationRable implements BatikHistogramNormalizationFilter
{
    private float trim;
    protected int[] histo;
    protected float slope;
    protected float intercept;
    
    @Override
    public void setSource(final Filter src) {
        this.init(src, null);
    }
    
    @Override
    public Filter getSource() {
        return this.getSources().get(0);
    }
    
    @Override
    public float getTrim() {
        return this.trim;
    }
    
    @Override
    public void setTrim(final float trim) {
        this.trim = trim;
        this.touch();
    }
    
    public BatikHistogramNormalizationFilter8Bit(final Filter src, final float trim) {
        this.trim = 0.01f;
        this.histo = null;
        this.setSource(src);
        this.setTrim(trim);
    }
    
    public void computeHistogram(RenderContext rc) {
        if (this.histo != null) {
            return;
        }
        final Filter src = this.getSource();
        float scale = 100.0f / src.getWidth();
        final float yscale = 100.0f / src.getHeight();
        if (scale > yscale) {
            scale = yscale;
        }
        final AffineTransform at = AffineTransform.getScaleInstance(scale, scale);
        rc = new RenderContext(at, rc.getRenderingHints());
        final RenderedImage histRI = this.getSource().createRendering(rc);
        this.histo = new HistogramRed(this.convertSourceCS(histRI)).getHistogram();
        final int t = (int)(histRI.getWidth() * histRI.getHeight() * this.trim + 0.5);
        int c = 0;
        int i;
        for (i = 0; i < 255; ++i) {
            c += this.histo[i];
            if (c >= t) {
                break;
            }
        }
        final int low = i;
        c = 0;
        for (i = 255; i > 0; --i) {
            c += this.histo[i];
            if (c >= t) {
                break;
            }
        }
        final int hi = i;
        this.slope = 255.0f / (hi - low);
        this.intercept = this.slope * -low / 255.0f;
    }
    
    @Override
    public RenderedImage createRendering(final RenderContext rc) {
        final RenderedImage srcRI = this.getSource().createRendering(rc);
        if (srcRI == null) {
            return null;
        }
        this.computeHistogram(rc);
        final SampleModel sm = srcRI.getSampleModel();
        final int bands = sm.getNumBands();
        final TransferFunction[] tfs = new TransferFunction[bands];
        final TransferFunction tf = new LinearTransfer(this.slope, this.intercept);
        for (int i = 0; i < tfs.length; ++i) {
            tfs[i] = tf;
        }
        return new ComponentTransferRed(this.convertSourceCS(srcRI), tfs, null);
    }
}
