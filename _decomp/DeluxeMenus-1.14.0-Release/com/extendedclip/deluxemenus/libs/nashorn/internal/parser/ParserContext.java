// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

import java.util.NoSuchElementException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import java.util.Iterator;

class ParserContext
{
    private ParserContextNode[] stack;
    private int sp;
    private static final int INITIAL_DEPTH = 16;
    
    public ParserContext() {
        this.sp = 0;
        this.stack = new ParserContextNode[16];
    }
    
    public <T extends ParserContextNode> T push(final T node) {
        assert !this.contains(node);
        if (this.sp == this.stack.length) {
            final ParserContextNode[] newStack = new ParserContextNode[this.sp * 2];
            System.arraycopy(this.stack, 0, newStack, 0, this.sp);
            this.stack = newStack;
        }
        this.stack[this.sp] = node;
        ++this.sp;
        return node;
    }
    
    public ParserContextNode peek() {
        return this.stack[this.sp - 1];
    }
    
    public <T extends ParserContextNode> T pop(final T node) {
        --this.sp;
        final T popped = (T)this.stack[this.sp];
        this.stack[this.sp] = null;
        assert node == popped;
        return popped;
    }
    
    public boolean contains(final ParserContextNode node) {
        for (int i = 0; i < this.sp; ++i) {
            if (this.stack[i] == node) {
                return true;
            }
        }
        return false;
    }
    
    private ParserContextBreakableNode getBreakable() {
        final NodeIterator<ParserContextBreakableNode> iter = new NodeIterator<ParserContextBreakableNode>(ParserContextBreakableNode.class, this.getCurrentFunction());
        while (iter.hasNext()) {
            final ParserContextBreakableNode next = iter.next();
            if (next.isBreakableWithoutLabel()) {
                return next;
            }
        }
        return null;
    }
    
    public ParserContextBreakableNode getBreakable(final String labelName) {
        if (labelName == null) {
            return this.getBreakable();
        }
        final ParserContextLabelNode foundLabel = this.findLabel(labelName);
        if (foundLabel != null) {
            ParserContextBreakableNode breakable = null;
            final NodeIterator<ParserContextBreakableNode> iter = new NodeIterator<ParserContextBreakableNode>(ParserContextBreakableNode.class, foundLabel);
            while (iter.hasNext()) {
                breakable = iter.next();
            }
            return breakable;
        }
        return null;
    }
    
    public ParserContextLoopNode getCurrentLoop() {
        final Iterator<ParserContextLoopNode> iter = new NodeIterator<ParserContextLoopNode>(ParserContextLoopNode.class, this.getCurrentFunction());
        return iter.hasNext() ? iter.next() : null;
    }
    
    private ParserContextLoopNode getContinueTo() {
        return this.getCurrentLoop();
    }
    
    public ParserContextLoopNode getContinueTo(final String labelName) {
        if (labelName == null) {
            return this.getContinueTo();
        }
        final ParserContextLabelNode foundLabel = this.findLabel(labelName);
        if (foundLabel != null) {
            ParserContextLoopNode loop = null;
            final NodeIterator<ParserContextLoopNode> iter = new NodeIterator<ParserContextLoopNode>(ParserContextLoopNode.class, foundLabel);
            while (iter.hasNext()) {
                loop = iter.next();
            }
            return loop;
        }
        return null;
    }
    
    public ParserContextBlockNode getFunctionBody(final ParserContextFunctionNode functionNode) {
        for (int i = this.sp - 1; i >= 0; --i) {
            if (this.stack[i] == functionNode) {
                return (ParserContextBlockNode)this.stack[i + 1];
            }
        }
        throw new AssertionError(functionNode.getName() + " not on context stack");
    }
    
    public ParserContextLabelNode findLabel(final String name) {
        final Iterator<ParserContextLabelNode> iter = new NodeIterator<ParserContextLabelNode>(ParserContextLabelNode.class, this.getCurrentFunction());
        while (iter.hasNext()) {
            final ParserContextLabelNode next = iter.next();
            if (next.getLabelName().equals(name)) {
                return next;
            }
        }
        return null;
    }
    
    public void prependStatementToCurrentNode(final Statement statement) {
        assert statement != null;
        this.stack[this.sp - 1].prependStatement(statement);
    }
    
    public void appendStatementToCurrentNode(final Statement statement) {
        assert statement != null;
        this.stack[this.sp - 1].appendStatement(statement);
    }
    
    public ParserContextFunctionNode getCurrentFunction() {
        for (int i = this.sp - 1; i >= 0; --i) {
            if (this.stack[i] instanceof ParserContextFunctionNode) {
                return (ParserContextFunctionNode)this.stack[i];
            }
        }
        return null;
    }
    
    public Iterator<ParserContextBlockNode> getBlocks() {
        return new NodeIterator<ParserContextBlockNode>(ParserContextBlockNode.class);
    }
    
    public ParserContextBlockNode getCurrentBlock() {
        return this.getBlocks().next();
    }
    
    public Statement getLastStatement() {
        if (this.sp == 0) {
            return null;
        }
        final ParserContextNode top = this.stack[this.sp - 1];
        final int s = top.getStatements().size();
        return (s == 0) ? null : top.getStatements().get(s - 1);
    }
    
    public Iterator<ParserContextFunctionNode> getFunctions() {
        return new NodeIterator<ParserContextFunctionNode>(ParserContextFunctionNode.class);
    }
    
    public ParserContextModuleNode getCurrentModule() {
        final Iterator<ParserContextModuleNode> iter = new NodeIterator<ParserContextModuleNode>(ParserContextModuleNode.class, this.getCurrentFunction());
        return iter.hasNext() ? iter.next() : null;
    }
    
    private class NodeIterator<T extends ParserContextNode> implements Iterator<T>
    {
        private int index;
        private T next;
        private final Class<T> clazz;
        private final ParserContextNode until;
        
        NodeIterator(final ParserContext this$0, final Class<T> clazz) {
            this(this$0, clazz, null);
        }
        
        NodeIterator(final Class<T> clazz, final ParserContextNode until) {
            this.index = ParserContext.this.sp - 1;
            this.clazz = clazz;
            this.until = until;
            this.next = this.findNext();
        }
        
        @Override
        public boolean hasNext() {
            return this.next != null;
        }
        
        @Override
        public T next() {
            if (this.next == null) {
                throw new NoSuchElementException();
            }
            final T lnext = this.next;
            this.next = this.findNext();
            return lnext;
        }
        
        private T findNext() {
            for (int i = this.index; i >= 0; --i) {
                final Object node = ParserContext.this.stack[i];
                if (node == this.until) {
                    return null;
                }
                if (this.clazz.isAssignableFrom(node.getClass())) {
                    this.index = i - 1;
                    return (T)node;
                }
            }
            return null;
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
