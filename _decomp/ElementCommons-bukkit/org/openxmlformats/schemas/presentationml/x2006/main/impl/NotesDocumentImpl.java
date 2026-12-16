// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesSlide;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.NotesDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class NotesDocumentImpl extends XmlComplexContentImpl implements NotesDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName NOTES$0;
    
    public NotesDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNotesSlide getNotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNotesSlide target = null;
            target = (CTNotesSlide)this.get_store().find_element_user(NotesDocumentImpl.NOTES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNotes(final CTNotesSlide notes) {
        this.generatedSetterHelperImpl(notes, NotesDocumentImpl.NOTES$0, 0, (short)1);
    }
    
    @Override
    public CTNotesSlide addNewNotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNotesSlide target = null;
            target = (CTNotesSlide)this.get_store().add_element_user(NotesDocumentImpl.NOTES$0);
            return target;
        }
    }
    
    static {
        NOTES$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "notes");
    }
}
