// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import java.util.Iterator;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.LinkedList;
import java.util.List;
import org.apache.batik.swing.gvt.Overlay;

public class SVGUpdateOverlay implements Overlay
{
    List rects;
    int size;
    int updateCount;
    int[] counts;
    
    public SVGUpdateOverlay(final int size, final int numUpdates) {
        this.rects = new LinkedList();
        this.size = size;
        this.counts = new int[numUpdates];
    }
    
    public void addRect(final Rectangle r) {
        this.rects.add(r);
        if (this.rects.size() > this.size) {
            this.rects.remove(0);
        }
        ++this.updateCount;
    }
    
    public void endUpdate() {
        int i;
        for (i = 0; i < this.counts.length - 1; ++i) {
            this.counts[i] = this.counts[i + 1];
        }
        this.counts[i] = this.updateCount;
        this.updateCount = 0;
        int num = this.rects.size();
        for (i = this.counts.length - 1; i >= 0; --i) {
            if (this.counts[i] > num) {
                this.counts[i] = num;
            }
            num -= this.counts[i];
        }
        final int[] counts = this.counts;
        final int n = 0;
        counts[n] += num;
    }
    
    @Override
    public void paint(final Graphics g) {
        final Iterator i = this.rects.iterator();
        int count = 0;
        int idx;
        int group;
        for (idx = 0, group = 0; group < this.counts.length - 1 && idx == this.counts[group]; ++group) {}
        final int cmax = this.counts.length - 1;
        while (i.hasNext()) {
            final Rectangle r = i.next();
            final Color c = new Color(1.0f, (cmax - group) / (float)cmax, 0.0f, (count + 1.0f) / this.rects.size());
            g.setColor(c);
            g.drawRect(r.x, r.y, r.width, r.height);
            ++count;
            ++idx;
            while (group < this.counts.length - 1 && idx == this.counts[group]) {
                ++group;
                idx = 0;
            }
        }
    }
}
