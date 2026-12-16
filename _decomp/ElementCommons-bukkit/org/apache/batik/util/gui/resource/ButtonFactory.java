// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.resource;

import java.net.URL;
import javax.swing.Action;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.JToggleButton;
import org.apache.batik.util.resources.ResourceFormatException;
import javax.swing.AbstractButton;
import java.util.MissingResourceException;
import javax.swing.JButton;
import java.util.ResourceBundle;
import org.apache.batik.util.resources.ResourceManager;

public class ButtonFactory extends ResourceManager
{
    private static final String ICON_SUFFIX = ".icon";
    private static final String TEXT_SUFFIX = ".text";
    private static final String MNEMONIC_SUFFIX = ".mnemonic";
    private static final String ACTION_SUFFIX = ".action";
    private static final String SELECTED_SUFFIX = ".selected";
    private static final String TOOLTIP_SUFFIX = ".tooltip";
    private ActionMap actions;
    
    public ButtonFactory(final ResourceBundle rb, final ActionMap am) {
        super(rb);
        this.actions = am;
    }
    
    public JButton createJButton(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        JButton result;
        try {
            result = new JButton(this.getString(name + ".text"));
        }
        catch (final MissingResourceException e) {
            result = new JButton();
        }
        this.initializeButton(result, name);
        return result;
    }
    
    public JButton createJToolbarButton(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        JButton result;
        try {
            result = new JToolbarButton(this.getString(name + ".text"));
        }
        catch (final MissingResourceException e) {
            result = new JToolbarButton();
        }
        this.initializeButton(result, name);
        return result;
    }
    
    public JToggleButton createJToolbarToggleButton(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        JToggleButton result;
        try {
            result = new JToolbarToggleButton(this.getString(name + ".text"));
        }
        catch (final MissingResourceException e) {
            result = new JToolbarToggleButton();
        }
        this.initializeButton(result, name);
        return result;
    }
    
    public JRadioButton createJRadioButton(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JRadioButton result = new JRadioButton(this.getString(name + ".text"));
        this.initializeButton(result, name);
        try {
            result.setSelected(this.getBoolean(name + ".selected"));
        }
        catch (final MissingResourceException ex) {}
        return result;
    }
    
    public JCheckBox createJCheckBox(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JCheckBox result = new JCheckBox(this.getString(name + ".text"));
        this.initializeButton(result, name);
        try {
            result.setSelected(this.getBoolean(name + ".selected"));
        }
        catch (final MissingResourceException ex) {}
        return result;
    }
    
    private void initializeButton(final AbstractButton b, final String name) throws ResourceFormatException, MissingListenerException {
        try {
            final Action a = this.actions.getAction(this.getString(name + ".action"));
            if (a == null) {
                throw new MissingListenerException("", "Action", name + ".action");
            }
            b.setAction(a);
            try {
                b.setText(this.getString(name + ".text"));
            }
            catch (final MissingResourceException ex) {}
            if (a instanceof JComponentModifier) {
                ((JComponentModifier)a).addJComponent(b);
            }
        }
        catch (final MissingResourceException ex2) {}
        try {
            final String s = this.getString(name + ".icon");
            final URL url = this.actions.getClass().getResource(s);
            if (url != null) {
                b.setIcon(new ImageIcon(url));
            }
        }
        catch (final MissingResourceException ex3) {}
        try {
            final String str = this.getString(name + ".mnemonic");
            if (str.length() != 1) {
                throw new ResourceFormatException("Malformed mnemonic", this.bundle.getClass().getName(), name + ".mnemonic");
            }
            b.setMnemonic(str.charAt(0));
        }
        catch (final MissingResourceException ex4) {}
        try {
            final String s = this.getString(name + ".tooltip");
            if (s != null) {
                b.setToolTipText(s);
            }
        }
        catch (final MissingResourceException ex5) {}
    }
}
