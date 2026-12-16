// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.chart.STPageSetupOrientation;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPositiveUniversalMeasure;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPageSetup;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageSetupImpl extends XmlComplexContentImpl implements CTPageSetup
{
    private static final long serialVersionUID = 1L;
    private static final QName PAPERSIZE$0;
    private static final QName PAPERHEIGHT$2;
    private static final QName PAPERWIDTH$4;
    private static final QName FIRSTPAGENUMBER$6;
    private static final QName ORIENTATION$8;
    private static final QName BLACKANDWHITE$10;
    private static final QName DRAFT$12;
    private static final QName USEFIRSTPAGENUMBER$14;
    private static final QName HORIZONTALDPI$16;
    private static final QName VERTICALDPI$18;
    private static final QName COPIES$20;
    
    public CTPageSetupImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getPaperSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERSIZE$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.PAPERSIZE$0);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetPaperSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERSIZE$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.PAPERSIZE$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPaperSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.PAPERSIZE$0) != null;
        }
    }
    
    @Override
    public void setPaperSize(final long paperSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERSIZE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.PAPERSIZE$0);
            }
            target.setLongValue(paperSize);
        }
    }
    
    @Override
    public void xsetPaperSize(final XmlUnsignedInt paperSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERSIZE$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.PAPERSIZE$0);
            }
            target.set(paperSize);
        }
    }
    
    @Override
    public void unsetPaperSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.PAPERSIZE$0);
        }
    }
    
    @Override
    public String getPaperHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERHEIGHT$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STPositiveUniversalMeasure xgetPaperHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveUniversalMeasure target = null;
            target = (STPositiveUniversalMeasure)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERHEIGHT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetPaperHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.PAPERHEIGHT$2) != null;
        }
    }
    
    @Override
    public void setPaperHeight(final String paperHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERHEIGHT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.PAPERHEIGHT$2);
            }
            target.setStringValue(paperHeight);
        }
    }
    
    @Override
    public void xsetPaperHeight(final STPositiveUniversalMeasure paperHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveUniversalMeasure target = null;
            target = (STPositiveUniversalMeasure)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERHEIGHT$2);
            if (target == null) {
                target = (STPositiveUniversalMeasure)this.get_store().add_attribute_user(CTPageSetupImpl.PAPERHEIGHT$2);
            }
            target.set(paperHeight);
        }
    }
    
    @Override
    public void unsetPaperHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.PAPERHEIGHT$2);
        }
    }
    
    @Override
    public String getPaperWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERWIDTH$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STPositiveUniversalMeasure xgetPaperWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveUniversalMeasure target = null;
            target = (STPositiveUniversalMeasure)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERWIDTH$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetPaperWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.PAPERWIDTH$4) != null;
        }
    }
    
    @Override
    public void setPaperWidth(final String paperWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERWIDTH$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.PAPERWIDTH$4);
            }
            target.setStringValue(paperWidth);
        }
    }
    
    @Override
    public void xsetPaperWidth(final STPositiveUniversalMeasure paperWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveUniversalMeasure target = null;
            target = (STPositiveUniversalMeasure)this.get_store().find_attribute_user(CTPageSetupImpl.PAPERWIDTH$4);
            if (target == null) {
                target = (STPositiveUniversalMeasure)this.get_store().add_attribute_user(CTPageSetupImpl.PAPERWIDTH$4);
            }
            target.set(paperWidth);
        }
    }
    
    @Override
    public void unsetPaperWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.PAPERWIDTH$4);
        }
    }
    
    @Override
    public long getFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$6) != null;
        }
    }
    
    @Override
    public void setFirstPageNumber(final long firstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            }
            target.setLongValue(firstPageNumber);
        }
    }
    
    @Override
    public void xsetFirstPageNumber(final XmlUnsignedInt firstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$6);
            }
            target.set(firstPageNumber);
        }
    }
    
    @Override
    public void unsetFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.FIRSTPAGENUMBER$6);
        }
    }
    
    @Override
    public STPageSetupOrientation.Enum getOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.ORIENTATION$8);
            }
            if (target == null) {
                return null;
            }
            return (STPageSetupOrientation.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPageSetupOrientation xgetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPageSetupOrientation target = null;
            target = (STPageSetupOrientation)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$8);
            if (target == null) {
                target = (STPageSetupOrientation)this.get_default_attribute_value(CTPageSetupImpl.ORIENTATION$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$8) != null;
        }
    }
    
    @Override
    public void setOrientation(final STPageSetupOrientation.Enum orientation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.ORIENTATION$8);
            }
            target.setEnumValue((StringEnumAbstractBase)orientation);
        }
    }
    
    @Override
    public void xsetOrientation(final STPageSetupOrientation orientation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPageSetupOrientation target = null;
            target = (STPageSetupOrientation)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$8);
            if (target == null) {
                target = (STPageSetupOrientation)this.get_store().add_attribute_user(CTPageSetupImpl.ORIENTATION$8);
            }
            target.set((XmlObject)orientation);
        }
    }
    
    @Override
    public void unsetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.ORIENTATION$8);
        }
    }
    
    @Override
    public boolean getBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.BLACKANDWHITE$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetupImpl.BLACKANDWHITE$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$10) != null;
        }
    }
    
    @Override
    public void setBlackAndWhite(final boolean blackAndWhite) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.BLACKANDWHITE$10);
            }
            target.setBooleanValue(blackAndWhite);
        }
    }
    
    @Override
    public void xsetBlackAndWhite(final XmlBoolean blackAndWhite) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetupImpl.BLACKANDWHITE$10);
            }
            target.set(blackAndWhite);
        }
    }
    
    @Override
    public void unsetBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.BLACKANDWHITE$10);
        }
    }
    
    @Override
    public boolean getDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.DRAFT$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetupImpl.DRAFT$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$12) != null;
        }
    }
    
    @Override
    public void setDraft(final boolean draft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.DRAFT$12);
            }
            target.setBooleanValue(draft);
        }
    }
    
    @Override
    public void xsetDraft(final XmlBoolean draft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetupImpl.DRAFT$12);
            }
            target.set(draft);
        }
    }
    
    @Override
    public void unsetDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.DRAFT$12);
        }
    }
    
    @Override
    public boolean getUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$14) != null;
        }
    }
    
    @Override
    public void setUseFirstPageNumber(final boolean useFirstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            }
            target.setBooleanValue(useFirstPageNumber);
        }
    }
    
    @Override
    public void xsetUseFirstPageNumber(final XmlBoolean useFirstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
            }
            target.set(useFirstPageNumber);
        }
    }
    
    @Override
    public void unsetUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.USEFIRSTPAGENUMBER$14);
        }
    }
    
    @Override
    public int getHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.HORIZONTALDPI$16);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$16);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTPageSetupImpl.HORIZONTALDPI$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$16) != null;
        }
    }
    
    @Override
    public void setHorizontalDpi(final int horizontalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.HORIZONTALDPI$16);
            }
            target.setIntValue(horizontalDpi);
        }
    }
    
    @Override
    public void xsetHorizontalDpi(final XmlInt horizontalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$16);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTPageSetupImpl.HORIZONTALDPI$16);
            }
            target.set(horizontalDpi);
        }
    }
    
    @Override
    public void unsetHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.HORIZONTALDPI$16);
        }
    }
    
    @Override
    public int getVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.VERTICALDPI$18);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$18);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTPageSetupImpl.VERTICALDPI$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$18) != null;
        }
    }
    
    @Override
    public void setVerticalDpi(final int verticalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.VERTICALDPI$18);
            }
            target.setIntValue(verticalDpi);
        }
    }
    
    @Override
    public void xsetVerticalDpi(final XmlInt verticalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$18);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTPageSetupImpl.VERTICALDPI$18);
            }
            target.set(verticalDpi);
        }
    }
    
    @Override
    public void unsetVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.VERTICALDPI$18);
        }
    }
    
    @Override
    public long getCopies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.COPIES$20);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCopies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$20);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.COPIES$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCopies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$20) != null;
        }
    }
    
    @Override
    public void setCopies(final long copies) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.COPIES$20);
            }
            target.setLongValue(copies);
        }
    }
    
    @Override
    public void xsetCopies(final XmlUnsignedInt copies) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$20);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.COPIES$20);
            }
            target.set(copies);
        }
    }
    
    @Override
    public void unsetCopies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.COPIES$20);
        }
    }
    
    static {
        PAPERSIZE$0 = new QName("", "paperSize");
        PAPERHEIGHT$2 = new QName("", "paperHeight");
        PAPERWIDTH$4 = new QName("", "paperWidth");
        FIRSTPAGENUMBER$6 = new QName("", "firstPageNumber");
        ORIENTATION$8 = new QName("", "orientation");
        BLACKANDWHITE$10 = new QName("", "blackAndWhite");
        DRAFT$12 = new QName("", "draft");
        USEFIRSTPAGENUMBER$14 = new QName("", "useFirstPageNumber");
        HORIZONTALDPI$16 = new QName("", "horizontalDpi");
        VERTICALDPI$18 = new QName("", "verticalDpi");
        COPIES$20 = new QName("", "copies");
    }
}
