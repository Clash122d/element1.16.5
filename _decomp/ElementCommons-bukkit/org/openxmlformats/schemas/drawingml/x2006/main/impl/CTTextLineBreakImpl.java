// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextLineBreak;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextLineBreakImpl extends XmlComplexContentImpl implements CTTextLineBreak
{
    private static final long serialVersionUID = 1L;
    private static final QName RPR$0;
    
    public CTTextLineBreakImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextCharacterProperties getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().find_element_user(CTTextLineBreakImpl.RPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextLineBreakImpl.RPR$0) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTTextCharacterProperties rPr) {
        this.generatedSetterHelperImpl(rPr, CTTextLineBreakImpl.RPR$0, 0, (short)1);
    }
    
    @Override
    public CTTextCharacterProperties addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().add_element_user(CTTextLineBreakImpl.RPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextLineBreakImpl.RPR$0, 0);
        }
    }
    
    static {
        RPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "rPr");
    }
}
