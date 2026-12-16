// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.STIndex;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTComment;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommentImpl extends XmlComplexContentImpl implements CTComment
{
    private static final long serialVersionUID = 1L;
    private static final QName POS$0;
    private static final QName TEXT$2;
    private static final QName EXTLST$4;
    private static final QName AUTHORID$6;
    private static final QName DT$8;
    private static final QName IDX$10;
    
    public CTCommentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPoint2D getPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().find_element_user(CTCommentImpl.POS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPos(final CTPoint2D pos) {
        this.generatedSetterHelperImpl(pos, CTCommentImpl.POS$0, 0, (short)1);
    }
    
    @Override
    public CTPoint2D addNewPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().add_element_user(CTCommentImpl.POS$0);
            return target;
        }
    }
    
    @Override
    public String getText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTCommentImpl.TEXT$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTCommentImpl.TEXT$2, 0);
            return target;
        }
    }
    
    @Override
    public void setText(final String text) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTCommentImpl.TEXT$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTCommentImpl.TEXT$2);
            }
            target.setStringValue(text);
        }
    }
    
    @Override
    public void xsetText(final XmlString text) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTCommentImpl.TEXT$2, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTCommentImpl.TEXT$2);
            }
            target.set(text);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTCommentImpl.EXTLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommentImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCommentImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTCommentImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommentImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public long getAuthorId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.AUTHORID$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetAuthorId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentImpl.AUTHORID$6);
            return target;
        }
    }
    
    @Override
    public void setAuthorId(final long authorId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.AUTHORID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentImpl.AUTHORID$6);
            }
            target.setLongValue(authorId);
        }
    }
    
    @Override
    public void xsetAuthorId(final XmlUnsignedInt authorId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentImpl.AUTHORID$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCommentImpl.AUTHORID$6);
            }
            target.set(authorId);
        }
    }
    
    @Override
    public Calendar getDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.DT$8);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTCommentImpl.DT$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCommentImpl.DT$8) != null;
        }
    }
    
    @Override
    public void setDt(final Calendar dt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.DT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentImpl.DT$8);
            }
            target.setCalendarValue(dt);
        }
    }
    
    @Override
    public void xsetDt(final XmlDateTime dt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTCommentImpl.DT$8);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_attribute_user(CTCommentImpl.DT$8);
            }
            target.set(dt);
        }
    }
    
    @Override
    public void unsetDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCommentImpl.DT$8);
        }
    }
    
    @Override
    public long getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.IDX$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STIndex xgetIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STIndex target = null;
            target = (STIndex)this.get_store().find_attribute_user(CTCommentImpl.IDX$10);
            return target;
        }
    }
    
    @Override
    public void setIdx(final long idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.IDX$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentImpl.IDX$10);
            }
            target.setLongValue(idx);
        }
    }
    
    @Override
    public void xsetIdx(final STIndex idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STIndex target = null;
            target = (STIndex)this.get_store().find_attribute_user(CTCommentImpl.IDX$10);
            if (target == null) {
                target = (STIndex)this.get_store().add_attribute_user(CTCommentImpl.IDX$10);
            }
            target.set((XmlObject)idx);
        }
    }
    
    static {
        POS$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "pos");
        TEXT$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "text");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        AUTHORID$6 = new QName("", "authorId");
        DT$8 = new QName("", "dt");
        IDX$10 = new QName("", "idx");
    }
}
