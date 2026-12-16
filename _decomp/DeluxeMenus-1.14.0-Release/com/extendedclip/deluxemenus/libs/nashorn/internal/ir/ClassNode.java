// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;
import java.util.Collections;
import java.util.List;

public class ClassNode extends Expression
{
    private static final long serialVersionUID = 1L;
    private final IdentNode ident;
    private final Expression classHeritage;
    private final PropertyNode constructor;
    private final List<PropertyNode> classElements;
    private final int line;
    private final boolean isStatement;
    
    public ClassNode(final int line, final long token, final int finish, final IdentNode ident, final Expression classHeritage, final PropertyNode constructor, final List<PropertyNode> classElements, final boolean isStatement) {
        super(token, finish);
        this.line = line;
        this.ident = ident;
        this.classHeritage = classHeritage;
        this.constructor = constructor;
        this.classElements = classElements;
        this.isStatement = isStatement;
    }
    
    public IdentNode getIdent() {
        return this.ident;
    }
    
    public Expression getClassHeritage() {
        return this.classHeritage;
    }
    
    public PropertyNode getConstructor() {
        return this.constructor;
    }
    
    public List<PropertyNode> getClassElements() {
        return Collections.unmodifiableList((List<? extends PropertyNode>)this.classElements);
    }
    
    public boolean isStatement() {
        return this.isStatement;
    }
    
    public int getLineNumber() {
        return this.line;
    }
    
    @Override
    public Type getType() {
        return Type.OBJECT;
    }
    
    @Override
    public Node accept(final NodeVisitor<? extends LexicalContext> visitor) {
        if (visitor.enterClassNode(this)) {
            return visitor.leaveClassNode(this);
        }
        return this;
    }
    
    @Override
    public void toString(final StringBuilder sb, final boolean printType) {
        sb.append("class");
        if (this.ident != null) {
            sb.append(' ');
            this.ident.toString(sb, printType);
        }
        if (this.classHeritage != null) {
            sb.append(" extends");
            this.classHeritage.toString(sb, printType);
        }
        sb.append(" {");
        if (this.constructor != null) {
            this.constructor.toString(sb, printType);
        }
        for (final PropertyNode classElement : this.classElements) {
            sb.append(" ");
            classElement.toString(sb, printType);
        }
        sb.append("}");
    }
}
