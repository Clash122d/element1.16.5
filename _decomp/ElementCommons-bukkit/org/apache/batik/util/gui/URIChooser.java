// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui;

import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.event.DocumentEvent;
import java.util.Locale;
import org.apache.batik.util.gui.resource.MissingListenerException;
import javax.swing.Action;
import java.awt.FlowLayout;
import javax.swing.event.DocumentListener;
import javax.swing.JLabel;
import java.awt.Insets;
import javax.swing.BorderFactory;
import java.awt.LayoutManager;
import java.awt.GridBagLayout;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.Frame;
import javax.swing.JFrame;
import java.util.HashMap;
import java.awt.Dialog;
import java.util.Map;
import javax.swing.filechooser.FileFilter;
import javax.swing.JButton;
import javax.swing.JTextField;
import org.apache.batik.util.gui.resource.ButtonFactory;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JDialog;

public class URIChooser extends JDialog implements ActionMap
{
    public static final int OK_OPTION = 0;
    public static final int CANCEL_OPTION = 1;
    protected static final String RESOURCES = "org.apache.batik.util.gui.resources.URIChooserMessages";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected ButtonFactory buttonFactory;
    protected JTextField textField;
    protected JButton okButton;
    protected JButton clearButton;
    protected String currentPath;
    protected FileFilter fileFilter;
    protected int returnCode;
    protected String chosenPath;
    protected Map listeners;
    
    public URIChooser(final JDialog d) {
        super(d);
        this.currentPath = ".";
        this.listeners = new HashMap(10);
        this.initialize();
    }
    
    public URIChooser(final JFrame f) {
        super(f);
        this.currentPath = ".";
        this.listeners = new HashMap(10);
        this.initialize();
    }
    
    public int showDialog() {
        this.pack();
        this.setVisible(true);
        return this.returnCode;
    }
    
    public String getText() {
        return this.chosenPath;
    }
    
    public void setFileFilter(final FileFilter ff) {
        this.fileFilter = ff;
    }
    
    protected void initialize() {
        this.setModal(true);
        this.listeners.put("BrowseButtonAction", new BrowseButtonAction());
        this.listeners.put("OKButtonAction", new OKButtonAction());
        this.listeners.put("CancelButtonAction", new CancelButtonAction());
        this.listeners.put("ClearButtonAction", new ClearButtonAction());
        this.setTitle(URIChooser.resources.getString("Dialog.title"));
        this.buttonFactory = new ButtonFactory(URIChooser.bundle, this);
        this.getContentPane().add(this.createURISelectionPanel(), "North");
        this.getContentPane().add(this.createButtonsPanel(), "South");
    }
    
    protected JPanel createURISelectionPanel() {
        final JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        final ExtendedGridBagConstraints constraints = new ExtendedGridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.weightx = 0.0;
        constraints.weighty = 0.0;
        constraints.setGridBounds(0, 0, constraints.fill = 2, 1);
        p.add(new JLabel(URIChooser.resources.getString("Dialog.label")), constraints);
        this.textField = new JTextField(30);
        this.textField.getDocument().addDocumentListener(new DocumentAdapter());
        constraints.weightx = 1.0;
        constraints.weighty = 0.0;
        constraints.fill = 2;
        constraints.setGridBounds(0, 1, 1, 1);
        p.add(this.textField, constraints);
        constraints.weightx = 0.0;
        constraints.weighty = 0.0;
        constraints.fill = 0;
        constraints.setGridBounds(1, 1, 1, 1);
        p.add(this.buttonFactory.createJButton("BrowseButton"), constraints);
        return p;
    }
    
    protected JPanel createButtonsPanel() {
        final JPanel p = new JPanel(new FlowLayout());
        p.add(this.okButton = this.buttonFactory.createJButton("OKButton"));
        p.add(this.buttonFactory.createJButton("CancelButton"));
        p.add(this.clearButton = this.buttonFactory.createJButton("ClearButton"));
        this.okButton.setEnabled(false);
        this.clearButton.setEnabled(false);
        return p;
    }
    
    protected void updateOKButtonAction() {
        this.okButton.setEnabled(!this.textField.getText().equals(""));
    }
    
    protected void updateClearButtonAction() {
        this.clearButton.setEnabled(!this.textField.getText().equals(""));
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        return this.listeners.get(key);
    }
    
    static {
        URIChooser.bundle = ResourceBundle.getBundle("org.apache.batik.util.gui.resources.URIChooserMessages", Locale.getDefault());
        URIChooser.resources = new ResourceManager(URIChooser.bundle);
    }
    
    protected class DocumentAdapter implements DocumentListener
    {
        @Override
        public void changedUpdate(final DocumentEvent e) {
            URIChooser.this.updateOKButtonAction();
            URIChooser.this.updateClearButtonAction();
        }
        
        @Override
        public void insertUpdate(final DocumentEvent e) {
            URIChooser.this.updateOKButtonAction();
            URIChooser.this.updateClearButtonAction();
        }
        
        @Override
        public void removeUpdate(final DocumentEvent e) {
            URIChooser.this.updateOKButtonAction();
            URIChooser.this.updateClearButtonAction();
        }
    }
    
    protected class BrowseButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final JFileChooser fileChooser = new JFileChooser(URIChooser.this.currentPath);
            fileChooser.setFileHidingEnabled(false);
            fileChooser.setFileSelectionMode(2);
            if (URIChooser.this.fileFilter != null) {
                fileChooser.setFileFilter(URIChooser.this.fileFilter);
            }
            final int choice = fileChooser.showOpenDialog(URIChooser.this);
            if (choice == 0) {
                final File f = fileChooser.getSelectedFile();
                try {
                    URIChooser.this.textField.setText(URIChooser.this.currentPath = f.getCanonicalPath());
                }
                catch (final IOException ex) {}
            }
        }
    }
    
    protected class OKButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            URIChooser.this.returnCode = 0;
            URIChooser.this.chosenPath = URIChooser.this.textField.getText();
            URIChooser.this.dispose();
        }
    }
    
    protected class CancelButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            URIChooser.this.returnCode = 1;
            URIChooser.this.dispose();
            URIChooser.this.textField.setText(URIChooser.this.chosenPath);
        }
    }
    
    protected class ClearButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            URIChooser.this.textField.setText("");
        }
    }
}
