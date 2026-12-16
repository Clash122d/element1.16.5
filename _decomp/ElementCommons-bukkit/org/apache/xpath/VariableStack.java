// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath;

import org.apache.xml.utils.PrefixResolver;
import org.apache.xalan.templates.ElemVariable;
import org.apache.xalan.templates.Stylesheet;
import org.apache.xalan.templates.ElemTemplateElement;
import org.apache.xml.utils.QName;
import javax.xml.transform.TransformerException;
import org.apache.xpath.res.XPATHMessages;
import org.apache.xpath.objects.XObject;

public class VariableStack implements Cloneable
{
    public static final int CLEARLIMITATION = 1024;
    XObject[] _stackFrames;
    int _frameTop;
    private int _currentFrameBottom;
    int[] _links;
    int _linksTop;
    private static XObject[] m_nulls;
    
    public VariableStack() {
        this.reset();
    }
    
    public VariableStack(final int initStackSize) {
        this.reset(initStackSize, initStackSize * 2);
    }
    
    public synchronized Object clone() throws CloneNotSupportedException {
        final VariableStack vs = (VariableStack)super.clone();
        vs._stackFrames = this._stackFrames.clone();
        vs._links = this._links.clone();
        return vs;
    }
    
    public XObject elementAt(final int i) {
        return this._stackFrames[i];
    }
    
    public int size() {
        return this._frameTop;
    }
    
    public void reset() {
        final int linksSize = (this._links == null) ? 4096 : this._links.length;
        final int varArraySize = (this._stackFrames == null) ? 8192 : this._stackFrames.length;
        this.reset(linksSize, varArraySize);
    }
    
    protected void reset(final int linksSize, final int varArraySize) {
        this._frameTop = 0;
        this._linksTop = 0;
        if (this._links == null) {
            this._links = new int[linksSize];
        }
        this._links[this._linksTop++] = 0;
        this._stackFrames = new XObject[varArraySize];
    }
    
    public void setStackFrame(final int sf) {
        this._currentFrameBottom = sf;
    }
    
    public int getStackFrame() {
        return this._currentFrameBottom;
    }
    
    public int link(final int size) {
        this._currentFrameBottom = this._frameTop;
        this._frameTop += size;
        if (this._frameTop >= this._stackFrames.length) {
            final XObject[] newsf = new XObject[this._stackFrames.length + 4096 + size];
            System.arraycopy(this._stackFrames, 0, newsf, 0, this._stackFrames.length);
            this._stackFrames = newsf;
        }
        if (this._linksTop + 1 >= this._links.length) {
            final int[] newlinks = new int[this._links.length + 2048];
            System.arraycopy(this._links, 0, newlinks, 0, this._links.length);
            this._links = newlinks;
        }
        this._links[this._linksTop++] = this._currentFrameBottom;
        return this._currentFrameBottom;
    }
    
    public void unlink() {
        final int[] links = this._links;
        final int linksTop = this._linksTop - 1;
        this._linksTop = linksTop;
        this._frameTop = links[linksTop];
        this._currentFrameBottom = this._links[this._linksTop - 1];
    }
    
    public void unlink(final int currentFrame) {
        final int[] links = this._links;
        final int linksTop = this._linksTop - 1;
        this._linksTop = linksTop;
        this._frameTop = links[linksTop];
        this._currentFrameBottom = currentFrame;
    }
    
    public void setLocalVariable(final int index, final XObject val) {
        this._stackFrames[index + this._currentFrameBottom] = val;
    }
    
    public void setLocalVariable(final int index, final XObject val, final int stackFrame) {
        this._stackFrames[index + stackFrame] = val;
    }
    
    public XObject getLocalVariable(final XPathContext xctxt, int index) throws TransformerException {
        index += this._currentFrameBottom;
        final XObject val = this._stackFrames[index];
        if (null == val) {
            throw new TransformerException(XPATHMessages.createXPATHMessage("ER_VARIABLE_ACCESSED_BEFORE_BIND", null), xctxt.getSAXLocator());
        }
        if (val.getType() == 600) {
            return this._stackFrames[index] = val.execute(xctxt);
        }
        return val;
    }
    
    public XObject getLocalVariable(int index, final int frame) throws TransformerException {
        index += frame;
        final XObject val = this._stackFrames[index];
        return val;
    }
    
    public XObject getLocalVariable(final XPathContext xctxt, int index, final boolean destructiveOK) throws TransformerException {
        index += this._currentFrameBottom;
        final XObject val = this._stackFrames[index];
        if (null == val) {
            throw new TransformerException(XPATHMessages.createXPATHMessage("ER_VARIABLE_ACCESSED_BEFORE_BIND", null), xctxt.getSAXLocator());
        }
        if (val.getType() == 600) {
            return this._stackFrames[index] = val.execute(xctxt);
        }
        return destructiveOK ? val : val.getFresh();
    }
    
    public boolean isLocalSet(final int index) throws TransformerException {
        return this._stackFrames[index + this._currentFrameBottom] != null;
    }
    
    public void clearLocalSlots(int start, final int len) {
        start += this._currentFrameBottom;
        System.arraycopy(VariableStack.m_nulls, 0, this._stackFrames, start, len);
    }
    
    public void setGlobalVariable(final int index, final XObject val) {
        this._stackFrames[index] = val;
    }
    
    public XObject getGlobalVariable(final XPathContext xctxt, final int index) throws TransformerException {
        final XObject val = this._stackFrames[index];
        if (val.getType() == 600) {
            return this._stackFrames[index] = val.execute(xctxt);
        }
        return val;
    }
    
    public XObject getGlobalVariable(final XPathContext xctxt, final int index, final boolean destructiveOK) throws TransformerException {
        final XObject val = this._stackFrames[index];
        if (val.getType() == 600) {
            return this._stackFrames[index] = val.execute(xctxt);
        }
        return destructiveOK ? val : val.getFresh();
    }
    
    public XObject getVariableOrParam(final XPathContext xctxt, final QName qname) throws TransformerException {
        final PrefixResolver prefixResolver = xctxt.getNamespaceContext();
        if (prefixResolver instanceof ElemTemplateElement) {
            ElemTemplateElement prev = (ElemTemplateElement)prefixResolver;
            if (!(prev instanceof Stylesheet)) {
                while (!(prev.getParentNode() instanceof Stylesheet)) {
                    final ElemTemplateElement savedprev = prev;
                    while (null != (prev = prev.getPreviousSiblingElem())) {
                        if (prev instanceof ElemVariable) {
                            final ElemVariable vvar = (ElemVariable)prev;
                            if (vvar.getName().equals(qname)) {
                                return this.getLocalVariable(xctxt, vvar.getIndex());
                            }
                            continue;
                        }
                    }
                    prev = savedprev.getParentElem();
                }
            }
            final ElemVariable vvar = prev.getStylesheetRoot().getVariableOrParamComposed(qname);
            if (null != vvar) {
                return this.getGlobalVariable(xctxt, vvar.getIndex());
            }
        }
        throw new TransformerException(XPATHMessages.createXPATHMessage("ER_VAR_NOT_RESOLVABLE", new Object[] { qname.toString() }));
    }
    
    static {
        VariableStack.m_nulls = new XObject[1024];
    }
}
