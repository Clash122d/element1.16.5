// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import java.util.Vector;
import org.apache.xpath.NodeSetDTM;
import org.w3c.dom.Document;
import org.apache.xml.dtm.DTM;
import org.apache.xpath.objects.XNodeSet;
import javax.xml.transform.TransformerException;
import org.apache.xml.security.utils.I18n;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Node;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;
import org.apache.xpath.functions.Function;

public class FuncHere extends Function
{
    private static final long serialVersionUID = 1L;
    
    @Override
    public XObject execute(final XPathContext xctxt) throws TransformerException {
        final Node xpathOwnerNode = (Node)xctxt.getOwnerObject();
        if (xpathOwnerNode == null) {
            return null;
        }
        final int xpathOwnerNodeDTM = xctxt.getDTMHandleFromNode(xpathOwnerNode);
        final int currentNode = xctxt.getCurrentNode();
        final DTM dtm = xctxt.getDTM(currentNode);
        final int docContext = dtm.getDocument();
        if (-1 == docContext) {
            this.error(xctxt, "ER_CONTEXT_HAS_NO_OWNERDOC", null);
        }
        final Document currentDoc = XMLUtils.getOwnerDocument(dtm.getNode(currentNode));
        final Document xpathOwnerDoc = XMLUtils.getOwnerDocument(xpathOwnerNode);
        if (currentDoc != xpathOwnerDoc) {
            throw new TransformerException(I18n.translate("xpath.funcHere.documentsDiffer"));
        }
        final XNodeSet nodes = new XNodeSet(xctxt.getDTMManager());
        final NodeSetDTM nodeSet = nodes.mutableNodeset();
        int hereNode = -1;
        switch (dtm.getNodeType(xpathOwnerNodeDTM)) {
            case 2:
            case 7: {
                hereNode = xpathOwnerNodeDTM;
                nodeSet.addNode(hereNode);
                break;
            }
            case 3: {
                hereNode = dtm.getParent(xpathOwnerNodeDTM);
                nodeSet.addNode(hereNode);
                break;
            }
        }
        nodeSet.detach();
        return nodes;
    }
    
    @Override
    public void fixupVariables(final Vector vars, final int globalsSize) {
    }
}
