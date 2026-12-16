// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.templates;

import org.apache.xml.utils.IntStack;
import org.apache.xml.dtm.DTM;
import org.apache.xml.serializer.SerializationHandler;
import java.util.Vector;
import org.apache.xalan.transformer.StackGuard;
import org.apache.xpath.VariableStack;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xpath.XPathContext;
import org.xml.sax.SAXException;
import javax.xml.transform.SourceLocator;
import org.xml.sax.ContentHandler;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.objects.XNodeSet;
import org.apache.xpath.XPath;
import org.apache.xalan.transformer.TransformerImpl;
import javax.xml.transform.TransformerException;
import org.apache.xml.utils.QName;

public class ElemApplyTemplates extends ElemCallTemplate
{
    static final long serialVersionUID = 2903125371542621004L;
    private QName m_mode;
    private boolean m_isDefaultTemplate;
    
    public ElemApplyTemplates() {
        this.m_mode = null;
        this.m_isDefaultTemplate = false;
    }
    
    public void setMode(final QName mode) {
        this.m_mode = mode;
    }
    
    public QName getMode() {
        return this.m_mode;
    }
    
    public void setIsDefaultTemplate(final boolean b) {
        this.m_isDefaultTemplate = b;
    }
    
    public int getXSLToken() {
        return 50;
    }
    
    public void compose(final StylesheetRoot sroot) throws TransformerException {
        super.compose(sroot);
    }
    
    public String getNodeName() {
        return "apply-templates";
    }
    
    public void execute(final TransformerImpl transformer) throws TransformerException {
        transformer.pushCurrentTemplateRuleIsNull(false);
        boolean pushMode = false;
        try {
            final QName mode = transformer.getMode();
            if (!this.m_isDefaultTemplate && ((null == mode && null != this.m_mode) || (null != mode && !mode.equals(this.m_mode)))) {
                pushMode = true;
                transformer.pushMode(this.m_mode);
            }
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireTraceEvent(this);
            }
            this.transformSelectedNodes(transformer);
        }
        finally {
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireTraceEndEvent(this);
            }
            if (pushMode) {
                transformer.popMode();
            }
            transformer.popCurrentTemplateRuleIsNull();
        }
    }
    
    public void transformSelectedNodes(final TransformerImpl transformer) throws TransformerException {
        final XPathContext xctxt = transformer.getXPathContext();
        final int sourceNode = xctxt.getCurrentNode();
        DTMIterator sourceNodes = this.m_selectExpression.asIterator(xctxt, sourceNode);
        final VariableStack vars = xctxt.getVarStack();
        final int nParams = this.getParamElemCount();
        final int thisframe = vars.getStackFrame();
        final StackGuard guard = transformer.getStackGuard();
        final boolean check = guard.getRecursionLimit() > -1;
        boolean pushContextNodeListFlag = false;
        try {
            xctxt.pushCurrentNode(-1);
            xctxt.pushCurrentExpressionNode(-1);
            xctxt.pushSAXLocatorNull();
            transformer.pushElemTemplateElement(null);
            final Vector keys = (this.m_sortElems == null) ? null : transformer.processSortKeys(this, sourceNode);
            if (null != keys) {
                sourceNodes = this.sortNodes(xctxt, keys, sourceNodes);
            }
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireSelectedEvent(sourceNode, this, "select", new XPath(this.m_selectExpression), new XNodeSet(sourceNodes));
            }
            final SerializationHandler rth = transformer.getSerializationHandler();
            final StylesheetRoot sroot = transformer.getStylesheet();
            final TemplateList tl = sroot.getTemplateListComposed();
            final boolean quiet = transformer.getQuietConflictWarnings();
            DTM dtm = xctxt.getDTM(sourceNode);
            int argsFrame = -1;
            if (nParams > 0) {
                argsFrame = vars.link(nParams);
                vars.setStackFrame(thisframe);
                for (int i = 0; i < nParams; ++i) {
                    final ElemWithParam ewp = this.m_paramElems[i];
                    if (transformer.getDebug()) {
                        transformer.getTraceManager().fireTraceEvent(ewp);
                    }
                    final XObject obj = ewp.getValue(transformer, sourceNode);
                    if (transformer.getDebug()) {
                        transformer.getTraceManager().fireTraceEndEvent(ewp);
                    }
                    vars.setLocalVariable(i, obj, argsFrame);
                }
                vars.setStackFrame(argsFrame);
            }
            xctxt.pushContextNodeList(sourceNodes);
            pushContextNodeListFlag = true;
            final IntStack currentNodes = xctxt.getCurrentNodeStack();
            final IntStack currentExpressionNodes = xctxt.getCurrentExpressionNodeStack();
            int child;
            while (-1 != (child = sourceNodes.nextNode())) {
                currentNodes.setTop(child);
                currentExpressionNodes.setTop(child);
                if (xctxt.getDTM(child) != dtm) {
                    dtm = xctxt.getDTM(child);
                }
                final int exNodeType = dtm.getExpandedTypeID(child);
                final int nodeType = dtm.getNodeType(child);
                final QName mode = transformer.getMode();
                ElemTemplate template = tl.getTemplateFast(xctxt, child, exNodeType, mode, -1, quiet, dtm);
                if (null == template) {
                    switch (nodeType) {
                        case 0:
                        case 10: {
                            template = sroot.getDefaultRule();
                            break;
                        }
                        case 1:
                        case 2:
                        case 3: {
                            transformer.pushPairCurrentMatched(sroot.getDefaultTextRule(), child);
                            transformer.setCurrentElement(sroot.getDefaultTextRule());
                            dtm.dispatchCharactersEvents(child, rth, false);
                            transformer.popCurrentMatched();
                            continue;
                        }
                        case 8: {
                            template = sroot.getDefaultRootRule();
                            break;
                        }
                        default: {
                            continue;
                        }
                    }
                }
                else {
                    transformer.setCurrentElement(template);
                }
                transformer.pushPairCurrentMatched(template, child);
                if (check) {
                    guard.checkForInfinateLoop();
                }
                int currentFrameBottom;
                if (template.m_frameSize > 0) {
                    xctxt.pushRTFContext();
                    currentFrameBottom = vars.getStackFrame();
                    vars.link(template.m_frameSize);
                    if (template.m_inArgsSize > 0) {
                        int paramIndex = 0;
                        for (ElemTemplateElement elem = template.getFirstChildElem(); null != elem && 41 == elem.getXSLToken(); elem = elem.getNextSiblingElem()) {
                            final ElemParam ep = (ElemParam)elem;
                            int j;
                            for (j = 0; j < nParams; ++j) {
                                final ElemWithParam ewp2 = this.m_paramElems[j];
                                if (ewp2.m_qnameID == ep.m_qnameID) {
                                    final XObject obj2 = vars.getLocalVariable(j, argsFrame);
                                    vars.setLocalVariable(paramIndex, obj2);
                                    break;
                                }
                            }
                            if (j == nParams) {
                                vars.setLocalVariable(paramIndex, null);
                            }
                            ++paramIndex;
                        }
                    }
                }
                else {
                    currentFrameBottom = 0;
                }
                if (transformer.getDebug()) {
                    transformer.getTraceManager().fireTraceEvent(template);
                }
                for (ElemTemplateElement t = template.m_firstChild; t != null; t = t.m_nextSibling) {
                    xctxt.setSAXLocator(t);
                    try {
                        transformer.pushElemTemplateElement(t);
                        t.execute(transformer);
                    }
                    finally {
                        transformer.popElemTemplateElement();
                    }
                }
                if (transformer.getDebug()) {
                    transformer.getTraceManager().fireTraceEndEvent(template);
                }
                if (template.m_frameSize > 0) {
                    vars.unlink(currentFrameBottom);
                    xctxt.popRTFContext();
                }
                transformer.popCurrentMatched();
            }
        }
        catch (final SAXException se) {
            transformer.getErrorListener().fatalError(new TransformerException(se));
        }
        finally {
            if (transformer.getDebug()) {
                transformer.getTraceManager().fireSelectedEndEvent(sourceNode, this, "select", new XPath(this.m_selectExpression), new XNodeSet(sourceNodes));
            }
            if (nParams > 0) {
                vars.unlink(thisframe);
            }
            xctxt.popSAXLocator();
            if (pushContextNodeListFlag) {
                xctxt.popContextNodeList();
            }
            transformer.popElemTemplateElement();
            xctxt.popCurrentExpressionNode();
            xctxt.popCurrentNode();
            sourceNodes.detach();
        }
    }
}
