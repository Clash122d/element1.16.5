// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.VarNode;
import java.util.List;

final class ClassDeclarationTreeImpl extends StatementTreeImpl implements ClassDeclarationTree
{
    private final IdentifierTree name;
    private final ExpressionTree classHeritage;
    private final PropertyTree constructor;
    private final List<? extends PropertyTree> classElements;
    
    ClassDeclarationTreeImpl(final VarNode node, final IdentifierTree name, final ExpressionTree classHeritage, final PropertyTree constructor, final List<? extends PropertyTree> classElements) {
        super(node);
        this.name = name;
        this.classHeritage = classHeritage;
        this.constructor = constructor;
        this.classElements = classElements;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.CLASS;
    }
    
    @Override
    public IdentifierTree getName() {
        return this.name;
    }
    
    @Override
    public ExpressionTree getClassHeritage() {
        return this.classHeritage;
    }
    
    @Override
    public PropertyTree getConstructor() {
        return this.constructor;
    }
    
    @Override
    public List<? extends PropertyTree> getClassElements() {
        return this.classElements;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitClassDeclaration(this, data);
    }
}
