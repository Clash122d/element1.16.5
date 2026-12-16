// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;

abstract class ExpressionTreeImpl extends TreeImpl implements ExpressionTree
{
    ExpressionTreeImpl(final Expression expr) {
        super(expr);
    }
}
