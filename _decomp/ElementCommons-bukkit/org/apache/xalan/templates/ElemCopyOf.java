// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.templates;

import org.apache.xpath.XPathVisitor;
import org.apache.xpath.ExpressionOwner;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.ref.DTMTreeWalker;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xml.serializer.SerializationHandler;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;
import org.xml.sax.SAXException;
import org.apache.xalan.serialize.SerializerUtils;
import org.apache.xalan.transformer.TreeWalker2Result;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xalan.transformer.TransformerImpl;
import javax.xml.transform.TransformerException;
import org.apache.xpath.XPath;

public class ElemCopyOf extends ElemTemplateElement
{
    static final long serialVersionUID = -7433828829497411127L;
    public XPath m_selectExpression;
    
    public ElemCopyOf() {
        this.m_selectExpression = null;
    }
    
    public void setSelect(final XPath expr) {
        this.m_selectExpression = expr;
    }
    
    public XPath getSelect() {
        return this.m_selectExpression;
    }
    
    public void compose(final StylesheetRoot sroot) throws TransformerException {
        super.compose(sroot);
        final StylesheetRoot.ComposeState cstate = sroot.getComposeState();
        this.m_selectExpression.fixupVariables(cstate.getVariableNames(), cstate.getGlobalsSize());
    }
    
    public int getXSLToken() {
        return 74;
    }
    
    public String getNodeName() {
        return "copy-of";
    }
    
    public void execute(final TransformerImpl transformer) throws TransformerException {
        if (transformer.getDebug()) {
            transformer.getTraceManager().fireTraceEvent(this);
        }
        try {
            final XPathContext xctxt = transformer.getXPathContext();
            final int sourceNode = xctxt.getCurrentNode();
            final XObject value = this.m_selectExpression.execute(xctxt, sourceNode, this);
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireSelectedEvent(sourceNode, this, "select", this.m_selectExpression, value);
            }
            final SerializationHandler handler = transformer.getSerializationHandler();
            if (null != value) {
                final int type = value.getType();
                switch (type) {
                    case 0:
                    case 1:
                    case 2: {
                        final String s = value.str();
                        handler.characters(s.toCharArray(), 0, s.length());
                        break;
                    }
                    case 3: {
                        final DTMIterator nl = value.iter();
                        final DTMTreeWalker tw = new TreeWalker2Result(transformer, handler);
                        int pos;
                        while (-1 != (pos = nl.nextNode())) {
                            final DTM dtm = xctxt.getDTMManager().getDTM(pos);
                            final short t = dtm.getNodeType(pos);
                            if (t == 9) {
                                for (int child = dtm.getFirstChild(pos); child != -1; child = dtm.getNextSibling(child)) {
                                    tw.traverse(child);
                                }
                            }
                            else if (t == 2) {
                                SerializerUtils.addAttribute(handler, pos);
                            }
                            else {
                                tw.traverse(pos);
                            }
                        }
                        break;
                    }
                    case 4: {
                        SerializerUtils.outputResultTreeFragment(handler, value, transformer.getXPathContext());
                        break;
                    }
                    default: {
                        final String s = value.str();
                        handler.characters(s.toCharArray(), 0, s.length());
                        break;
                    }
                }
            }
        }
        catch (final SAXException se) {
            throw new TransformerException(se);
        }
        finally {
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireTraceEndEvent(this);
            }
        }
    }
    
    public ElemTemplateElement appendChild(final ElemTemplateElement newChild) {
        this.error("ER_CANNOT_ADD", new Object[] { newChild.getNodeName(), this.getNodeName() });
        return null;
    }
    
    protected void callChildVisitors(final XSLTVisitor visitor, final boolean callAttrs) {
        if (callAttrs) {
            this.m_selectExpression.getExpression().callVisitors(this.m_selectExpression, visitor);
        }
        super.callChildVisitors(visitor, callAttrs);
    }
}
