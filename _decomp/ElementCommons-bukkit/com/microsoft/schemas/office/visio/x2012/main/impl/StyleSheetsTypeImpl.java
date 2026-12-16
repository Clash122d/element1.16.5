// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.StyleSheetType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.StyleSheetsType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class StyleSheetsTypeImpl extends XmlComplexContentImpl implements StyleSheetsType
{
    private static final long serialVersionUID = 1L;
    private static final QName STYLESHEET$0;
    
    public StyleSheetsTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<StyleSheetType> getStyleSheetList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class StyleSheetList extends AbstractList<StyleSheetType>
            {
                @Override
                public StyleSheetType get(final int i) {
                    return StyleSheetsTypeImpl.this.getStyleSheetArray(i);
                }
                
                @Override
                public StyleSheetType set(final int i, final StyleSheetType o) {
                    final StyleSheetType old = StyleSheetsTypeImpl.this.getStyleSheetArray(i);
                    StyleSheetsTypeImpl.this.setStyleSheetArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final StyleSheetType o) {
                    StyleSheetsTypeImpl.this.insertNewStyleSheet(i).set(o);
                }
                
                @Override
                public StyleSheetType remove(final int i) {
                    final StyleSheetType old = StyleSheetsTypeImpl.this.getStyleSheetArray(i);
                    StyleSheetsTypeImpl.this.removeStyleSheet(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return StyleSheetsTypeImpl.this.sizeOfStyleSheetArray();
                }
            }
            return new StyleSheetList();
        }
    }
    
    @Override
    public StyleSheetType[] getStyleSheetArray() {
        return this.getXmlObjectArray(StyleSheetsTypeImpl.STYLESHEET$0, new StyleSheetType[0]);
    }
    
    @Override
    public StyleSheetType getStyleSheetArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            StyleSheetType target = null;
            target = (StyleSheetType)this.get_store().find_element_user(StyleSheetsTypeImpl.STYLESHEET$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfStyleSheetArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(StyleSheetsTypeImpl.STYLESHEET$0);
        }
    }
    
    @Override
    public void setStyleSheetArray(final StyleSheetType[] styleSheetArray) {
        this.check_orphaned();
        this.arraySetterHelper(styleSheetArray, StyleSheetsTypeImpl.STYLESHEET$0);
    }
    
    @Override
    public void setStyleSheetArray(final int i, final StyleSheetType styleSheet) {
        this.generatedSetterHelperImpl(styleSheet, StyleSheetsTypeImpl.STYLESHEET$0, i, (short)2);
    }
    
    @Override
    public StyleSheetType insertNewStyleSheet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            StyleSheetType target = null;
            target = (StyleSheetType)this.get_store().insert_element_user(StyleSheetsTypeImpl.STYLESHEET$0, i);
            return target;
        }
    }
    
    @Override
    public StyleSheetType addNewStyleSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            StyleSheetType target = null;
            target = (StyleSheetType)this.get_store().add_element_user(StyleSheetsTypeImpl.STYLESHEET$0);
            return target;
        }
    }
    
    @Override
    public void removeStyleSheet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(StyleSheetsTypeImpl.STYLESHEET$0, i);
        }
    }
    
    static {
        STYLESHEET$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "StyleSheet");
    }
}
