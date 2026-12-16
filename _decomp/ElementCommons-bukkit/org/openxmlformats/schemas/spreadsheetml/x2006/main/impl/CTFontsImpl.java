// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFonts;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontsImpl extends XmlComplexContentImpl implements CTFonts
{
    private static final long serialVersionUID = 1L;
    private static final QName FONT$0;
    private static final QName COUNT$2;
    
    public CTFontsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFont> getFontList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FontList extends AbstractList<CTFont>
            {
                @Override
                public CTFont get(final int i) {
                    return CTFontsImpl.this.getFontArray(i);
                }
                
                @Override
                public CTFont set(final int i, final CTFont o) {
                    final CTFont old = CTFontsImpl.this.getFontArray(i);
                    CTFontsImpl.this.setFontArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFont o) {
                    CTFontsImpl.this.insertNewFont(i).set(o);
                }
                
                @Override
                public CTFont remove(final int i) {
                    final CTFont old = CTFontsImpl.this.getFontArray(i);
                    CTFontsImpl.this.removeFont(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontsImpl.this.sizeOfFontArray();
                }
            }
            return new FontList();
        }
    }
    
    @Override
    public CTFont[] getFontArray() {
        return this.getXmlObjectArray(CTFontsImpl.FONT$0, new CTFont[0]);
    }
    
    @Override
    public CTFont getFontArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFont target = null;
            target = (CTFont)this.get_store().find_element_user(CTFontsImpl.FONT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFontArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFontsImpl.FONT$0);
        }
    }
    
    @Override
    public void setFontArray(final CTFont[] fontArray) {
        this.check_orphaned();
        this.arraySetterHelper(fontArray, CTFontsImpl.FONT$0);
    }
    
    @Override
    public void setFontArray(final int i, final CTFont font) {
        this.generatedSetterHelperImpl(font, CTFontsImpl.FONT$0, i, (short)2);
    }
    
    @Override
    public CTFont insertNewFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFont target = null;
            target = (CTFont)this.get_store().insert_element_user(CTFontsImpl.FONT$0, i);
            return target;
        }
    }
    
    @Override
    public CTFont addNewFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFont target = null;
            target = (CTFont)this.get_store().add_element_user(CTFontsImpl.FONT$0);
            return target;
        }
    }
    
    @Override
    public void removeFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontsImpl.FONT$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.COUNT$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTFontsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTFontsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTFontsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.COUNT$2);
        }
    }
    
    static {
        FONT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "font");
        COUNT$2 = new QName("", "count");
    }
}
