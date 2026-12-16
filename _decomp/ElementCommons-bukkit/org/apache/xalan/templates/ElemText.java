// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.templates;

public class ElemText extends ElemTemplateElement
{
    static final long serialVersionUID = 1383140876182316711L;
    private boolean m_disableOutputEscaping;
    
    public ElemText() {
        this.m_disableOutputEscaping = false;
    }
    
    public void setDisableOutputEscaping(final boolean v) {
        this.m_disableOutputEscaping = v;
    }
    
    public boolean getDisableOutputEscaping() {
        return this.m_disableOutputEscaping;
    }
    
    public int getXSLToken() {
        return 42;
    }
    
    public String getNodeName() {
        return "text";
    }
    
    public ElemTemplateElement appendChild(final ElemTemplateElement newChild) {
        final int type = newChild.getXSLToken();
        switch (type) {
            case 78: {
                break;
            }
            default: {
                this.error("ER_CANNOT_ADD", new Object[] { newChild.getNodeName(), this.getNodeName() });
                break;
            }
        }
        return super.appendChild(newChild);
    }
}
