// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.dom;

import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xalan.xsltc.DOM;
import org.apache.xalan.xsltc.Translet;

public abstract class AnyNodeCounter extends NodeCounter
{
    public AnyNodeCounter(final Translet translet, final DOM document, final DTMAxisIterator iterator) {
        super(translet, document, iterator);
    }
    
    public NodeCounter setStartNode(final int node) {
        this._node = node;
        this._nodeType = this._document.getExpandedTypeID(node);
        return this;
    }
    
    public String getCounter() {
        if (this._value == -2.147483648E9) {
            int next = this._node;
            final int root = this._document.getDocument();
            int result = 0;
            while (next >= root && !this.matchesFrom(next)) {
                if (this.matchesCount(next)) {
                    ++result;
                }
                --next;
            }
            return this.formatNumbers(result);
        }
        if (this._value == 0.0) {
            return "0";
        }
        if (Double.isNaN(this._value)) {
            return "NaN";
        }
        if (this._value < 0.0 && Double.isInfinite(this._value)) {
            return "-Infinity";
        }
        if (Double.isInfinite(this._value)) {
            return "Infinity";
        }
        return this.formatNumbers((int)this._value);
    }
    
    public static NodeCounter getDefaultNodeCounter(final Translet translet, final DOM document, final DTMAxisIterator iterator) {
        return new DefaultAnyNodeCounter(translet, document, iterator);
    }
    
    static class DefaultAnyNodeCounter extends AnyNodeCounter
    {
        public DefaultAnyNodeCounter(final Translet translet, final DOM document, final DTMAxisIterator iterator) {
            super(translet, document, iterator);
        }
        
        public String getCounter() {
            int result;
            if (this._value != -2.147483648E9) {
                if (this._value == 0.0) {
                    return "0";
                }
                if (Double.isNaN(this._value)) {
                    return "NaN";
                }
                if (this._value < 0.0 && Double.isInfinite(this._value)) {
                    return "-Infinity";
                }
                if (Double.isInfinite(this._value)) {
                    return "Infinity";
                }
                result = (int)this._value;
            }
            else {
                int next = this._node;
                result = 0;
                final int ntype = this._document.getExpandedTypeID(this._node);
                final int root = this._document.getDocument();
                while (next >= 0) {
                    if (ntype == this._document.getExpandedTypeID(next)) {
                        ++result;
                    }
                    if (next == root) {
                        break;
                    }
                    --next;
                }
            }
            return this.formatNumbers(result);
        }
    }
}
