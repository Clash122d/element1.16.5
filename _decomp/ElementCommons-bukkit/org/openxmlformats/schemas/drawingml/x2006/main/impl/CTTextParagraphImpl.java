// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextField;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextLineBreak;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRegularTextRun;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextParagraphImpl extends XmlComplexContentImpl implements CTTextParagraph
{
    private static final long serialVersionUID = 1L;
    private static final QName PPR$0;
    private static final QName R$2;
    private static final QName BR$4;
    private static final QName FLD$6;
    private static final QName ENDPARARPR$8;
    
    public CTTextParagraphImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextParagraphProperties getPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextParagraphImpl.PPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphImpl.PPR$0) != 0;
        }
    }
    
    @Override
    public void setPPr(final CTTextParagraphProperties pPr) {
        this.generatedSetterHelperImpl(pPr, CTTextParagraphImpl.PPR$0, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextParagraphImpl.PPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphImpl.PPR$0, 0);
        }
    }
    
    @Override
    public List<CTRegularTextRun> getRList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RList extends AbstractList<CTRegularTextRun>
            {
                @Override
                public CTRegularTextRun get(final int i) {
                    return CTTextParagraphImpl.this.getRArray(i);
                }
                
                @Override
                public CTRegularTextRun set(final int i, final CTRegularTextRun o) {
                    final CTRegularTextRun old = CTTextParagraphImpl.this.getRArray(i);
                    CTTextParagraphImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRegularTextRun o) {
                    CTTextParagraphImpl.this.insertNewR(i).set(o);
                }
                
                @Override
                public CTRegularTextRun remove(final int i) {
                    final CTRegularTextRun old = CTTextParagraphImpl.this.getRArray(i);
                    CTTextParagraphImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTextParagraphImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTRegularTextRun[] getRArray() {
        return this.getXmlObjectArray(CTTextParagraphImpl.R$2, new CTRegularTextRun[0]);
    }
    
    @Override
    public CTRegularTextRun getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRegularTextRun target = null;
            target = (CTRegularTextRun)this.get_store().find_element_user(CTTextParagraphImpl.R$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphImpl.R$2);
        }
    }
    
    @Override
    public void setRArray(final CTRegularTextRun[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper(rArray, CTTextParagraphImpl.R$2);
    }
    
    @Override
    public void setRArray(final int i, final CTRegularTextRun r) {
        this.generatedSetterHelperImpl(r, CTTextParagraphImpl.R$2, i, (short)2);
    }
    
    @Override
    public CTRegularTextRun insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRegularTextRun target = null;
            target = (CTRegularTextRun)this.get_store().insert_element_user(CTTextParagraphImpl.R$2, i);
            return target;
        }
    }
    
    @Override
    public CTRegularTextRun addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRegularTextRun target = null;
            target = (CTRegularTextRun)this.get_store().add_element_user(CTTextParagraphImpl.R$2);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphImpl.R$2, i);
        }
    }
    
    @Override
    public List<CTTextLineBreak> getBrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BrList extends AbstractList<CTTextLineBreak>
            {
                @Override
                public CTTextLineBreak get(final int i) {
                    return CTTextParagraphImpl.this.getBrArray(i);
                }
                
                @Override
                public CTTextLineBreak set(final int i, final CTTextLineBreak o) {
                    final CTTextLineBreak old = CTTextParagraphImpl.this.getBrArray(i);
                    CTTextParagraphImpl.this.setBrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextLineBreak o) {
                    CTTextParagraphImpl.this.insertNewBr(i).set(o);
                }
                
                @Override
                public CTTextLineBreak remove(final int i) {
                    final CTTextLineBreak old = CTTextParagraphImpl.this.getBrArray(i);
                    CTTextParagraphImpl.this.removeBr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTextParagraphImpl.this.sizeOfBrArray();
                }
            }
            return new BrList();
        }
    }
    
    @Override
    public CTTextLineBreak[] getBrArray() {
        return this.getXmlObjectArray(CTTextParagraphImpl.BR$4, new CTTextLineBreak[0]);
    }
    
    @Override
    public CTTextLineBreak getBrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextLineBreak target = null;
            target = (CTTextLineBreak)this.get_store().find_element_user(CTTextParagraphImpl.BR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphImpl.BR$4);
        }
    }
    
    @Override
    public void setBrArray(final CTTextLineBreak[] brArray) {
        this.check_orphaned();
        this.arraySetterHelper(brArray, CTTextParagraphImpl.BR$4);
    }
    
    @Override
    public void setBrArray(final int i, final CTTextLineBreak br) {
        this.generatedSetterHelperImpl(br, CTTextParagraphImpl.BR$4, i, (short)2);
    }
    
    @Override
    public CTTextLineBreak insertNewBr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextLineBreak target = null;
            target = (CTTextLineBreak)this.get_store().insert_element_user(CTTextParagraphImpl.BR$4, i);
            return target;
        }
    }
    
    @Override
    public CTTextLineBreak addNewBr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextLineBreak target = null;
            target = (CTTextLineBreak)this.get_store().add_element_user(CTTextParagraphImpl.BR$4);
            return target;
        }
    }
    
    @Override
    public void removeBr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphImpl.BR$4, i);
        }
    }
    
    @Override
    public List<CTTextField> getFldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FldList extends AbstractList<CTTextField>
            {
                @Override
                public CTTextField get(final int i) {
                    return CTTextParagraphImpl.this.getFldArray(i);
                }
                
                @Override
                public CTTextField set(final int i, final CTTextField o) {
                    final CTTextField old = CTTextParagraphImpl.this.getFldArray(i);
                    CTTextParagraphImpl.this.setFldArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextField o) {
                    CTTextParagraphImpl.this.insertNewFld(i).set(o);
                }
                
                @Override
                public CTTextField remove(final int i) {
                    final CTTextField old = CTTextParagraphImpl.this.getFldArray(i);
                    CTTextParagraphImpl.this.removeFld(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTextParagraphImpl.this.sizeOfFldArray();
                }
            }
            return new FldList();
        }
    }
    
    @Override
    public CTTextField[] getFldArray() {
        return this.getXmlObjectArray(CTTextParagraphImpl.FLD$6, new CTTextField[0]);
    }
    
    @Override
    public CTTextField getFldArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextField target = null;
            target = (CTTextField)this.get_store().find_element_user(CTTextParagraphImpl.FLD$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFldArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphImpl.FLD$6);
        }
    }
    
    @Override
    public void setFldArray(final CTTextField[] fldArray) {
        this.check_orphaned();
        this.arraySetterHelper(fldArray, CTTextParagraphImpl.FLD$6);
    }
    
    @Override
    public void setFldArray(final int i, final CTTextField fld) {
        this.generatedSetterHelperImpl(fld, CTTextParagraphImpl.FLD$6, i, (short)2);
    }
    
    @Override
    public CTTextField insertNewFld(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextField target = null;
            target = (CTTextField)this.get_store().insert_element_user(CTTextParagraphImpl.FLD$6, i);
            return target;
        }
    }
    
    @Override
    public CTTextField addNewFld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextField target = null;
            target = (CTTextField)this.get_store().add_element_user(CTTextParagraphImpl.FLD$6);
            return target;
        }
    }
    
    @Override
    public void removeFld(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphImpl.FLD$6, i);
        }
    }
    
    @Override
    public CTTextCharacterProperties getEndParaRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().find_element_user(CTTextParagraphImpl.ENDPARARPR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEndParaRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphImpl.ENDPARARPR$8) != 0;
        }
    }
    
    @Override
    public void setEndParaRPr(final CTTextCharacterProperties endParaRPr) {
        this.generatedSetterHelperImpl(endParaRPr, CTTextParagraphImpl.ENDPARARPR$8, 0, (short)1);
    }
    
    @Override
    public CTTextCharacterProperties addNewEndParaRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().add_element_user(CTTextParagraphImpl.ENDPARARPR$8);
            return target;
        }
    }
    
    @Override
    public void unsetEndParaRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphImpl.ENDPARARPR$8, 0);
        }
    }
    
    static {
        PPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pPr");
        R$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "r");
        BR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "br");
        FLD$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fld");
        ENDPARARPR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "endParaRPr");
    }
}
