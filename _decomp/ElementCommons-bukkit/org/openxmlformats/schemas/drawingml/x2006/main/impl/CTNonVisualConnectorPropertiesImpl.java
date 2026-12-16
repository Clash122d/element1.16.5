// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnection;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectorLocking;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualConnectorProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNonVisualConnectorPropertiesImpl extends XmlComplexContentImpl implements CTNonVisualConnectorProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName CXNSPLOCKS$0;
    private static final QName STCXN$2;
    private static final QName ENDCXN$4;
    private static final QName EXTLST$6;
    
    public CTNonVisualConnectorPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTConnectorLocking getCxnSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectorLocking target = null;
            target = (CTConnectorLocking)this.get_store().find_element_user(CTNonVisualConnectorPropertiesImpl.CXNSPLOCKS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCxnSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualConnectorPropertiesImpl.CXNSPLOCKS$0) != 0;
        }
    }
    
    @Override
    public void setCxnSpLocks(final CTConnectorLocking cxnSpLocks) {
        this.generatedSetterHelperImpl((XmlObject)cxnSpLocks, CTNonVisualConnectorPropertiesImpl.CXNSPLOCKS$0, 0, (short)1);
    }
    
    @Override
    public CTConnectorLocking addNewCxnSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectorLocking target = null;
            target = (CTConnectorLocking)this.get_store().add_element_user(CTNonVisualConnectorPropertiesImpl.CXNSPLOCKS$0);
            return target;
        }
    }
    
    @Override
    public void unsetCxnSpLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualConnectorPropertiesImpl.CXNSPLOCKS$0, 0);
        }
    }
    
    @Override
    public CTConnection getStCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnection target = null;
            target = (CTConnection)this.get_store().find_element_user(CTNonVisualConnectorPropertiesImpl.STCXN$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualConnectorPropertiesImpl.STCXN$2) != 0;
        }
    }
    
    @Override
    public void setStCxn(final CTConnection stCxn) {
        this.generatedSetterHelperImpl(stCxn, CTNonVisualConnectorPropertiesImpl.STCXN$2, 0, (short)1);
    }
    
    @Override
    public CTConnection addNewStCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnection target = null;
            target = (CTConnection)this.get_store().add_element_user(CTNonVisualConnectorPropertiesImpl.STCXN$2);
            return target;
        }
    }
    
    @Override
    public void unsetStCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualConnectorPropertiesImpl.STCXN$2, 0);
        }
    }
    
    @Override
    public CTConnection getEndCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnection target = null;
            target = (CTConnection)this.get_store().find_element_user(CTNonVisualConnectorPropertiesImpl.ENDCXN$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEndCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualConnectorPropertiesImpl.ENDCXN$4) != 0;
        }
    }
    
    @Override
    public void setEndCxn(final CTConnection endCxn) {
        this.generatedSetterHelperImpl(endCxn, CTNonVisualConnectorPropertiesImpl.ENDCXN$4, 0, (short)1);
    }
    
    @Override
    public CTConnection addNewEndCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnection target = null;
            target = (CTConnection)this.get_store().add_element_user(CTNonVisualConnectorPropertiesImpl.ENDCXN$4);
            return target;
        }
    }
    
    @Override
    public void unsetEndCxn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualConnectorPropertiesImpl.ENDCXN$4, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTNonVisualConnectorPropertiesImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTNonVisualConnectorPropertiesImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNonVisualConnectorPropertiesImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTNonVisualConnectorPropertiesImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualConnectorPropertiesImpl.EXTLST$6, 0);
        }
    }
    
    static {
        CXNSPLOCKS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cxnSpLocks");
        STCXN$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "stCxn");
        ENDCXN$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "endCxn");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    }
}
