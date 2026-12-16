// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRubyContent;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRubyPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRuby;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRubyImpl extends XmlComplexContentImpl implements CTRuby
{
    private static final long serialVersionUID = 1L;
    private static final QName RUBYPR$0;
    private static final QName RT$2;
    private static final QName RUBYBASE$4;
    
    public CTRubyImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRubyPr getRubyPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyPr target = null;
            target = (CTRubyPr)this.get_store().find_element_user(CTRubyImpl.RUBYPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRubyPr(final CTRubyPr rubyPr) {
        this.generatedSetterHelperImpl(rubyPr, CTRubyImpl.RUBYPR$0, 0, (short)1);
    }
    
    @Override
    public CTRubyPr addNewRubyPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyPr target = null;
            target = (CTRubyPr)this.get_store().add_element_user(CTRubyImpl.RUBYPR$0);
            return target;
        }
    }
    
    @Override
    public CTRubyContent getRt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyContent target = null;
            target = (CTRubyContent)this.get_store().find_element_user(CTRubyImpl.RT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRt(final CTRubyContent rt) {
        this.generatedSetterHelperImpl(rt, CTRubyImpl.RT$2, 0, (short)1);
    }
    
    @Override
    public CTRubyContent addNewRt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyContent target = null;
            target = (CTRubyContent)this.get_store().add_element_user(CTRubyImpl.RT$2);
            return target;
        }
    }
    
    @Override
    public CTRubyContent getRubyBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyContent target = null;
            target = (CTRubyContent)this.get_store().find_element_user(CTRubyImpl.RUBYBASE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRubyBase(final CTRubyContent rubyBase) {
        this.generatedSetterHelperImpl(rubyBase, CTRubyImpl.RUBYBASE$4, 0, (short)1);
    }
    
    @Override
    public CTRubyContent addNewRubyBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRubyContent target = null;
            target = (CTRubyContent)this.get_store().add_element_user(CTRubyImpl.RUBYBASE$4);
            return target;
        }
    }
    
    static {
        RUBYPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rubyPr");
        RT$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rt");
        RUBYBASE$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rubyBase");
    }
}
