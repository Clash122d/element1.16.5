// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBackgroundFillStyleList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineStyleList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFillStyleList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrix;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStyleMatrixImpl extends XmlComplexContentImpl implements CTStyleMatrix
{
    private static final long serialVersionUID = 1L;
    private static final QName FILLSTYLELST$0;
    private static final QName LNSTYLELST$2;
    private static final QName EFFECTSTYLELST$4;
    private static final QName BGFILLSTYLELST$6;
    private static final QName NAME$8;
    
    public CTStyleMatrixImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTFillStyleList getFillStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillStyleList target = null;
            target = (CTFillStyleList)this.get_store().find_element_user(CTStyleMatrixImpl.FILLSTYLELST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFillStyleLst(final CTFillStyleList fillStyleLst) {
        this.generatedSetterHelperImpl(fillStyleLst, CTStyleMatrixImpl.FILLSTYLELST$0, 0, (short)1);
    }
    
    @Override
    public CTFillStyleList addNewFillStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillStyleList target = null;
            target = (CTFillStyleList)this.get_store().add_element_user(CTStyleMatrixImpl.FILLSTYLELST$0);
            return target;
        }
    }
    
    @Override
    public CTLineStyleList getLnStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineStyleList target = null;
            target = (CTLineStyleList)this.get_store().find_element_user(CTStyleMatrixImpl.LNSTYLELST$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLnStyleLst(final CTLineStyleList lnStyleLst) {
        this.generatedSetterHelperImpl(lnStyleLst, CTStyleMatrixImpl.LNSTYLELST$2, 0, (short)1);
    }
    
    @Override
    public CTLineStyleList addNewLnStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineStyleList target = null;
            target = (CTLineStyleList)this.get_store().add_element_user(CTStyleMatrixImpl.LNSTYLELST$2);
            return target;
        }
    }
    
    @Override
    public CTEffectStyleList getEffectStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectStyleList target = null;
            target = (CTEffectStyleList)this.get_store().find_element_user(CTStyleMatrixImpl.EFFECTSTYLELST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setEffectStyleLst(final CTEffectStyleList effectStyleLst) {
        this.generatedSetterHelperImpl(effectStyleLst, CTStyleMatrixImpl.EFFECTSTYLELST$4, 0, (short)1);
    }
    
    @Override
    public CTEffectStyleList addNewEffectStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectStyleList target = null;
            target = (CTEffectStyleList)this.get_store().add_element_user(CTStyleMatrixImpl.EFFECTSTYLELST$4);
            return target;
        }
    }
    
    @Override
    public CTBackgroundFillStyleList getBgFillStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackgroundFillStyleList target = null;
            target = (CTBackgroundFillStyleList)this.get_store().find_element_user(CTStyleMatrixImpl.BGFILLSTYLELST$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setBgFillStyleLst(final CTBackgroundFillStyleList bgFillStyleLst) {
        this.generatedSetterHelperImpl(bgFillStyleLst, CTStyleMatrixImpl.BGFILLSTYLELST$6, 0, (short)1);
    }
    
    @Override
    public CTBackgroundFillStyleList addNewBgFillStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackgroundFillStyleList target = null;
            target = (CTBackgroundFillStyleList)this.get_store().add_element_user(CTStyleMatrixImpl.BGFILLSTYLELST$6);
            return target;
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleMatrixImpl.NAME$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTStyleMatrixImpl.NAME$8);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStyleMatrixImpl.NAME$8);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTStyleMatrixImpl.NAME$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStyleMatrixImpl.NAME$8) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleMatrixImpl.NAME$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStyleMatrixImpl.NAME$8);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStyleMatrixImpl.NAME$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStyleMatrixImpl.NAME$8);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStyleMatrixImpl.NAME$8);
        }
    }
    
    static {
        FILLSTYLELST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fillStyleLst");
        LNSTYLELST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnStyleLst");
        EFFECTSTYLELST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectStyleLst");
        BGFILLSTYLELST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "bgFillStyleLst");
        NAME$8 = new QName("", "name");
    }
}
