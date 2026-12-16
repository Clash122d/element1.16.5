// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STBlackWhiteMode;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTBackgroundProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTBackground;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBackgroundImpl extends XmlComplexContentImpl implements CTBackground
{
    private static final long serialVersionUID = 1L;
    private static final QName BGPR$0;
    private static final QName BGREF$2;
    private static final QName BWMODE$4;
    
    public CTBackgroundImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBackgroundProperties getBgPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackgroundProperties target = null;
            target = (CTBackgroundProperties)this.get_store().find_element_user(CTBackgroundImpl.BGPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBgPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundImpl.BGPR$0) != 0;
        }
    }
    
    @Override
    public void setBgPr(final CTBackgroundProperties bgPr) {
        this.generatedSetterHelperImpl(bgPr, CTBackgroundImpl.BGPR$0, 0, (short)1);
    }
    
    @Override
    public CTBackgroundProperties addNewBgPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackgroundProperties target = null;
            target = (CTBackgroundProperties)this.get_store().add_element_user(CTBackgroundImpl.BGPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetBgPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundImpl.BGPR$0, 0);
        }
    }
    
    @Override
    public CTStyleMatrixReference getBgRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().find_element_user(CTBackgroundImpl.BGREF$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBgRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundImpl.BGREF$2) != 0;
        }
    }
    
    @Override
    public void setBgRef(final CTStyleMatrixReference bgRef) {
        this.generatedSetterHelperImpl(bgRef, CTBackgroundImpl.BGREF$2, 0, (short)1);
    }
    
    @Override
    public CTStyleMatrixReference addNewBgRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().add_element_user(CTBackgroundImpl.BGREF$2);
            return target;
        }
    }
    
    @Override
    public void unsetBgRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundImpl.BGREF$2, 0);
        }
    }
    
    @Override
    public STBlackWhiteMode.Enum getBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.BWMODE$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBackgroundImpl.BWMODE$4);
            }
            if (target == null) {
                return null;
            }
            return (STBlackWhiteMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBlackWhiteMode xgetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlackWhiteMode target = null;
            target = (STBlackWhiteMode)this.get_store().find_attribute_user(CTBackgroundImpl.BWMODE$4);
            if (target == null) {
                target = (STBlackWhiteMode)this.get_default_attribute_value(CTBackgroundImpl.BWMODE$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBackgroundImpl.BWMODE$4) != null;
        }
    }
    
    @Override
    public void setBwMode(final STBlackWhiteMode.Enum bwMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.BWMODE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBackgroundImpl.BWMODE$4);
            }
            target.setEnumValue(bwMode);
        }
    }
    
    @Override
    public void xsetBwMode(final STBlackWhiteMode bwMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlackWhiteMode target = null;
            target = (STBlackWhiteMode)this.get_store().find_attribute_user(CTBackgroundImpl.BWMODE$4);
            if (target == null) {
                target = (STBlackWhiteMode)this.get_store().add_attribute_user(CTBackgroundImpl.BWMODE$4);
            }
            target.set(bwMode);
        }
    }
    
    @Override
    public void unsetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBackgroundImpl.BWMODE$4);
        }
    }
    
    static {
        BGPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "bgPr");
        BGREF$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "bgRef");
        BWMODE$4 = new QName("", "bwMode");
    }
}
