// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtContentBlock;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtEndPr;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtBlock;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSdtBlockImpl extends XmlComplexContentImpl implements CTSdtBlock
{
    private static final long serialVersionUID = 1L;
    private static final QName SDTPR$0;
    private static final QName SDTENDPR$2;
    private static final QName SDTCONTENT$4;
    
    public CTSdtBlockImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSdtPr getSdtPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtPr target = null;
            target = (CTSdtPr)this.get_store().find_element_user(CTSdtBlockImpl.SDTPR$0, 0);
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
            return this.get_store().count_elements(CTSdtBlockImpl.SDTPR$0) != 0;
        }
    }
    
    @Override
    public void setSdtPr(final CTSdtPr sdtPr) {
        this.generatedSetterHelperImpl(sdtPr, CTSdtBlockImpl.SDTPR$0, 0, (short)1);
    }
    
    @Override
    public CTSdtPr addNewSdtPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtPr target = null;
            target = (CTSdtPr)this.get_store().add_element_user(CTSdtBlockImpl.SDTPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetSdtPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtBlockImpl.SDTPR$0, 0);
        }
    }
    
    @Override
    public CTSdtEndPr getSdtEndPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtEndPr target = null;
            target = (CTSdtEndPr)this.get_store().find_element_user(CTSdtBlockImpl.SDTENDPR$2, 0);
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
            return this.get_store().count_elements(CTSdtBlockImpl.SDTENDPR$2) != 0;
        }
    }
    
    @Override
    public void setSdtEndPr(final CTSdtEndPr sdtEndPr) {
        this.generatedSetterHelperImpl(sdtEndPr, CTSdtBlockImpl.SDTENDPR$2, 0, (short)1);
    }
    
    @Override
    public CTSdtEndPr addNewSdtEndPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtEndPr target = null;
            target = (CTSdtEndPr)this.get_store().add_element_user(CTSdtBlockImpl.SDTENDPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetSdtEndPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtBlockImpl.SDTENDPR$2, 0);
        }
    }
    
    @Override
    public CTSdtContentBlock getSdtContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtContentBlock target = null;
            target = (CTSdtContentBlock)this.get_store().find_element_user(CTSdtBlockImpl.SDTCONTENT$4, 0);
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
            return this.get_store().count_elements(CTSdtBlockImpl.SDTCONTENT$4) != 0;
        }
    }
    
    @Override
    public void setSdtContent(final CTSdtContentBlock sdtContent) {
        this.generatedSetterHelperImpl(sdtContent, CTSdtBlockImpl.SDTCONTENT$4, 0, (short)1);
    }
    
    @Override
    public CTSdtContentBlock addNewSdtContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtContentBlock target = null;
            target = (CTSdtContentBlock)this.get_store().add_element_user(CTSdtBlockImpl.SDTCONTENT$4);
            return target;
        }
    }
    
    @Override
    public void unsetSdtContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtBlockImpl.SDTCONTENT$4, 0);
        }
    }
    
    static {
        SDTPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtPr");
        SDTENDPR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtEndPr");
        SDTCONTENT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtContent");
    }
}
