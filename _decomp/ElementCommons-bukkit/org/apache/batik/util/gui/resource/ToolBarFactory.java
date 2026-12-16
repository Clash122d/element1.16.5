// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.resource;

import javax.swing.JButton;
import org.apache.batik.util.resources.ResourceFormatException;
import java.util.MissingResourceException;
import java.util.Iterator;
import java.util.List;
import java.awt.Component;
import javax.swing.JToolBar;
import java.util.ResourceBundle;
import org.apache.batik.util.resources.ResourceManager;

public class ToolBarFactory extends ResourceManager
{
    private static final String SEPARATOR = "-";
    private ButtonFactory buttonFactory;
    
    public ToolBarFactory(final ResourceBundle rb, final ActionMap am) {
        super(rb);
        this.buttonFactory = new ButtonFactory(rb, am);
    }
    
    public JToolBar createJToolBar(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JToolBar result = new JToolBar();
        final List buttons = this.getStringList(name);
        for (final Object button : buttons) {
            final String s = (String)button;
            if (s.equals("-")) {
                result.add(new JToolbarSeparator());
            }
            else {
                result.add(this.createJButton(s));
            }
        }
        return result;
    }
    
    public JButton createJButton(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        return this.buttonFactory.createJToolbarButton(name);
    }
}
