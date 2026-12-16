// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTConnectorNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTConnector;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTConnectorImpl extends XmlComplexContentImpl implements CTConnector
{
    private static final long serialVersionUID = 1L;
    private static final QName NVCXNSPPR$0;
    private static final QName SPPR$2;
    private static final QName STYLE$4;
    private static final QName EXTLST$6;
    
    public CTConnectorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTConnectorNonVisual getNvCxnSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectorNonVisual target = null;
            target = (CTConnectorNonVisual)this.get_store().find_element_user(CTConnectorImpl.NVCXNSPPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvCxnSpPr(final CTConnectorNonVisual nvCxnSpPr) {
        this.generatedSetterHelperImpl(nvCxnSpPr, CTConnectorImpl.NVCXNSPPR$0, 0, (short)1);
    }
    
    @Override
    public CTConnectorNonVisual addNewNvCxnSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectorNonVisual target = null;
            target = (CTConnectorNonVisual)this.get_store().add_element_user(CTConnectorImpl.NVCXNSPPR$0);
            return target;
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTConnectorImpl.SPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTConnectorImpl.SPPR$2, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTConnectorImpl.SPPR$2);
            return target;
        }
    }
    
    @Override
    public CTShapeStyle getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().find_element_user(CTConnectorImpl.STYLE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTConnectorImpl.STYLE$4) != 0;
        }
    }
    
    @Override
    public void setStyle(final CTShapeStyle style) {
        this.generatedSetterHelperImpl(style, CTConnectorImpl.STYLE$4, 0, (short)1);
    }
    
    @Override
    public CTShapeStyle addNewStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().add_element_user(CTConnectorImpl.STYLE$4);
            return target;
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTConnectorImpl.STYLE$4, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTConnectorImpl.EXTLST$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTConnectorImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTConnectorImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTConnectorImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTConnectorImpl.EXTLST$6, 0);
        }
    }
    
    static {
        NVCXNSPPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvCxnSpPr");
        SPPR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "spPr");
        STYLE$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "style");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
    }
}
