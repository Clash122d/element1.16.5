// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import java.util.List;
import java.util.Arrays;
import javax.xml.namespace.QName;
import java.util.ArrayList;

public class XPathExecutionContext
{
    private XPath _xpath;
    private final ArrayList<QName> _stack;
    private PathContext[] _paths;
    public static final int HIT = 1;
    public static final int DESCEND = 2;
    public static final int ATTRS = 4;
    
    public XPathExecutionContext() {
        this._stack = new ArrayList<QName>();
    }
    
    public final void init(final XPath xpath) {
        if (this._xpath != xpath) {
            this._xpath = xpath;
            Arrays.setAll(this._paths = new PathContext[xpath._selector._paths.length], i -> new PathContext());
        }
        this._stack.clear();
        for (int i = 0; i < this._paths.length; ++i) {
            this._paths[i].init(xpath._selector._paths[i]);
        }
    }
    
    public final int start() {
        int result = 0;
        for (final PathContext path : this._paths) {
            result |= path.start();
        }
        return result;
    }
    
    public final int element(final QName name) {
        assert name != null;
        this._stack.add(name);
        int result = 0;
        for (final PathContext path : this._paths) {
            result |= path.element(name);
        }
        return result;
    }
    
    public final boolean attr(final QName name) {
        boolean hit = false;
        for (final PathContext path : this._paths) {
            hit |= path.attr(name);
        }
        return hit;
    }
    
    public final void end() {
        this._stack.remove(this._stack.size() - 1);
        for (final PathContext path : this._paths) {
            path.end();
        }
    }
    
    private final class PathContext
    {
        private XPathStep _curr;
        private final List<XPathStep> _prev;
        
        private PathContext() {
            this._prev = new ArrayList<XPathStep>();
        }
        
        void init(final XPathStep steps) {
            this._curr = steps;
            this._prev.clear();
        }
        
        private QName top(final int i) {
            return XPathExecutionContext.this._stack.get(XPathExecutionContext.this._stack.size() - 1 - i);
        }
        
        private void backtrack() {
            assert this._curr != null;
            if (this._curr._hasBacktrack) {
                this._curr = this._curr._backtrack;
                return;
            }
            assert !this._curr._deep;
            this._curr = this._curr._prev;
        Label_0078:
            while (!this._curr._deep) {
                int t = 0;
                for (XPathStep s = this._curr; !s._deep; s = s._prev) {
                    if (!s.match(this.top(t++))) {
                        this._curr = this._curr._prev;
                        continue Label_0078;
                    }
                }
                break;
            }
        }
        
        int start() {
            assert this._curr != null;
            assert this._curr._prev == null;
            if (this._curr._name != null) {
                return this._curr._flags;
            }
            this._curr = null;
            return 1;
        }
        
        int element(final QName name) {
            this._prev.add(this._curr);
            if (this._curr == null) {
                return 0;
            }
            assert this._curr._name != null;
            if (this._curr._attr || !this._curr.match(name)) {
                do {
                    this.backtrack();
                    if (this._curr == null) {
                        return 0;
                    }
                    if (this._curr.match(name)) {
                        this._curr = this._curr._next;
                        break;
                    }
                } while (!this._curr._deep);
                return this._curr._flags;
            }
            final XPathStep next = this._curr._next;
            this._curr = next;
            if (next._name != null) {
                return this._curr._flags;
            }
            this.backtrack();
            return (this._curr == null) ? 1 : (0x1 | this._curr._flags);
        }
        
        boolean attr(final QName name) {
            return this._curr != null && this._curr._attr && this._curr.match(name);
        }
        
        void end() {
            this._curr = this._prev.remove(this._prev.size() - 1);
        }
    }
}
