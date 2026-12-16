// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTFontReference;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShapeStyleImpl extends XmlComplexContentImpl implements CTShapeStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName LNREF$0;
    private static final QName FILLREF$2;
    private static final QName EFFECTREF$4;
    private static final QName FONTREF$6;
    
    public CTShapeStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTStyleMatrixReference getLnRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().find_element_user(CTShapeStyleImpl.LNREF$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLnRef(final CTStyleMatrixReference lnRef) {
        this.generatedSetterHelperImpl(lnRef, CTShapeStyleImpl.LNREF$0, 0, (short)1);
    }
    
    @Override
    public CTStyleMatrixReference addNewLnRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().add_element_user(CTShapeStyleImpl.LNREF$0);
            return target;
        }
    }
    
    @Override
    public CTStyleMatrixReference getFillRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().find_element_user(CTShapeStyleImpl.FILLREF$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFillRef(final CTStyleMatrixReference fillRef) {
        this.generatedSetterHelperImpl(fillRef, CTShapeStyleImpl.FILLREF$2, 0, (short)1);
    }
    
    @Override
    public CTStyleMatrixReference addNewFillRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().add_element_user(CTShapeStyleImpl.FILLREF$2);
            return target;
        }
    }
    
    @Override
    public CTStyleMatrixReference getEffectRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().find_element_user(CTShapeStyleImpl.EFFECTREF$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setEffectRef(final CTStyleMatrixReference effectRef) {
        this.generatedSetterHelperImpl(effectRef, CTShapeStyleImpl.EFFECTREF$4, 0, (short)1);
    }
    
    @Override
    public CTStyleMatrixReference addNewEffectRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrixReference target = null;
            target = (CTStyleMatrixReference)this.get_store().add_element_user(CTShapeStyleImpl.EFFECTREF$4);
            return target;
        }
    }
    
    @Override
    public CTFontReference getFontRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontReference target = null;
            target = (CTFontReference)this.get_store().find_element_user(CTShapeStyleImpl.FONTREF$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFontRef(final CTFontReference fontRef) {
        this.generatedSetterHelperImpl(fontRef, CTShapeStyleImpl.FONTREF$6, 0, (short)1);
    }
    
    @Override
    public CTFontReference addNewFontRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontReference target = null;
            target = (CTFontReference)this.get_store().add_element_user(CTShapeStyleImpl.FONTREF$6);
            return target;
        }
    }
    
    static {
        LNREF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnRef");
        FILLREF$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fillRef");
        EFFECTREF$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectRef");
        FONTREF$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fontRef");
    }
}
