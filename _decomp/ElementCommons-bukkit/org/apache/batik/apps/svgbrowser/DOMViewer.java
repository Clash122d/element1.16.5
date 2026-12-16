// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import org.w3c.dom.css.CSSStyleDeclaration;
import javax.swing.table.AbstractTableModel;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.table.TableModel;
import javax.swing.event.TreeSelectionEvent;
import org.w3c.dom.DocumentFragment;
import java.awt.Frame;
import java.awt.event.MouseEvent;
import javax.swing.JPopupMenu;
import java.awt.event.MouseAdapter;
import org.w3c.dom.events.Event;
import java.util.Iterator;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import javax.swing.tree.TreePath;
import java.util.Enumeration;
import javax.swing.JTree;
import org.w3c.dom.NodeList;
import org.apache.batik.bridge.svg12.ContentManager;
import org.apache.batik.dom.xbl.XBLManager;
import org.apache.batik.bridge.svg12.DefaultXBLManager;
import org.apache.batik.dom.AbstractDocument;
import org.apache.batik.anim.dom.XBLOMContentElement;
import org.apache.batik.dom.xbl.NodeXBL;
import org.w3c.dom.Text;
import javax.swing.tree.MutableTreeNode;
import org.w3c.dom.events.MutationEvent;
import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import org.w3c.dom.events.EventTarget;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.JButton;
import java.awt.event.MouseListener;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.Dimension;
import org.apache.batik.util.gui.DropDownComponent;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JToolBar;
import java.awt.event.FocusListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusAdapter;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import java.awt.GridBagLayout;
import java.net.URL;
import org.w3c.dom.NamedNodeMap;
import org.apache.batik.dom.util.DOMUtilities;
import org.apache.batik.anim.dom.SVGOMDocument;
import org.apache.batik.dom.util.SAXDocumentFactory;
import org.apache.batik.util.XMLResourceDescriptor;
import org.w3c.dom.Attr;
import javax.swing.JTextArea;
import java.awt.GridBagConstraints;
import javax.swing.JTable;
import javax.swing.JSplitPane;
import org.w3c.dom.events.EventListener;
import org.w3c.dom.Element;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import java.util.Locale;
import org.apache.batik.util.gui.resource.MissingListenerException;
import javax.swing.Action;
import org.w3c.dom.Node;
import org.w3c.dom.Document;
import org.w3c.dom.css.ViewCSS;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JCheckBox;
import java.awt.LayoutManager;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.util.HashMap;
import javax.swing.JToggleButton;
import org.apache.batik.util.gui.resource.ButtonFactory;
import java.util.Map;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JFrame;

public class DOMViewer extends JFrame implements ActionMap
{
    protected static final String RESOURCE = "org.apache.batik.apps.svgbrowser.resources.DOMViewerMessages";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected Map listeners;
    protected ButtonFactory buttonFactory;
    protected Panel panel;
    protected boolean showWhitespace;
    protected boolean isCapturingClickEnabled;
    protected DOMViewerController domViewerController;
    protected ElementOverlayManager elementOverlayManager;
    protected boolean isElementOverlayEnabled;
    protected HistoryBrowserInterface historyBrowserInterface;
    protected boolean canEdit;
    protected JToggleButton overlayButton;
    
    public DOMViewer(final DOMViewerController controller) {
        super(DOMViewer.resources.getString("Frame.title"));
        this.listeners = new HashMap();
        this.showWhitespace = true;
        this.canEdit = true;
        this.setSize(DOMViewer.resources.getInteger("Frame.width"), DOMViewer.resources.getInteger("Frame.height"));
        this.domViewerController = controller;
        this.elementOverlayManager = this.domViewerController.createSelectionManager();
        if (this.elementOverlayManager != null) {
            this.elementOverlayManager.setController(new DOMViewerElementOverlayController());
        }
        this.historyBrowserInterface = new HistoryBrowserInterface(new HistoryBrowser.DocumentCommandController(controller));
        this.listeners.put("CloseButtonAction", new CloseButtonAction());
        this.listeners.put("UndoButtonAction", new UndoButtonAction());
        this.listeners.put("RedoButtonAction", new RedoButtonAction());
        this.listeners.put("CapturingClickButtonAction", new CapturingClickButtonAction());
        this.listeners.put("OverlayButtonAction", new OverlayButtonAction());
        this.panel = new Panel();
        this.getContentPane().add(this.panel);
        final JPanel p = new JPanel(new BorderLayout());
        final JCheckBox cb = new JCheckBox(DOMViewer.resources.getString("ShowWhitespaceCheckbox.text"));
        cb.setSelected(this.showWhitespace);
        cb.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(final ItemEvent ie) {
                DOMViewer.this.setShowWhitespace(ie.getStateChange() == 1);
            }
        });
        p.add(cb, "West");
        p.add(this.getButtonFactory().createJButton("CloseButton"), "East");
        this.getContentPane().add(p, "South");
        final Document document = this.domViewerController.getDocument();
        if (document != null) {
            this.panel.setDocument(document, null);
        }
    }
    
    public void setShowWhitespace(final boolean state) {
        this.showWhitespace = state;
        if (this.panel.document != null) {
            this.panel.setDocument(this.panel.document);
        }
    }
    
    public void setDocument(final Document doc) {
        this.panel.setDocument(doc);
    }
    
    public void setDocument(final Document doc, final ViewCSS view) {
        this.panel.setDocument(doc, view);
    }
    
    public boolean canEdit() {
        return this.domViewerController.canEdit() && this.canEdit;
    }
    
    public void setEditable(final boolean canEdit) {
        this.canEdit = canEdit;
    }
    
    public void selectNode(final Node node) {
        this.panel.selectNode(node);
    }
    
    public void resetHistory() {
        this.historyBrowserInterface.getHistoryBrowser().resetHistory();
    }
    
    private ButtonFactory getButtonFactory() {
        if (this.buttonFactory == null) {
            this.buttonFactory = new ButtonFactory(DOMViewer.bundle, this);
        }
        return this.buttonFactory;
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        return this.listeners.get(key);
    }
    
    private void addChangesToHistory() {
        this.historyBrowserInterface.performCurrentCompoundCommand();
    }
    
    protected void toggleOverlay() {
        if (!(this.isElementOverlayEnabled = this.overlayButton.isSelected())) {
            this.overlayButton.setToolTipText(DOMViewer.resources.getString("OverlayButton.tooltip"));
        }
        else {
            this.overlayButton.setToolTipText(DOMViewer.resources.getString("OverlayButton.disableText"));
        }
        if (this.elementOverlayManager != null) {
            this.elementOverlayManager.setOverlayEnabled(this.isElementOverlayEnabled);
            this.elementOverlayManager.repaint();
        }
    }
    
    static {
        DOMViewer.bundle = ResourceBundle.getBundle("org.apache.batik.apps.svgbrowser.resources.DOMViewerMessages", Locale.getDefault());
        DOMViewer.resources = new ResourceManager(DOMViewer.bundle);
    }
    
    protected class CloseButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (DOMViewer.this.panel.attributePanel.panelHiding()) {
                DOMViewer.this.panel.tree.setSelectionRow(0);
                DOMViewer.this.dispose();
            }
        }
    }
    
    protected class UndoButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            DOMViewer.this.addChangesToHistory();
            DOMViewer.this.historyBrowserInterface.getHistoryBrowser().undo();
        }
    }
    
    protected class RedoButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            DOMViewer.this.addChangesToHistory();
            DOMViewer.this.historyBrowserInterface.getHistoryBrowser().redo();
        }
    }
    
    protected class CapturingClickButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final JToggleButton btn = (JToggleButton)e.getSource();
            if (!(DOMViewer.this.isCapturingClickEnabled = btn.isSelected())) {
                btn.setToolTipText(DOMViewer.resources.getString("CapturingClickButton.tooltip"));
            }
            else {
                btn.setToolTipText(DOMViewer.resources.getString("CapturingClickButton.disableText"));
            }
        }
    }
    
    protected class OverlayButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            DOMViewer.this.toggleOverlay();
        }
    }
    
    protected class DOMViewerNodePickerController implements NodePickerController
    {
        @Override
        public boolean isEditable() {
            return DOMViewer.this.canEdit();
        }
        
        @Override
        public boolean canEdit(final Element el) {
            return true;
        }
    }
    
    protected class DOMViewerDOMDocumentTreeController implements DOMDocumentTreeController
    {
        @Override
        public boolean isDNDSupported() {
            return DOMViewer.this.canEdit();
        }
    }
    
    protected class DOMViewerElementOverlayController implements ElementOverlayController
    {
        @Override
        public boolean isOverlayEnabled() {
            return DOMViewer.this.canEdit() && DOMViewer.this.isElementOverlayEnabled;
        }
    }
    
    public class Panel extends JPanel
    {
        public static final String NODE_INSERTED = "DOMNodeInserted";
        public static final String NODE_REMOVED = "DOMNodeRemoved";
        public static final String ATTRIBUTE_MODIFIED = "DOMAttrModified";
        public static final String CHAR_DATA_MODIFIED = "DOMCharacterDataModified";
        protected Document document;
        protected EventListener nodeInsertion;
        protected EventListener nodeRemoval;
        protected EventListener attrModification;
        protected EventListener charDataModification;
        protected EventListener capturingListener;
        protected ViewCSS viewCSS;
        protected DOMDocumentTree tree;
        protected JSplitPane splitPane;
        protected JPanel rightPanel;
        protected JTable propertiesTable;
        protected NodePickerPanel attributePanel;
        protected GridBagConstraints attributePanelLayout;
        protected GridBagConstraints propertiesTableLayout;
        protected JPanel elementPanel;
        protected CharacterPanel characterDataPanel;
        protected JTextArea documentInfo;
        protected JPanel documentInfoPanel;
        
        public Panel() {
            super(new BorderLayout());
            this.rightPanel = new JPanel(new BorderLayout());
            this.propertiesTable = new JTable();
            (this.attributePanel = new NodePickerPanel(new DOMViewerNodePickerController())).addListener(new NodePickerPanel.NodePickerAdapter() {
                @Override
                public void updateElement(final NodePickerPanel.NodePickerEvent event) {
                    final String result = event.getResult();
                    final Element targetElement = (Element)event.getContextNode();
                    final Element newElem = this.wrapAndParse(result, targetElement);
                    DOMViewer.this.addChangesToHistory();
                    final AbstractCompoundCommand cmd = DOMViewer.this.historyBrowserInterface.createNodeChangedCommand(newElem);
                    final Node parent = targetElement.getParentNode();
                    final Node nextSibling = targetElement.getNextSibling();
                    cmd.addCommand(DOMViewer.this.historyBrowserInterface.createRemoveChildCommand(parent, targetElement));
                    cmd.addCommand(DOMViewer.this.historyBrowserInterface.createInsertChildCommand(parent, nextSibling, newElem));
                    DOMViewer.this.historyBrowserInterface.performCompoundUpdateCommand(cmd);
                    Panel.this.attributePanel.setPreviewElement(newElem);
                }
                
                @Override
                public void addNewElement(final NodePickerPanel.NodePickerEvent event) {
                    final String result = event.getResult();
                    final Element targetElement = (Element)event.getContextNode();
                    final Element newElem = this.wrapAndParse(result, targetElement);
                    DOMViewer.this.addChangesToHistory();
                    DOMViewer.this.historyBrowserInterface.appendChild(targetElement, newElem);
                    Panel.this.attributePanel.setPreviewElement(newElem);
                }
                
                private Element wrapAndParse(final String toParse, final Node startingNode) {
                    final Map prefixMap = new HashMap();
                    int j = 0;
                    for (Node currentNode = startingNode; currentNode != null; currentNode = currentNode.getParentNode()) {
                        final NamedNodeMap nMap = currentNode.getAttributes();
                        for (int i = 0; nMap != null && i < nMap.getLength(); ++i) {
                            final Attr atr = (Attr)nMap.item(i);
                            final String prefix = atr.getPrefix();
                            final String localName = atr.getLocalName();
                            final String namespaceURI = atr.getValue();
                            if (prefix != null && prefix.equals("xmlns")) {
                                final String attrName = "xmlns:" + localName;
                                if (!prefixMap.containsKey(attrName)) {
                                    prefixMap.put(attrName, namespaceURI);
                                }
                            }
                            if ((j != 0 || currentNode == Panel.this.document.getDocumentElement()) && atr.getNodeName().equals("xmlns") && !prefixMap.containsKey("xmlns")) {
                                prefixMap.put("xmlns", atr.getNodeValue());
                            }
                        }
                        ++j;
                    }
                    final Document doc = DOMViewer.this.panel.document;
                    final SAXDocumentFactory df = new SAXDocumentFactory(doc.getImplementation(), XMLResourceDescriptor.getXMLParserClassName());
                    URL urlObj = null;
                    if (doc instanceof SVGOMDocument) {
                        urlObj = ((SVGOMDocument)doc).getURLObject();
                    }
                    final String uri = (urlObj == null) ? "" : urlObj.toString();
                    final Node node = DOMUtilities.parseXML(toParse, doc, uri, prefixMap, "svg", df);
                    return (Element)node.getFirstChild();
                }
                
                private void selectNewNode(final Element elem) {
                    DOMViewer.this.domViewerController.performUpdate(new Runnable() {
                        @Override
                        public void run() {
                            Panel.this.selectNode(elem);
                        }
                    });
                }
            });
            this.attributePanelLayout = new GridBagConstraints();
            this.attributePanelLayout.gridx = 1;
            this.attributePanelLayout.gridy = 1;
            this.attributePanelLayout.gridheight = 2;
            this.attributePanelLayout.weightx = 1.0;
            this.attributePanelLayout.weighty = 1.0;
            this.attributePanelLayout.fill = 1;
            this.propertiesTableLayout = new GridBagConstraints();
            this.propertiesTableLayout.gridx = 1;
            this.propertiesTableLayout.gridy = 3;
            this.propertiesTableLayout.weightx = 1.0;
            this.propertiesTableLayout.weighty = 1.0;
            this.propertiesTableLayout.fill = 1;
            this.elementPanel = new JPanel(new GridBagLayout());
            final JScrollPane pane2 = new JScrollPane();
            pane2.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(2, 0, 2, 2), BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(), DOMViewer.resources.getString("CSSValuesPanel.title")), BorderFactory.createLoweredBevelBorder())));
            pane2.getViewport().add(this.propertiesTable);
            this.elementPanel.add(this.attributePanel, this.attributePanelLayout);
            this.elementPanel.add(pane2, this.propertiesTableLayout);
            (this.characterDataPanel = new CharacterPanel(new BorderLayout())).setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(2, 0, 2, 2), BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(), DOMViewer.resources.getString("CDataPanel.title")), BorderFactory.createLoweredBevelBorder())));
            JScrollPane pane3 = new JScrollPane();
            final JTextArea textArea = new JTextArea();
            this.characterDataPanel.setTextArea(textArea);
            pane3.getViewport().add(textArea);
            this.characterDataPanel.add(pane3);
            textArea.setEditable(true);
            textArea.addFocusListener(new FocusAdapter() {
                @Override
                public void focusLost(final FocusEvent e) {
                    if (DOMViewer.this.canEdit()) {
                        final Node contextNode = Panel.this.characterDataPanel.getNode();
                        final String newValue = Panel.this.characterDataPanel.getTextArea().getText();
                        switch (contextNode.getNodeType()) {
                            case 3:
                            case 4:
                            case 8: {
                                DOMViewer.this.addChangesToHistory();
                                DOMViewer.this.historyBrowserInterface.setNodeValue(contextNode, newValue);
                                break;
                            }
                        }
                    }
                }
            });
            this.documentInfo = new JTextArea();
            (this.documentInfoPanel = new JPanel(new BorderLayout())).setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(2, 0, 2, 2), BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(), DOMViewer.resources.getString("DocumentInfoPanel.title")), BorderFactory.createLoweredBevelBorder())));
            pane3 = new JScrollPane();
            pane3.getViewport().add(this.documentInfo);
            this.documentInfoPanel.add(pane3);
            this.documentInfo.setEditable(false);
            this.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(), DOMViewer.resources.getString("DOMViewerPanel.title")));
            final JToolBar tb = new JToolBar(DOMViewer.resources.getString("DOMViewerToolbar.name"));
            tb.setFloatable(false);
            final JButton undoButton = DOMViewer.this.getButtonFactory().createJToolbarButton("UndoButton");
            undoButton.setDisabledIcon(new ImageIcon(this.getClass().getResource(DOMViewer.resources.getString("UndoButton.disabledIcon"))));
            final DropDownComponent undoDD = new DropDownComponent(undoButton);
            undoDD.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 2));
            undoDD.setMaximumSize(new Dimension(44, 25));
            undoDD.setPreferredSize(new Dimension(44, 25));
            tb.add(undoDD);
            final DropDownHistoryModel.UndoPopUpMenuModel undoModel = new DropDownHistoryModel.UndoPopUpMenuModel(undoDD.getPopupMenu(), DOMViewer.this.historyBrowserInterface);
            undoDD.getPopupMenu().setModel(undoModel);
            final JButton redoButton = DOMViewer.this.getButtonFactory().createJToolbarButton("RedoButton");
            redoButton.setDisabledIcon(new ImageIcon(this.getClass().getResource(DOMViewer.resources.getString("RedoButton.disabledIcon"))));
            final DropDownComponent redoDD = new DropDownComponent(redoButton);
            redoDD.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 2));
            redoDD.setMaximumSize(new Dimension(44, 25));
            redoDD.setPreferredSize(new Dimension(44, 25));
            tb.add(redoDD);
            final DropDownHistoryModel.RedoPopUpMenuModel redoModel = new DropDownHistoryModel.RedoPopUpMenuModel(redoDD.getPopupMenu(), DOMViewer.this.historyBrowserInterface);
            redoDD.getPopupMenu().setModel(redoModel);
            final JToggleButton capturingClickButton = DOMViewer.this.getButtonFactory().createJToolbarToggleButton("CapturingClickButton");
            capturingClickButton.setEnabled(true);
            capturingClickButton.setPreferredSize(new Dimension(32, 25));
            tb.add(capturingClickButton);
            (DOMViewer.this.overlayButton = DOMViewer.this.getButtonFactory().createJToolbarToggleButton("OverlayButton")).setEnabled(true);
            DOMViewer.this.overlayButton.setPreferredSize(new Dimension(32, 25));
            tb.add(DOMViewer.this.overlayButton);
            this.add(tb, "North");
            final TreeNode root = new DefaultMutableTreeNode(DOMViewer.resources.getString("EmptyDocument.text"));
            (this.tree = new DOMDocumentTree(root, new DOMViewerDOMDocumentTreeController())).setCellRenderer(new NodeRenderer());
            this.tree.putClientProperty("JTree.lineStyle", "Angled");
            this.tree.addListener(new DOMDocumentTree.DOMDocumentTreeAdapter() {
                @Override
                public void dropCompleted(final DOMDocumentTree.DOMDocumentTreeEvent event) {
                    final DOMDocumentTree.DropCompletedInfo info = (DOMDocumentTree.DropCompletedInfo)event.getSource();
                    DOMViewer.this.addChangesToHistory();
                    final AbstractCompoundCommand cmd = DOMViewer.this.historyBrowserInterface.createNodesDroppedCommand(info.getChildren());
                    for (int n = info.getChildren().size(), i = 0; i < n; ++i) {
                        final Node node = info.getChildren().get(i);
                        if (!DOMUtilities.isAnyNodeAncestorOf(info.getChildren(), node)) {
                            cmd.addCommand(DOMViewer.this.historyBrowserInterface.createInsertChildCommand(info.getParent(), info.getSibling(), node));
                        }
                    }
                    DOMViewer.this.historyBrowserInterface.performCompoundUpdateCommand(cmd);
                }
            });
            this.tree.addTreeSelectionListener(new DOMTreeSelectionListener());
            this.tree.addMouseListener(new TreePopUpListener());
            final JScrollPane treePane = new JScrollPane();
            treePane.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(2, 2, 2, 0), BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(), DOMViewer.resources.getString("DOMViewer.title")), BorderFactory.createLoweredBevelBorder())));
            treePane.getViewport().add(this.tree);
            this.splitPane = new JSplitPane(1, true, treePane, this.rightPanel);
            final int loc = DOMViewer.resources.getInteger("SplitPane.dividerLocation");
            this.splitPane.setDividerLocation(loc);
            this.add(this.splitPane);
        }
        
        public void setDocument(final Document doc) {
            this.setDocument(doc, null);
        }
        
        public void setDocument(final Document doc, final ViewCSS view) {
            if (this.document != null) {
                if (this.document != doc) {
                    this.removeDomMutationListeners(this.document);
                    this.addDomMutationListeners(doc);
                    this.removeCapturingListener(this.document);
                    this.addCapturingListener(doc);
                }
            }
            else {
                this.addDomMutationListeners(doc);
                this.addCapturingListener(doc);
            }
            DOMViewer.this.resetHistory();
            this.document = doc;
            this.viewCSS = view;
            final TreeNode root = this.createTree(doc, DOMViewer.this.showWhitespace);
            ((DefaultTreeModel)this.tree.getModel()).setRoot(root);
            if (this.rightPanel.getComponentCount() != 0) {
                this.rightPanel.remove(0);
                this.splitPane.revalidate();
                this.splitPane.repaint();
            }
        }
        
        protected void addDomMutationListeners(final Document doc) {
            final EventTarget target = (EventTarget)doc;
            target.addEventListener("DOMNodeInserted", this.nodeInsertion = new NodeInsertionHandler(), true);
            target.addEventListener("DOMNodeRemoved", this.nodeRemoval = new NodeRemovalHandler(), true);
            target.addEventListener("DOMAttrModified", this.attrModification = new AttributeModificationHandler(), true);
            target.addEventListener("DOMCharacterDataModified", this.charDataModification = new CharDataModificationHandler(), true);
        }
        
        protected void removeDomMutationListeners(final Document doc) {
            if (doc != null) {
                final EventTarget target = (EventTarget)doc;
                target.removeEventListener("DOMNodeInserted", this.nodeInsertion, true);
                target.removeEventListener("DOMNodeRemoved", this.nodeRemoval, true);
                target.removeEventListener("DOMAttrModified", this.attrModification, true);
                target.removeEventListener("DOMCharacterDataModified", this.charDataModification, true);
            }
        }
        
        protected void addCapturingListener(final Document doc) {
            final EventTarget target = (EventTarget)doc.getDocumentElement();
            target.addEventListener("click", this.capturingListener = new CapturingClickHandler(), true);
        }
        
        protected void removeCapturingListener(final Document doc) {
            if (doc != null) {
                final EventTarget target = (EventTarget)doc.getDocumentElement();
                target.removeEventListener("click", this.capturingListener, true);
            }
        }
        
        protected void refreshGUI(final Runnable runnable) {
            if (DOMViewer.this.canEdit()) {
                try {
                    SwingUtilities.invokeAndWait(runnable);
                }
                catch (final InterruptedException e) {
                    e.printStackTrace();
                }
                catch (final InvocationTargetException e2) {
                    e2.printStackTrace();
                }
            }
        }
        
        protected void registerNodeInserted(final MutationEvent mevt) {
            final Node targetNode = (Node)mevt.getTarget();
            DOMViewer.this.historyBrowserInterface.addToCurrentCompoundCommand(DOMViewer.this.historyBrowserInterface.createNodeInsertedCommand(targetNode.getParentNode(), targetNode.getNextSibling(), targetNode));
        }
        
        protected void registerNodeRemoved(final MutationEvent mevt) {
            final Node targetNode = (Node)mevt.getTarget();
            DOMViewer.this.historyBrowserInterface.addToCurrentCompoundCommand(DOMViewer.this.historyBrowserInterface.createNodeRemovedCommand(mevt.getRelatedNode(), targetNode.getNextSibling(), targetNode));
        }
        
        protected void registerAttributeAdded(final MutationEvent mevt) {
            final Element targetElement = (Element)mevt.getTarget();
            DOMViewer.this.historyBrowserInterface.addToCurrentCompoundCommand(DOMViewer.this.historyBrowserInterface.createAttributeAddedCommand(targetElement, mevt.getAttrName(), mevt.getNewValue(), null));
        }
        
        protected void registerAttributeRemoved(final MutationEvent mevt) {
            final Element targetElement = (Element)mevt.getTarget();
            DOMViewer.this.historyBrowserInterface.addToCurrentCompoundCommand(DOMViewer.this.historyBrowserInterface.createAttributeRemovedCommand(targetElement, mevt.getAttrName(), mevt.getPrevValue(), null));
        }
        
        protected void registerAttributeModified(final MutationEvent mevt) {
            final Element targetElement = (Element)mevt.getTarget();
            DOMViewer.this.historyBrowserInterface.addToCurrentCompoundCommand(DOMViewer.this.historyBrowserInterface.createAttributeModifiedCommand(targetElement, mevt.getAttrName(), mevt.getPrevValue(), mevt.getNewValue(), null));
        }
        
        protected void registerAttributeChanged(final MutationEvent mevt) {
            switch (mevt.getAttrChange()) {
                case 2: {
                    this.registerAttributeAdded(mevt);
                    break;
                }
                case 3: {
                    this.registerAttributeRemoved(mevt);
                    break;
                }
                case 1: {
                    this.registerAttributeModified(mevt);
                    break;
                }
                default: {
                    this.registerAttributeModified(mevt);
                    break;
                }
            }
        }
        
        protected void registerCharDataModified(final MutationEvent mevt) {
            final Node targetNode = (Node)mevt.getTarget();
            DOMViewer.this.historyBrowserInterface.addToCurrentCompoundCommand(DOMViewer.this.historyBrowserInterface.createCharDataModifiedCommand(targetNode, mevt.getPrevValue(), mevt.getNewValue()));
        }
        
        protected boolean shouldRegisterDocumentChange() {
            return DOMViewer.this.canEdit() && DOMViewer.this.historyBrowserInterface.getHistoryBrowser().getState() == 4;
        }
        
        protected void registerDocumentChange(final MutationEvent mevt) {
            if (this.shouldRegisterDocumentChange()) {
                final String type = mevt.getType();
                if (type.equals("DOMNodeInserted")) {
                    this.registerNodeInserted(mevt);
                }
                else if (type.equals("DOMNodeRemoved")) {
                    this.registerNodeRemoved(mevt);
                }
                else if (type.equals("DOMAttrModified")) {
                    this.registerAttributeChanged(mevt);
                }
                else if (type.equals("DOMCharacterDataModified")) {
                    this.registerCharDataModified(mevt);
                }
            }
        }
        
        protected MutableTreeNode createTree(final Node node, final boolean showWhitespace) {
            final DefaultMutableTreeNode result = new DefaultMutableTreeNode(new NodeInfo(node));
            for (Node n = node.getFirstChild(); n != null; n = n.getNextSibling()) {
                if (!showWhitespace && n instanceof Text) {
                    final String txt = n.getNodeValue();
                    if (txt.trim().length() == 0) {
                        continue;
                    }
                }
                result.add(this.createTree(n, showWhitespace));
            }
            if (node instanceof NodeXBL) {
                final Element shadowTree = ((NodeXBL)node).getXblShadowTree();
                if (shadowTree != null) {
                    final DefaultMutableTreeNode shadowNode = new DefaultMutableTreeNode(new ShadowNodeInfo(shadowTree));
                    shadowNode.add(this.createTree(shadowTree, showWhitespace));
                    result.add(shadowNode);
                }
            }
            if (node instanceof XBLOMContentElement) {
                final AbstractDocument doc = (AbstractDocument)node.getOwnerDocument();
                final XBLManager xm = doc.getXBLManager();
                if (xm instanceof DefaultXBLManager) {
                    final DefaultMutableTreeNode selectedContentNode = new DefaultMutableTreeNode(new ContentNodeInfo(node));
                    final DefaultXBLManager dxm = (DefaultXBLManager)xm;
                    final ContentManager cm = dxm.getContentManager(node);
                    if (cm != null) {
                        final NodeList nl = cm.getSelectedContent((XBLOMContentElement)node);
                        for (int i = 0; i < nl.getLength(); ++i) {
                            selectedContentNode.add(this.createTree(nl.item(i), showWhitespace));
                        }
                        result.add(selectedContentNode);
                    }
                }
            }
            return result;
        }
        
        protected DefaultMutableTreeNode findNode(final JTree theTree, final Node node) {
            final DefaultMutableTreeNode root = (DefaultMutableTreeNode)theTree.getModel().getRoot();
            final Enumeration treeNodes = root.breadthFirstEnumeration();
            while (treeNodes.hasMoreElements()) {
                final DefaultMutableTreeNode currentNode = treeNodes.nextElement();
                final NodeInfo userObject = (NodeInfo)currentNode.getUserObject();
                if (userObject.getNode() == node) {
                    return currentNode;
                }
            }
            return null;
        }
        
        public void selectNode(final Node targetNode) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    final DefaultMutableTreeNode node = Panel.this.findNode(Panel.this.tree, targetNode);
                    if (node != null) {
                        final TreeNode[] path = node.getPath();
                        final TreePath tp = new TreePath(path);
                        Panel.this.tree.setSelectionPath(tp);
                        Panel.this.tree.scrollPathToVisible(tp);
                    }
                }
            });
        }
        
        protected JMenu createTemplatesMenu(final String name) {
            final NodeTemplates templates = new NodeTemplates();
            final JMenu submenu = new JMenu(name);
            final HashMap menuMap = new HashMap();
            final ArrayList categoriesList = templates.getCategories();
            final int n = categoriesList.size();
            for (final Object aCategoriesList : categoriesList) {
                final String category = aCategoriesList.toString();
                final JMenu currentMenu = new JMenu(category);
                submenu.add(currentMenu);
                menuMap.put(category, currentMenu);
            }
            final ArrayList values = new ArrayList(templates.getNodeTemplatesMap().values());
            Collections.sort((List<Object>)values, new Comparator() {
                @Override
                public int compare(final Object o1, final Object o2) {
                    final NodeTemplates.NodeTemplateDescriptor n1 = (NodeTemplates.NodeTemplateDescriptor)o1;
                    final NodeTemplates.NodeTemplateDescriptor n2 = (NodeTemplates.NodeTemplateDescriptor)o2;
                    return n1.getName().compareTo(n2.getName());
                }
            });
            for (final Object value : values) {
                final NodeTemplates.NodeTemplateDescriptor desc = (NodeTemplates.NodeTemplateDescriptor)value;
                final String toParse = desc.getXmlValue();
                final short nodeType = desc.getType();
                final String nodeCategory = desc.getCategory();
                final JMenuItem currentItem = new JMenuItem(desc.getName());
                currentItem.addActionListener(new NodeTemplateParser(toParse, nodeType));
                final JMenu currentSubmenu = menuMap.get(nodeCategory);
                currentSubmenu.add(currentItem);
            }
            return submenu;
        }
        
        protected class CharacterPanel extends JPanel
        {
            protected Node node;
            protected JTextArea textArea;
            
            public CharacterPanel(final BorderLayout layout) {
                super(layout);
                this.textArea = new JTextArea();
            }
            
            public JTextArea getTextArea() {
                return this.textArea;
            }
            
            public void setTextArea(final JTextArea textArea) {
                this.textArea = textArea;
            }
            
            public Node getNode() {
                return this.node;
            }
            
            public void setNode(final Node node) {
                this.node = node;
            }
        }
        
        protected class NodeInsertionHandler implements EventListener
        {
            @Override
            public void handleEvent(final Event evt) {
                final Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        final MutationEvent mevt = (MutationEvent)evt;
                        final Node targetNode = (Node)mevt.getTarget();
                        final DefaultMutableTreeNode parentNode = Panel.this.findNode(Panel.this.tree, targetNode.getParentNode());
                        final DefaultMutableTreeNode insertedNode = (DefaultMutableTreeNode)Panel.this.createTree(targetNode, DOMViewer.this.showWhitespace);
                        final DefaultTreeModel model = (DefaultTreeModel)Panel.this.tree.getModel();
                        final DefaultMutableTreeNode newParentNode = (DefaultMutableTreeNode)Panel.this.createTree(targetNode.getParentNode(), DOMViewer.this.showWhitespace);
                        final int index = NodeInsertionHandler.this.findIndexToInsert(parentNode, newParentNode);
                        if (index != -1) {
                            model.insertNodeInto(insertedNode, parentNode, index);
                        }
                        Panel.this.attributePanel.updateOnDocumentChange(mevt.getType(), targetNode);
                    }
                };
                Panel.this.refreshGUI(runnable);
                Panel.this.registerDocumentChange((MutationEvent)evt);
            }
            
            protected int findIndexToInsert(final DefaultMutableTreeNode parentNode, final DefaultMutableTreeNode newParentNode) {
                final int index = -1;
                if (parentNode == null || newParentNode == null) {
                    return index;
                }
                final Enumeration oldChildren = parentNode.children();
                final Enumeration newChildren = newParentNode.children();
                int count = 0;
                while (oldChildren.hasMoreElements()) {
                    final DefaultMutableTreeNode currentOldChild = oldChildren.nextElement();
                    final DefaultMutableTreeNode currentNewChild = newChildren.nextElement();
                    final Node oldChild = ((NodeInfo)currentOldChild.getUserObject()).getNode();
                    final Node newChild = ((NodeInfo)currentNewChild.getUserObject()).getNode();
                    if (oldChild != newChild) {
                        return count;
                    }
                    ++count;
                }
                return count;
            }
        }
        
        protected class NodeRemovalHandler implements EventListener
        {
            @Override
            public void handleEvent(final Event evt) {
                final Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        final MutationEvent mevt = (MutationEvent)evt;
                        final Node targetNode = (Node)mevt.getTarget();
                        final DefaultMutableTreeNode treeNode = Panel.this.findNode(Panel.this.tree, targetNode);
                        final DefaultTreeModel model = (DefaultTreeModel)Panel.this.tree.getModel();
                        if (treeNode != null) {
                            model.removeNodeFromParent(treeNode);
                        }
                        Panel.this.attributePanel.updateOnDocumentChange(mevt.getType(), targetNode);
                    }
                };
                Panel.this.refreshGUI(runnable);
                Panel.this.registerDocumentChange((MutationEvent)evt);
            }
        }
        
        protected class AttributeModificationHandler implements EventListener
        {
            @Override
            public void handleEvent(final Event evt) {
                final Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        final MutationEvent mevt = (MutationEvent)evt;
                        final Element targetElement = (Element)mevt.getTarget();
                        final DefaultTreeModel model = (DefaultTreeModel)Panel.this.tree.getModel();
                        model.nodeChanged(Panel.this.findNode(Panel.this.tree, targetElement));
                        Panel.this.attributePanel.updateOnDocumentChange(mevt.getType(), targetElement);
                    }
                };
                Panel.this.refreshGUI(runnable);
                Panel.this.registerDocumentChange((MutationEvent)evt);
            }
        }
        
        protected class CharDataModificationHandler implements EventListener
        {
            @Override
            public void handleEvent(final Event evt) {
                final Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        final MutationEvent mevt = (MutationEvent)evt;
                        final Node targetNode = (Node)mevt.getTarget();
                        if (Panel.this.characterDataPanel.getNode() == targetNode) {
                            Panel.this.characterDataPanel.getTextArea().setText(targetNode.getNodeValue());
                            Panel.this.attributePanel.updateOnDocumentChange(mevt.getType(), targetNode);
                        }
                    }
                };
                Panel.this.refreshGUI(runnable);
                if (Panel.this.characterDataPanel.getNode() == evt.getTarget()) {
                    Panel.this.registerDocumentChange((MutationEvent)evt);
                }
            }
        }
        
        protected class CapturingClickHandler implements EventListener
        {
            @Override
            public void handleEvent(final Event evt) {
                if (DOMViewer.this.isCapturingClickEnabled) {
                    final Element targetElement = (Element)evt.getTarget();
                    Panel.this.selectNode(targetElement);
                }
            }
        }
        
        protected class TreePopUpListener extends MouseAdapter
        {
            protected JPopupMenu treePopupMenu;
            
            public TreePopUpListener() {
                (this.treePopupMenu = new JPopupMenu()).add(Panel.this.createTemplatesMenu(DOMViewer.resources.getString("ContextMenuItem.insertNewNode")));
                JMenuItem item = new JMenuItem(DOMViewer.resources.getString("ContextMenuItem.createNewElement"));
                this.treePopupMenu.add(item);
                item.addActionListener(new TreeNodeAdder());
                item = new JMenuItem(DOMViewer.resources.getString("ContextMenuItem.removeSelection"));
                item.addActionListener(new TreeNodeRemover());
                this.treePopupMenu.add(item);
            }
            
            @Override
            public void mouseReleased(final MouseEvent e) {
                if (e.isPopupTrigger() && e.getClickCount() == 1 && Panel.this.tree.getSelectionPaths() != null) {
                    this.showPopUp(e);
                }
            }
            
            @Override
            public void mousePressed(final MouseEvent e) {
                final JTree sourceTree = (JTree)e.getSource();
                final TreePath targetPath = sourceTree.getPathForLocation(e.getX(), e.getY());
                if (!e.isControlDown() && !e.isShiftDown()) {
                    sourceTree.setSelectionPath(targetPath);
                }
                else {
                    sourceTree.addSelectionPath(targetPath);
                }
                if (e.isPopupTrigger() && e.getClickCount() == 1) {
                    this.showPopUp(e);
                }
            }
            
            private void showPopUp(final MouseEvent e) {
                if (DOMViewer.this.canEdit()) {
                    final TreePath path = Panel.this.tree.getPathForLocation(e.getX(), e.getY());
                    if (path != null && path.getPathCount() > 1) {
                        this.treePopupMenu.show((Component)e.getSource(), e.getX(), e.getY());
                    }
                }
            }
        }
        
        protected class TreeNodeAdder implements ActionListener
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final NodePickerPanel.NameEditorDialog nameEditorDialog = new NodePickerPanel.NameEditorDialog(DOMViewer.this);
                nameEditorDialog.setLocationRelativeTo(DOMViewer.this);
                final int results = nameEditorDialog.showDialog();
                if (results == 0) {
                    final Element elementToAdd = Panel.this.document.createElementNS("http://www.w3.org/2000/svg", nameEditorDialog.getResults());
                    if (Panel.this.rightPanel.getComponentCount() != 0) {
                        Panel.this.rightPanel.remove(0);
                    }
                    Panel.this.rightPanel.add(Panel.this.elementPanel);
                    final TreePath[] treePaths = Panel.this.tree.getSelectionPaths();
                    if (treePaths != null) {
                        final TreePath treePath = treePaths[treePaths.length - 1];
                        final DefaultMutableTreeNode node = (DefaultMutableTreeNode)treePath.getLastPathComponent();
                        final NodeInfo nodeInfo = (NodeInfo)node.getUserObject();
                        Panel.this.attributePanel.enterAddNewElementMode(elementToAdd, nodeInfo.getNode());
                    }
                }
            }
        }
        
        protected class NodeTemplateParser implements ActionListener
        {
            protected String toParse;
            protected short nodeType;
            
            public NodeTemplateParser(final String toParse, final short nodeType) {
                this.toParse = toParse;
                this.nodeType = nodeType;
            }
            
            @Override
            public void actionPerformed(final ActionEvent e) {
                Node nodeToAdd = null;
                switch (this.nodeType) {
                    case 1: {
                        URL urlObj = null;
                        if (Panel.this.document instanceof SVGOMDocument) {
                            urlObj = ((SVGOMDocument)Panel.this.document).getURLObject();
                        }
                        final String uri = (urlObj == null) ? "" : urlObj.toString();
                        final Map prefixes = new HashMap();
                        prefixes.put("xmlns", "http://www.w3.org/2000/svg");
                        prefixes.put("xmlns:xlink", "http://www.w3.org/1999/xlink");
                        final SAXDocumentFactory df = new SAXDocumentFactory(Panel.this.document.getImplementation(), XMLResourceDescriptor.getXMLParserClassName());
                        final DocumentFragment documentFragment = (DocumentFragment)DOMUtilities.parseXML(this.toParse, Panel.this.document, uri, prefixes, "svg", df);
                        nodeToAdd = documentFragment.getFirstChild();
                        break;
                    }
                    case 3: {
                        nodeToAdd = Panel.this.document.createTextNode(this.toParse);
                        break;
                    }
                    case 8: {
                        nodeToAdd = Panel.this.document.createComment(this.toParse);
                        break;
                    }
                    case 4: {
                        nodeToAdd = Panel.this.document.createCDATASection(this.toParse);
                        break;
                    }
                }
                final TreePath[] treePaths = Panel.this.tree.getSelectionPaths();
                if (treePaths != null) {
                    final TreePath treePath = treePaths[treePaths.length - 1];
                    final DefaultMutableTreeNode node = (DefaultMutableTreeNode)treePath.getLastPathComponent();
                    final NodeInfo nodeInfo = (NodeInfo)node.getUserObject();
                    DOMViewer.this.addChangesToHistory();
                    DOMViewer.this.historyBrowserInterface.appendChild(nodeInfo.getNode(), nodeToAdd);
                }
            }
        }
        
        protected class TreeNodeRemover implements ActionListener
        {
            @Override
            public void actionPerformed(final ActionEvent e) {
                DOMViewer.this.addChangesToHistory();
                final AbstractCompoundCommand cmd = DOMViewer.this.historyBrowserInterface.createRemoveSelectedTreeNodesCommand(null);
                final TreePath[] treePaths = Panel.this.tree.getSelectionPaths();
                for (int i = 0; treePaths != null && i < treePaths.length; ++i) {
                    final TreePath treePath = treePaths[i];
                    final DefaultMutableTreeNode node = (DefaultMutableTreeNode)treePath.getLastPathComponent();
                    final NodeInfo nodeInfo = (NodeInfo)node.getUserObject();
                    if (DOMUtilities.isParentOf(nodeInfo.getNode(), nodeInfo.getNode().getParentNode())) {
                        cmd.addCommand(DOMViewer.this.historyBrowserInterface.createRemoveChildCommand(nodeInfo.getNode().getParentNode(), nodeInfo.getNode()));
                    }
                }
                DOMViewer.this.historyBrowserInterface.performCompoundUpdateCommand(cmd);
            }
        }
        
        protected class DOMTreeSelectionListener implements TreeSelectionListener
        {
            @Override
            public void valueChanged(final TreeSelectionEvent ev) {
                if (DOMViewer.this.elementOverlayManager != null) {
                    this.handleElementSelection(ev);
                }
                final DefaultMutableTreeNode mtn = (DefaultMutableTreeNode)Panel.this.tree.getLastSelectedPathComponent();
                if (mtn == null) {
                    return;
                }
                if (Panel.this.rightPanel.getComponentCount() != 0) {
                    Panel.this.rightPanel.remove(0);
                }
                final Object nodeInfo = mtn.getUserObject();
                if (nodeInfo instanceof NodeInfo) {
                    final Node node = ((NodeInfo)nodeInfo).getNode();
                    switch (node.getNodeType()) {
                        case 9: {
                            Panel.this.documentInfo.setText(this.createDocumentText((Document)node));
                            Panel.this.rightPanel.add(Panel.this.documentInfoPanel);
                            break;
                        }
                        case 1: {
                            Panel.this.propertiesTable.setModel(new NodeCSSValuesModel(node));
                            Panel.this.attributePanel.promptForChanges();
                            Panel.this.attributePanel.setPreviewElement((Element)node);
                            Panel.this.rightPanel.add(Panel.this.elementPanel);
                            break;
                        }
                        case 3:
                        case 4:
                        case 8: {
                            Panel.this.characterDataPanel.setNode(node);
                            Panel.this.characterDataPanel.getTextArea().setText(node.getNodeValue());
                            Panel.this.rightPanel.add(Panel.this.characterDataPanel);
                            break;
                        }
                    }
                }
                Panel.this.splitPane.revalidate();
                Panel.this.splitPane.repaint();
            }
            
            protected String createDocumentText(final Document doc) {
                final StringBuffer sb = new StringBuffer();
                sb.append("Nodes: ");
                sb.append(this.nodeCount(doc));
                return sb.toString();
            }
            
            protected int nodeCount(final Node node) {
                int result = 1;
                for (Node n = node.getFirstChild(); n != null; n = n.getNextSibling()) {
                    result += this.nodeCount(n);
                }
                return result;
            }
            
            protected void handleElementSelection(final TreeSelectionEvent ev) {
                final TreePath[] paths2;
                final TreePath[] paths = paths2 = ev.getPaths();
                for (final TreePath path : paths2) {
                    final DefaultMutableTreeNode mtn = (DefaultMutableTreeNode)path.getLastPathComponent();
                    final Object nodeInfo = mtn.getUserObject();
                    if (nodeInfo instanceof NodeInfo) {
                        final Node node = ((NodeInfo)nodeInfo).getNode();
                        if (node.getNodeType() == 1) {
                            if (ev.isAddedPath(path)) {
                                DOMViewer.this.elementOverlayManager.addElement((Element)node);
                            }
                            else {
                                DOMViewer.this.elementOverlayManager.removeElement((Element)node);
                            }
                        }
                    }
                }
                DOMViewer.this.elementOverlayManager.repaint();
            }
        }
        
        protected class NodeRenderer extends DefaultTreeCellRenderer
        {
            protected ImageIcon elementIcon;
            protected ImageIcon commentIcon;
            protected ImageIcon piIcon;
            protected ImageIcon textIcon;
            
            public NodeRenderer() {
                String s = DOMViewer.resources.getString("Element.icon");
                this.elementIcon = new ImageIcon(this.getClass().getResource(s));
                s = DOMViewer.resources.getString("Comment.icon");
                this.commentIcon = new ImageIcon(this.getClass().getResource(s));
                s = DOMViewer.resources.getString("PI.icon");
                this.piIcon = new ImageIcon(this.getClass().getResource(s));
                s = DOMViewer.resources.getString("Text.icon");
                this.textIcon = new ImageIcon(this.getClass().getResource(s));
            }
            
            @Override
            public Component getTreeCellRendererComponent(final JTree tree, final Object value, final boolean sel, final boolean expanded, final boolean leaf, final int row, final boolean hasFocus) {
                super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
                switch (this.getNodeType(value)) {
                    case 1: {
                        this.setIcon(this.elementIcon);
                        break;
                    }
                    case 8: {
                        this.setIcon(this.commentIcon);
                        break;
                    }
                    case 7: {
                        this.setIcon(this.piIcon);
                        break;
                    }
                    case 3:
                    case 4: {
                        this.setIcon(this.textIcon);
                        break;
                    }
                }
                return this;
            }
            
            protected short getNodeType(final Object value) {
                final DefaultMutableTreeNode mtn = (DefaultMutableTreeNode)value;
                final Object obj = mtn.getUserObject();
                if (obj instanceof NodeInfo) {
                    final Node node = ((NodeInfo)obj).getNode();
                    return node.getNodeType();
                }
                return -1;
            }
        }
        
        protected class NodeCSSValuesModel extends AbstractTableModel
        {
            protected Node node;
            protected CSSStyleDeclaration style;
            protected List propertyNames;
            
            public NodeCSSValuesModel(final Node n) {
                this.node = n;
                if (Panel.this.viewCSS != null) {
                    this.style = Panel.this.viewCSS.getComputedStyle((Element)n, null);
                    this.propertyNames = new ArrayList();
                    if (this.style != null) {
                        for (int i = 0; i < this.style.getLength(); ++i) {
                            this.propertyNames.add(this.style.item(i));
                        }
                        Collections.sort((List<Comparable>)this.propertyNames);
                    }
                }
            }
            
            @Override
            public String getColumnName(final int col) {
                if (col == 0) {
                    return DOMViewer.resources.getString("CSSValuesTable.column1");
                }
                return DOMViewer.resources.getString("CSSValuesTable.column2");
            }
            
            @Override
            public int getColumnCount() {
                return 2;
            }
            
            @Override
            public int getRowCount() {
                if (this.style == null) {
                    return 0;
                }
                return this.style.getLength();
            }
            
            @Override
            public boolean isCellEditable(final int row, final int col) {
                return false;
            }
            
            @Override
            public Object getValueAt(final int row, final int col) {
                final String prop = this.propertyNames.get(row);
                if (col == 0) {
                    return prop;
                }
                return this.style.getPropertyValue(prop);
            }
        }
    }
    
    protected static class NodeInfo
    {
        protected Node node;
        
        public NodeInfo(final Node n) {
            this.node = n;
        }
        
        public Node getNode() {
            return this.node;
        }
        
        @Override
        public String toString() {
            if (this.node instanceof Element) {
                final Element e = (Element)this.node;
                final String id = e.getAttribute("id");
                if (id.length() != 0) {
                    return this.node.getNodeName() + " \"" + id + "\"";
                }
            }
            return this.node.getNodeName();
        }
    }
    
    protected static class ShadowNodeInfo extends NodeInfo
    {
        public ShadowNodeInfo(final Node n) {
            super(n);
        }
        
        @Override
        public String toString() {
            return "shadow tree";
        }
    }
    
    protected static class ContentNodeInfo extends NodeInfo
    {
        public ContentNodeInfo(final Node n) {
            super(n);
        }
        
        @Override
        public String toString() {
            return "selected content";
        }
    }
}
