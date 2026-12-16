// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ForInLoop extends Loop
{
    protected AstNode iterator;
    protected AstNode iteratedObject;
    protected int inPosition;
    protected int eachPosition;
    protected boolean isForEach;
    protected boolean isForOf;
    
    public ForInLoop() {
        this.inPosition = -1;
        this.eachPosition = -1;
        this.type = 120;
    }
    
    public ForInLoop(final int pos) {
        super(pos);
        this.inPosition = -1;
        this.eachPosition = -1;
        this.type = 120;
    }
    
    public ForInLoop(final int pos, final int len) {
        super(pos, len);
        this.inPosition = -1;
        this.eachPosition = -1;
        this.type = 120;
    }
    
    public AstNode getIterator() {
        return this.iterator;
    }
    
    public void setIterator(final AstNode iterator) {
        this.assertNotNull(iterator);
        (this.iterator = iterator).setParent(this);
    }
    
    public AstNode getIteratedObject() {
        return this.iteratedObject;
    }
    
    public void setIteratedObject(final AstNode object) {
        this.assertNotNull(object);
        (this.iteratedObject = object).setParent(this);
    }
    
    public boolean isForEach() {
        return this.isForEach;
    }
    
    public void setIsForEach(final boolean isForEach) {
        this.isForEach = isForEach;
    }
    
    public boolean isForOf() {
        return this.isForOf;
    }
    
    public void setIsForOf(final boolean isForOf) {
        this.isForOf = isForOf;
    }
    
    public int getInPosition() {
        return this.inPosition;
    }
    
    public void setInPosition(final int inPosition) {
        this.inPosition = inPosition;
    }
    
    public int getEachPosition() {
        return this.eachPosition;
    }
    
    public void setEachPosition(final int eachPosition) {
        this.eachPosition = eachPosition;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("for ");
        if (this.isForEach()) {
            sb.append("each ");
        }
        sb.append("(");
        sb.append(this.iterator.toSource(0));
        if (this.isForOf) {
            sb.append(" of ");
        }
        else {
            sb.append(" in ");
        }
        sb.append(this.iteratedObject.toSource(0));
        sb.append(") ");
        if (this.body.getType() == 130) {
            sb.append(this.body.toSource(depth).trim()).append("\n");
        }
        else {
            sb.append("\n").append(this.body.toSource(depth + 1));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.iterator.visit(v);
            this.iteratedObject.visit(v);
            this.body.visit(v);
        }
    }
}
