// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.resource;

import java.net.URL;
import javax.swing.Action;
import javax.swing.KeyStroke;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import javax.swing.AbstractButton;
import javax.swing.JSeparator;
import javax.swing.JComponent;
import java.util.Iterator;
import java.util.List;
import java.awt.Component;
import org.apache.batik.util.resources.ResourceFormatException;
import java.util.MissingResourceException;
import javax.swing.JMenuBar;
import java.util.ResourceBundle;
import javax.swing.ButtonGroup;
import org.apache.batik.util.resources.ResourceManager;

public class MenuFactory extends ResourceManager
{
    private static final String TYPE_MENU = "MENU";
    private static final String TYPE_ITEM = "ITEM";
    private static final String TYPE_RADIO = "RADIO";
    private static final String TYPE_CHECK = "CHECK";
    private static final String SEPARATOR = "-";
    private static final String TYPE_SUFFIX = ".type";
    private static final String TEXT_SUFFIX = ".text";
    private static final String MNEMONIC_SUFFIX = ".mnemonic";
    private static final String ACCELERATOR_SUFFIX = ".accelerator";
    private static final String ACTION_SUFFIX = ".action";
    private static final String SELECTED_SUFFIX = ".selected";
    private static final String ENABLED_SUFFIX = ".enabled";
    private static final String ICON_SUFFIX = ".icon";
    private ActionMap actions;
    private ButtonGroup buttonGroup;
    
    public MenuFactory(final ResourceBundle rb, final ActionMap am) {
        super(rb);
        this.actions = am;
        this.buttonGroup = null;
    }
    
    public JMenuBar createJMenuBar(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        return this.createJMenuBar(name, null);
    }
    
    public JMenuBar createJMenuBar(final String name, final String specialization) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JMenuBar result = new JMenuBar();
        final List menus = this.getSpecializedStringList(name, specialization);
        for (final Object menu : menus) {
            result.add(this.createJMenuComponent((String)menu, specialization));
        }
        return result;
    }
    
    protected String getSpecializedString(final String name, final String specialization) {
        String s;
        try {
            s = this.getString(name + '.' + specialization);
        }
        catch (final MissingResourceException mre) {
            s = this.getString(name);
        }
        return s;
    }
    
    protected List getSpecializedStringList(final String name, final String specialization) {
        List l;
        try {
            l = this.getStringList(name + '.' + specialization);
        }
        catch (final MissingResourceException mre) {
            l = this.getStringList(name);
        }
        return l;
    }
    
    protected boolean getSpecializedBoolean(final String name, final String specialization) {
        boolean b;
        try {
            b = this.getBoolean(name + '.' + specialization);
        }
        catch (final MissingResourceException mre) {
            b = this.getBoolean(name);
        }
        return b;
    }
    
    protected JComponent createJMenuComponent(final String name, final String specialization) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        if (name.equals("-")) {
            this.buttonGroup = null;
            return new JSeparator();
        }
        final String type = this.getSpecializedString(name + ".type", specialization);
        JComponent item = null;
        if (type.equals("RADIO")) {
            if (this.buttonGroup == null) {
                this.buttonGroup = new ButtonGroup();
            }
        }
        else {
            this.buttonGroup = null;
        }
        if (type.equals("MENU")) {
            item = this.createJMenu(name, specialization);
        }
        else if (type.equals("ITEM")) {
            item = this.createJMenuItem(name, specialization);
        }
        else if (type.equals("RADIO")) {
            item = this.createJRadioButtonMenuItem(name, specialization);
            this.buttonGroup.add((AbstractButton)item);
        }
        else {
            if (!type.equals("CHECK")) {
                throw new ResourceFormatException("Malformed resource", this.bundle.getClass().getName(), name + ".type");
            }
            item = this.createJCheckBoxMenuItem(name, specialization);
        }
        return item;
    }
    
    public JMenu createJMenu(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        return this.createJMenu(name, null);
    }
    
    public JMenu createJMenu(final String name, final String specialization) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JMenu result = new JMenu(this.getSpecializedString(name + ".text", specialization));
        this.initializeJMenuItem(result, name, specialization);
        final List items = this.getSpecializedStringList(name, specialization);
        for (final Object item : items) {
            result.add(this.createJMenuComponent((String)item, specialization));
        }
        return result;
    }
    
    public JMenuItem createJMenuItem(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        return this.createJMenuItem(name, null);
    }
    
    public JMenuItem createJMenuItem(final String name, final String specialization) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JMenuItem result = new JMenuItem(this.getSpecializedString(name + ".text", specialization));
        this.initializeJMenuItem(result, name, specialization);
        return result;
    }
    
    public JRadioButtonMenuItem createJRadioButtonMenuItem(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        return this.createJRadioButtonMenuItem(name, null);
    }
    
    public JRadioButtonMenuItem createJRadioButtonMenuItem(final String name, final String specialization) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JRadioButtonMenuItem result = new JRadioButtonMenuItem(this.getSpecializedString(name + ".text", specialization));
        this.initializeJMenuItem(result, name, specialization);
        try {
            result.setSelected(this.getSpecializedBoolean(name + ".selected", specialization));
        }
        catch (final MissingResourceException ex) {}
        return result;
    }
    
    public JCheckBoxMenuItem createJCheckBoxMenuItem(final String name) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        return this.createJCheckBoxMenuItem(name, null);
    }
    
    public JCheckBoxMenuItem createJCheckBoxMenuItem(final String name, final String specialization) throws MissingResourceException, ResourceFormatException, MissingListenerException {
        final JCheckBoxMenuItem result = new JCheckBoxMenuItem(this.getSpecializedString(name + ".text", specialization));
        this.initializeJMenuItem(result, name, specialization);
        try {
            result.setSelected(this.getSpecializedBoolean(name + ".selected", specialization));
        }
        catch (final MissingResourceException ex) {}
        return result;
    }
    
    protected void initializeJMenuItem(final JMenuItem item, final String name, final String specialization) throws ResourceFormatException, MissingListenerException {
        try {
            final Action a = this.actions.getAction(this.getSpecializedString(name + ".action", specialization));
            if (a == null) {
                throw new MissingListenerException("", "Action", name + ".action");
            }
            item.setAction(a);
            item.setText(this.getSpecializedString(name + ".text", specialization));
            if (a instanceof JComponentModifier) {
                ((JComponentModifier)a).addJComponent(item);
            }
        }
        catch (final MissingResourceException ex) {}
        try {
            final String s = this.getSpecializedString(name + ".icon", specialization);
            final URL url = this.actions.getClass().getResource(s);
            if (url != null) {
                item.setIcon(new ImageIcon(url));
            }
        }
        catch (final MissingResourceException ex2) {}
        try {
            final String str = this.getSpecializedString(name + ".mnemonic", specialization);
            if (str.length() != 1) {
                throw new ResourceFormatException("Malformed mnemonic", this.bundle.getClass().getName(), name + ".mnemonic");
            }
            item.setMnemonic(str.charAt(0));
        }
        catch (final MissingResourceException ex3) {}
        try {
            if (!(item instanceof JMenu)) {
                final String str = this.getSpecializedString(name + ".accelerator", specialization);
                final KeyStroke ks = KeyStroke.getKeyStroke(str);
                if (ks == null) {
                    throw new ResourceFormatException("Malformed accelerator", this.bundle.getClass().getName(), name + ".accelerator");
                }
                item.setAccelerator(ks);
            }
        }
        catch (final MissingResourceException ex4) {}
        try {
            item.setEnabled(this.getSpecializedBoolean(name + ".enabled", specialization));
        }
        catch (final MissingResourceException ex5) {}
    }
}
