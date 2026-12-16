// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLCommonTimeNodeData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeNodeParallel;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLTimeNodeParallelImpl extends XmlComplexContentImpl implements CTTLTimeNodeParallel
{
    private static final long serialVersionUID = 1L;
    private static final QName CTN$0;
    
    public CTTLTimeNodeParallelImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTLCommonTimeNodeData getCTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommonTimeNodeData target = null;
            target = (CTTLCommonTimeNodeData)this.get_store().find_element_user(CTTLTimeNodeParallelImpl.CTN$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCTn(final CTTLCommonTimeNodeData cTn) {
        this.generatedSetterHelperImpl(cTn, CTTLTimeNodeParallelImpl.CTN$0, 0, (short)1);
    }
    
    @Override
    public CTTLCommonTimeNodeData addNewCTn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommonTimeNodeData target = null;
            target = (CTTLCommonTimeNodeData)this.get_store().add_element_user(CTTLTimeNodeParallelImpl.CTN$0);
            return target;
        }
    }
    
    static {
        CTN$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cTn");
    }
}
