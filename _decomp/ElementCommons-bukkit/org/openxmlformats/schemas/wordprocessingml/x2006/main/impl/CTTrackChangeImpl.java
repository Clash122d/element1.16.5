// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChange;

public class CTTrackChangeImpl extends CTMarkupImpl implements CTTrackChange
{
    private static final long serialVersionUID = 1L;
    private static final QName AUTHOR$0;
    private static final QName DATE$2;
    
    public CTTrackChangeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getAuthor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTrackChangeImpl.AUTHOR$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetAuthor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTTrackChangeImpl.AUTHOR$0);
            return target;
        }
    }
    
    @Override
    public void setAuthor(final String author) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTrackChangeImpl.AUTHOR$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTrackChangeImpl.AUTHOR$0);
            }
            target.setStringValue(author);
        }
    }
    
    @Override
    public void xsetAuthor(final STString author) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTTrackChangeImpl.AUTHOR$0);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTTrackChangeImpl.AUTHOR$0);
            }
            target.set(author);
        }
    }
    
    @Override
    public Calendar getDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTrackChangeImpl.DATE$2);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public STDateTime xgetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDateTime target = null;
            target = (STDateTime)this.get_store().find_attribute_user(CTTrackChangeImpl.DATE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTrackChangeImpl.DATE$2) != null;
        }
    }
    
    @Override
    public void setDate(final Calendar date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTrackChangeImpl.DATE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTrackChangeImpl.DATE$2);
            }
            target.setCalendarValue(date);
        }
    }
    
    @Override
    public void xsetDate(final STDateTime date) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDateTime target = null;
            target = (STDateTime)this.get_store().find_attribute_user(CTTrackChangeImpl.DATE$2);
            if (target == null) {
                target = (STDateTime)this.get_store().add_attribute_user(CTTrackChangeImpl.DATE$2);
            }
            target.set((XmlObject)date);
        }
    }
    
    @Override
    public void unsetDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTrackChangeImpl.DATE$2);
        }
    }
    
    static {
        AUTHOR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "author");
        DATE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "date");
    }
}
