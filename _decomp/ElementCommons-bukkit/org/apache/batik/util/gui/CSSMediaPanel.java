// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui;

import java.awt.FlowLayout;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListSelectionEvent;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import java.util.Locale;
import org.apache.batik.util.gui.resource.MissingListenerException;
import javax.swing.Action;
import java.util.Enumeration;
import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.Iterator;
import java.util.List;
import org.apache.batik.util.gui.resource.ButtonFactory;
import java.awt.Component;
import javax.swing.JScrollPane;
import javax.swing.event.ListDataListener;
import javax.swing.event.ListSelectionListener;
import javax.swing.ListModel;
import java.awt.Insets;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.util.HashMap;
import java.awt.LayoutManager;
import java.awt.GridBagLayout;
import java.util.Map;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JPanel;

public class CSSMediaPanel extends JPanel implements ActionMap
{
    protected static final String RESOURCES = "org.apache.batik.util.gui.resources.CSSMediaPanel";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected JButton removeButton;
    protected JButton addButton;
    protected JButton clearButton;
    protected DefaultListModel listModel;
    protected JList mediaList;
    protected Map listeners;
    
    public CSSMediaPanel() {
        super(new GridBagLayout());
        this.listModel = new DefaultListModel();
        (this.listeners = new HashMap()).put("AddButtonAction", new AddButtonAction());
        this.listeners.put("RemoveButtonAction", new RemoveButtonAction());
        this.listeners.put("ClearButtonAction", new ClearButtonAction());
        this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), CSSMediaPanel.resources.getString("Panel.title")));
        final ExtendedGridBagConstraints constraints = new ExtendedGridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);
        (this.mediaList = new JList()).setSelectionMode(0);
        this.mediaList.setModel(this.listModel);
        this.mediaList.addListSelectionListener(new MediaListSelectionListener());
        this.listModel.addListDataListener(new MediaListDataListener());
        final JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(BorderFactory.createLoweredBevelBorder());
        constraints.weightx = 1.0;
        constraints.weighty = 1.0;
        constraints.setGridBounds(0, 0, constraints.fill = 1, 3);
        scrollPane.getViewport().add(this.mediaList);
        this.add(scrollPane, constraints);
        final ButtonFactory bf = new ButtonFactory(CSSMediaPanel.bundle, this);
        constraints.weightx = 0.0;
        constraints.weighty = 0.0;
        constraints.fill = 2;
        constraints.anchor = 11;
        this.addButton = bf.createJButton("AddButton");
        constraints.setGridBounds(1, 0, 1, 1);
        this.add(this.addButton, constraints);
        this.removeButton = bf.createJButton("RemoveButton");
        constraints.setGridBounds(1, 1, 1, 1);
        this.add(this.removeButton, constraints);
        this.clearButton = bf.createJButton("ClearButton");
        constraints.setGridBounds(1, 2, 1, 1);
        this.add(this.clearButton, constraints);
        this.updateButtons();
    }
    
    protected void updateButtons() {
        this.removeButton.setEnabled(!this.mediaList.isSelectionEmpty());
        this.clearButton.setEnabled(!this.listModel.isEmpty());
    }
    
    public void setMedia(final List mediaList) {
        this.listModel.removeAllElements();
        for (final Object aMediaList : mediaList) {
            this.listModel.addElement(aMediaList);
        }
    }
    
    public void setMedia(final String media) {
        this.listModel.removeAllElements();
        final StringTokenizer tokens = new StringTokenizer(media, " ");
        while (tokens.hasMoreTokens()) {
            this.listModel.addElement(tokens.nextToken());
        }
    }
    
    public List getMedia() {
        final List media = new ArrayList(this.listModel.size());
        final Enumeration e = this.listModel.elements();
        while (e.hasMoreElements()) {
            media.add(e.nextElement());
        }
        return media;
    }
    
    public String getMediaAsString() {
        final StringBuffer buffer = new StringBuffer();
        final Enumeration e = this.listModel.elements();
        while (e.hasMoreElements()) {
            buffer.append(e.nextElement());
            buffer.append(' ');
        }
        return buffer.toString();
    }
    
    public static int showDialog(final Component parent, final String title) {
        return showDialog(parent, title, "");
    }
    
    public static int showDialog(final Component parent, final String title, final List mediaList) {
        final Dialog dialog = new Dialog(parent, title, mediaList);
        dialog.setModal(true);
        dialog.pack();
        dialog.setVisible(true);
        return dialog.getReturnCode();
    }
    
    public static int showDialog(final Component parent, final String title, final String media) {
        final Dialog dialog = new Dialog(parent, title, media);
        dialog.setModal(true);
        dialog.pack();
        dialog.setVisible(true);
        return dialog.getReturnCode();
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        return this.listeners.get(key);
    }
    
    public static void main(final String[] args) {
        final String media = "all aural braille embossed handheld print projection screen tty tv";
        final int code = showDialog(null, "Test", media);
        System.out.println(code);
        System.exit(0);
    }
    
    static {
        CSSMediaPanel.bundle = ResourceBundle.getBundle("org.apache.batik.util.gui.resources.CSSMediaPanel", Locale.getDefault());
        CSSMediaPanel.resources = new ResourceManager(CSSMediaPanel.bundle);
    }
    
    protected class AddButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final AddMediumDialog dialog = new AddMediumDialog(CSSMediaPanel.this);
            dialog.pack();
            dialog.setVisible(true);
            if (dialog.getReturnCode() == 1 || dialog.getMedium() == null) {
                return;
            }
            String medium = dialog.getMedium().trim();
            if (medium.length() == 0 || CSSMediaPanel.this.listModel.contains(medium)) {
                return;
            }
            for (int i = 0; i < CSSMediaPanel.this.listModel.size() && medium != null; ++i) {
                final String s = CSSMediaPanel.this.listModel.getElementAt(i);
                final int c = medium.compareTo(s);
                if (c == 0) {
                    medium = null;
                }
                else if (c < 0) {
                    CSSMediaPanel.this.listModel.insertElementAt(medium, i);
                    medium = null;
                }
            }
            if (medium != null) {
                CSSMediaPanel.this.listModel.addElement(medium);
            }
        }
    }
    
    protected class RemoveButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final int index = CSSMediaPanel.this.mediaList.getSelectedIndex();
            CSSMediaPanel.this.mediaList.clearSelection();
            if (index >= 0) {
                CSSMediaPanel.this.listModel.removeElementAt(index);
            }
        }
    }
    
    protected class ClearButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            CSSMediaPanel.this.mediaList.clearSelection();
            CSSMediaPanel.this.listModel.removeAllElements();
        }
    }
    
    protected class MediaListSelectionListener implements ListSelectionListener
    {
        @Override
        public void valueChanged(final ListSelectionEvent e) {
            CSSMediaPanel.this.updateButtons();
        }
    }
    
    protected class MediaListDataListener implements ListDataListener
    {
        @Override
        public void contentsChanged(final ListDataEvent e) {
            CSSMediaPanel.this.updateButtons();
        }
        
        @Override
        public void intervalAdded(final ListDataEvent e) {
            CSSMediaPanel.this.updateButtons();
        }
        
        @Override
        public void intervalRemoved(final ListDataEvent e) {
            CSSMediaPanel.this.updateButtons();
        }
    }
    
    public static class AddMediumDialog extends JDialog implements ActionMap
    {
        public static final int OK_OPTION = 0;
        public static final int CANCEL_OPTION = 1;
        protected JComboBox medium;
        protected int returnCode;
        protected Map listeners;
        
        public AddMediumDialog(final Component parent) {
            super(JOptionPane.getFrameForComponent(parent), CSSMediaPanel.resources.getString("AddMediumDialog.title"));
            this.listeners = new HashMap();
            this.setModal(true);
            this.listeners.put("OKButtonAction", new OKButtonAction());
            this.listeners.put("CancelButtonAction", new CancelButtonAction());
            this.getContentPane().add(this.createContentPanel(), "Center");
            this.getContentPane().add(this.createButtonsPanel(), "South");
        }
        
        public String getMedium() {
            return (String)this.medium.getSelectedItem();
        }
        
        protected Component createContentPanel() {
            final JPanel panel = new JPanel(new BorderLayout());
            panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
            panel.add(new JLabel(CSSMediaPanel.resources.getString("AddMediumDialog.label")), "West");
            (this.medium = new JComboBox()).setEditable(true);
            final String media = CSSMediaPanel.resources.getString("Media.list");
            final StringTokenizer tokens = new StringTokenizer(media, " ");
            while (tokens.hasMoreTokens()) {
                this.medium.addItem(tokens.nextToken());
            }
            panel.add(this.medium, "Center");
            return panel;
        }
        
        protected Component createButtonsPanel() {
            final JPanel panel = new JPanel(new FlowLayout(2));
            final ButtonFactory bf = new ButtonFactory(CSSMediaPanel.bundle, this);
            panel.add(bf.createJButton("OKButton"));
            panel.add(bf.createJButton("CancelButton"));
            return panel;
        }
        
        public int getReturnCode() {
            return this.returnCode;
        }
        
        @Override
        public Action getAction(final String key) throws MissingListenerException {
            return this.listeners.get(key);
        }
        
        protected class OKButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                AddMediumDialog.this.returnCode = 0;
                AddMediumDialog.this.dispose();
            }
        }
        
        protected class CancelButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                AddMediumDialog.this.returnCode = 1;
                AddMediumDialog.this.dispose();
            }
        }
    }
    
    public static class Dialog extends JDialog implements ActionMap
    {
        public static final int OK_OPTION = 0;
        public static final int CANCEL_OPTION = 1;
        protected int returnCode;
        protected Map listeners;
        
        public Dialog() {
            this(null, "", "");
        }
        
        public Dialog(final Component parent, final String title, final List mediaList) {
            super(JOptionPane.getFrameForComponent(parent), title);
            (this.listeners = new HashMap()).put("OKButtonAction", new OKButtonAction());
            this.listeners.put("CancelButtonAction", new CancelButtonAction());
            final CSSMediaPanel panel = new CSSMediaPanel();
            panel.setMedia(mediaList);
            this.getContentPane().add(panel, "Center");
            this.getContentPane().add(this.createButtonsPanel(), "South");
        }
        
        public Dialog(final Component parent, final String title, final String media) {
            super(JOptionPane.getFrameForComponent(parent), title);
            (this.listeners = new HashMap()).put("OKButtonAction", new OKButtonAction());
            this.listeners.put("CancelButtonAction", new CancelButtonAction());
            final CSSMediaPanel panel = new CSSMediaPanel();
            panel.setMedia(media);
            this.getContentPane().add(panel, "Center");
            this.getContentPane().add(this.createButtonsPanel(), "South");
        }
        
        public int getReturnCode() {
            return this.returnCode;
        }
        
        protected JPanel createButtonsPanel() {
            final JPanel p = new JPanel(new FlowLayout(2));
            final ButtonFactory bf = new ButtonFactory(CSSMediaPanel.bundle, this);
            p.add(bf.createJButton("OKButton"));
            p.add(bf.createJButton("CancelButton"));
            return p;
        }
        
        @Override
        public Action getAction(final String key) throws MissingListenerException {
            return this.listeners.get(key);
        }
        
        protected class OKButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                Dialog.this.returnCode = 0;
                Dialog.this.dispose();
            }
        }
        
        protected class CancelButtonAction extends AbstractAction
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                Dialog.this.returnCode = 1;
                Dialog.this.dispose();
            }
        }
    }
}
