// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.transformer;

import org.apache.xml.dtm.DTM;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;
import org.apache.xalan.res.XSLMessages;
import javax.xml.transform.TransformerException;
import org.apache.xml.utils.WrappedRuntimeException;
import org.apache.xalan.templates.KeyDeclaration;
import org.apache.xpath.objects.XNodeSet;
import org.apache.xml.dtm.DTMAxisTraverser;
import java.util.Vector;
import org.apache.xml.utils.QName;
import org.apache.xml.utils.XMLString;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xpath.axes.ChildTestIterator;

public class KeyRefIterator extends ChildTestIterator
{
    static final long serialVersionUID = 3837456451659435102L;
    DTMIterator m_keysNodes;
    protected XMLString m_ref;
    protected QName m_name;
    protected Vector m_keyDeclarations;
    
    public KeyRefIterator(final QName name, final XMLString ref, final Vector keyDecls, final DTMIterator ki) {
        super((DTMAxisTraverser)null);
        this.m_name = name;
        this.m_ref = ref;
        this.m_keyDeclarations = keyDecls;
        this.m_keysNodes = ki;
        this.setWhatToShow(-1);
    }
    
    protected int getNextNode() {
        int next;
        while (-1 != (next = this.m_keysNodes.nextNode()) && 1 != this.filterNode(next)) {}
        return this.m_lastFetched = next;
    }
    
    public short filterNode(final int testNode) {
        boolean foundKey = false;
        final Vector keys = this.m_keyDeclarations;
        final QName name = this.m_name;
        final KeyIterator ki = (KeyIterator)((XNodeSet)this.m_keysNodes).getContainedIter();
        final XPathContext xctxt = ki.getXPathContext();
        if (null == xctxt) {
            this.assertion(false, "xctxt can not be null here!");
        }
        try {
            final XMLString lookupKey = this.m_ref;
            for (int nDeclarations = keys.size(), i = 0; i < nDeclarations; ++i) {
                final KeyDeclaration kd = keys.elementAt(i);
                if (kd.getName().equals(name)) {
                    foundKey = true;
                    final XObject xuse = kd.getUse().execute(xctxt, testNode, ki.getPrefixResolver());
                    if (xuse.getType() != 4) {
                        final XMLString exprResult = xuse.xstr();
                        if (lookupKey.equals(exprResult)) {
                            return 1;
                        }
                    }
                    else {
                        final DTMIterator nl = ((XNodeSet)xuse).iterRaw();
                        int useNode;
                        while (-1 != (useNode = nl.nextNode())) {
                            final DTM dtm = this.getDTM(useNode);
                            final XMLString exprResult2 = dtm.getStringValue(useNode);
                            if (null != exprResult2 && lookupKey.equals(exprResult2)) {
                                return 1;
                            }
                        }
                    }
                }
            }
        }
        catch (final TransformerException te) {
            throw new WrappedRuntimeException(te);
        }
        if (!foundKey) {
            throw new RuntimeException(XSLMessages.createMessage("ER_NO_XSLKEY_DECLARATION", new Object[] { name.getLocalName() }));
        }
        return 2;
    }
}
