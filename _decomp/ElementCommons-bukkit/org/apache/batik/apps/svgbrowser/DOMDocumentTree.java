// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.util.EventListener;
import java.util.EventObject;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Rectangle;
import java.awt.dnd.DropTargetEvent;
import java.awt.dnd.DropTargetContext;
import java.awt.datatransfer.DataFlavor;
import javax.swing.JRootPane;
import java.io.IOException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetDragEvent;
import javax.swing.UIManager;
import java.awt.Graphics;
import javax.swing.Timer;
import javax.swing.JPanel;
import java.awt.dnd.DragSourceDropEvent;
import java.awt.dnd.DragSourceEvent;
import java.awt.dnd.DragSourceDragEvent;
import javax.swing.tree.TreePath;
import java.awt.datatransfer.Transferable;
import java.awt.Cursor;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragGestureRecognizer;
import java.awt.dnd.DragSource;
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragSourceListener;
import java.util.Iterator;
import org.apache.batik.dom.util.DOMUtilities;
import java.util.ArrayList;
import org.w3c.dom.Node;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.SwingUtilities;
import javax.swing.JViewport;
import java.awt.Point;
import java.awt.dnd.DropTargetListener;
import java.awt.Component;
import java.awt.dnd.DropTarget;
import javax.swing.tree.TreeNode;
import java.awt.Insets;
import javax.swing.event.EventListenerList;
import java.awt.dnd.Autoscroll;
import javax.swing.JTree;

public class DOMDocumentTree extends JTree implements Autoscroll
{
    protected EventListenerList eventListeners;
    protected Insets autoscrollInsets;
    protected Insets scrollUnits;
    protected DOMDocumentTreeController controller;
    
    public DOMDocumentTree(final TreeNode root, final DOMDocumentTreeController controller) {
        super(root);
        this.eventListeners = new EventListenerList();
        this.autoscrollInsets = new Insets(20, 20, 20, 20);
        this.scrollUnits = new Insets(25, 25, 25, 25);
        this.controller = controller;
        new TreeDragSource(this, 3);
        new DropTarget(this, new TreeDropTargetListener(this));
    }
    
    @Override
    public void autoscroll(final Point point) {
        final JViewport viewport = (JViewport)SwingUtilities.getAncestorOfClass(JViewport.class, this);
        if (viewport == null) {
            return;
        }
        final Point viewportPos = viewport.getViewPosition();
        final int viewHeight = viewport.getExtentSize().height;
        final int viewWidth = viewport.getExtentSize().width;
        if (point.y - viewportPos.y < this.autoscrollInsets.top) {
            viewport.setViewPosition(new Point(viewportPos.x, Math.max(viewportPos.y - this.scrollUnits.top, 0)));
            this.fireOnAutoscroll(new DOMDocumentTreeEvent(this));
        }
        else if (viewportPos.y + viewHeight - point.y < this.autoscrollInsets.bottom) {
            viewport.setViewPosition(new Point(viewportPos.x, Math.min(viewportPos.y + this.scrollUnits.bottom, this.getHeight() - viewHeight)));
            this.fireOnAutoscroll(new DOMDocumentTreeEvent(this));
        }
        else if (point.x - viewportPos.x < this.autoscrollInsets.left) {
            viewport.setViewPosition(new Point(Math.max(viewportPos.x - this.scrollUnits.left, 0), viewportPos.y));
            this.fireOnAutoscroll(new DOMDocumentTreeEvent(this));
        }
        else if (viewportPos.x + viewWidth - point.x < this.autoscrollInsets.right) {
            viewport.setViewPosition(new Point(Math.min(viewportPos.x + this.scrollUnits.right, this.getWidth() - viewWidth), viewportPos.y));
            this.fireOnAutoscroll(new DOMDocumentTreeEvent(this));
        }
    }
    
    @Override
    public Insets getAutoscrollInsets() {
        final int topAndBottom = this.getHeight();
        final int leftAndRight = this.getWidth();
        return new Insets(topAndBottom, leftAndRight, topAndBottom, leftAndRight);
    }
    
    public void addListener(final DOMDocumentTreeListener listener) {
        this.eventListeners.add(DOMDocumentTreeListener.class, listener);
    }
    
    public void fireDropCompleted(final DOMDocumentTreeEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == DOMDocumentTreeListener.class) {
                ((DOMDocumentTreeListener)listeners[i + 1]).dropCompleted(event);
            }
        }
    }
    
    public void fireOnAutoscroll(final DOMDocumentTreeEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == DOMDocumentTreeListener.class) {
                ((DOMDocumentTreeListener)listeners[i + 1]).onAutoscroll(event);
            }
        }
    }
    
    protected Node getDomNodeFromTreeNode(final DefaultMutableTreeNode treeNode) {
        if (treeNode == null) {
            return null;
        }
        if (treeNode.getUserObject() instanceof DOMViewer.NodeInfo) {
            return ((DOMViewer.NodeInfo)treeNode.getUserObject()).getNode();
        }
        return null;
    }
    
    protected ArrayList getNodeListForParent(final ArrayList potentialChildren, final Node parentNode) {
        final ArrayList children = new ArrayList();
        final int n = potentialChildren.size();
        for (final Object aPotentialChildren : potentialChildren) {
            final Node node = (Node)aPotentialChildren;
            if (DOMUtilities.canAppend(node, parentNode)) {
                children.add(node);
            }
        }
        return children;
    }
    
    public class TreeDragSource implements DragSourceListener, DragGestureListener
    {
        protected DragSource source;
        protected DragGestureRecognizer recognizer;
        protected TransferableTreeNode transferable;
        protected DOMDocumentTree sourceTree;
        
        public TreeDragSource(final DOMDocumentTree tree, final int actions) {
            this.sourceTree = tree;
            this.source = new DragSource();
            this.recognizer = this.source.createDefaultDragGestureRecognizer(this.sourceTree, actions, this);
        }
        
        @Override
        public void dragGestureRecognized(final DragGestureEvent dge) {
            if (!DOMDocumentTree.this.controller.isDNDSupported()) {
                return;
            }
            final TreePath[] paths = this.sourceTree.getSelectionPaths();
            if (paths == null) {
                return;
            }
            final ArrayList nodeList = new ArrayList();
            for (final TreePath path : paths) {
                if (path.getPathCount() > 1) {
                    final DefaultMutableTreeNode node = (DefaultMutableTreeNode)path.getLastPathComponent();
                    final Node associatedNode = DOMDocumentTree.this.getDomNodeFromTreeNode(node);
                    if (associatedNode != null) {
                        nodeList.add(associatedNode);
                    }
                }
            }
            if (nodeList.isEmpty()) {
                return;
            }
            this.transferable = new TransferableTreeNode(new TransferData(nodeList));
            this.source.startDrag(dge, null, this.transferable, this);
        }
        
        @Override
        public void dragEnter(final DragSourceDragEvent dsde) {
        }
        
        @Override
        public void dragExit(final DragSourceEvent dse) {
        }
        
        @Override
        public void dragOver(final DragSourceDragEvent dsde) {
        }
        
        @Override
        public void dropActionChanged(final DragSourceDragEvent dsde) {
        }
        
        @Override
        public void dragDropEnd(final DragSourceDropEvent dsde) {
        }
    }
    
    public class TreeDropTargetListener implements DropTargetListener
    {
        private static final int BEFORE = 1;
        private static final int AFTER = 2;
        private static final int CURRENT = 3;
        private TransferData transferData;
        private Component originalGlassPane;
        private int visualTipOffset;
        private int visualTipThickness;
        private int positionIndicator;
        private Point startPoint;
        private Point endPoint;
        protected JPanel visualTipGlassPane;
        private Timer expandControlTimer;
        private int expandTimeout;
        private TreePath dragOverTreePath;
        private TreePath treePathToExpand;
        
        public TreeDropTargetListener(final DOMDocumentTree tree) {
            this.visualTipOffset = 5;
            this.visualTipThickness = 2;
            this.visualTipGlassPane = new JPanel() {
                @Override
                public void paint(final Graphics g) {
                    g.setColor(UIManager.getColor("Tree.selectionBackground"));
                    if (TreeDropTargetListener.this.startPoint == null || TreeDropTargetListener.this.endPoint == null) {
                        return;
                    }
                    final int x1 = TreeDropTargetListener.this.startPoint.x;
                    final int x2 = TreeDropTargetListener.this.endPoint.x;
                    final int y1 = TreeDropTargetListener.this.startPoint.y;
                    int start = -TreeDropTargetListener.this.visualTipThickness / 2;
                    int i;
                    for (start = (i = start + ((TreeDropTargetListener.this.visualTipThickness % 2 == 0) ? 1 : 0)); i <= TreeDropTargetListener.this.visualTipThickness / 2; ++i) {
                        g.drawLine(x1 + 2, y1 + i, x2 - 2, y1 + i);
                    }
                }
            };
            this.expandTimeout = 1500;
            this.addOnAutoscrollListener(tree);
        }
        
        @Override
        public void dragEnter(final DropTargetDragEvent dtde) {
            final JTree tree = (JTree)dtde.getDropTargetContext().getComponent();
            final JRootPane rootPane = tree.getRootPane();
            this.originalGlassPane = rootPane.getGlassPane();
            rootPane.setGlassPane(this.visualTipGlassPane);
            this.visualTipGlassPane.setOpaque(false);
            this.visualTipGlassPane.setVisible(true);
            this.updateVisualTipLine(tree, null);
            try {
                final Transferable transferable = new DropTargetDropEvent(dtde.getDropTargetContext(), dtde.getLocation(), 0, 0).getTransferable();
                final DataFlavor[] transferDataFlavors;
                final DataFlavor[] flavors = transferDataFlavors = transferable.getTransferDataFlavors();
                for (final DataFlavor flavor : transferDataFlavors) {
                    if (transferable.isDataFlavorSupported(flavor)) {
                        this.transferData = (TransferData)transferable.getTransferData(flavor);
                        return;
                    }
                }
            }
            catch (final UnsupportedFlavorException e) {
                e.printStackTrace();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        
        @Override
        public void dragOver(final DropTargetDragEvent dtde) {
            final JTree tree = (JTree)dtde.getDropTargetContext().getComponent();
            final TreeNode targetTreeNode = this.getNode(dtde);
            if (targetTreeNode != null) {
                this.updatePositionIndicator(dtde);
                final Point p = dtde.getLocation();
                final TreePath currentPath = tree.getPathForLocation(p.x, p.y);
                final TreePath parentPath = this.getParentPathForPosition(currentPath);
                final TreeNode parentNode = this.getNodeForPath(parentPath);
                final TreePath nextSiblingPath = this.getSiblingPathForPosition(currentPath);
                final TreeNode nextSiblingNode = this.getNodeForPath(nextSiblingPath);
                final Node potentialParent = DOMDocumentTree.this.getDomNodeFromTreeNode((DefaultMutableTreeNode)parentNode);
                final Node potentialSibling = DOMDocumentTree.this.getDomNodeFromTreeNode((DefaultMutableTreeNode)nextSiblingNode);
                if (DOMUtilities.canAppendAny(this.transferData.getNodeList(), potentialParent) && !this.transferData.getNodeList().contains(potentialSibling)) {
                    dtde.acceptDrag(dtde.getDropAction());
                    this.updateVisualTipLine(tree, currentPath);
                    this.dragOverTreePath = currentPath;
                    if (!tree.isExpanded(currentPath)) {
                        this.scheduleExpand(currentPath, tree);
                    }
                }
                else {
                    dtde.rejectDrag();
                }
            }
            else {
                dtde.rejectDrag();
            }
        }
        
        @Override
        public void dropActionChanged(final DropTargetDragEvent dtde) {
        }
        
        @Override
        public void drop(final DropTargetDropEvent dtde) {
            final Point p = dtde.getLocation();
            final DropTargetContext dtc = dtde.getDropTargetContext();
            final JTree tree = (JTree)dtc.getComponent();
            this.setOriginalGlassPane(tree);
            this.dragOverTreePath = null;
            final TreePath currentPath = tree.getPathForLocation(p.x, p.y);
            final DefaultMutableTreeNode parent = (DefaultMutableTreeNode)this.getNodeForPath(this.getParentPathForPosition(currentPath));
            final Node dropTargetNode = DOMDocumentTree.this.getDomNodeFromTreeNode(parent);
            final DefaultMutableTreeNode sibling = (DefaultMutableTreeNode)this.getNodeForPath(this.getSiblingPathForPosition(currentPath));
            final Node siblingNode = DOMDocumentTree.this.getDomNodeFromTreeNode(sibling);
            if (this.transferData != null) {
                final ArrayList nodelist = DOMDocumentTree.this.getNodeListForParent(this.transferData.getNodeList(), dropTargetNode);
                DOMDocumentTree.this.fireDropCompleted(new DOMDocumentTreeEvent(new DropCompletedInfo(dropTargetNode, siblingNode, nodelist)));
                dtde.dropComplete(true);
                return;
            }
            dtde.rejectDrop();
        }
        
        @Override
        public void dragExit(final DropTargetEvent dte) {
            this.setOriginalGlassPane((JTree)dte.getDropTargetContext().getComponent());
            this.dragOverTreePath = null;
        }
        
        private void updatePositionIndicator(final DropTargetDragEvent dtde) {
            final Point p = dtde.getLocation();
            final DropTargetContext dtc = dtde.getDropTargetContext();
            final JTree tree = (JTree)dtc.getComponent();
            final TreePath currentPath = tree.getPathForLocation(p.x, p.y);
            final Rectangle bounds = tree.getPathBounds(currentPath);
            if (p.y <= bounds.y + this.visualTipOffset) {
                this.positionIndicator = 1;
            }
            else if (p.y >= bounds.y + bounds.height - this.visualTipOffset) {
                this.positionIndicator = 2;
            }
            else {
                this.positionIndicator = 3;
            }
        }
        
        private TreePath getParentPathForPosition(final TreePath currentPath) {
            if (currentPath == null) {
                return null;
            }
            TreePath parentPath = null;
            if (this.positionIndicator == 2) {
                parentPath = currentPath.getParentPath();
            }
            else if (this.positionIndicator == 1) {
                parentPath = currentPath.getParentPath();
            }
            else if (this.positionIndicator == 3) {
                parentPath = currentPath;
            }
            return parentPath;
        }
        
        private TreePath getSiblingPathForPosition(final TreePath currentPath) {
            final TreePath parentPath = this.getParentPathForPosition(currentPath);
            TreePath nextSiblingPath = null;
            if (this.positionIndicator == 2) {
                final TreeNode parentNode = this.getNodeForPath(parentPath);
                final TreeNode currentNode = this.getNodeForPath(currentPath);
                if (parentPath != null && parentNode != null && currentNode != null) {
                    final int siblingIndex = parentNode.getIndex(currentNode) + 1;
                    if (parentNode.getChildCount() > siblingIndex) {
                        nextSiblingPath = parentPath.pathByAddingChild(parentNode.getChildAt(siblingIndex));
                    }
                }
            }
            else if (this.positionIndicator == 1) {
                nextSiblingPath = currentPath;
            }
            else if (this.positionIndicator == 3) {
                nextSiblingPath = null;
            }
            return nextSiblingPath;
        }
        
        private TreeNode getNodeForPath(final TreePath path) {
            if (path == null || path.getLastPathComponent() == null) {
                return null;
            }
            return (TreeNode)path.getLastPathComponent();
        }
        
        private TreeNode getNode(final DropTargetDragEvent dtde) {
            final Point p = dtde.getLocation();
            final DropTargetContext dtc = dtde.getDropTargetContext();
            final JTree tree = (JTree)dtc.getComponent();
            final TreePath path = tree.getPathForLocation(p.x, p.y);
            if (path == null || path.getLastPathComponent() == null) {
                return null;
            }
            return (TreeNode)path.getLastPathComponent();
        }
        
        private void updateVisualTipLine(final JTree tree, final TreePath path) {
            if (path == null) {
                this.startPoint = null;
                this.endPoint = null;
            }
            else {
                final Rectangle bounds = tree.getPathBounds(path);
                if (this.positionIndicator == 1) {
                    this.startPoint = bounds.getLocation();
                    this.endPoint = new Point(this.startPoint.x + bounds.width, this.startPoint.y);
                }
                else if (this.positionIndicator == 2) {
                    this.startPoint = new Point(bounds.x, bounds.y + bounds.height);
                    this.endPoint = new Point(this.startPoint.x + bounds.width, this.startPoint.y);
                    this.positionIndicator = 2;
                }
                else if (this.positionIndicator == 3) {
                    this.startPoint = null;
                    this.endPoint = null;
                }
                if (this.startPoint != null && this.endPoint != null) {
                    this.startPoint = SwingUtilities.convertPoint(tree, this.startPoint, this.visualTipGlassPane);
                    this.endPoint = SwingUtilities.convertPoint(tree, this.endPoint, this.visualTipGlassPane);
                }
            }
            this.visualTipGlassPane.getRootPane().repaint();
        }
        
        private void addOnAutoscrollListener(final DOMDocumentTree tree) {
            tree.addListener(new DOMDocumentTreeAdapter() {
                @Override
                public void onAutoscroll(final DOMDocumentTreeEvent event) {
                    TreeDropTargetListener.this.startPoint = null;
                    TreeDropTargetListener.this.endPoint = null;
                }
            });
        }
        
        private void setOriginalGlassPane(final JTree tree) {
            final JRootPane rootPane = tree.getRootPane();
            rootPane.setGlassPane(this.originalGlassPane);
            this.originalGlassPane.setVisible(false);
            rootPane.repaint();
        }
        
        private void scheduleExpand(final TreePath treePath, final JTree tree) {
            if (treePath != this.treePathToExpand) {
                this.getExpandTreeTimer(tree).stop();
                this.treePathToExpand = treePath;
                this.getExpandTreeTimer(tree).start();
            }
        }
        
        private Timer getExpandTreeTimer(final JTree tree) {
            if (this.expandControlTimer == null) {
                this.expandControlTimer = new Timer(this.expandTimeout, new ActionListener() {
                    @Override
                    public void actionPerformed(final ActionEvent arg0) {
                        if (TreeDropTargetListener.this.treePathToExpand != null && TreeDropTargetListener.this.treePathToExpand == TreeDropTargetListener.this.dragOverTreePath) {
                            tree.expandPath(TreeDropTargetListener.this.treePathToExpand);
                        }
                        TreeDropTargetListener.this.getExpandTreeTimer(tree).stop();
                    }
                });
            }
            return this.expandControlTimer;
        }
    }
    
    public static class TransferableTreeNode implements Transferable
    {
        protected static final DataFlavor NODE_FLAVOR;
        protected static final DataFlavor[] FLAVORS;
        protected TransferData data;
        
        public TransferableTreeNode(final TransferData data) {
            this.data = data;
        }
        
        @Override
        public synchronized DataFlavor[] getTransferDataFlavors() {
            return TransferableTreeNode.FLAVORS;
        }
        
        @Override
        public boolean isDataFlavorSupported(final DataFlavor flavor) {
            for (final DataFlavor FLAVOR : TransferableTreeNode.FLAVORS) {
                if (flavor.equals(FLAVOR)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public synchronized Object getTransferData(final DataFlavor flavor) {
            if (!this.isDataFlavorSupported(flavor)) {
                return null;
            }
            if (flavor.equals(TransferableTreeNode.NODE_FLAVOR)) {
                return this.data;
            }
            if (flavor.equals(DataFlavor.stringFlavor)) {
                return this.data.getNodesAsXML();
            }
            return null;
        }
        
        static {
            NODE_FLAVOR = new DataFlavor(TransferData.class, "TransferData");
            FLAVORS = new DataFlavor[] { TransferableTreeNode.NODE_FLAVOR, DataFlavor.stringFlavor };
        }
    }
    
    public static class TransferData
    {
        protected ArrayList nodeList;
        
        public TransferData(final ArrayList nodeList) {
            this.nodeList = nodeList;
        }
        
        public ArrayList getNodeList() {
            return this.nodeList;
        }
        
        public String getNodesAsXML() {
            String toReturn = "";
            for (final Object aNodeList : this.nodeList) {
                final Node node = (Node)aNodeList;
                toReturn += DOMUtilities.getXML(node);
            }
            return toReturn;
        }
    }
    
    public static class DOMDocumentTreeEvent extends EventObject
    {
        public DOMDocumentTreeEvent(final Object source) {
            super(source);
        }
    }
    
    public static class DOMDocumentTreeAdapter implements DOMDocumentTreeListener
    {
        @Override
        public void dropCompleted(final DOMDocumentTreeEvent event) {
        }
        
        @Override
        public void onAutoscroll(final DOMDocumentTreeEvent event) {
        }
    }
    
    public static class DropCompletedInfo
    {
        protected Node parent;
        protected ArrayList children;
        protected Node sibling;
        
        public DropCompletedInfo(final Node parent, final Node sibling, final ArrayList children) {
            this.parent = parent;
            this.sibling = sibling;
            this.children = children;
        }
        
        public ArrayList getChildren() {
            return this.children;
        }
        
        public Node getParent() {
            return this.parent;
        }
        
        public Node getSibling() {
            return this.sibling;
        }
    }
    
    public interface DOMDocumentTreeListener extends EventListener
    {
        void dropCompleted(final DOMDocumentTreeEvent p0);
        
        void onAutoscroll(final DOMDocumentTreeEvent p0);
    }
}
