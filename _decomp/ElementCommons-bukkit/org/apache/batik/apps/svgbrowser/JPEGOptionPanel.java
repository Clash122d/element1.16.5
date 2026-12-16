// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.util.Dictionary;
import java.util.Hashtable;
import javax.swing.BorderFactory;
import java.awt.Component;
import javax.swing.JLabel;
import java.awt.Insets;
import org.apache.batik.util.gui.ExtendedGridBagConstraints;
import java.awt.LayoutManager;
import java.awt.GridBagLayout;
import javax.swing.JSlider;

public class JPEGOptionPanel extends OptionPanel
{
    protected JSlider quality;
    
    public JPEGOptionPanel() {
        super(new GridBagLayout());
        final ExtendedGridBagConstraints constraints = new ExtendedGridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.weightx = 0.0;
        constraints.weighty = 0.0;
        constraints.setGridBounds(constraints.fill = 0, 0, 1, 1);
        this.add(new JLabel(JPEGOptionPanel.resources.getString("JPEGOptionPanel.label")), constraints);
        (this.quality = new JSlider()).setMinimum(0);
        this.quality.setMaximum(100);
        this.quality.setMajorTickSpacing(10);
        this.quality.setMinorTickSpacing(5);
        this.quality.setPaintTicks(true);
        this.quality.setPaintLabels(true);
        this.quality.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        final Hashtable labels = new Hashtable();
        for (int i = 0; i < 100; i += 10) {
            labels.put(i, new JLabel("0." + i / 10));
        }
        labels.put(100, new JLabel("1"));
        this.quality.setLabelTable(labels);
        final Dimension dim = this.quality.getPreferredSize();
        this.quality.setPreferredSize(new Dimension(350, dim.height));
        constraints.weightx = 1.0;
        constraints.fill = 2;
        constraints.setGridBounds(1, 0, 1, 1);
        this.add(this.quality, constraints);
    }
    
    public float getQuality() {
        return this.quality.getValue() / 100.0f;
    }
    
    public static float showDialog(final Component parent) {
        final String title = JPEGOptionPanel.resources.getString("JPEGOptionPanel.dialog.title");
        final JPEGOptionPanel panel = new JPEGOptionPanel();
        final Dialog dialog = new Dialog(parent, title, panel);
        dialog.pack();
        dialog.setVisible(true);
        return panel.getQuality();
    }
}
