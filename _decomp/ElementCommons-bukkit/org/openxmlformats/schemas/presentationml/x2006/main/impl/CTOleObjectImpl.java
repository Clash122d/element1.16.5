// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate32;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeID;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPicture;
import org.openxmlformats.schemas.presentationml.x2006.main.CTOleObjectLink;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTOleObjectEmbed;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTOleObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOleObjectImpl extends XmlComplexContentImpl implements CTOleObject
{
    private static final long serialVersionUID = 1L;
    private static final QName EMBED$0;
    private static final QName LINK$2;
    private static final QName PIC$4;
    private static final QName SPID$6;
    private static final QName NAME$8;
    private static final QName SHOWASICON$10;
    private static final QName ID$12;
    private static final QName IMGW$14;
    private static final QName IMGH$16;
    private static final QName PROGID$18;
    
    public CTOleObjectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOleObjectEmbed getEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjectEmbed target = null;
            target = (CTOleObjectEmbed)this.get_store().find_element_user(CTOleObjectImpl.EMBED$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOleObjectImpl.EMBED$0) != 0;
        }
    }
    
    @Override
    public void setEmbed(final CTOleObjectEmbed embed) {
        this.generatedSetterHelperImpl((XmlObject)embed, CTOleObjectImpl.EMBED$0, 0, (short)1);
    }
    
    @Override
    public CTOleObjectEmbed addNewEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjectEmbed target = null;
            target = (CTOleObjectEmbed)this.get_store().add_element_user(CTOleObjectImpl.EMBED$0);
            return target;
        }
    }
    
    @Override
    public void unsetEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOleObjectImpl.EMBED$0, 0);
        }
    }
    
    @Override
    public CTOleObjectLink getLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjectLink target = null;
            target = (CTOleObjectLink)this.get_store().find_element_user(CTOleObjectImpl.LINK$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOleObjectImpl.LINK$2) != 0;
        }
    }
    
    @Override
    public void setLink(final CTOleObjectLink link) {
        this.generatedSetterHelperImpl((XmlObject)link, CTOleObjectImpl.LINK$2, 0, (short)1);
    }
    
    @Override
    public CTOleObjectLink addNewLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjectLink target = null;
            target = (CTOleObjectLink)this.get_store().add_element_user(CTOleObjectImpl.LINK$2);
            return target;
        }
    }
    
    @Override
    public void unsetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOleObjectImpl.LINK$2, 0);
        }
    }
    
    @Override
    public CTPicture getPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().find_element_user(CTOleObjectImpl.PIC$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOleObjectImpl.PIC$4) != 0;
        }
    }
    
    @Override
    public void setPic(final CTPicture pic) {
        this.generatedSetterHelperImpl(pic, CTOleObjectImpl.PIC$4, 0, (short)1);
    }
    
    @Override
    public CTPicture addNewPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().add_element_user(CTOleObjectImpl.PIC$4);
            return target;
        }
    }
    
    @Override
    public void unsetPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOleObjectImpl.PIC$4, 0);
        }
    }
    
    @Override
    public String getSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.SPID$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STShapeID xgetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShapeID target = null;
            target = (STShapeID)this.get_store().find_attribute_user(CTOleObjectImpl.SPID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.SPID$6) != null;
        }
    }
    
    @Override
    public void setSpid(final String spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.SPID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.SPID$6);
            }
            target.setStringValue(spid);
        }
    }
    
    @Override
    public void xsetSpid(final STShapeID spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShapeID target = null;
            target = (STShapeID)this.get_store().find_attribute_user(CTOleObjectImpl.SPID$6);
            if (target == null) {
                target = (STShapeID)this.get_store().add_attribute_user(CTOleObjectImpl.SPID$6);
            }
            target.set((XmlObject)spid);
        }
    }
    
    @Override
    public void unsetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.SPID$6);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.NAME$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOleObjectImpl.NAME$8);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTOleObjectImpl.NAME$8);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTOleObjectImpl.NAME$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.NAME$8) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.NAME$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.NAME$8);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTOleObjectImpl.NAME$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTOleObjectImpl.NAME$8);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.NAME$8);
        }
    }
    
    @Override
    public boolean getShowAsIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.SHOWASICON$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOleObjectImpl.SHOWASICON$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowAsIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOleObjectImpl.SHOWASICON$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTOleObjectImpl.SHOWASICON$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowAsIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.SHOWASICON$10) != null;
        }
    }
    
    @Override
    public void setShowAsIcon(final boolean showAsIcon) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.SHOWASICON$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.SHOWASICON$10);
            }
            target.setBooleanValue(showAsIcon);
        }
    }
    
    @Override
    public void xsetShowAsIcon(final XmlBoolean showAsIcon) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOleObjectImpl.SHOWASICON$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTOleObjectImpl.SHOWASICON$10);
            }
            target.set(showAsIcon);
        }
    }
    
    @Override
    public void unsetShowAsIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.SHOWASICON$10);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.ID$12);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTOleObjectImpl.ID$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.ID$12) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.ID$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.ID$12);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTOleObjectImpl.ID$12);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTOleObjectImpl.ID$12);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.ID$12);
        }
    }
    
    @Override
    public int getImgW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.IMGW$14);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveCoordinate32 xgetImgW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate32 target = null;
            target = (STPositiveCoordinate32)this.get_store().find_attribute_user(CTOleObjectImpl.IMGW$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetImgW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.IMGW$14) != null;
        }
    }
    
    @Override
    public void setImgW(final int imgW) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.IMGW$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.IMGW$14);
            }
            target.setIntValue(imgW);
        }
    }
    
    @Override
    public void xsetImgW(final STPositiveCoordinate32 imgW) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate32 target = null;
            target = (STPositiveCoordinate32)this.get_store().find_attribute_user(CTOleObjectImpl.IMGW$14);
            if (target == null) {
                target = (STPositiveCoordinate32)this.get_store().add_attribute_user(CTOleObjectImpl.IMGW$14);
            }
            target.set(imgW);
        }
    }
    
    @Override
    public void unsetImgW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.IMGW$14);
        }
    }
    
    @Override
    public int getImgH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.IMGH$16);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveCoordinate32 xgetImgH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate32 target = null;
            target = (STPositiveCoordinate32)this.get_store().find_attribute_user(CTOleObjectImpl.IMGH$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetImgH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.IMGH$16) != null;
        }
    }
    
    @Override
    public void setImgH(final int imgH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.IMGH$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.IMGH$16);
            }
            target.setIntValue(imgH);
        }
    }
    
    @Override
    public void xsetImgH(final STPositiveCoordinate32 imgH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate32 target = null;
            target = (STPositiveCoordinate32)this.get_store().find_attribute_user(CTOleObjectImpl.IMGH$16);
            if (target == null) {
                target = (STPositiveCoordinate32)this.get_store().add_attribute_user(CTOleObjectImpl.IMGH$16);
            }
            target.set(imgH);
        }
    }
    
    @Override
    public void unsetImgH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.IMGH$16);
        }
    }
    
    @Override
    public String getProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$18) != null;
        }
    }
    
    @Override
    public void setProgId(final String progId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.PROGID$18);
            }
            target.setStringValue(progId);
        }
    }
    
    @Override
    public void xsetProgId(final XmlString progId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$18);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTOleObjectImpl.PROGID$18);
            }
            target.set(progId);
        }
    }
    
    @Override
    public void unsetProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.PROGID$18);
        }
    }
    
    static {
        EMBED$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "embed");
        LINK$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "link");
        PIC$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "pic");
        SPID$6 = new QName("", "spid");
        NAME$8 = new QName("", "name");
        SHOWASICON$10 = new QName("", "showAsIcon");
        ID$12 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
        IMGW$14 = new QName("", "imgW");
        IMGH$16 = new QName("", "imgH");
        PROGID$18 = new QName("", "progId");
    }
}
