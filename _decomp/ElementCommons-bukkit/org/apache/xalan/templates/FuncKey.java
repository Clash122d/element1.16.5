// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import org.apache.xml.utils.XMLString;
import org.apache.xalan.transformer.KeyManager;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.DTMIterator;
import java.util.Hashtable;
import org.apache.xpath.ExpressionNode;
import org.apache.xpath.axes.UnionPathIterator;
import org.apache.xpath.objects.XNodeSet;
import org.apache.xml.utils.QName;
import org.apache.xalan.transformer.TransformerImpl;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;
import org.apache.xpath.functions.Function2Args;

public class FuncKey extends Function2Args
{
    static final long serialVersionUID = 9089293100115347340L;
    private static Boolean ISTRUE;
    
    public XObject execute(final XPathContext xctxt) throws TransformerException {
        final TransformerImpl transformer = (TransformerImpl)xctxt.getOwnerObject();
        XNodeSet nodes = null;
        final int context = xctxt.getCurrentNode();
        DTM dtm = xctxt.getDTM(context);
        final int docContext = dtm.getDocumentRoot(context);
        if (-1 == docContext) {}
        final String xkeyname = this.getArg0().execute(xctxt).str();
        final QName keyname = new QName(xkeyname, xctxt.getNamespaceContext());
        final XObject arg = this.getArg1().execute(xctxt);
        boolean argIsNodeSetDTM = 4 == arg.getType();
        final KeyManager kmgr = transformer.getKeyManager();
        if (argIsNodeSetDTM) {
            final XNodeSet ns = (XNodeSet)arg;
            ns.setShouldCacheNodes(true);
            final int len = ns.getLength();
            if (len <= 1) {
                argIsNodeSetDTM = false;
            }
        }
        if (argIsNodeSetDTM) {
            Hashtable usedrefs = null;
            final DTMIterator ni = arg.iter();
            final UnionPathIterator upi = new UnionPathIterator();
            upi.exprSetParent(this);
            int pos;
            while (-1 != (pos = ni.nextNode())) {
                dtm = xctxt.getDTM(pos);
                final XMLString ref = dtm.getStringValue(pos);
                if (null == ref) {
                    continue;
                }
                if (null == usedrefs) {
                    usedrefs = new Hashtable();
                }
                if (usedrefs.get(ref) != null) {
                    continue;
                }
                usedrefs.put(ref, FuncKey.ISTRUE);
                final XNodeSet nl = kmgr.getNodeSetDTMByKey(xctxt, docContext, keyname, ref, xctxt.getNamespaceContext());
                nl.setRoot(xctxt.getCurrentNode(), xctxt);
                upi.addIterator(nl);
            }
            final int current = xctxt.getCurrentNode();
            upi.setRoot(current, xctxt);
            nodes = new XNodeSet(upi);
        }
        else {
            final XMLString ref2 = arg.xstr();
            nodes = kmgr.getNodeSetDTMByKey(xctxt, docContext, keyname, ref2, xctxt.getNamespaceContext());
            nodes.setRoot(xctxt.getCurrentNode(), xctxt);
        }
        return nodes;
    }
    
    static {
        FuncKey.ISTRUE = new Boolean(true);
    }
}
