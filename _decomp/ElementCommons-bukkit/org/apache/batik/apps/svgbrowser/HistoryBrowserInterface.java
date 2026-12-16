// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import org.apache.batik.dom.util.DOMUtilities;
import org.w3c.dom.Element;
import java.util.ArrayList;
import org.w3c.dom.Node;

public class HistoryBrowserInterface
{
    private static final String ATTRIBUTE_ADDED_COMMAND = "Attribute added: ";
    private static final String ATTRIBUTE_REMOVED_COMMAND = "Attribute removed: ";
    private static final String ATTRIBUTE_MODIFIED_COMMAND = "Attribute modified: ";
    private static final String NODE_INSERTED_COMMAND = "Node inserted: ";
    private static final String NODE_REMOVED_COMMAND = "Node removed: ";
    private static final String CHAR_DATA_MODIFIED_COMMAND = "Node value changed: ";
    private static final String OUTER_EDIT_COMMAND = "Document changed outside DOM Viewer";
    private static final String COMPOUND_TREE_NODE_DROP = "Node moved";
    private static final String REMOVE_SELECTED_NODES = "Nodes removed";
    protected HistoryBrowser historyBrowser;
    protected AbstractCompoundCommand currentCompoundCommand;
    
    public HistoryBrowserInterface(final HistoryBrowser.CommandController commandController) {
        this.historyBrowser = new HistoryBrowser(commandController);
    }
    
    public void setCommmandController(final HistoryBrowser.CommandController newCommandController) {
        this.historyBrowser.setCommandController(newCommandController);
    }
    
    public CompoundUpdateCommand createCompoundUpdateCommand(final String commandName) {
        final CompoundUpdateCommand cmd = new CompoundUpdateCommand(commandName);
        return cmd;
    }
    
    public CompoundUpdateCommand createNodeChangedCommand(final Node node) {
        return new CompoundUpdateCommand(this.getNodeChangedCommandName(node));
    }
    
    public CompoundUpdateCommand createNodesDroppedCommand(final ArrayList nodes) {
        return new CompoundUpdateCommand("Node moved");
    }
    
    public CompoundUpdateCommand createRemoveSelectedTreeNodesCommand(final ArrayList nodes) {
        return new CompoundUpdateCommand("Nodes removed");
    }
    
    public void performCompoundUpdateCommand(final UndoableCommand command) {
        this.historyBrowser.addCommand(command);
    }
    
    public HistoryBrowser getHistoryBrowser() {
        return this.historyBrowser;
    }
    
    public void nodeInserted(final Node newParent, final Node newSibling, final Node contextNode) {
        this.historyBrowser.addCommand(this.createNodeInsertedCommand(newParent, newSibling, contextNode));
    }
    
    public NodeInsertedCommand createNodeInsertedCommand(final Node newParent, final Node newSibling, final Node contextNode) {
        return new NodeInsertedCommand("Node inserted: " + this.getBracketedNodeName(contextNode), newParent, newSibling, contextNode);
    }
    
    public void nodeRemoved(final Node oldParent, final Node oldSibling, final Node contextNode) {
        this.historyBrowser.addCommand(this.createNodeRemovedCommand(oldParent, oldSibling, contextNode));
    }
    
    public NodeRemovedCommand createNodeRemovedCommand(final Node oldParent, final Node oldSibling, final Node contextNode) {
        return new NodeRemovedCommand("Node removed: " + this.getBracketedNodeName(contextNode), oldParent, oldSibling, contextNode);
    }
    
    public void attributeAdded(final Element contextElement, final String attributeName, final String newAttributeValue, final String namespaceURI) {
        this.historyBrowser.addCommand(this.createAttributeAddedCommand(contextElement, attributeName, newAttributeValue, namespaceURI));
    }
    
    public AttributeAddedCommand createAttributeAddedCommand(final Element contextElement, final String attributeName, final String newAttributeValue, final String namespaceURI) {
        return new AttributeAddedCommand("Attribute added: " + this.getBracketedNodeName(contextElement), contextElement, attributeName, newAttributeValue, namespaceURI);
    }
    
    public void attributeRemoved(final Element contextElement, final String attributeName, final String prevAttributeValue, final String namespaceURI) {
        this.historyBrowser.addCommand(this.createAttributeRemovedCommand(contextElement, attributeName, prevAttributeValue, namespaceURI));
    }
    
    public AttributeRemovedCommand createAttributeRemovedCommand(final Element contextElement, final String attributeName, final String prevAttributeValue, final String namespaceURI) {
        return new AttributeRemovedCommand("Attribute removed: " + this.getBracketedNodeName(contextElement), contextElement, attributeName, prevAttributeValue, namespaceURI);
    }
    
    public void attributeModified(final Element contextElement, final String attributeName, final String prevAttributeValue, final String newAttributeValue, final String namespaceURI) {
        this.historyBrowser.addCommand(this.createAttributeModifiedCommand(contextElement, attributeName, prevAttributeValue, newAttributeValue, namespaceURI));
    }
    
    public AttributeModifiedCommand createAttributeModifiedCommand(final Element contextElement, final String attributeName, final String prevAttributeValue, final String newAttributeValue, final String namespaceURI) {
        return new AttributeModifiedCommand("Attribute modified: " + this.getBracketedNodeName(contextElement), contextElement, attributeName, prevAttributeValue, newAttributeValue, namespaceURI);
    }
    
    public void charDataModified(final Node contextNode, final String oldValue, final String newValue) {
        this.historyBrowser.addCommand(this.createCharDataModifiedCommand(contextNode, oldValue, newValue));
    }
    
    public CharDataModifiedCommand createCharDataModifiedCommand(final Node contextNode, final String oldValue, final String newValue) {
        return new CharDataModifiedCommand("Node value changed: " + this.getBracketedNodeName(contextNode), contextNode, oldValue, newValue);
    }
    
    public void appendChild(final Node parent, final Node child) {
        this.historyBrowser.addCommand(this.createAppendChildCommand(parent, child));
    }
    
    public AppendChildCommand createAppendChildCommand(final Node parent, final Node child) {
        return new AppendChildCommand(this.getAppendChildCommandName(parent, child), parent, child);
    }
    
    public void insertChildBefore(final Node parent, final Node sibling, final Node child) {
        if (sibling == null) {
            this.historyBrowser.addCommand(this.createAppendChildCommand(parent, child));
        }
        else {
            this.historyBrowser.addCommand(this.createInsertNodeBeforeCommand(parent, sibling, child));
        }
    }
    
    public UndoableCommand createInsertChildCommand(final Node parent, final Node sibling, final Node child) {
        if (sibling == null) {
            return this.createAppendChildCommand(parent, child);
        }
        return this.createInsertNodeBeforeCommand(parent, sibling, child);
    }
    
    public InsertNodeBeforeCommand createInsertNodeBeforeCommand(final Node parent, final Node sibling, final Node child) {
        return new InsertNodeBeforeCommand(this.getInsertBeforeCommandName(parent, child, sibling), parent, sibling, child);
    }
    
    public void replaceChild(final Node parent, final Node newChild, final Node oldChild) {
    }
    
    public void removeChild(final Node parent, final Node child) {
        this.historyBrowser.addCommand(this.createRemoveChildCommand(parent, child));
    }
    
    public RemoveChildCommand createRemoveChildCommand(final Node parent, final Node child) {
        return new RemoveChildCommand(this.getRemoveChildCommandName(parent, child), parent, child);
    }
    
    public void setNodeValue(final Node contextNode, final String newValue) {
        this.historyBrowser.addCommand(this.createChangeNodeValueCommand(contextNode, newValue));
    }
    
    public ChangeNodeValueCommand createChangeNodeValueCommand(final Node contextNode, final String newValue) {
        return new ChangeNodeValueCommand(this.getChangeNodeValueCommandName(contextNode, newValue), contextNode, newValue);
    }
    
    public AbstractCompoundCommand getCurrentCompoundCommand() {
        if (this.currentCompoundCommand == null) {
            this.currentCompoundCommand = this.createCompoundUpdateCommand("Document changed outside DOM Viewer");
        }
        return this.currentCompoundCommand;
    }
    
    public void addToCurrentCompoundCommand(final AbstractUndoableCommand cmd) {
        this.getCurrentCompoundCommand().addCommand(cmd);
        this.historyBrowser.fireDoCompoundEdit(new HistoryBrowser.HistoryBrowserEvent(this.getCurrentCompoundCommand()));
    }
    
    public void performCurrentCompoundCommand() {
        if (this.getCurrentCompoundCommand().getCommandNumber() > 0) {
            this.historyBrowser.addCommand(this.getCurrentCompoundCommand());
            this.historyBrowser.fireCompoundEditPerformed(new HistoryBrowser.HistoryBrowserEvent(this.currentCompoundCommand));
            this.currentCompoundCommand = null;
        }
    }
    
    private String getNodeAsString(final Node node) {
        String id = "";
        if (node.getNodeType() == 1) {
            final Element e = (Element)node;
            id = e.getAttributeNS(null, "id");
        }
        if (id.length() != 0) {
            return node.getNodeName() + " \"" + id + "\"";
        }
        return node.getNodeName();
    }
    
    private String getBracketedNodeName(final Node node) {
        return "(" + this.getNodeAsString(node) + ")";
    }
    
    private String getAppendChildCommandName(final Node parentNode, final Node childNode) {
        return "Append " + this.getNodeAsString(childNode) + " to " + this.getNodeAsString(parentNode);
    }
    
    private String getInsertBeforeCommandName(final Node parentNode, final Node childNode, final Node siblingNode) {
        return "Insert " + this.getNodeAsString(childNode) + " to " + this.getNodeAsString(parentNode) + " before " + this.getNodeAsString(siblingNode);
    }
    
    private String getRemoveChildCommandName(final Node parent, final Node child) {
        return "Remove " + this.getNodeAsString(child) + " from " + this.getNodeAsString(parent);
    }
    
    private String getChangeNodeValueCommandName(final Node contextNode, final String newValue) {
        return "Change " + this.getNodeAsString(contextNode) + " value to " + newValue;
    }
    
    private String getNodeChangedCommandName(final Node node) {
        return "Node " + this.getNodeAsString(node) + " changed";
    }
    
    public static class CompoundUpdateCommand extends AbstractCompoundCommand
    {
        public CompoundUpdateCommand(final String commandName) {
            this.setName(commandName);
        }
    }
    
    public static class NodeInsertedCommand extends AbstractUndoableCommand
    {
        protected Node newSibling;
        protected Node newParent;
        protected Node contextNode;
        
        public NodeInsertedCommand(final String commandName, final Node parent, final Node sibling, final Node contextNode) {
            this.setName(commandName);
            this.newParent = parent;
            this.contextNode = contextNode;
            this.newSibling = sibling;
        }
        
        @Override
        public void execute() {
        }
        
        @Override
        public void undo() {
            this.newParent.removeChild(this.contextNode);
        }
        
        @Override
        public void redo() {
            if (this.newSibling != null) {
                this.newParent.insertBefore(this.contextNode, this.newSibling);
            }
            else {
                this.newParent.appendChild(this.contextNode);
            }
        }
        
        @Override
        public boolean shouldExecute() {
            return this.newParent != null && this.contextNode != null;
        }
    }
    
    public static class NodeRemovedCommand extends AbstractUndoableCommand
    {
        protected Node oldSibling;
        protected Node oldParent;
        protected Node contextNode;
        
        public NodeRemovedCommand(final String commandName, final Node oldParent, final Node oldSibling, final Node contextNode) {
            this.setName(commandName);
            this.oldParent = oldParent;
            this.contextNode = contextNode;
            this.oldSibling = oldSibling;
        }
        
        @Override
        public void execute() {
        }
        
        @Override
        public void undo() {
            if (this.oldSibling != null) {
                this.oldParent.insertBefore(this.contextNode, this.oldSibling);
            }
            else {
                this.oldParent.appendChild(this.contextNode);
            }
        }
        
        @Override
        public void redo() {
            this.oldParent.removeChild(this.contextNode);
        }
        
        @Override
        public boolean shouldExecute() {
            return this.oldParent != null && this.contextNode != null;
        }
    }
    
    public static class AttributeAddedCommand extends AbstractUndoableCommand
    {
        protected Element contextElement;
        protected String attributeName;
        protected String newValue;
        protected String namespaceURI;
        
        public AttributeAddedCommand(final String commandName, final Element contextElement, final String attributeName, final String newAttributeValue, final String namespaceURI) {
            this.setName(commandName);
            this.contextElement = contextElement;
            this.attributeName = attributeName;
            this.newValue = newAttributeValue;
            this.namespaceURI = namespaceURI;
        }
        
        @Override
        public void execute() {
        }
        
        @Override
        public void undo() {
            this.contextElement.removeAttributeNS(this.namespaceURI, this.attributeName);
        }
        
        @Override
        public void redo() {
            this.contextElement.setAttributeNS(this.namespaceURI, this.attributeName, this.newValue);
        }
        
        @Override
        public boolean shouldExecute() {
            return this.contextElement != null && this.attributeName.length() != 0;
        }
    }
    
    public static class AttributeRemovedCommand extends AbstractUndoableCommand
    {
        protected Element contextElement;
        protected String attributeName;
        protected String prevValue;
        protected String namespaceURI;
        
        public AttributeRemovedCommand(final String commandName, final Element contextElement, final String attributeName, final String prevAttributeValue, final String namespaceURI) {
            this.setName(commandName);
            this.contextElement = contextElement;
            this.attributeName = attributeName;
            this.prevValue = prevAttributeValue;
            this.namespaceURI = namespaceURI;
        }
        
        @Override
        public void execute() {
        }
        
        @Override
        public void undo() {
            this.contextElement.setAttributeNS(this.namespaceURI, this.attributeName, this.prevValue);
        }
        
        @Override
        public void redo() {
            this.contextElement.removeAttributeNS(this.namespaceURI, this.attributeName);
        }
        
        @Override
        public boolean shouldExecute() {
            return this.contextElement != null && this.attributeName.length() != 0;
        }
    }
    
    public static class AttributeModifiedCommand extends AbstractUndoableCommand
    {
        protected Element contextElement;
        protected String attributeName;
        protected String prevAttributeValue;
        protected String newAttributeValue;
        protected String namespaceURI;
        
        public AttributeModifiedCommand(final String commandName, final Element contextElement, final String attributeName, final String prevAttributeValue, final String newAttributeValue, final String namespaceURI) {
            this.setName(commandName);
            this.contextElement = contextElement;
            this.attributeName = attributeName;
            this.prevAttributeValue = prevAttributeValue;
            this.newAttributeValue = newAttributeValue;
            this.namespaceURI = namespaceURI;
        }
        
        @Override
        public void execute() {
        }
        
        @Override
        public void undo() {
            this.contextElement.setAttributeNS(this.namespaceURI, this.attributeName, this.prevAttributeValue);
        }
        
        @Override
        public void redo() {
            this.contextElement.setAttributeNS(this.namespaceURI, this.attributeName, this.newAttributeValue);
        }
        
        @Override
        public boolean shouldExecute() {
            return this.contextElement != null && this.attributeName.length() != 0;
        }
    }
    
    public static class CharDataModifiedCommand extends AbstractUndoableCommand
    {
        protected Node contextNode;
        protected String oldValue;
        protected String newValue;
        
        public CharDataModifiedCommand(final String commandName, final Node contextNode, final String oldValue, final String newValue) {
            this.setName(commandName);
            this.contextNode = contextNode;
            this.oldValue = oldValue;
            this.newValue = newValue;
        }
        
        @Override
        public void execute() {
        }
        
        @Override
        public void undo() {
            this.contextNode.setNodeValue(this.oldValue);
        }
        
        @Override
        public void redo() {
            this.contextNode.setNodeValue(this.newValue);
        }
        
        @Override
        public boolean shouldExecute() {
            return this.contextNode != null;
        }
    }
    
    public static class AppendChildCommand extends AbstractUndoableCommand
    {
        protected Node oldParentNode;
        protected Node oldNextSibling;
        protected Node parentNode;
        protected Node childNode;
        
        public AppendChildCommand(final String commandName, final Node parentNode, final Node childNode) {
            this.setName(commandName);
            this.oldParentNode = childNode.getParentNode();
            this.oldNextSibling = childNode.getNextSibling();
            this.parentNode = parentNode;
            this.childNode = childNode;
        }
        
        @Override
        public void execute() {
            this.parentNode.appendChild(this.childNode);
        }
        
        @Override
        public void undo() {
            if (this.oldParentNode != null) {
                this.oldParentNode.insertBefore(this.childNode, this.oldNextSibling);
            }
            else {
                this.parentNode.removeChild(this.childNode);
            }
        }
        
        @Override
        public void redo() {
            this.execute();
        }
        
        @Override
        public boolean shouldExecute() {
            return this.parentNode != null && this.childNode != null;
        }
    }
    
    public static class InsertNodeBeforeCommand extends AbstractUndoableCommand
    {
        protected Node oldParent;
        protected Node oldNextSibling;
        protected Node newNextSibling;
        protected Node parent;
        protected Node child;
        
        public InsertNodeBeforeCommand(final String commandName, final Node parent, final Node sibling, final Node child) {
            this.setName(commandName);
            this.oldParent = child.getParentNode();
            this.oldNextSibling = child.getNextSibling();
            this.parent = parent;
            this.child = child;
            this.newNextSibling = sibling;
        }
        
        @Override
        public void execute() {
            if (this.newNextSibling != null) {
                this.parent.insertBefore(this.child, this.newNextSibling);
            }
            else {
                this.parent.appendChild(this.child);
            }
        }
        
        @Override
        public void undo() {
            if (this.oldParent != null) {
                this.oldParent.insertBefore(this.child, this.oldNextSibling);
            }
            else {
                this.parent.removeChild(this.child);
            }
        }
        
        @Override
        public void redo() {
            this.execute();
        }
        
        @Override
        public boolean shouldExecute() {
            return this.parent != null && this.child != null;
        }
    }
    
    public static class ReplaceChildCommand extends AbstractUndoableCommand
    {
        protected Node oldParent;
        protected Node oldNextSibling;
        protected Node newNextSibling;
        protected Node parent;
        protected Node child;
        
        public ReplaceChildCommand(final String commandName, final Node parent, final Node sibling, final Node child) {
            this.setName(commandName);
            this.oldParent = child.getParentNode();
            this.oldNextSibling = child.getNextSibling();
            this.parent = parent;
            this.child = child;
            this.newNextSibling = sibling;
        }
        
        @Override
        public void execute() {
            if (this.newNextSibling != null) {
                this.parent.insertBefore(this.child, this.newNextSibling);
            }
            else {
                this.parent.appendChild(this.child);
            }
        }
        
        @Override
        public void undo() {
            if (this.oldParent != null) {
                this.oldParent.insertBefore(this.child, this.oldNextSibling);
            }
            else {
                this.parent.removeChild(this.child);
            }
        }
        
        @Override
        public void redo() {
            this.execute();
        }
        
        @Override
        public boolean shouldExecute() {
            return this.parent != null && this.child != null;
        }
    }
    
    public static class RemoveChildCommand extends AbstractUndoableCommand
    {
        protected Node parentNode;
        protected Node childNode;
        protected int indexInChildrenArray;
        
        public RemoveChildCommand(final String commandName, final Node parentNode, final Node childNode) {
            this.setName(commandName);
            this.parentNode = parentNode;
            this.childNode = childNode;
        }
        
        @Override
        public void execute() {
            this.indexInChildrenArray = DOMUtilities.getChildIndex(this.childNode, this.parentNode);
            this.parentNode.removeChild(this.childNode);
        }
        
        @Override
        public void undo() {
            final Node refChild = this.parentNode.getChildNodes().item(this.indexInChildrenArray);
            this.parentNode.insertBefore(this.childNode, refChild);
        }
        
        @Override
        public void redo() {
            this.parentNode.removeChild(this.childNode);
        }
        
        @Override
        public boolean shouldExecute() {
            return this.parentNode != null && this.childNode != null;
        }
    }
    
    public static class ChangeNodeValueCommand extends AbstractUndoableCommand
    {
        protected Node contextNode;
        protected String newValue;
        
        public ChangeNodeValueCommand(final String commandName, final Node contextNode, final String newValue) {
            this.setName(commandName);
            this.contextNode = contextNode;
            this.newValue = newValue;
        }
        
        @Override
        public void execute() {
            final String oldNodeValue = this.contextNode.getNodeValue();
            this.contextNode.setNodeValue(this.newValue);
            this.newValue = oldNodeValue;
        }
        
        @Override
        public void undo() {
            this.execute();
        }
        
        @Override
        public void redo() {
            this.execute();
        }
        
        @Override
        public boolean shouldExecute() {
            return this.contextNode != null;
        }
    }
}
