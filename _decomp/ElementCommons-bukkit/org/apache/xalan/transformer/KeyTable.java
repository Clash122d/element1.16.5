// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.transformer;

import org.apache.xml.dtm.DTM;
import org.apache.xpath.objects.XObject;
import org.apache.xml.utils.WrappedRuntimeException;
import org.apache.xalan.templates.KeyDeclaration;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.utils.XMLString;
import javax.xml.transform.TransformerException;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xpath.XPathContext;
import org.apache.xml.utils.QName;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xpath.objects.XNodeSet;
import java.util.Hashtable;
import java.util.Vector;

public class KeyTable
{
    private int m_docKey;
    private Vector m_keyDeclarations;
    private Hashtable m_refsTable;
    private XNodeSet m_keyNodes;
    
    public int getDocKey() {
        return this.m_docKey;
    }
    
    KeyIterator getKeyIterator() {
        return (KeyIterator)this.m_keyNodes.getContainedIter();
    }
    
    public KeyTable(final int doc, final PrefixResolver nscontext, final QName name, final Vector keyDeclarations, final XPathContext xctxt) throws TransformerException {
        this.m_refsTable = null;
        this.m_docKey = doc;
        this.m_keyDeclarations = keyDeclarations;
        final KeyIterator ki = new KeyIterator(name, keyDeclarations);
        (this.m_keyNodes = new XNodeSet(ki)).allowDetachToRelease(false);
        this.m_keyNodes.setRoot(doc, xctxt);
    }
    
    public XNodeSet getNodeSetDTMByKey(final QName name, final XMLString ref) {
        XNodeSet refNodes = this.getRefsTable().get(ref);
        try {
            if (refNodes != null) {
                refNodes = (XNodeSet)refNodes.cloneWithReset();
            }
        }
        catch (final CloneNotSupportedException e) {
            refNodes = null;
        }
        if (refNodes == null) {
            final KeyIterator ki = (KeyIterator)this.m_keyNodes.getContainedIter();
            final XPathContext xctxt = ki.getXPathContext();
            refNodes = new XNodeSet(xctxt.getDTMManager()) {
                public void setRoot(final int nodeHandle, final Object environment) {
                }
            };
            refNodes.reset();
        }
        return refNodes;
    }
    
    public QName getKeyTableName() {
        return this.getKeyIterator().getName();
    }
    
    private Vector getKeyDeclarations() {
        final int nDeclarations = this.m_keyDeclarations.size();
        final Vector keyDecls = new Vector(nDeclarations);
        for (int i = 0; i < nDeclarations; ++i) {
            final KeyDeclaration kd = this.m_keyDeclarations.elementAt(i);
            if (kd.getName().equals(this.getKeyTableName())) {
                keyDecls.add(kd);
            }
        }
        return keyDecls;
    }
    
    private Hashtable getRefsTable() {
        if (this.m_refsTable == null) {
            this.m_refsTable = new Hashtable(89);
            final KeyIterator ki = (KeyIterator)this.m_keyNodes.getContainedIter();
            final XPathContext xctxt = ki.getXPathContext();
            final Vector keyDecls = this.getKeyDeclarations();
            final int nKeyDecls = keyDecls.size();
            this.m_keyNodes.reset();
            int currentNode;
            while (-1 != (currentNode = this.m_keyNodes.nextNode())) {
                try {
                    for (int keyDeclIdx = 0; keyDeclIdx < nKeyDecls; ++keyDeclIdx) {
                        final KeyDeclaration keyDeclaration = keyDecls.elementAt(keyDeclIdx);
                        final XObject xuse = keyDeclaration.getUse().execute(xctxt, currentNode, ki.getPrefixResolver());
                        if (xuse.getType() != 4) {
                            final XMLString exprResult = xuse.xstr();
                            this.addValueInRefsTable(xctxt, exprResult, currentNode);
                        }
                        else {
                            final DTMIterator i = ((XNodeSet)xuse).iterRaw();
                            int currentNodeInUseClause;
                            while (-1 != (currentNodeInUseClause = i.nextNode())) {
                                final DTM dtm = xctxt.getDTM(currentNodeInUseClause);
                                final XMLString exprResult2 = dtm.getStringValue(currentNodeInUseClause);
                                this.addValueInRefsTable(xctxt, exprResult2, currentNode);
                            }
                        }
                    }
                    continue;
                }
                catch (final TransformerException te) {
                    throw new WrappedRuntimeException(te);
                }
                break;
            }
        }
        return this.m_refsTable;
    }
    
    private void addValueInRefsTable(final XPathContext xctxt, final XMLString ref, final int node) {
        XNodeSet nodes = this.m_refsTable.get(ref);
        if (nodes == null) {
            nodes = new XNodeSet(node, xctxt.getDTMManager());
            nodes.nextNode();
            this.m_refsTable.put(ref, nodes);
        }
        else if (nodes.getCurrentNode() != node) {
            nodes.mutableNodeset().addNode(node);
            nodes.nextNode();
        }
    }
}
