// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.extensions;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import org.apache.xml.serializer.SerializationHandler;
import org.xml.sax.SAXException;
import javax.xml.transform.TransformerException;
import org.apache.xalan.serialize.SerializerUtils;
import org.apache.xalan.transformer.ClonerToResultTree;
import org.apache.xpath.NodeSetDTM;
import org.w3c.dom.traversal.NodeIterator;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xpath.axes.OneStepIterator;
import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xpath.objects.XNodeSet;
import org.apache.xpath.axes.DescendantIterator;
import org.apache.xpath.objects.XRTreeFrag;
import org.w3c.dom.DocumentFragment;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XBoolean;
import org.apache.xpath.objects.XString;
import org.apache.xpath.objects.XObject;
import org.w3c.dom.Node;
import org.apache.xpath.XPathContext;
import org.apache.xml.utils.QName;
import org.apache.xml.dtm.DTM;
import org.apache.xalan.templates.Stylesheet;
import org.apache.xalan.transformer.TransformerImpl;

public class XSLProcessorContext
{
    private TransformerImpl transformer;
    private Stylesheet stylesheetTree;
    private DTM sourceTree;
    private int sourceNode;
    private QName mode;
    
    public XSLProcessorContext(final TransformerImpl transformer, final Stylesheet stylesheetTree) {
        this.transformer = transformer;
        this.stylesheetTree = stylesheetTree;
        final XPathContext xctxt = transformer.getXPathContext();
        this.mode = transformer.getMode();
        this.sourceNode = xctxt.getCurrentNode();
        this.sourceTree = xctxt.getDTM(this.sourceNode);
    }
    
    public TransformerImpl getTransformer() {
        return this.transformer;
    }
    
    public Stylesheet getStylesheet() {
        return this.stylesheetTree;
    }
    
    public Node getSourceTree() {
        return this.sourceTree.getNode(this.sourceTree.getDocumentRoot(this.sourceNode));
    }
    
    public Node getContextNode() {
        return this.sourceTree.getNode(this.sourceNode);
    }
    
    public QName getMode() {
        return this.mode;
    }
    
    public void outputToResultTree(final Stylesheet stylesheetTree, final Object obj) throws TransformerException, MalformedURLException, FileNotFoundException, IOException {
        try {
            final SerializationHandler rtreeHandler = this.transformer.getResultTreeHandler();
            final XPathContext xctxt = this.transformer.getXPathContext();
            XObject value;
            if (obj instanceof XObject) {
                value = (XObject)obj;
            }
            else if (obj instanceof String) {
                value = new XString((String)obj);
            }
            else if (obj instanceof Boolean) {
                value = new XBoolean((boolean)obj);
            }
            else if (obj instanceof Double) {
                value = new XNumber((double)obj);
            }
            else if (obj instanceof DocumentFragment) {
                final int handle = xctxt.getDTMHandleFromNode((Node)obj);
                value = new XRTreeFrag(handle, xctxt);
            }
            else if (obj instanceof DTM) {
                final DTM dtm = (DTM)obj;
                final DTMIterator iterator = new DescendantIterator();
                iterator.setRoot(dtm.getDocument(), xctxt);
                value = new XNodeSet(iterator);
            }
            else if (obj instanceof DTMAxisIterator) {
                final DTMAxisIterator iter = (DTMAxisIterator)obj;
                final DTMIterator iterator = new OneStepIterator(iter, -1);
                value = new XNodeSet(iterator);
            }
            else if (obj instanceof DTMIterator) {
                value = new XNodeSet((DTMIterator)obj);
            }
            else if (obj instanceof NodeIterator) {
                value = new XNodeSet(new NodeSetDTM((NodeIterator)obj, xctxt));
            }
            else if (obj instanceof Node) {
                value = new XNodeSet(xctxt.getDTMHandleFromNode((Node)obj), xctxt.getDTMManager());
            }
            else {
                value = new XString(obj.toString());
            }
            final int type = value.getType();
            switch (type) {
                case 1:
                case 2:
                case 3: {
                    final String s = value.str();
                    rtreeHandler.characters(s.toCharArray(), 0, s.length());
                    break;
                }
                case 4: {
                    final DTMIterator nl = value.iter();
                    int pos;
                    while (-1 != (pos = nl.nextNode())) {
                        final DTM dtm2 = nl.getDTM(pos);
                        final int top = pos;
                        while (-1 != pos) {
                            rtreeHandler.flushPending();
                            ClonerToResultTree.cloneToResultTree(pos, dtm2.getNodeType(pos), dtm2, rtreeHandler, true);
                            int nextNode = dtm2.getFirstChild(pos);
                            while (-1 == nextNode) {
                                if (1 == dtm2.getNodeType(pos)) {
                                    rtreeHandler.endElement("", "", dtm2.getNodeName(pos));
                                }
                                if (top == pos) {
                                    break;
                                }
                                nextNode = dtm2.getNextSibling(pos);
                                if (-1 != nextNode) {
                                    continue;
                                }
                                pos = dtm2.getParent(pos);
                                if (top == pos) {
                                    if (1 == dtm2.getNodeType(pos)) {
                                        rtreeHandler.endElement("", "", dtm2.getNodeName(pos));
                                    }
                                    nextNode = -1;
                                    break;
                                }
                            }
                            pos = nextNode;
                        }
                    }
                    break;
                }
                case 5: {
                    SerializerUtils.outputResultTreeFragment(rtreeHandler, value, this.transformer.getXPathContext());
                    break;
                }
            }
        }
        catch (final SAXException se) {
            throw new TransformerException(se);
        }
    }
}
