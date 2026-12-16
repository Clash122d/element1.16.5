// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import javax.swing.JPanel;
import java.awt.Component;
import javax.swing.JLabel;
import java.awt.Insets;
import org.apache.batik.util.gui.ExtendedGridBagConstraints;
import java.awt.LayoutManager;
import java.awt.GridBagLayout;
import javax.swing.JCheckBox;

public class PNGOptionPanel extends OptionPanel
{
    protected JCheckBox check;
    
    public PNGOptionPanel() {
        super(new GridBagLayout());
        final ExtendedGridBagConstraints constraints = new ExtendedGridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.weightx = 0.0;
        constraints.weighty = 0.0;
        constraints.setGridBounds(constraints.fill = 0, 0, 1, 1);
        this.add(new JLabel(PNGOptionPanel.resources.getString("PNGOptionPanel.label")), constraints);
        this.check = new JCheckBox();
        constraints.weightx = 1.0;
        constraints.fill = 2;
        constraints.setGridBounds(1, 0, 1, 1);
        this.add(this.check, constraints);
    }
    
    public boolean isIndexed() {
        return this.check.isSelected();
    }
    
    public static boolean showDialog(final Component parent) {
        final String title = PNGOptionPanel.resources.getString("PNGOptionPanel.dialog.title");
        final PNGOptionPanel panel = new PNGOptionPanel();
        final Dialog dialog = new Dialog(parent, title, panel);
        dialog.pack();
        dialog.setVisible(true);
        return panel.isIndexed();
    }
}
