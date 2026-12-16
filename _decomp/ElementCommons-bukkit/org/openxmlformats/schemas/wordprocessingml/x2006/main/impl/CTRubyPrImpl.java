// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLang;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHpsMeasure;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRubyAlign;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRubyPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRubyPrImpl extends XmlComplexContentImpl implements CTRubyPr
{
    private static final long serialVersionUID = 1L;
    private static final QName RUBYALIGN$0;
    private static final QName HPS$2;
    private static final QName HPSRAISE$4;
    private static final QName HPSBASETEXT$6;
    private static final QName LID$8;
    private static final QName DIRTY$10;
    
    public CTRubyPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRubyAlign getRubyAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyAlign target = null;
            target = (CTRubyAlign)this.get_store().find_element_user(CTRubyPrImpl.RUBYALIGN$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRubyAlign(final CTRubyAlign rubyAlign) {
        this.generatedSetterHelperImpl(rubyAlign, CTRubyPrImpl.RUBYALIGN$0, 0, (short)1);
    }
    
    @Override
    public CTRubyAlign addNewRubyAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyAlign target = null;
            target = (CTRubyAlign)this.get_store().add_element_user(CTRubyPrImpl.RUBYALIGN$0);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure getHps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTRubyPrImpl.HPS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setHps(final CTHpsMeasure hps) {
        this.generatedSetterHelperImpl(hps, CTRubyPrImpl.HPS$2, 0, (short)1);
    }
    
    @Override
    public CTHpsMeasure addNewHps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTRubyPrImpl.HPS$2);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure getHpsRaise() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTRubyPrImpl.HPSRAISE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setHpsRaise(final CTHpsMeasure hpsRaise) {
        this.generatedSetterHelperImpl(hpsRaise, CTRubyPrImpl.HPSRAISE$4, 0, (short)1);
    }
    
    @Override
    public CTHpsMeasure addNewHpsRaise() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTRubyPrImpl.HPSRAISE$4);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure getHpsBaseText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTRubyPrImpl.HPSBASETEXT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setHpsBaseText(final CTHpsMeasure hpsBaseText) {
        this.generatedSetterHelperImpl(hpsBaseText, CTRubyPrImpl.HPSBASETEXT$6, 0, (short)1);
    }
    
    @Override
    public CTHpsMeasure addNewHpsBaseText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTRubyPrImpl.HPSBASETEXT$6);
            return target;
        }
    }
    
    @Override
    public CTLang getLid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLang target = null;
            target = (CTLang)this.get_store().find_element_user(CTRubyPrImpl.LID$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLid(final CTLang lid) {
        this.generatedSetterHelperImpl(lid, CTRubyPrImpl.LID$8, 0, (short)1);
    }
    
    @Override
    public CTLang addNewLid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLang target = null;
            target = (CTLang)this.get_store().add_element_user(CTRubyPrImpl.LID$8);
            return target;
        }
    }
    
    @Override
    public CTOnOff getDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRubyPrImpl.DIRTY$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRubyPrImpl.DIRTY$10) != 0;
        }
    }
    
    @Override
    public void setDirty(final CTOnOff dirty) {
        this.generatedSetterHelperImpl(dirty, CTRubyPrImpl.DIRTY$10, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRubyPrImpl.DIRTY$10);
            return target;
        }
    }
    
    @Override
    public void unsetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRubyPrImpl.DIRTY$10, 0);
        }
    }
    
    static {
        RUBYALIGN$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rubyAlign");
        HPS$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hps");
        HPSRAISE$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hpsRaise");
        HPSBASETEXT$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hpsBaseText");
        LID$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lid");
        DIRTY$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dirty");
    }
}
