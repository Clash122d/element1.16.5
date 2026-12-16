// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStyle;
import java.util.List;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLatentStyles;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocDefaults;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStyles;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStylesImpl extends XmlComplexContentImpl implements CTStyles
{
    private static final long serialVersionUID = 1L;
    private static final QName DOCDEFAULTS$0;
    private static final QName LATENTSTYLES$2;
    private static final QName STYLE$4;
    
    public CTStylesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDocDefaults getDocDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocDefaults target = null;
            target = (CTDocDefaults)this.get_store().find_element_user(CTStylesImpl.DOCDEFAULTS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesImpl.DOCDEFAULTS$0) != 0;
        }
    }
    
    @Override
    public void setDocDefaults(final CTDocDefaults docDefaults) {
        this.generatedSetterHelperImpl(docDefaults, CTStylesImpl.DOCDEFAULTS$0, 0, (short)1);
    }
    
    @Override
    public CTDocDefaults addNewDocDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocDefaults target = null;
            target = (CTDocDefaults)this.get_store().add_element_user(CTStylesImpl.DOCDEFAULTS$0);
            return target;
        }
    }
    
    @Override
    public void unsetDocDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesImpl.DOCDEFAULTS$0, 0);
        }
    }
    
    @Override
    public CTLatentStyles getLatentStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLatentStyles target = null;
            target = (CTLatentStyles)this.get_store().find_element_user(CTStylesImpl.LATENTSTYLES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLatentStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesImpl.LATENTSTYLES$2) != 0;
        }
    }
    
    @Override
    public void setLatentStyles(final CTLatentStyles latentStyles) {
        this.generatedSetterHelperImpl(latentStyles, CTStylesImpl.LATENTSTYLES$2, 0, (short)1);
    }
    
    @Override
    public CTLatentStyles addNewLatentStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLatentStyles target = null;
            target = (CTLatentStyles)this.get_store().add_element_user(CTStylesImpl.LATENTSTYLES$2);
            return target;
        }
    }
    
    @Override
    public void unsetLatentStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesImpl.LATENTSTYLES$2, 0);
        }
    }
    
    @Override
    public List<CTStyle> getStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class StyleList extends AbstractList<CTStyle>
            {
                @Override
                public CTStyle get(final int i) {
                    return CTStylesImpl.this.getStyleArray(i);
                }
                
                @Override
                public CTStyle set(final int i, final CTStyle o) {
                    final CTStyle old = CTStylesImpl.this.getStyleArray(i);
                    CTStylesImpl.this.setStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTStyle o) {
                    CTStylesImpl.this.insertNewStyle(i).set(o);
                }
                
                @Override
                public CTStyle remove(final int i) {
                    final CTStyle old = CTStylesImpl.this.getStyleArray(i);
                    CTStylesImpl.this.removeStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTStylesImpl.this.sizeOfStyleArray();
                }
            }
            return new StyleList();
        }
    }
    
    @Override
    public CTStyle[] getStyleArray() {
        return this.getXmlObjectArray(CTStylesImpl.STYLE$4, new CTStyle[0]);
    }
    
    @Override
    public CTStyle getStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyle target = null;
            target = (CTStyle)this.get_store().find_element_user(CTStylesImpl.STYLE$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesImpl.STYLE$4);
        }
    }
    
    @Override
    public void setStyleArray(final CTStyle[] styleArray) {
        this.check_orphaned();
        this.arraySetterHelper(styleArray, CTStylesImpl.STYLE$4);
    }
    
    @Override
    public void setStyleArray(final int i, final CTStyle style) {
        this.generatedSetterHelperImpl(style, CTStylesImpl.STYLE$4, i, (short)2);
    }
    
    @Override
    public CTStyle insertNewStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyle target = null;
            target = (CTStyle)this.get_store().insert_element_user(CTStylesImpl.STYLE$4, i);
            return target;
        }
    }
    
    @Override
    public CTStyle addNewStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyle target = null;
            target = (CTStyle)this.get_store().add_element_user(CTStylesImpl.STYLE$4);
            return target;
        }
    }
    
    @Override
    public void removeStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesImpl.STYLE$4, i);
        }
    }
    
    static {
        DOCDEFAULTS$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docDefaults");
        LATENTSTYLES$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "latentStyles");
        STYLE$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "style");
    }
}
