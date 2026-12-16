// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBodyProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextBodyImpl extends XmlComplexContentImpl implements CTTextBody
{
    private static final long serialVersionUID = 1L;
    private static final QName BODYPR$0;
    private static final QName LSTSTYLE$2;
    private static final QName P$4;
    
    public CTTextBodyImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextBodyProperties getBodyPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBodyProperties target = null;
            target = (CTTextBodyProperties)this.get_store().find_element_user(CTTextBodyImpl.BODYPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setBodyPr(final CTTextBodyProperties bodyPr) {
        this.generatedSetterHelperImpl(bodyPr, CTTextBodyImpl.BODYPR$0, 0, (short)1);
    }
    
    @Override
    public CTTextBodyProperties addNewBodyPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBodyProperties target = null;
            target = (CTTextBodyProperties)this.get_store().add_element_user(CTTextBodyImpl.BODYPR$0);
            return target;
        }
    }
    
    @Override
    public CTTextListStyle getLstStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().find_element_user(CTTextBodyImpl.LSTSTYLE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLstStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextBodyImpl.LSTSTYLE$2) != 0;
        }
    }
    
    @Override
    public void setLstStyle(final CTTextListStyle lstStyle) {
        this.generatedSetterHelperImpl(lstStyle, CTTextBodyImpl.LSTSTYLE$2, 0, (short)1);
    }
    
    @Override
    public CTTextListStyle addNewLstStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().add_element_user(CTTextBodyImpl.LSTSTYLE$2);
            return target;
        }
    }
    
    @Override
    public void unsetLstStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyImpl.LSTSTYLE$2, 0);
        }
    }
    
    @Override
    public List<CTTextParagraph> getPList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PList extends AbstractList<CTTextParagraph>
            {
                @Override
                public CTTextParagraph get(final int i) {
                    return CTTextBodyImpl.this.getPArray(i);
                }
                
                @Override
                public CTTextParagraph set(final int i, final CTTextParagraph o) {
                    final CTTextParagraph old = CTTextBodyImpl.this.getPArray(i);
                    CTTextBodyImpl.this.setPArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextParagraph o) {
                    CTTextBodyImpl.this.insertNewP(i).set(o);
                }
                
                @Override
                public CTTextParagraph remove(final int i) {
                    final CTTextParagraph old = CTTextBodyImpl.this.getPArray(i);
                    CTTextBodyImpl.this.removeP(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTextBodyImpl.this.sizeOfPArray();
                }
            }
            return new PList();
        }
    }
    
    @Override
    public CTTextParagraph[] getPArray() {
        return this.getXmlObjectArray(CTTextBodyImpl.P$4, new CTTextParagraph[0]);
    }
    
    @Override
    public CTTextParagraph getPArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraph target = null;
            target = (CTTextParagraph)this.get_store().find_element_user(CTTextBodyImpl.P$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextBodyImpl.P$4);
        }
    }
    
    @Override
    public void setPArray(final CTTextParagraph[] pArray) {
        this.check_orphaned();
        this.arraySetterHelper(pArray, CTTextBodyImpl.P$4);
    }
    
    @Override
    public void setPArray(final int i, final CTTextParagraph p) {
        this.generatedSetterHelperImpl(p, CTTextBodyImpl.P$4, i, (short)2);
    }
    
    @Override
    public CTTextParagraph insertNewP(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraph target = null;
            target = (CTTextParagraph)this.get_store().insert_element_user(CTTextBodyImpl.P$4, i);
            return target;
        }
    }
    
    @Override
    public CTTextParagraph addNewP() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraph target = null;
            target = (CTTextParagraph)this.get_store().add_element_user(CTTextBodyImpl.P$4);
            return target;
        }
    }
    
    @Override
    public void removeP(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyImpl.P$4, i);
        }
    }
    
    static {
        BODYPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "bodyPr");
        LSTSTYLE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lstStyle");
        P$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "p");
    }
}
