// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ClassNode;
import java.util.List;

final class ClassExpressionTreeImpl extends ExpressionTreeImpl implements ClassExpressionTree
{
    private final IdentifierTree name;
    private final ExpressionTree classHeritage;
    private final PropertyTree constructor;
    private final List<? extends PropertyTree> classElements;
    
    ClassExpressionTreeImpl(final ClassNode cn, final IdentifierTree name, final ExpressionTree classHeritage, final PropertyTree constructor, final List<? extends PropertyTree> classElements) {
        super(cn);
        this.name = name;
        this.classHeritage = classHeritage;
        this.constructor = constructor;
        this.classElements = classElements;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.CLASS_EXPRESSION;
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
        return visitor.visitClassExpression(this, data);
    }
}
