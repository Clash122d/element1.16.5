// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.openxmlformats.schemas.presentationml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesMaster;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNotesMasterImpl extends XmlComplexContentImpl implements CTNotesMaster
{
    private static final long serialVersionUID = 1L;
    private static final QName CSLD$0;
    private static final QName CLRMAP$2;
    private static final QName HF$4;
    private static final QName NOTESSTYLE$6;
    private static final QName EXTLST$8;
    
    public CTNotesMasterImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCommonSlideData getCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().find_element_user(CTNotesMasterImpl.CSLD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCSld(final CTCommonSlideData cSld) {
        this.generatedSetterHelperImpl(cSld, CTNotesMasterImpl.CSLD$0, 0, (short)1);
    }
    
    @Override
    public CTCommonSlideData addNewCSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommonSlideData target = null;
            target = (CTCommonSlideData)this.get_store().add_element_user(CTNotesMasterImpl.CSLD$0);
            return target;
        }
    }
    
    @Override
    public CTColorMapping getClrMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().find_element_user(CTNotesMasterImpl.CLRMAP$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setClrMap(final CTColorMapping clrMap) {
        this.generatedSetterHelperImpl(clrMap, CTNotesMasterImpl.CLRMAP$2, 0, (short)1);
    }
    
    @Override
    public CTColorMapping addNewClrMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().add_element_user(CTNotesMasterImpl.CLRMAP$2);
            return target;
        }
    }
    
    @Override
    public CTHeaderFooter getHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().find_element_user(CTNotesMasterImpl.HF$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNotesMasterImpl.HF$4) != 0;
        }
    }
    
    @Override
    public void setHf(final CTHeaderFooter hf) {
        this.generatedSetterHelperImpl(hf, CTNotesMasterImpl.HF$4, 0, (short)1);
    }
    
    @Override
    public CTHeaderFooter addNewHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().add_element_user(CTNotesMasterImpl.HF$4);
            return target;
        }
    }
    
    @Override
    public void unsetHf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNotesMasterImpl.HF$4, 0);
        }
    }
    
    @Override
    public CTTextListStyle getNotesStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().find_element_user(CTNotesMasterImpl.NOTESSTYLE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNotesStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNotesMasterImpl.NOTESSTYLE$6) != 0;
        }
    }
    
    @Override
    public void setNotesStyle(final CTTextListStyle notesStyle) {
        this.generatedSetterHelperImpl(notesStyle, CTNotesMasterImpl.NOTESSTYLE$6, 0, (short)1);
    }
    
    @Override
    public CTTextListStyle addNewNotesStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().add_element_user(CTNotesMasterImpl.NOTESSTYLE$6);
            return target;
        }
    }
    
    @Override
    public void unsetNotesStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNotesMasterImpl.NOTESSTYLE$6, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTNotesMasterImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTNotesMasterImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTNotesMasterImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTNotesMasterImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNotesMasterImpl.EXTLST$8, 0);
        }
    }
    
    static {
        CSLD$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cSld");
        CLRMAP$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "clrMap");
        HF$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "hf");
        NOTESSTYLE$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "notesStyle");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
    }
}
