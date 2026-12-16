// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCommentPr;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComment;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommentImpl extends XmlComplexContentImpl implements CTComment
{
    private static final long serialVersionUID = 1L;
    private static final QName TEXT$0;
    private static final QName COMMENTPR$2;
    private static final QName REF$4;
    private static final QName AUTHORID$6;
    private static final QName GUID$8;
    private static final QName SHAPEID$10;
    
    public CTCommentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRst getText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRst target = null;
            target = (CTRst)this.get_store().find_element_user(CTCommentImpl.TEXT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setText(final CTRst text) {
        this.generatedSetterHelperImpl(text, CTCommentImpl.TEXT$0, 0, (short)1);
    }
    
    @Override
    public CTRst addNewText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRst target = null;
            target = (CTRst)this.get_store().add_element_user(CTCommentImpl.TEXT$0);
            return target;
        }
    }
    
    @Override
    public CTCommentPr getCommentPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentPr target = null;
            target = (CTCommentPr)this.get_store().find_element_user(CTCommentImpl.COMMENTPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCommentPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommentImpl.COMMENTPR$2) != 0;
        }
    }
    
    @Override
    public void setCommentPr(final CTCommentPr commentPr) {
        this.generatedSetterHelperImpl((XmlObject)commentPr, CTCommentImpl.COMMENTPR$2, 0, (short)1);
    }
    
    @Override
    public CTCommentPr addNewCommentPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentPr target = null;
            target = (CTCommentPr)this.get_store().add_element_user(CTCommentImpl.COMMENTPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetCommentPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommentImpl.COMMENTPR$2, 0);
        }
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.REF$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTCommentImpl.REF$4);
            return target;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.REF$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentImpl.REF$4);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTCommentImpl.REF$4);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTCommentImpl.REF$4);
            }
            target.set(ref);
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
    public String getGuid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.GUID$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetGuid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTCommentImpl.GUID$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetGuid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCommentImpl.GUID$8) != null;
        }
    }
    
    @Override
    public void setGuid(final String guid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.GUID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentImpl.GUID$8);
            }
            target.setStringValue(guid);
        }
    }
    
    @Override
    public void xsetGuid(final STGuid guid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTCommentImpl.GUID$8);
            if (target == null) {
                target = (STGuid)this.get_store().add_attribute_user(CTCommentImpl.GUID$8);
            }
            target.set(guid);
        }
    }
    
    @Override
    public void unsetGuid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCommentImpl.GUID$8);
        }
    }
    
    @Override
    public long getShapeId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.SHAPEID$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetShapeId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentImpl.SHAPEID$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetShapeId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCommentImpl.SHAPEID$10) != null;
        }
    }
    
    @Override
    public void setShapeId(final long shapeId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentImpl.SHAPEID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentImpl.SHAPEID$10);
            }
            target.setLongValue(shapeId);
        }
    }
    
    @Override
    public void xsetShapeId(final XmlUnsignedInt shapeId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentImpl.SHAPEID$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCommentImpl.SHAPEID$10);
            }
            target.set(shapeId);
        }
    }
    
    @Override
    public void unsetShapeId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCommentImpl.SHAPEID$10);
        }
    }
    
    static {
        TEXT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "text");
        COMMENTPR$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "commentPr");
        REF$4 = new QName("", "ref");
        AUTHORID$6 = new QName("", "authorId");
        GUID$8 = new QName("", "guid");
        SHAPEID$10 = new QName("", "shapeId");
    }
}
