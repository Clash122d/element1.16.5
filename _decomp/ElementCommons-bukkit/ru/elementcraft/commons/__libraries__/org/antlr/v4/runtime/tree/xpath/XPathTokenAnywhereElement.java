// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.xpath;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.Trees;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTree;

public class XPathTokenAnywhereElement extends XPathElement
{
    protected int tokenType;
    
    public XPathTokenAnywhereElement(final String tokenName, final int tokenType) {
        super(tokenName);
        this.tokenType = tokenType;
    }
    
    @Override
    public Collection<ParseTree> evaluate(final ParseTree t) {
        return Trees.findAllTokenNodes(t, this.tokenType);
    }
}
