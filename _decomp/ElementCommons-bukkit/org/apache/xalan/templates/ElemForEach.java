// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.templates;

import java.io.IOException;
import java.io.ObjectInputStream;
import org.apache.xpath.ExpressionNode;
import org.apache.xpath.XPathVisitor;
import org.apache.xml.dtm.DTM;
import org.apache.xml.utils.IntStack;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XNodeSet;
import javax.xml.transform.SourceLocator;
import org.apache.xalan.transformer.NodeSorter;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xpath.XPathContext;
import org.apache.xalan.transformer.TransformerImpl;
import javax.xml.transform.TransformerException;
import java.util.Vector;
import org.apache.xpath.XPath;
import org.apache.xpath.Expression;
import org.apache.xpath.ExpressionOwner;

public class ElemForEach extends ElemTemplateElement implements ExpressionOwner
{
    static final long serialVersionUID = 6018140636363583690L;
    static final boolean DEBUG = false;
    public boolean m_doc_cache_off;
    protected Expression m_selectExpression;
    protected XPath m_xpath;
    protected Vector m_sortElems;
    
    public ElemForEach() {
        this.m_doc_cache_off = false;
        this.m_selectExpression = null;
        this.m_xpath = null;
        this.m_sortElems = null;
    }
    
    public void setSelect(final XPath xpath) {
        this.m_selectExpression = xpath.getExpression();
        this.m_xpath = xpath;
    }
    
    public Expression getSelect() {
        return this.m_selectExpression;
    }
    
    public void compose(final StylesheetRoot sroot) throws TransformerException {
        super.compose(sroot);
        for (int length = this.getSortElemCount(), i = 0; i < length; ++i) {
            this.getSortElem(i).compose(sroot);
        }
        final Vector vnames = sroot.getComposeState().getVariableNames();
        if (null != this.m_selectExpression) {
            this.m_selectExpression.fixupVariables(vnames, sroot.getComposeState().getGlobalsSize());
        }
        else {
            this.m_selectExpression = this.getStylesheetRoot().m_selectDefault.getExpression();
        }
    }
    
    public void endCompose(final StylesheetRoot sroot) throws TransformerException {
        for (int length = this.getSortElemCount(), i = 0; i < length; ++i) {
            this.getSortElem(i).endCompose(sroot);
        }
        super.endCompose(sroot);
    }
    
    public int getSortElemCount() {
        return (this.m_sortElems == null) ? 0 : this.m_sortElems.size();
    }
    
    public ElemSort getSortElem(final int i) {
        return this.m_sortElems.elementAt(i);
    }
    
    public void setSortElem(final ElemSort sortElem) {
        if (null == this.m_sortElems) {
            this.m_sortElems = new Vector();
        }
        this.m_sortElems.addElement(sortElem);
    }
    
    public int getXSLToken() {
        return 28;
    }
    
    public String getNodeName() {
        return "for-each";
    }
    
    public void execute(final TransformerImpl transformer) throws TransformerException {
        transformer.pushCurrentTemplateRuleIsNull(true);
        if (transformer.getDebug()) {
            transformer.getTraceManager().fireTraceEvent(this);
        }
        try {
            this.transformSelectedNodes(transformer);
        }
        finally {
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireTraceEndEvent(this);
            }
            transformer.popCurrentTemplateRuleIsNull();
        }
    }
    
    protected ElemTemplateElement getTemplateMatch() {
        return this;
    }
    
    public DTMIterator sortNodes(final XPathContext xctxt, final Vector keys, final DTMIterator sourceNodes) throws TransformerException {
        final NodeSorter sorter = new NodeSorter(xctxt);
        sourceNodes.setShouldCacheNodes(true);
        sourceNodes.runTo(-1);
        xctxt.pushContextNodeList(sourceNodes);
        try {
            sorter.sort(sourceNodes, keys, xctxt);
            sourceNodes.setCurrentPos(0);
        }
        finally {
            xctxt.popContextNodeList();
        }
        return sourceNodes;
    }
    
    public void transformSelectedNodes(final TransformerImpl transformer) throws TransformerException {
        final XPathContext xctxt = transformer.getXPathContext();
        final int sourceNode = xctxt.getCurrentNode();
        DTMIterator sourceNodes = this.m_selectExpression.asIterator(xctxt, sourceNode);
        try {
            final Vector keys = (this.m_sortElems == null) ? null : transformer.processSortKeys(this, sourceNode);
            if (null != keys) {
                sourceNodes = this.sortNodes(xctxt, keys, sourceNodes);
            }
            if (transformer.getDebug()) {
                final Expression expr = this.m_xpath.getExpression();
                final XObject xObject = expr.execute(xctxt);
                final int current = xctxt.getCurrentNode();
                transformer.getTraceManager().fireSelectedEvent(current, this, "select", this.m_xpath, xObject);
            }
            xctxt.pushCurrentNode(-1);
            final IntStack currentNodes = xctxt.getCurrentNodeStack();
            xctxt.pushCurrentExpressionNode(-1);
            final IntStack currentExpressionNodes = xctxt.getCurrentExpressionNodeStack();
            xctxt.pushSAXLocatorNull();
            xctxt.pushContextNodeList(sourceNodes);
            transformer.pushElemTemplateElement(null);
            DTM dtm = xctxt.getDTM(sourceNode);
            int docID = sourceNode & 0xFFFF0000;
            int child;
            while (-1 != (child = sourceNodes.nextNode())) {
                currentNodes.setTop(child);
                currentExpressionNodes.setTop(child);
                if ((child & 0xFFFF0000) != docID) {
                    dtm = xctxt.getDTM(child);
                    docID = (child & 0xFFFF0000);
                }
                final int nodeType = dtm.getNodeType(child);
                if (transformer.getDebug()) {
                    transformer.getTraceManager().fireTraceEvent(this);
                }
                for (ElemTemplateElement t = this.m_firstChild; t != null; t = t.m_nextSibling) {
                    xctxt.setSAXLocator(t);
                    transformer.setCurrentElement(t);
                    t.execute(transformer);
                }
                if (transformer.getDebug()) {
                    transformer.setCurrentElement(null);
                    transformer.getTraceManager().fireTraceEndEvent(this);
                }
                if (this.m_doc_cache_off) {
                    xctxt.getSourceTreeManager().removeDocumentFromCache(dtm.getDocument());
                    xctxt.release(dtm, false);
                }
            }
        }
        finally {
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireSelectedEndEvent(sourceNode, this, "select", new XPath(this.m_selectExpression), new XNodeSet(sourceNodes));
            }
            xctxt.popSAXLocator();
            xctxt.popContextNodeList();
            transformer.popElemTemplateElement();
            xctxt.popCurrentExpressionNode();
            xctxt.popCurrentNode();
            sourceNodes.detach();
        }
    }
    
    public ElemTemplateElement appendChild(final ElemTemplateElement newChild) {
        final int type = newChild.getXSLToken();
        if (64 == type) {
            this.setSortElem((ElemSort)newChild);
            return newChild;
        }
        return super.appendChild(newChild);
    }
    
    public void callChildVisitors(final XSLTVisitor visitor, final boolean callAttributes) {
        if (callAttributes && null != this.m_selectExpression) {
            this.m_selectExpression.callVisitors(this, visitor);
        }
        for (int length = this.getSortElemCount(), i = 0; i < length; ++i) {
            this.getSortElem(i).callVisitors(visitor);
        }
        super.callChildVisitors(visitor, callAttributes);
    }
    
    public Expression getExpression() {
        return this.m_selectExpression;
    }
    
    public void setExpression(final Expression exp) {
        exp.exprSetParent(this);
        this.m_selectExpression = exp;
    }
    
    private void readObject(final ObjectInputStream os) throws IOException, ClassNotFoundException {
        os.defaultReadObject();
        this.m_xpath = null;
    }
}
