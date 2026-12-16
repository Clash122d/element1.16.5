// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.resource;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseListener;
import javax.swing.UIManager;
import java.awt.Insets;
import java.awt.Color;
import javax.swing.JToggleButton;

public class JToolbarToggleButton extends JToggleButton
{
    public JToolbarToggleButton() {
        this.initialize();
    }
    
    public JToolbarToggleButton(final String txt) {
        super(txt);
        this.initialize();
    }
    
    protected void initialize() {
        if (!System.getProperty("java.version").startsWith("1.3")) {
            this.setOpaque(false);
            this.setBackground(new Color(0, 0, 0, 0));
        }
        this.setBorderPainted(false);
        this.setMargin(new Insets(2, 2, 2, 2));
        if (!UIManager.getLookAndFeel().getName().equals("Windows")) {
            this.addMouseListener(new MouseListener());
        }
    }
    
    protected class MouseListener extends MouseAdapter
    {
        @Override
        public void mouseEntered(final MouseEvent ev) {
            JToolbarToggleButton.this.setBorderPainted(true);
        }
        
        @Override
        public void mouseExited(final MouseEvent ev) {
            JToolbarToggleButton.this.setBorderPainted(false);
        }
    }
}
