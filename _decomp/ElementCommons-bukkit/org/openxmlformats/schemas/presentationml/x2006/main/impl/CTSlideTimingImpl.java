// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.presentationml.x2006.main.CTBuildList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTimeNodeList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTiming;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideTimingImpl extends XmlComplexContentImpl implements CTSlideTiming
{
    private static final long serialVersionUID = 1L;
    private static final QName TNLST$0;
    private static final QName BLDLST$2;
    private static final QName EXTLST$4;
    
    public CTSlideTimingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTimeNodeList getTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeNodeList target = null;
            target = (CTTimeNodeList)this.get_store().find_element_user(CTSlideTimingImpl.TNLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideTimingImpl.TNLST$0) != 0;
        }
    }
    
    @Override
    public void setTnLst(final CTTimeNodeList tnLst) {
        this.generatedSetterHelperImpl(tnLst, CTSlideTimingImpl.TNLST$0, 0, (short)1);
    }
    
    @Override
    public CTTimeNodeList addNewTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeNodeList target = null;
            target = (CTTimeNodeList)this.get_store().add_element_user(CTSlideTimingImpl.TNLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetTnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideTimingImpl.TNLST$0, 0);
        }
    }
    
    @Override
    public CTBuildList getBldLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBuildList target = null;
            target = (CTBuildList)this.get_store().find_element_user(CTSlideTimingImpl.BLDLST$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBldLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideTimingImpl.BLDLST$2) != 0;
        }
    }
    
    @Override
    public void setBldLst(final CTBuildList bldLst) {
        this.generatedSetterHelperImpl((XmlObject)bldLst, CTSlideTimingImpl.BLDLST$2, 0, (short)1);
    }
    
    @Override
    public CTBuildList addNewBldLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBuildList target = null;
            target = (CTBuildList)this.get_store().add_element_user(CTSlideTimingImpl.BLDLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetBldLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideTimingImpl.BLDLST$2, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTSlideTimingImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTSlideTimingImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSlideTimingImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTSlideTimingImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideTimingImpl.EXTLST$4, 0);
        }
    }
    
    static {
        TNLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "tnLst");
        BLDLST$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "bldLst");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
    }
}
