// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui;

import java.awt.GridBagConstraints;

public class ExtendedGridBagConstraints extends GridBagConstraints
{
    public void setGridBounds(final int x, final int y, final int width, final int height) {
        this.gridx = x;
        this.gridy = y;
        this.gridwidth = width;
        this.gridheight = height;
    }
    
    public void setWeight(final double weightx, final double weighty) {
        this.weightx = weightx;
        this.weighty = weighty;
    }
}
