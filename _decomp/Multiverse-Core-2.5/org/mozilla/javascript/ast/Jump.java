// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.Node;

public class Jump extends AstNode
{
    public Node target;
    private Node target2;
    private Jump jumpNode;
    
    public Jump() {
        this.type = -1;
    }
    
    public Jump(final int nodeType) {
        this.type = nodeType;
    }
    
    public Jump(final int type, final int lineno) {
        this(type);
        this.setLineno(lineno);
    }
    
    public Jump(final int type, final Node child) {
        this(type);
        this.addChildToBack(child);
    }
    
    public Jump(final int type, final Node child, final int lineno) {
        this(type, child);
        this.setLineno(lineno);
    }
    
    public Jump getJumpStatement() {
        if (this.type != 121 && this.type != 122) {
            codeBug();
        }
        return this.jumpNode;
    }
    
    public void setJumpStatement(final Jump jumpStatement) {
        if (this.type != 121 && this.type != 122) {
            codeBug();
        }
        if (jumpStatement == null) {
            codeBug();
        }
        if (this.jumpNode != null) {
            codeBug();
        }
        this.jumpNode = jumpStatement;
    }
    
    public Node getDefault() {
        if (this.type != 115) {
            codeBug();
        }
        return this.target2;
    }
    
    public void setDefault(final Node defaultTarget) {
        if (this.type != 115) {
            codeBug();
        }
        if (defaultTarget.getType() != 132) {
            codeBug();
        }
        if (this.target2 != null) {
            codeBug();
        }
        this.target2 = defaultTarget;
    }
    
    public Node getFinally() {
        if (this.type != 82) {
            codeBug();
        }
        return this.target2;
    }
    
    public void setFinally(final Node finallyTarget) {
        if (this.type != 82) {
            codeBug();
        }
        if (finallyTarget.getType() != 132) {
            codeBug();
        }
        if (this.target2 != null) {
            codeBug();
        }
        this.target2 = finallyTarget;
    }
    
    public Jump getLoop() {
        if (this.type != 131) {
            codeBug();
        }
        return this.jumpNode;
    }
    
    public void setLoop(final Jump loop) {
        if (this.type != 131) {
            codeBug();
        }
        if (loop == null) {
            codeBug();
        }
        if (this.jumpNode != null) {
            codeBug();
        }
        this.jumpNode = loop;
    }
    
    public Node getContinue() {
        if (this.type != 133) {
            codeBug();
        }
        return this.target2;
    }
    
    public void setContinue(final Node continueTarget) {
        if (this.type != 133) {
            codeBug();
        }
        if (continueTarget.getType() != 132) {
            codeBug();
        }
        if (this.target2 != null) {
            codeBug();
        }
        this.target2 = continueTarget;
    }
    
    @Override
    public void visit(final NodeVisitor visitor) {
        throw new UnsupportedOperationException(this.toString());
    }
    
    @Override
    public String toSource(final int depth) {
        throw new UnsupportedOperationException(this.toString());
    }
}
