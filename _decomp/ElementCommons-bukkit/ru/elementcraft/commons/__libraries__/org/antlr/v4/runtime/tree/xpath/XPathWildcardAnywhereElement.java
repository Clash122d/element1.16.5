// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.xpath;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.Trees;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTree;

public class XPathWildcardAnywhereElement extends XPathElement
{
    public XPathWildcardAnywhereElement() {
        super("*");
    }
    
    @Override
    public Collection<ParseTree> evaluate(final ParseTree t) {
        if (this.invert) {
            return new ArrayList<ParseTree>();
        }
        return Trees.getDescendants(t);
    }
}
