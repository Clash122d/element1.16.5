// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.Node;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.Iterator;
import java.util.SortedSet;

public class AstRoot extends ScriptNode
{
    private SortedSet<Comment> comments;
    
    public AstRoot() {
        this.type = 137;
    }
    
    public AstRoot(final int pos) {
        super(pos);
        this.type = 137;
    }
    
    public SortedSet<Comment> getComments() {
        return this.comments;
    }
    
    public void setComments(final SortedSet<Comment> comments) {
        if (comments == null) {
            this.comments = null;
        }
        else {
            if (this.comments != null) {
                this.comments.clear();
            }
            for (final Comment c : comments) {
                this.addComment(c);
            }
        }
    }
    
    public void addComment(final Comment comment) {
        this.assertNotNull(comment);
        if (this.comments == null) {
            this.comments = new TreeSet<Comment>(new PositionComparator());
        }
        this.comments.add(comment);
        comment.setParent(this);
    }
    
    public void visitComments(final NodeVisitor visitor) {
        if (this.comments != null) {
            for (final Comment c : this.comments) {
                visitor.visit(c);
            }
        }
    }
    
    public void visitAll(final NodeVisitor visitor) {
        this.visit(visitor);
        this.visitComments(visitor);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        for (final Node node : this) {
            sb.append(((AstNode)node).toSource(depth));
        }
        return sb.toString();
    }
    
    @Override
    public String debugPrint() {
        final DebugPrintVisitor dpv = new DebugPrintVisitor(new StringBuilder(1000));
        this.visitAll(dpv);
        return dpv.toString();
    }
    
    public void checkParentLinks() {
        this.visit(new NodeVisitor() {
            @Override
            public boolean visit(final AstNode node) {
                final int type = node.getType();
                if (type == 137) {
                    return true;
                }
                if (node.getParent() == null) {
                    throw new IllegalStateException("No parent for node: " + node + "\n" + node.toSource(0));
                }
                return true;
            }
        });
    }
}
