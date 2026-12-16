// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.resource;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import javax.swing.JComponent;

public class JToolbarSeparator extends JComponent
{
    public JToolbarSeparator() {
        this.setMaximumSize(new Dimension(15, Integer.MAX_VALUE));
    }
    
    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);
        final Dimension size = this.getSize();
        final int pos = size.width / 2;
        g.setColor(Color.gray);
        g.drawLine(pos, 3, pos, size.height - 5);
        g.drawLine(pos, 2, pos + 1, 2);
        g.setColor(Color.white);
        g.drawLine(pos + 1, 3, pos + 1, size.height - 5);
        g.drawLine(pos, size.height - 4, pos + 1, size.height - 4);
    }
}
