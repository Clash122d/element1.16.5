// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office.impl;

import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.office.CTShapeLayout;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.office.ShapelayoutDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ShapelayoutDocumentImpl extends XmlComplexContentImpl implements ShapelayoutDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SHAPELAYOUT$0;
    
    public ShapelayoutDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTShapeLayout getShapelayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeLayout target = null;
            target = (CTShapeLayout)this.get_store().find_element_user(ShapelayoutDocumentImpl.SHAPELAYOUT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setShapelayout(final CTShapeLayout shapelayout) {
        this.generatedSetterHelperImpl(shapelayout, ShapelayoutDocumentImpl.SHAPELAYOUT$0, 0, (short)1);
    }
    
    @Override
    public CTShapeLayout addNewShapelayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeLayout target = null;
            target = (CTShapeLayout)this.get_store().add_element_user(ShapelayoutDocumentImpl.SHAPELAYOUT$0);
            return target;
        }
    }
    
    static {
        SHAPELAYOUT$0 = new QName("urn:schemas-microsoft-com:office:office", "shapelayout");
    }
}
