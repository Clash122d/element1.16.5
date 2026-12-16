// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import java.io.IOException;
import java.util.Iterator;
import org.apache.xmlgraphics.java2d.color.ColorUtil;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.awt.geom.AffineTransform;
import java.awt.Color;
import java.io.Serializable;

public class PSState implements Serializable
{
    public static final String DEFAULT_DASH = "[] 0";
    public static final Color DEFAULT_RGB_COLOR;
    private static final long serialVersionUID = -3862731539801753248L;
    private AffineTransform transform;
    private List transformConcatList;
    private int linecap;
    private int linejoin;
    private float miterLimit;
    private double linewidth;
    private String dashpattern;
    private Color color;
    private String fontname;
    private float fontsize;
    
    public PSState() {
        this.transform = new AffineTransform();
        this.transformConcatList = new ArrayList();
        this.linewidth = 1.0;
        this.dashpattern = "[] 0";
        this.color = PSState.DEFAULT_RGB_COLOR;
    }
    
    public PSState(final PSState org, final boolean copyTransforms) {
        this.transform = new AffineTransform();
        this.transformConcatList = new ArrayList();
        this.linewidth = 1.0;
        this.dashpattern = "[] 0";
        this.color = PSState.DEFAULT_RGB_COLOR;
        this.transform = (AffineTransform)org.transform.clone();
        if (copyTransforms) {
            this.transformConcatList.addAll(org.transformConcatList);
        }
        this.linecap = org.linecap;
        this.linejoin = org.linejoin;
        this.miterLimit = org.miterLimit;
        this.linewidth = org.linewidth;
        this.dashpattern = org.dashpattern;
        this.color = org.color;
        this.fontname = org.fontname;
        this.fontsize = org.fontsize;
    }
    
    public AffineTransform getTransform() {
        return this.transform;
    }
    
    public boolean checkTransform(final AffineTransform tf) {
        return !tf.equals(this.transform);
    }
    
    public void concatMatrix(final AffineTransform transform) {
        this.transformConcatList.add(transform);
        this.transform.concatenate(transform);
    }
    
    public boolean useLineCap(final int value) {
        if (this.linecap != value) {
            this.linecap = value;
            return true;
        }
        return false;
    }
    
    public boolean useLineJoin(final int value) {
        if (this.linejoin != value) {
            this.linejoin = value;
            return true;
        }
        return false;
    }
    
    public boolean useMiterLimit(final float value) {
        if (this.miterLimit != value) {
            this.miterLimit = value;
            return true;
        }
        return false;
    }
    
    public boolean useLineWidth(final double value) {
        if (this.linewidth != value) {
            this.linewidth = value;
            return true;
        }
        return false;
    }
    
    public boolean useDash(final String pattern) {
        if (!this.dashpattern.equals(pattern)) {
            this.dashpattern = pattern;
            return true;
        }
        return false;
    }
    
    public boolean useColor(final Color value) {
        if (!ColorUtil.isSameColor(this.color, value)) {
            this.color = value;
            return true;
        }
        return false;
    }
    
    public boolean useFont(final String name, final float size) {
        if (name == null) {
            throw new NullPointerException("font name must not be null");
        }
        if (this.fontname == null || !this.fontname.equals(name) || this.fontsize != size) {
            this.fontname = name;
            this.fontsize = size;
            return true;
        }
        return false;
    }
    
    public void reestablish(final PSGenerator gen) throws IOException {
        for (final Object aTransformConcatList : this.transformConcatList) {
            gen.concatMatrix((AffineTransform)aTransformConcatList);
        }
        gen.useLineCap(this.linecap);
        gen.useLineWidth(this.linewidth);
        gen.useDash(this.dashpattern);
        gen.useColor(this.color);
        if (this.fontname != null) {
            gen.useFont(this.fontname, this.fontsize);
        }
    }
    
    static {
        DEFAULT_RGB_COLOR = Color.black;
    }
}
