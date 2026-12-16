// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui;

import javax.swing.event.ListSelectionEvent;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import java.net.URL;
import java.util.MissingResourceException;
import javax.swing.ImageIcon;
import javax.swing.Icon;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.event.ListSelectionListener;
import javax.swing.JScrollPane;
import java.awt.Insets;
import java.util.StringTokenizer;
import javax.swing.ListCellRenderer;
import javax.swing.ListModel;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import java.util.Locale;
import org.apache.batik.util.gui.resource.ButtonFactory;
import java.awt.LayoutManager;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import org.apache.batik.util.gui.resource.MissingListenerException;
import javax.swing.Action;
import java.awt.Component;
import java.util.HashMap;
import java.awt.Frame;
import javax.swing.JFrame;
import java.util.Map;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JDialog;

public class LanguageDialog extends JDialog implements ActionMap
{
    public static final int OK_OPTION = 0;
    public static final int CANCEL_OPTION = 1;
    protected static final String RESOURCES = "org.apache.batik.util.gui.resources.LanguageDialogMessages";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected Map listeners;
    protected Panel panel;
    protected int returnCode;
    
    public LanguageDialog(final JFrame f) {
        super(f);
        this.listeners = new HashMap();
        this.panel = new Panel();
        this.setModal(true);
        this.setTitle(LanguageDialog.resources.getString("Dialog.title"));
        this.listeners.put("OKButtonAction", new OKButtonAction());
        this.listeners.put("CancelButtonAction", new CancelButtonAction());
        this.getContentPane().add(this.panel);
        this.getContentPane().add(this.createButtonsPanel(), "South");
        this.pack();
    }
    
    public int showDialog() {
        this.setVisible(true);
        return this.returnCode;
    }
    
    public void setLanguages(final String s) {
        this.panel.setLanguages(s);
    }
    
    public String getLanguages() {
        return this.panel.getLanguages();
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        return this.listeners.get(key);
    }
    
    protected JPanel createButtonsPanel() {
        final JPanel p = new JPanel(new FlowLayout(2));
        final ButtonFactory bf = new ButtonFactory(LanguageDialog.bundle, this);
        p.add(bf.createJButton("OKButton"));
        p.add(bf.createJButton("CancelButton"));
        return p;
    }
    
    static {
        LanguageDialog.bundle = ResourceBundle.getBundle("org.apache.batik.util.gui.resources.LanguageDialogMessages", Locale.getDefault());
        LanguageDialog.resources = new ResourceManager(LanguageDialog.bundle);
    }
    
    public static class Panel extends JPanel implements ActionMap
    {
        protected JList userList;
        protected JList languageList;
        protected DefaultListModel userListModel;
        protected DefaultListModel languageListModel;
        protected JButton addLanguageButton;
        protected JButton removeLanguageButton;
        protected JButton upLanguageButton;
        protected JButton downLanguageButton;
        protected JButton clearLanguageButton;
        protected Map listeners;
        private static Map iconMap;
        
        public Panel() {
            super(new GridBagLayout());
            this.userListModel = new DefaultListModel();
            this.languageListModel = new DefaultListModel();
            this.listeners = new HashMap();
            initCountryIcons();
            this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), LanguageDialog.resources.getString("Panel.title")));
            this.listeners.put("AddLanguageButtonAction", new AddLanguageButtonAction());
            this.listeners.put("RemoveLanguageButtonAction", new RemoveLanguageButtonAction());
            this.listeners.put("UpLanguageButtonAction", new UpLanguageButtonAction());
            this.listeners.put("DownLanguageButtonAction", new DownLanguageButtonAction());
            this.listeners.put("ClearLanguageButtonAction", new ClearLanguageButtonAction());
            (this.userList = new JList(this.userListModel)).setCellRenderer(new IconAndTextCellRenderer());
            (this.languageList = new JList(this.languageListModel)).setCellRenderer(new IconAndTextCellRenderer());
            final StringTokenizer st = new StringTokenizer(LanguageDialog.resources.getString("Country.list"), " ");
            while (st.hasMoreTokens()) {
                this.languageListModel.addElement(st.nextToken());
            }
            final ExtendedGridBagConstraints constraints = new ExtendedGridBagConstraints();
            constraints.insets = new Insets(5, 5, 5, 5);
            constraints.weightx = 1.0;
            constraints.weighty = 1.0;
            constraints.setGridBounds(0, 0, constraints.fill = 1, 1);
            final JScrollPane sp = new JScrollPane();
            sp.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(), LanguageDialog.resources.getString("Languages.title")), BorderFactory.createLoweredBevelBorder()));
            sp.getViewport().add(this.languageList);
            this.add(sp, constraints);
            this.languageList.setSelectionMode(0);
            this.languageList.addListSelectionListener(new LanguageListSelectionListener());
            constraints.setGridBounds(2, 0, 1, 1);
            final JScrollPane sp2 = new JScrollPane();
            sp2.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(), LanguageDialog.resources.getString("User.title")), BorderFactory.createLoweredBevelBorder()));
            sp2.getViewport().add(this.userList);
            this.add(sp2, constraints);
            this.userList.setSelectionMode(0);
            this.userList.addListSelectionListener(new UserListSelectionListener());
            constraints.setGridBounds(0, 1, 3, 1);
            constraints.weightx = 0.0;
            constraints.weighty = 0.0;
            this.add(new JLabel(LanguageDialog.resources.getString("InfoLabel.text")), constraints);
            final ButtonFactory bf = new ButtonFactory(LanguageDialog.bundle, this);
            final JPanel p = new JPanel(new GridLayout(5, 1, 0, 3));
            p.add(this.addLanguageButton = bf.createJButton("AddLanguageButton"));
            this.addLanguageButton.setEnabled(false);
            p.add(this.removeLanguageButton = bf.createJButton("RemoveLanguageButton"));
            this.removeLanguageButton.setEnabled(false);
            p.add(this.upLanguageButton = bf.createJButton("UpLanguageButton"));
            this.upLanguageButton.setEnabled(false);
            p.add(this.downLanguageButton = bf.createJButton("DownLanguageButton"));
            this.downLanguageButton.setEnabled(false);
            p.add(this.clearLanguageButton = bf.createJButton("ClearLanguageButton"));
            this.clearLanguageButton.setEnabled(false);
            final JPanel t = new JPanel(new GridBagLayout());
            constraints.setGridBounds(1, 0, 1, 1);
            this.add(t, constraints);
            constraints.fill = 2;
            constraints.setGridBounds(0, 0, 1, 1);
            constraints.insets = new Insets(0, 0, 0, 0);
            t.add(p, constraints);
            sp2.setPreferredSize(sp.getPreferredSize());
        }
        
        public static synchronized void initCountryIcons() {
            if (Panel.iconMap == null) {
                Panel.iconMap = new HashMap();
                final StringTokenizer st = new StringTokenizer(LanguageDialog.resources.getString("Country.list"), " ");
                while (st.hasMoreTokens()) {
                    computeCountryIcon(Panel.class, st.nextToken());
                }
            }
        }
        
        public String getLanguages() {
            final StringBuffer result = new StringBuffer();
            if (this.userListModel.getSize() > 0) {
                result.append(this.userListModel.getElementAt(0));
                for (int i = 1; i < this.userListModel.getSize(); ++i) {
                    result.append(',');
                    result.append(this.userListModel.getElementAt(i));
                }
            }
            return result.toString();
        }
        
        public void setLanguages(final String str) {
            for (int len = this.userListModel.getSize(), i = 0; i < len; ++i) {
                final Object o = this.userListModel.getElementAt(0);
                this.userListModel.removeElementAt(0);
                final String userListModelStr = (String)o;
                int size;
                int n;
                for (size = this.languageListModel.getSize(), n = 0; n < size; ++n) {
                    final String s = this.languageListModel.getElementAt(n);
                    if (userListModelStr.compareTo(s) > 0) {
                        break;
                    }
                }
                this.languageListModel.insertElementAt(o, n);
            }
            final StringTokenizer st = new StringTokenizer(str, ",");
            while (st.hasMoreTokens()) {
                final String s2 = st.nextToken();
                this.userListModel.addElement(s2);
                this.languageListModel.removeElement(s2);
            }
            this.updateButtons();
        }
        
        protected void updateButtons() {
            int size = this.userListModel.size();
            int i = this.userList.getSelectedIndex();
            boolean empty = size == 0;
            boolean selected = i != -1;
            final boolean zeroSelected = i == 0;
            final boolean lastSelected = i == size - 1;
            this.removeLanguageButton.setEnabled(!empty && selected);
            this.upLanguageButton.setEnabled(!empty && selected && !zeroSelected);
            this.downLanguageButton.setEnabled(!empty && selected && !lastSelected);
            this.clearLanguageButton.setEnabled(!empty);
            size = this.languageListModel.size();
            i = this.languageList.getSelectedIndex();
            empty = (size == 0);
            selected = (i != -1);
            this.addLanguageButton.setEnabled(!empty && selected);
        }
        
        protected String getCountryText(final String code) {
            return LanguageDialog.resources.getString(code + ".text");
        }
        
        protected Icon getCountryIcon(final String code) {
            return computeCountryIcon(this.getClass(), code);
        }
        
        private static Icon computeCountryIcon(final Class ref, final String code) {
            ImageIcon icon = null;
            try {
                if ((icon = Panel.iconMap.get(code)) != null) {
                    return icon;
                }
                final String s = LanguageDialog.resources.getString(code + ".icon");
                final URL url = ref.getResource(s);
                if (url != null) {
                    Panel.iconMap.put(code, icon = new ImageIcon(url));
                    return icon;
                }
            }
            catch (final MissingResourceException ex) {}
            return new ImageIcon(ref.getResource("resources/blank.gif"));
        }
        
        @Override
        public Action getAction(final String key) throws MissingListenerException {
            return this.listeners.get(key);
        }
        
        static {
            Panel.iconMap = null;
        }
        
        protected class AddLanguageButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final int i = Panel.this.languageList.getSelectedIndex();
                final Object o = Panel.this.languageListModel.getElementAt(i);
                Panel.this.languageListModel.removeElementAt(i);
                Panel.this.userListModel.addElement(o);
                Panel.this.userList.setSelectedValue(o, true);
            }
        }
        
        protected class RemoveLanguageButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final int i = Panel.this.userList.getSelectedIndex();
                final Object o = Panel.this.userListModel.getElementAt(i);
                Panel.this.userListModel.removeElementAt(i);
                final String userListModelStr = (String)o;
                int size;
                int n;
                for (size = Panel.this.languageListModel.getSize(), n = 0; n < size; ++n) {
                    final String s = Panel.this.languageListModel.getElementAt(n);
                    if (userListModelStr.compareTo(s) > 0) {
                        break;
                    }
                }
                Panel.this.languageListModel.insertElementAt(o, n);
                Panel.this.languageList.setSelectedValue(o, true);
                Panel.this.updateButtons();
            }
        }
        
        protected class UpLanguageButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final int i = Panel.this.userList.getSelectedIndex();
                final Object o = Panel.this.userListModel.getElementAt(i);
                Panel.this.userListModel.removeElementAt(i);
                Panel.this.userListModel.insertElementAt(o, i - 1);
                Panel.this.userList.setSelectedIndex(i - 1);
            }
        }
        
        protected class DownLanguageButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final int i = Panel.this.userList.getSelectedIndex();
                final Object o = Panel.this.userListModel.getElementAt(i);
                Panel.this.userListModel.removeElementAt(i);
                Panel.this.userListModel.insertElementAt(o, i + 1);
                Panel.this.userList.setSelectedIndex(i + 1);
            }
        }
        
        protected class ClearLanguageButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                for (int len = Panel.this.userListModel.getSize(), i = 0; i < len; ++i) {
                    final Object o = Panel.this.userListModel.getElementAt(0);
                    Panel.this.userListModel.removeElementAt(0);
                    final String userListModelStr = (String)o;
                    int size;
                    int n;
                    for (size = Panel.this.languageListModel.getSize(), n = 0; n < size; ++n) {
                        final String s = Panel.this.languageListModel.getElementAt(n);
                        if (userListModelStr.compareTo(s) > 0) {
                            break;
                        }
                    }
                    Panel.this.languageListModel.insertElementAt(o, n);
                }
                Panel.this.updateButtons();
            }
        }
        
        protected class LanguageListSelectionListener implements ListSelectionListener
        {
            @Override
            public void valueChanged(final ListSelectionEvent e) {
                final int i = Panel.this.languageList.getSelectedIndex();
                Panel.this.userList.getSelectionModel().clearSelection();
                Panel.this.languageList.setSelectedIndex(i);
                Panel.this.updateButtons();
            }
        }
        
        protected class UserListSelectionListener implements ListSelectionListener
        {
            @Override
            public void valueChanged(final ListSelectionEvent e) {
                final int i = Panel.this.userList.getSelectedIndex();
                Panel.this.languageList.getSelectionModel().clearSelection();
                Panel.this.userList.setSelectedIndex(i);
                Panel.this.updateButtons();
            }
        }
        
        protected class IconAndTextCellRenderer extends JLabel implements ListCellRenderer
        {
            public IconAndTextCellRenderer() {
                this.setOpaque(true);
                this.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
            }
            
            @Override
            public Component getListCellRendererComponent(final JList list, final Object value, final int index, final boolean isSelected, final boolean cellHasFocus) {
                final String s = (String)value;
                this.setText(Panel.this.getCountryText(s));
                this.setIcon(Panel.this.getCountryIcon(s));
                this.setEnabled(list.isEnabled());
                this.setFont(list.getFont());
                if (isSelected) {
                    this.setBackground(list.getSelectionBackground());
                    this.setForeground(list.getSelectionForeground());
                }
                else {
                    this.setBackground(list.getBackground());
                    this.setForeground(list.getForeground());
                }
                return this;
            }
        }
    }
    
    protected class OKButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            LanguageDialog.this.returnCode = 0;
            LanguageDialog.this.dispose();
        }
    }
    
    protected class CancelButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            LanguageDialog.this.returnCode = 1;
            LanguageDialog.this.dispose();
        }
    }
}
