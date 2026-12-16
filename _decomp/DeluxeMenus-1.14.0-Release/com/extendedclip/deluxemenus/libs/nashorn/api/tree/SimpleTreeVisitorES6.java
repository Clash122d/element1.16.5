// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.Iterator;
import java.util.List;

public class SimpleTreeVisitorES6<R, P> extends SimpleTreeVisitorES5_1<R, P>
{
    @Override
    public R visitCompilationUnit(final CompilationUnitTree node, final P r) {
        final ModuleTree mod = node.getModule();
        if (mod != null) {
            mod.accept((TreeVisitor<Object, P>)this, r);
        }
        return super.visitCompilationUnit(node, r);
    }
    
    @Override
    public R visitModule(final ModuleTree node, final P p) {
        node.getImportEntries().forEach(e -> this.visitImportEntry(e, p));
        node.getLocalExportEntries().forEach(e -> this.visitExportEntry(e, p));
        node.getIndirectExportEntries().forEach(e -> this.visitExportEntry(e, p));
        node.getStarExportEntries().forEach(e -> this.visitExportEntry(e, p));
        return null;
    }
    
    @Override
    public R visitExportEntry(final ExportEntryTree node, final P p) {
        return null;
    }
    
    @Override
    public R visitImportEntry(final ImportEntryTree node, final P p) {
        return null;
    }
    
    @Override
    public R visitClassDeclaration(final ClassDeclarationTree node, final P p) {
        node.getName().accept((TreeVisitor<Object, P>)this, p);
        final ExpressionTree heritage = node.getClassHeritage();
        if (heritage != null) {
            heritage.accept((TreeVisitor<Object, P>)this, p);
        }
        final PropertyTree constructor = node.getConstructor();
        if (constructor != null) {
            constructor.accept((TreeVisitor<Object, P>)this, p);
        }
        final List<? extends PropertyTree> elements = node.getClassElements();
        if (elements != null) {
            for (final PropertyTree prop : elements) {
                prop.accept((TreeVisitor<Object, P>)this, p);
            }
        }
        return null;
    }
    
    @Override
    public R visitClassExpression(final ClassExpressionTree node, final P p) {
        node.getName().accept((TreeVisitor<Object, P>)this, p);
        final ExpressionTree heritage = node.getClassHeritage();
        if (heritage != null) {
            heritage.accept((TreeVisitor<Object, P>)this, p);
        }
        final PropertyTree constructor = node.getConstructor();
        if (constructor != null) {
            constructor.accept((TreeVisitor<Object, P>)this, p);
        }
        final List<? extends PropertyTree> elements = node.getClassElements();
        if (elements != null) {
            for (final PropertyTree prop : elements) {
                prop.accept((TreeVisitor<Object, P>)this, p);
            }
        }
        return null;
    }
    
    @Override
    public R visitForOfLoop(final ForOfLoopTree node, final P p) {
        node.getVariable().accept((TreeVisitor<Object, P>)this, p);
        node.getExpression().accept((TreeVisitor<Object, P>)this, p);
        final StatementTree stat = node.getStatement();
        if (stat != null) {
            stat.accept((TreeVisitor<Object, P>)this, p);
        }
        return null;
    }
    
    @Override
    public R visitYield(final YieldTree node, final P p) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, p);
        return null;
    }
    
    @Override
    public R visitSpread(final SpreadTree node, final P p) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, p);
        return null;
    }
    
    @Override
    public R visitTemplateLiteral(final TemplateLiteralTree node, final P p) {
        final List<? extends ExpressionTree> expressions = node.getExpressions();
        for (final ExpressionTree expr : expressions) {
            expr.accept((TreeVisitor<Object, P>)this, p);
        }
        return null;
    }
    
    @Override
    public R visitVariable(final VariableTree node, final P r) {
        final ExpressionTree expr = node.getBinding();
        if (expr != null) {
            expr.accept((TreeVisitor<Object, P>)this, r);
        }
        super.visitVariable(node, r);
        return null;
    }
}
