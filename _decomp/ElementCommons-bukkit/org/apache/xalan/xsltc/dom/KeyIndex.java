// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.dom;

import org.apache.xalan.xsltc.runtime.BasisLibrary;
import org.apache.xml.dtm.DTMAxisIterator;
import java.util.StringTokenizer;
import org.apache.xalan.xsltc.DOMEnhancedForDTM;
import org.apache.xalan.xsltc.DOM;
import org.apache.xalan.xsltc.util.IntegerArray;
import org.apache.xalan.xsltc.runtime.Hashtable;
import org.apache.xml.dtm.ref.DTMAxisIteratorBase;

public class KeyIndex extends DTMAxisIteratorBase
{
    private Hashtable _index;
    private int _currentDocumentNode;
    private Hashtable _rootToIndexMap;
    private IntegerArray _nodes;
    private DOM _dom;
    private DOMEnhancedForDTM _enhancedDOM;
    private int _markedPosition;
    private static final IntegerArray EMPTY_NODES;
    
    public KeyIndex(final int dummy) {
        this._currentDocumentNode = -1;
        this._rootToIndexMap = new Hashtable();
        this._nodes = null;
        this._markedPosition = 0;
    }
    
    public void setRestartable(final boolean flag) {
    }
    
    public void add(final Object value, final int node, final int rootNode) {
        if (this._currentDocumentNode != rootNode) {
            this._currentDocumentNode = rootNode;
            this._index = new Hashtable();
            this._rootToIndexMap.put(new Integer(rootNode), this._index);
        }
        IntegerArray nodes = (IntegerArray)this._index.get(value);
        if (nodes == null) {
            nodes = new IntegerArray();
            this._index.put(value, nodes);
            nodes.add(node);
        }
        else if (node != nodes.at(nodes.cardinality() - 1)) {
            nodes.add(node);
        }
    }
    
    public void merge(final KeyIndex other) {
        if (other == null) {
            return;
        }
        if (other._nodes != null) {
            if (this._nodes == null) {
                this._nodes = (IntegerArray)other._nodes.clone();
            }
            else {
                this._nodes.merge(other._nodes);
            }
        }
    }
    
    public void lookupId(final Object value) {
        this._nodes = null;
        final StringTokenizer values = new StringTokenizer((String)value, " \n\t");
        while (values.hasMoreElements()) {
            final String token = (String)values.nextElement();
            IntegerArray nodes = (IntegerArray)this._index.get(token);
            if (nodes == null && this._enhancedDOM != null && this._enhancedDOM.hasDOMSource()) {
                nodes = this.getDOMNodeById(token);
            }
            if (nodes == null) {
                continue;
            }
            if (this._nodes == null) {
                nodes = (IntegerArray)nodes.clone();
                this._nodes = nodes;
            }
            else {
                this._nodes.merge(nodes);
            }
        }
    }
    
    public IntegerArray getDOMNodeById(final String id) {
        IntegerArray nodes = null;
        if (this._enhancedDOM != null) {
            final int ident = this._enhancedDOM.getElementById(id);
            if (ident != -1) {
                final Integer root = new Integer(this._enhancedDOM.getDocument());
                Hashtable index = (Hashtable)this._rootToIndexMap.get(root);
                if (index == null) {
                    index = new Hashtable();
                    this._rootToIndexMap.put(root, index);
                }
                else {
                    nodes = (IntegerArray)index.get(id);
                }
                if (nodes == null) {
                    nodes = new IntegerArray();
                    index.put(id, nodes);
                }
                nodes.add(this._enhancedDOM.getNodeHandle(ident));
            }
        }
        return nodes;
    }
    
    public void lookupKey(final Object value) {
        final IntegerArray nodes = (IntegerArray)this._index.get(value);
        this._nodes = ((nodes != null) ? ((IntegerArray)nodes.clone()) : null);
        this._position = 0;
    }
    
    public int next() {
        if (this._nodes == null) {
            return -1;
        }
        return (this._position < this._nodes.cardinality()) ? this._dom.getNodeHandle(this._nodes.at(this._position++)) : -1;
    }
    
    public int containsID(final int node, final Object value) {
        final String string = (String)value;
        final int rootHandle = this._dom.getAxisIterator(19).setStartNode(node).next();
        final Hashtable index = (Hashtable)this._rootToIndexMap.get(new Integer(rootHandle));
        final StringTokenizer values = new StringTokenizer(string, " \n\t");
        while (values.hasMoreElements()) {
            final String token = (String)values.nextElement();
            IntegerArray nodes = null;
            if (index != null) {
                nodes = (IntegerArray)index.get(token);
            }
            if (nodes == null && this._enhancedDOM != null && this._enhancedDOM.hasDOMSource()) {
                nodes = this.getDOMNodeById(token);
            }
            if (nodes != null && nodes.indexOf(node) >= 0) {
                return 1;
            }
        }
        return 0;
    }
    
    public int containsKey(final int node, final Object value) {
        final int rootHandle = this._dom.getAxisIterator(19).setStartNode(node).next();
        final Hashtable index = (Hashtable)this._rootToIndexMap.get(new Integer(rootHandle));
        if (index != null) {
            final IntegerArray nodes = (IntegerArray)index.get(value);
            return (nodes != null && nodes.indexOf(node) >= 0) ? 1 : 0;
        }
        return 0;
    }
    
    public DTMAxisIterator reset() {
        this._position = 0;
        return this;
    }
    
    public int getLast() {
        return (this._nodes == null) ? 0 : this._nodes.cardinality();
    }
    
    public int getPosition() {
        return this._position;
    }
    
    public void setMark() {
        this._markedPosition = this._position;
    }
    
    public void gotoMark() {
        this._position = this._markedPosition;
    }
    
    public DTMAxisIterator setStartNode(final int start) {
        if (start == -1) {
            this._nodes = null;
        }
        else if (this._nodes != null) {
            this._position = 0;
        }
        return this;
    }
    
    public int getStartNode() {
        return 0;
    }
    
    public boolean isReverse() {
        return false;
    }
    
    public DTMAxisIterator cloneIterator() {
        final KeyIndex other = new KeyIndex(0);
        other._index = this._index;
        other._rootToIndexMap = this._rootToIndexMap;
        other._nodes = this._nodes;
        other._position = this._position;
        return other;
    }
    
    public void setDom(final DOM dom) {
        this._dom = dom;
        if (dom instanceof DOMEnhancedForDTM) {
            this._enhancedDOM = (DOMEnhancedForDTM)dom;
        }
        else if (dom instanceof DOMAdapter) {
            final DOM idom = ((DOMAdapter)dom).getDOMImpl();
            if (idom instanceof DOMEnhancedForDTM) {
                this._enhancedDOM = (DOMEnhancedForDTM)idom;
            }
        }
    }
    
    public KeyIndexIterator getKeyIndexIterator(final Object keyValue, final boolean isKeyCall) {
        if (keyValue instanceof DTMAxisIterator) {
            return this.getKeyIndexIterator((DTMAxisIterator)keyValue, isKeyCall);
        }
        return this.getKeyIndexIterator(BasisLibrary.stringF(keyValue, this._dom), isKeyCall);
    }
    
    public KeyIndexIterator getKeyIndexIterator(final String keyValue, final boolean isKeyCall) {
        return new KeyIndexIterator(keyValue, isKeyCall);
    }
    
    public KeyIndexIterator getKeyIndexIterator(final DTMAxisIterator keyValue, final boolean isKeyCall) {
        return new KeyIndexIterator(keyValue, isKeyCall);
    }
    
    static {
        EMPTY_NODES = new IntegerArray(0);
    }
    
    public class KeyIndexIterator extends MultiValuedNodeHeapIterator
    {
        private IntegerArray _nodes;
        private DTMAxisIterator _keyValueIterator;
        private String _keyValue;
        private boolean _isKeyIterator;
        
        KeyIndexIterator(final String keyValue, final boolean isKeyIterator) {
            this._isKeyIterator = isKeyIterator;
            this._keyValue = keyValue;
        }
        
        KeyIndexIterator(final DTMAxisIterator keyValues, final boolean isKeyIterator) {
            this._keyValueIterator = keyValues;
            this._isKeyIterator = isKeyIterator;
        }
        
        protected IntegerArray lookupNodes(final int root, final String keyValue) {
            IntegerArray result = null;
            final Hashtable index = (Hashtable)KeyIndex.this._rootToIndexMap.get(new Integer(root));
            if (!this._isKeyIterator) {
                final StringTokenizer values = new StringTokenizer(keyValue, " \n\t");
                while (values.hasMoreElements()) {
                    final String token = (String)values.nextElement();
                    IntegerArray nodes = null;
                    if (index != null) {
                        nodes = (IntegerArray)index.get(token);
                    }
                    if (nodes == null && KeyIndex.this._enhancedDOM != null && KeyIndex.this._enhancedDOM.hasDOMSource()) {
                        nodes = KeyIndex.this.getDOMNodeById(token);
                    }
                    if (nodes != null) {
                        if (result == null) {
                            result = (IntegerArray)nodes.clone();
                        }
                        else {
                            result.merge(nodes);
                        }
                    }
                }
            }
            else if (index != null) {
                result = (IntegerArray)index.get(keyValue);
            }
            return result;
        }
        
        public DTMAxisIterator setStartNode(final int node) {
            this._startNode = node;
            if (this._keyValueIterator != null) {
                this._keyValueIterator = this._keyValueIterator.setStartNode(node);
            }
            this.init();
            return super.setStartNode(node);
        }
        
        public int next() {
            int nodeHandle;
            if (this._nodes != null) {
                if (this._position < this._nodes.cardinality()) {
                    nodeHandle = this.returnNode(this._nodes.at(this._position));
                }
                else {
                    nodeHandle = -1;
                }
            }
            else {
                nodeHandle = super.next();
            }
            return nodeHandle;
        }
        
        public DTMAxisIterator reset() {
            if (this._nodes == null) {
                this.init();
            }
            else {
                super.reset();
            }
            return this.resetPosition();
        }
        
        protected void init() {
            super.init();
            this._position = 0;
            final int rootHandle = KeyIndex.this._dom.getAxisIterator(19).setStartNode(this._startNode).next();
            if (this._keyValueIterator == null) {
                this._nodes = this.lookupNodes(rootHandle, this._keyValue);
                if (this._nodes == null) {
                    this._nodes = KeyIndex.EMPTY_NODES;
                }
            }
            else {
                final DTMAxisIterator keyValues = this._keyValueIterator.reset();
                final int retrievedKeyValueIdx = 0;
                boolean foundNodes = false;
                this._nodes = null;
                for (int keyValueNode = keyValues.next(); keyValueNode != -1; keyValueNode = keyValues.next()) {
                    final String keyValue = BasisLibrary.stringF(keyValueNode, KeyIndex.this._dom);
                    final IntegerArray nodes = this.lookupNodes(rootHandle, keyValue);
                    if (nodes != null) {
                        if (!foundNodes) {
                            this._nodes = nodes;
                            foundNodes = true;
                        }
                        else {
                            if (this._nodes != null) {
                                this.addHeapNode(new KeyIndexHeapNode(this._nodes));
                                this._nodes = null;
                            }
                            this.addHeapNode(new KeyIndexHeapNode(nodes));
                        }
                    }
                }
                if (!foundNodes) {
                    this._nodes = KeyIndex.EMPTY_NODES;
                }
            }
        }
        
        public int getLast() {
            return (this._nodes != null) ? this._nodes.cardinality() : super.getLast();
        }
        
        public int getNodeByPosition(final int position) {
            int node = -1;
            if (this._nodes != null) {
                if (position > 0) {
                    if (position <= this._nodes.cardinality()) {
                        this._position = position;
                        node = this._nodes.at(position - 1);
                    }
                    else {
                        this._position = this._nodes.cardinality();
                    }
                }
            }
            else {
                node = super.getNodeByPosition(position);
            }
            return node;
        }
        
        protected class KeyIndexHeapNode extends HeapNode
        {
            private IntegerArray _nodes;
            private int _position;
            private int _markPosition;
            
            KeyIndexHeapNode(final IntegerArray nodes) {
                this._position = 0;
                this._markPosition = -1;
                this._nodes = nodes;
            }
            
            public int step() {
                if (this._position < this._nodes.cardinality()) {
                    this._node = this._nodes.at(this._position);
                    ++this._position;
                }
                else {
                    this._node = -1;
                }
                return this._node;
            }
            
            public HeapNode cloneHeapNode() {
                final KeyIndexHeapNode clone = (KeyIndexHeapNode)super.cloneHeapNode();
                clone._nodes = this._nodes;
                clone._position = this._position;
                clone._markPosition = this._markPosition;
                return clone;
            }
            
            public void setMark() {
                this._markPosition = this._position;
            }
            
            public void gotoMark() {
                this._position = this._markPosition;
            }
            
            public boolean isLessThan(final HeapNode heapNode) {
                return this._node < heapNode._node;
            }
            
            public HeapNode setStartNode(final int node) {
                return this;
            }
            
            public HeapNode reset() {
                this._position = 0;
                return this;
            }
        }
    }
}
