// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.axes;

import org.apache.xpath.XPathContext;
import org.apache.xml.utils.PrefixResolver;
import javax.xml.transform.TransformerException;
import org.apache.xpath.compiler.Compiler;

public class SelfIteratorNoPredicate extends LocPathIterator
{
    static final long serialVersionUID = -4226887905279814201L;
    
    SelfIteratorNoPredicate(final Compiler compiler, final int opPos, final int analysis) throws TransformerException {
        super(compiler, opPos, analysis, false);
    }
    
    public SelfIteratorNoPredicate() throws TransformerException {
        super((PrefixResolver)null);
    }
    
    public int nextNode() {
        if (this.m_foundLast) {
            return -1;
        }
        final int next = this.m_lastFetched = ((-1 == this.m_lastFetched) ? this.m_context : -1);
        if (-1 != next) {
            ++this.m_pos;
            return next;
        }
        this.m_foundLast = true;
        return -1;
    }
    
    public int asNode(final XPathContext xctxt) throws TransformerException {
        return xctxt.getCurrentNode();
    }
    
    public int getLastPos(final XPathContext xctxt) {
        return 1;
    }
}
