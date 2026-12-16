// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesMasterIdListEntry;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesMasterIdList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNotesMasterIdListImpl extends XmlComplexContentImpl implements CTNotesMasterIdList
{
    private static final long serialVersionUID = 1L;
    private static final QName NOTESMASTERID$0;
    
    public CTNotesMasterIdListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNotesMasterIdListEntry getNotesMasterId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNotesMasterIdListEntry target = null;
            target = (CTNotesMasterIdListEntry)this.get_store().find_element_user(CTNotesMasterIdListImpl.NOTESMASTERID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNotesMasterId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNotesMasterIdListImpl.NOTESMASTERID$0) != 0;
        }
    }
    
    @Override
    public void setNotesMasterId(final CTNotesMasterIdListEntry notesMasterId) {
        this.generatedSetterHelperImpl(notesMasterId, CTNotesMasterIdListImpl.NOTESMASTERID$0, 0, (short)1);
    }
    
    @Override
    public CTNotesMasterIdListEntry addNewNotesMasterId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNotesMasterIdListEntry target = null;
            target = (CTNotesMasterIdListEntry)this.get_store().add_element_user(CTNotesMasterIdListImpl.NOTESMASTERID$0);
            return target;
        }
    }
    
    @Override
    public void unsetNotesMasterId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNotesMasterIdListImpl.NOTESMASTERID$0, 0);
        }
    }
    
    static {
        NOTESMASTERID$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "notesMasterId");
    }
}
