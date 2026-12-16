// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.visio.x2012.main.RelType;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.PageSheetType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.PageType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class PageTypeImpl extends XmlComplexContentImpl implements PageType
{
    private static final long serialVersionUID = 1L;
    private static final QName PAGESHEET$0;
    private static final QName REL$2;
    private static final QName ID$4;
    private static final QName NAME$6;
    private static final QName NAMEU$8;
    private static final QName ISCUSTOMNAME$10;
    private static final QName ISCUSTOMNAMEU$12;
    private static final QName BACKGROUND$14;
    private static final QName BACKPAGE$16;
    private static final QName VIEWSCALE$18;
    private static final QName VIEWCENTERX$20;
    private static final QName VIEWCENTERY$22;
    private static final QName REVIEWERID$24;
    private static final QName ASSOCIATEDPAGE$26;
    
    public PageTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public PageSheetType getPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageSheetType target = null;
            target = (PageSheetType)this.get_store().find_element_user(PageTypeImpl.PAGESHEET$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(PageTypeImpl.PAGESHEET$0) != 0;
        }
    }
    
    @Override
    public void setPageSheet(final PageSheetType pageSheet) {
        this.generatedSetterHelperImpl(pageSheet, PageTypeImpl.PAGESHEET$0, 0, (short)1);
    }
    
    @Override
    public PageSheetType addNewPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageSheetType target = null;
            target = (PageSheetType)this.get_store().add_element_user(PageTypeImpl.PAGESHEET$0);
            return target;
        }
    }
    
    @Override
    public void unsetPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(PageTypeImpl.PAGESHEET$0, 0);
        }
    }
    
    @Override
    public RelType getRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RelType target = null;
            target = (RelType)this.get_store().find_element_user(PageTypeImpl.REL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRel(final RelType rel) {
        this.generatedSetterHelperImpl(rel, PageTypeImpl.REL$2, 0, (short)1);
    }
    
    @Override
    public RelType addNewRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RelType target = null;
            target = (RelType)this.get_store().add_element_user(PageTypeImpl.REL$2);
            return target;
        }
    }
    
    @Override
    public long getID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ID$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public void setID(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.ID$4);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetID(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.ID$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(PageTypeImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.NAME$6);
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
            target = (XmlString)this.get_store().find_attribute_user(PageTypeImpl.NAME$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.NAME$6) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.NAME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.NAME$6);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(PageTypeImpl.NAME$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(PageTypeImpl.NAME$6);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.NAME$6);
        }
    }
    
    @Override
    public String getNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.NAMEU$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(PageTypeImpl.NAMEU$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.NAMEU$8) != null;
        }
    }
    
    @Override
    public void setNameU(final String nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.NAMEU$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.NAMEU$8);
            }
            target.setStringValue(nameU);
        }
    }
    
    @Override
    public void xsetNameU(final XmlString nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(PageTypeImpl.NAMEU$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(PageTypeImpl.NAMEU$8);
            }
            target.set(nameU);
        }
    }
    
    @Override
    public void unsetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.NAMEU$8);
        }
    }
    
    @Override
    public boolean getIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAME$10);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAME$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAME$10) != null;
        }
    }
    
    @Override
    public void setIsCustomName(final boolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.ISCUSTOMNAME$10);
            }
            target.setBooleanValue(isCustomName);
        }
    }
    
    @Override
    public void xsetIsCustomName(final XmlBoolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAME$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(PageTypeImpl.ISCUSTOMNAME$10);
            }
            target.set(isCustomName);
        }
    }
    
    @Override
    public void unsetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.ISCUSTOMNAME$10);
        }
    }
    
    @Override
    public boolean getIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAMEU$12);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAMEU$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAMEU$12) != null;
        }
    }
    
    @Override
    public void setIsCustomNameU(final boolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAMEU$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.ISCUSTOMNAMEU$12);
            }
            target.setBooleanValue(isCustomNameU);
        }
    }
    
    @Override
    public void xsetIsCustomNameU(final XmlBoolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(PageTypeImpl.ISCUSTOMNAMEU$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(PageTypeImpl.ISCUSTOMNAMEU$12);
            }
            target.set(isCustomNameU);
        }
    }
    
    @Override
    public void unsetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.ISCUSTOMNAMEU$12);
        }
    }
    
    @Override
    public boolean getBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.BACKGROUND$14);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(PageTypeImpl.BACKGROUND$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.BACKGROUND$14) != null;
        }
    }
    
    @Override
    public void setBackground(final boolean background) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.BACKGROUND$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.BACKGROUND$14);
            }
            target.setBooleanValue(background);
        }
    }
    
    @Override
    public void xsetBackground(final XmlBoolean background) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(PageTypeImpl.BACKGROUND$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(PageTypeImpl.BACKGROUND$14);
            }
            target.set(background);
        }
    }
    
    @Override
    public void unsetBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.BACKGROUND$14);
        }
    }
    
    @Override
    public long getBackPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.BACKPAGE$16);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetBackPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.BACKPAGE$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetBackPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.BACKPAGE$16) != null;
        }
    }
    
    @Override
    public void setBackPage(final long backPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.BACKPAGE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.BACKPAGE$16);
            }
            target.setLongValue(backPage);
        }
    }
    
    @Override
    public void xsetBackPage(final XmlUnsignedInt backPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.BACKPAGE$16);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(PageTypeImpl.BACKPAGE$16);
            }
            target.set(backPage);
        }
    }
    
    @Override
    public void unsetBackPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.BACKPAGE$16);
        }
    }
    
    @Override
    public double getViewScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.VIEWSCALE$18);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetViewScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(PageTypeImpl.VIEWSCALE$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetViewScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.VIEWSCALE$18) != null;
        }
    }
    
    @Override
    public void setViewScale(final double viewScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.VIEWSCALE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.VIEWSCALE$18);
            }
            target.setDoubleValue(viewScale);
        }
    }
    
    @Override
    public void xsetViewScale(final XmlDouble viewScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(PageTypeImpl.VIEWSCALE$18);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(PageTypeImpl.VIEWSCALE$18);
            }
            target.set(viewScale);
        }
    }
    
    @Override
    public void unsetViewScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.VIEWSCALE$18);
        }
    }
    
    @Override
    public double getViewCenterX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERX$20);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetViewCenterX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERX$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetViewCenterX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERX$20) != null;
        }
    }
    
    @Override
    public void setViewCenterX(final double viewCenterX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERX$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.VIEWCENTERX$20);
            }
            target.setDoubleValue(viewCenterX);
        }
    }
    
    @Override
    public void xsetViewCenterX(final XmlDouble viewCenterX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERX$20);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(PageTypeImpl.VIEWCENTERX$20);
            }
            target.set(viewCenterX);
        }
    }
    
    @Override
    public void unsetViewCenterX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.VIEWCENTERX$20);
        }
    }
    
    @Override
    public double getViewCenterY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERY$22);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetViewCenterY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERY$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetViewCenterY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERY$22) != null;
        }
    }
    
    @Override
    public void setViewCenterY(final double viewCenterY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERY$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.VIEWCENTERY$22);
            }
            target.setDoubleValue(viewCenterY);
        }
    }
    
    @Override
    public void xsetViewCenterY(final XmlDouble viewCenterY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(PageTypeImpl.VIEWCENTERY$22);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(PageTypeImpl.VIEWCENTERY$22);
            }
            target.set(viewCenterY);
        }
    }
    
    @Override
    public void unsetViewCenterY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.VIEWCENTERY$22);
        }
    }
    
    @Override
    public long getReviewerID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.REVIEWERID$24);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetReviewerID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.REVIEWERID$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetReviewerID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.REVIEWERID$24) != null;
        }
    }
    
    @Override
    public void setReviewerID(final long reviewerID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.REVIEWERID$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.REVIEWERID$24);
            }
            target.setLongValue(reviewerID);
        }
    }
    
    @Override
    public void xsetReviewerID(final XmlUnsignedInt reviewerID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.REVIEWERID$24);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(PageTypeImpl.REVIEWERID$24);
            }
            target.set(reviewerID);
        }
    }
    
    @Override
    public void unsetReviewerID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.REVIEWERID$24);
        }
    }
    
    @Override
    public long getAssociatedPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ASSOCIATEDPAGE$26);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetAssociatedPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.ASSOCIATEDPAGE$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetAssociatedPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageTypeImpl.ASSOCIATEDPAGE$26) != null;
        }
    }
    
    @Override
    public void setAssociatedPage(final long associatedPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageTypeImpl.ASSOCIATEDPAGE$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageTypeImpl.ASSOCIATEDPAGE$26);
            }
            target.setLongValue(associatedPage);
        }
    }
    
    @Override
    public void xsetAssociatedPage(final XmlUnsignedInt associatedPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(PageTypeImpl.ASSOCIATEDPAGE$26);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(PageTypeImpl.ASSOCIATEDPAGE$26);
            }
            target.set(associatedPage);
        }
    }
    
    @Override
    public void unsetAssociatedPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageTypeImpl.ASSOCIATEDPAGE$26);
        }
    }
    
    static {
        PAGESHEET$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "PageSheet");
        REL$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Rel");
        ID$4 = new QName("", "ID");
        NAME$6 = new QName("", "Name");
        NAMEU$8 = new QName("", "NameU");
        ISCUSTOMNAME$10 = new QName("", "IsCustomName");
        ISCUSTOMNAMEU$12 = new QName("", "IsCustomNameU");
        BACKGROUND$14 = new QName("", "Background");
        BACKPAGE$16 = new QName("", "BackPage");
        VIEWSCALE$18 = new QName("", "ViewScale");
        VIEWCENTERX$20 = new QName("", "ViewCenterX");
        VIEWCENTERY$22 = new QName("", "ViewCenterY");
        REVIEWERID$24 = new QName("", "ReviewerID");
        ASSOCIATEDPAGE$26 = new QName("", "AssociatedPage");
    }
}
