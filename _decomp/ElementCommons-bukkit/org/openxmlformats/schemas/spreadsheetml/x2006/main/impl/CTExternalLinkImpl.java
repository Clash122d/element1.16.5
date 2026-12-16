// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOleLink;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDdeLink;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalBook;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalLink;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExternalLinkImpl extends XmlComplexContentImpl implements CTExternalLink
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTERNALBOOK$0;
    private static final QName DDELINK$2;
    private static final QName OLELINK$4;
    private static final QName EXTLST$6;
    
    public CTExternalLinkImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExternalBook getExternalBook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalBook target = null;
            target = (CTExternalBook)this.get_store().find_element_user(CTExternalLinkImpl.EXTERNALBOOK$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExternalBook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalLinkImpl.EXTERNALBOOK$0) != 0;
        }
    }
    
    @Override
    public void setExternalBook(final CTExternalBook externalBook) {
        this.generatedSetterHelperImpl(externalBook, CTExternalLinkImpl.EXTERNALBOOK$0, 0, (short)1);
    }
    
    @Override
    public CTExternalBook addNewExternalBook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalBook target = null;
            target = (CTExternalBook)this.get_store().add_element_user(CTExternalLinkImpl.EXTERNALBOOK$0);
            return target;
        }
    }
    
    @Override
    public void unsetExternalBook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalLinkImpl.EXTERNALBOOK$0, 0);
        }
    }
    
    @Override
    public CTDdeLink getDdeLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDdeLink target = null;
            target = (CTDdeLink)this.get_store().find_element_user(CTExternalLinkImpl.DDELINK$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDdeLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalLinkImpl.DDELINK$2) != 0;
        }
    }
    
    @Override
    public void setDdeLink(final CTDdeLink ddeLink) {
        this.generatedSetterHelperImpl((XmlObject)ddeLink, CTExternalLinkImpl.DDELINK$2, 0, (short)1);
    }
    
    @Override
    public CTDdeLink addNewDdeLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDdeLink target = null;
            target = (CTDdeLink)this.get_store().add_element_user(CTExternalLinkImpl.DDELINK$2);
            return target;
        }
    }
    
    @Override
    public void unsetDdeLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalLinkImpl.DDELINK$2, 0);
        }
    }
    
    @Override
    public CTOleLink getOleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleLink target = null;
            target = (CTOleLink)this.get_store().find_element_user(CTExternalLinkImpl.OLELINK$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalLinkImpl.OLELINK$4) != 0;
        }
    }
    
    @Override
    public void setOleLink(final CTOleLink oleLink) {
        this.generatedSetterHelperImpl((XmlObject)oleLink, CTExternalLinkImpl.OLELINK$4, 0, (short)1);
    }
    
    @Override
    public CTOleLink addNewOleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleLink target = null;
            target = (CTOleLink)this.get_store().add_element_user(CTExternalLinkImpl.OLELINK$4);
            return target;
        }
    }
    
    @Override
    public void unsetOleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalLinkImpl.OLELINK$4, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTExternalLinkImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTExternalLinkImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTExternalLinkImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTExternalLinkImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalLinkImpl.EXTLST$6, 0);
        }
    }
    
    static {
        EXTERNALBOOK$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "externalBook");
        DDELINK$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "ddeLink");
        OLELINK$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "oleLink");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
