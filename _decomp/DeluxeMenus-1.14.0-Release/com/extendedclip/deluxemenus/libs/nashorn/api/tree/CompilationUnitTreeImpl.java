// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;

final class CompilationUnitTreeImpl extends TreeImpl implements CompilationUnitTree
{
    private final FunctionNode funcNode;
    private final List<? extends Tree> elements;
    private final ModuleTree module;
    
    CompilationUnitTreeImpl(final FunctionNode node, final List<? extends Tree> elements, final ModuleTree module) {
        super(node);
        this.funcNode = node;
        assert this.funcNode.getKind() == FunctionNode.Kind.MODULE : "script or module function expected";
        this.elements = elements;
        this.module = module;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.COMPILATION_UNIT;
    }
    
    @Override
    public List<? extends Tree> getSourceElements() {
        return this.elements;
    }
    
    @Override
    public String getSourceName() {
        return this.funcNode.getSourceName();
    }
    
    @Override
    public boolean isStrict() {
        return this.funcNode.isStrict();
    }
    
    @Override
    public LineMap getLineMap() {
        return new LineMapImpl(this.funcNode.getSource());
    }
    
    @Override
    public ModuleTree getModule() {
        return this.module;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitCompilationUnit(this, data);
    }
}
