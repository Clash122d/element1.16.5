// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui;

import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.event.ChangeEvent;
import java.awt.event.ActionListener;
import javax.swing.event.ChangeListener;
import java.awt.Insets;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JCheckBox;
import java.io.File;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import java.util.Locale;
import org.apache.batik.util.gui.resource.MissingListenerException;
import javax.swing.Action;
import org.apache.batik.util.gui.resource.ButtonFactory;
import java.awt.LayoutManager;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import java.awt.Component;
import java.util.HashMap;
import java.awt.Frame;
import javax.swing.JFrame;
import java.util.Map;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JDialog;

public class UserStyleDialog extends JDialog implements ActionMap
{
    public static final int OK_OPTION = 0;
    public static final int CANCEL_OPTION = 1;
    protected static final String RESOURCES = "org.apache.batik.util.gui.resources.UserStyleDialog";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected Panel panel;
    protected String chosenPath;
    protected int returnCode;
    protected Map listeners;
    
    public UserStyleDialog(final JFrame f) {
        super(f);
        this.listeners = new HashMap();
        this.setModal(true);
        this.setTitle(UserStyleDialog.resources.getString("Dialog.title"));
        this.listeners.put("OKButtonAction", new OKButtonAction());
        this.listeners.put("CancelButtonAction", new CancelButtonAction());
        this.getContentPane().add(this.panel = new Panel());
        this.getContentPane().add(this.createButtonsPanel(), "South");
        this.pack();
    }
    
    public int showDialog() {
        this.pack();
        this.setVisible(true);
        return this.returnCode;
    }
    
    public String getPath() {
        return this.chosenPath;
    }
    
    public void setPath(final String s) {
        this.chosenPath = s;
        this.panel.fileTextField.setText(s);
        this.panel.fileCheckBox.setSelected(true);
    }
    
    protected JPanel createButtonsPanel() {
        final JPanel p = new JPanel(new FlowLayout(2));
        final ButtonFactory bf = new ButtonFactory(UserStyleDialog.bundle, this);
        p.add(bf.createJButton("OKButton"));
        p.add(bf.createJButton("CancelButton"));
        return p;
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        return this.listeners.get(key);
    }
    
    static {
        UserStyleDialog.bundle = ResourceBundle.getBundle("org.apache.batik.util.gui.resources.UserStyleDialog", Locale.getDefault());
        UserStyleDialog.resources = new ResourceManager(UserStyleDialog.bundle);
    }
    
    protected class OKButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (UserStyleDialog.this.panel.fileCheckBox.isSelected()) {
                String path = UserStyleDialog.this.panel.fileTextField.getText();
                if (path.equals("")) {
                    JOptionPane.showMessageDialog(UserStyleDialog.this, UserStyleDialog.resources.getString("StyleDialogError.text"), UserStyleDialog.resources.getString("StyleDialogError.title"), 0);
                    return;
                }
                final File f = new File(path);
                if (f.exists()) {
                    if (f.isDirectory()) {
                        path = null;
                    }
                    else {
                        path = "file:" + path;
                    }
                }
                UserStyleDialog.this.chosenPath = path;
            }
            else {
                UserStyleDialog.this.chosenPath = null;
            }
            UserStyleDialog.this.returnCode = 0;
            UserStyleDialog.this.dispose();
        }
    }
    
    protected class CancelButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            UserStyleDialog.this.returnCode = 1;
            UserStyleDialog.this.dispose();
        }
    }
    
    public static class Panel extends JPanel
    {
        protected JCheckBox fileCheckBox;
        protected JLabel fileLabel;
        protected JTextField fileTextField;
        protected JButton browseButton;
        
        public Panel() {
            super(new GridBagLayout());
            this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), UserStyleDialog.resources.getString("Panel.title")));
            final ExtendedGridBagConstraints constraints = new ExtendedGridBagConstraints();
            constraints.insets = new Insets(5, 5, 5, 5);
            (this.fileCheckBox = new JCheckBox(UserStyleDialog.resources.getString("PanelFileCheckBox.text"))).addChangeListener(new FileCheckBoxChangeListener());
            constraints.weightx = 0.0;
            constraints.weighty = 0.0;
            constraints.setGridBounds(0, constraints.fill = 2, 3, 1);
            this.add(this.fileCheckBox, constraints);
            this.fileLabel = new JLabel(UserStyleDialog.resources.getString("PanelFileLabel.text"));
            constraints.weightx = 0.0;
            constraints.weighty = 0.0;
            constraints.fill = 2;
            constraints.setGridBounds(0, 3, 3, 1);
            this.add(this.fileLabel, constraints);
            this.fileTextField = new JTextField(30);
            constraints.weightx = 1.0;
            constraints.weighty = 0.0;
            constraints.setGridBounds(0, 4, constraints.fill = 2, 1);
            this.add(this.fileTextField, constraints);
            final ButtonFactory bf = new ButtonFactory(UserStyleDialog.bundle, null);
            constraints.weightx = 0.0;
            constraints.weighty = 0.0;
            constraints.fill = 0;
            constraints.anchor = 13;
            constraints.setGridBounds(2, 4, 1, 1);
            this.add(this.browseButton = bf.createJButton("PanelFileBrowseButton"), constraints);
            this.browseButton.addActionListener(new FileBrowseButtonAction());
            this.fileLabel.setEnabled(false);
            this.fileTextField.setEnabled(false);
            this.browseButton.setEnabled(false);
        }
        
        public String getPath() {
            if (this.fileCheckBox.isSelected()) {
                return this.fileTextField.getText();
            }
            return null;
        }
        
        public void setPath(final String s) {
            if (s == null) {
                this.fileTextField.setEnabled(false);
                this.fileCheckBox.setSelected(false);
            }
            else {
                this.fileTextField.setEnabled(true);
                this.fileTextField.setText(s);
                this.fileCheckBox.setSelected(true);
            }
        }
        
        protected class FileCheckBoxChangeListener implements ChangeListener
        {
            @Override
            public void stateChanged(final ChangeEvent e) {
                final boolean selected = Panel.this.fileCheckBox.isSelected();
                Panel.this.fileLabel.setEnabled(selected);
                Panel.this.fileTextField.setEnabled(selected);
                Panel.this.browseButton.setEnabled(selected);
            }
        }
        
        protected class FileBrowseButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final JFileChooser fileChooser = new JFileChooser(new File("."));
                fileChooser.setFileHidingEnabled(false);
                final int choice = fileChooser.showOpenDialog(Panel.this);
                if (choice == 0) {
                    final File f = fileChooser.getSelectedFile();
                    try {
                        Panel.this.fileTextField.setText(f.getCanonicalPath());
                    }
                    catch (final IOException ex) {}
                }
            }
        }
    }
}
