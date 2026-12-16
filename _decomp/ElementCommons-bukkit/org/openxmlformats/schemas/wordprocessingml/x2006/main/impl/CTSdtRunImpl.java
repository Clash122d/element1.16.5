// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtContentRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtEndPr;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtRun;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSdtRunImpl extends XmlComplexContentImpl implements CTSdtRun
{
    private static final long serialVersionUID = 1L;
    private static final QName SDTPR$0;
    private static final QName SDTENDPR$2;
    private static final QName SDTCONTENT$4;
    
    public CTSdtRunImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSdtPr getSdtPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtPr target = null;
            target = (CTSdtPr)this.get_store().find_element_user(CTSdtRunImpl.SDTPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSdtPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtRunImpl.SDTPR$0) != 0;
        }
    }
    
    @Override
    public void setSdtPr(final CTSdtPr sdtPr) {
        this.generatedSetterHelperImpl(sdtPr, CTSdtRunImpl.SDTPR$0, 0, (short)1);
    }
    
    @Override
    public CTSdtPr addNewSdtPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtPr target = null;
            target = (CTSdtPr)this.get_store().add_element_user(CTSdtRunImpl.SDTPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetSdtPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtRunImpl.SDTPR$0, 0);
        }
    }
    
    @Override
    public CTSdtEndPr getSdtEndPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtEndPr target = null;
            target = (CTSdtEndPr)this.get_store().find_element_user(CTSdtRunImpl.SDTENDPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSdtEndPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtRunImpl.SDTENDPR$2) != 0;
        }
    }
    
    @Override
    public void setSdtEndPr(final CTSdtEndPr sdtEndPr) {
        this.generatedSetterHelperImpl(sdtEndPr, CTSdtRunImpl.SDTENDPR$2, 0, (short)1);
    }
    
    @Override
    public CTSdtEndPr addNewSdtEndPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtEndPr target = null;
            target = (CTSdtEndPr)this.get_store().add_element_user(CTSdtRunImpl.SDTENDPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetSdtEndPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtRunImpl.SDTENDPR$2, 0);
        }
    }
    
    @Override
    public CTSdtContentRun getSdtContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtContentRun target = null;
            target = (CTSdtContentRun)this.get_store().find_element_user(CTSdtRunImpl.SDTCONTENT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSdtContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtRunImpl.SDTCONTENT$4) != 0;
        }
    }
    
    @Override
    public void setSdtContent(final CTSdtContentRun sdtContent) {
        this.generatedSetterHelperImpl(sdtContent, CTSdtRunImpl.SDTCONTENT$4, 0, (short)1);
    }
    
    @Override
    public CTSdtContentRun addNewSdtContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtContentRun target = null;
            target = (CTSdtContentRun)this.get_store().add_element_user(CTSdtRunImpl.SDTCONTENT$4);
            return target;
        }
    }
    
    @Override
    public void unsetSdtContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtRunImpl.SDTCONTENT$4, 0);
        }
    }
    
    static {
        SDTPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtPr");
        SDTENDPR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtEndPr");
        SDTCONTENT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtContent");
    }
}
