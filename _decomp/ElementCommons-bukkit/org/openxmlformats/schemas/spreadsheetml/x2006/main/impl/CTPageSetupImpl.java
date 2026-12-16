// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPrintError;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellComments;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STOrientation;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPageOrder;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPositiveUniversalMeasure;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageSetup;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageSetupImpl extends XmlComplexContentImpl implements CTPageSetup
{
    private static final long serialVersionUID = 1L;
    private static final QName PAPERSIZE$0;
    private static final QName PAPERHEIGHT$2;
    private static final QName PAPERWIDTH$4;
    private static final QName SCALE$6;
    private static final QName FIRSTPAGENUMBER$8;
    private static final QName FITTOWIDTH$10;
    private static final QName FITTOHEIGHT$12;
    private static final QName PAGEORDER$14;
    private static final QName ORIENTATION$16;
    private static final QName USEPRINTERDEFAULTS$18;
    private static final QName BLACKANDWHITE$20;
    private static final QName DRAFT$22;
    private static final QName CELLCOMMENTS$24;
    private static final QName USEFIRSTPAGENUMBER$26;
    private static final QName ERRORS$28;
    private static final QName HORIZONTALDPI$30;
    private static final QName VERTICALDPI$32;
    private static final QName COPIES$34;
    private static final QName ID$36;
    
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
    public long getScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.SCALE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.SCALE$6);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.SCALE$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.SCALE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.SCALE$6) != null;
        }
    }
    
    @Override
    public void setScale(final long scale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.SCALE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.SCALE$6);
            }
            target.setLongValue(scale);
        }
    }
    
    @Override
    public void xsetScale(final XmlUnsignedInt scale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.SCALE$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.SCALE$6);
            }
            target.set(scale);
        }
    }
    
    @Override
    public void unsetScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.SCALE$6);
        }
    }
    
    @Override
    public long getFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.FIRSTPAGENUMBER$8);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.FIRSTPAGENUMBER$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$8) != null;
        }
    }
    
    @Override
    public void setFirstPageNumber(final long firstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$8);
            }
            target.setLongValue(firstPageNumber);
        }
    }
    
    @Override
    public void xsetFirstPageNumber(final XmlUnsignedInt firstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.FIRSTPAGENUMBER$8);
            }
            target.set(firstPageNumber);
        }
    }
    
    @Override
    public void unsetFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.FIRSTPAGENUMBER$8);
        }
    }
    
    @Override
    public long getFitToWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOWIDTH$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.FITTOWIDTH$10);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFitToWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOWIDTH$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.FITTOWIDTH$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFitToWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.FITTOWIDTH$10) != null;
        }
    }
    
    @Override
    public void setFitToWidth(final long fitToWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOWIDTH$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.FITTOWIDTH$10);
            }
            target.setLongValue(fitToWidth);
        }
    }
    
    @Override
    public void xsetFitToWidth(final XmlUnsignedInt fitToWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOWIDTH$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.FITTOWIDTH$10);
            }
            target.set(fitToWidth);
        }
    }
    
    @Override
    public void unsetFitToWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.FITTOWIDTH$10);
        }
    }
    
    @Override
    public long getFitToHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOHEIGHT$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.FITTOHEIGHT$12);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFitToHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOHEIGHT$12);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.FITTOHEIGHT$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFitToHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.FITTOHEIGHT$12) != null;
        }
    }
    
    @Override
    public void setFitToHeight(final long fitToHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOHEIGHT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.FITTOHEIGHT$12);
            }
            target.setLongValue(fitToHeight);
        }
    }
    
    @Override
    public void xsetFitToHeight(final XmlUnsignedInt fitToHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.FITTOHEIGHT$12);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.FITTOHEIGHT$12);
            }
            target.set(fitToHeight);
        }
    }
    
    @Override
    public void unsetFitToHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.FITTOHEIGHT$12);
        }
    }
    
    @Override
    public STPageOrder.Enum getPageOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAGEORDER$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.PAGEORDER$14);
            }
            if (target == null) {
                return null;
            }
            return (STPageOrder.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPageOrder xgetPageOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPageOrder target = null;
            target = (STPageOrder)this.get_store().find_attribute_user(CTPageSetupImpl.PAGEORDER$14);
            if (target == null) {
                target = (STPageOrder)this.get_default_attribute_value(CTPageSetupImpl.PAGEORDER$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.PAGEORDER$14) != null;
        }
    }
    
    @Override
    public void setPageOrder(final STPageOrder.Enum pageOrder) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.PAGEORDER$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.PAGEORDER$14);
            }
            target.setEnumValue(pageOrder);
        }
    }
    
    @Override
    public void xsetPageOrder(final STPageOrder pageOrder) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPageOrder target = null;
            target = (STPageOrder)this.get_store().find_attribute_user(CTPageSetupImpl.PAGEORDER$14);
            if (target == null) {
                target = (STPageOrder)this.get_store().add_attribute_user(CTPageSetupImpl.PAGEORDER$14);
            }
            target.set(pageOrder);
        }
    }
    
    @Override
    public void unsetPageOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.PAGEORDER$14);
        }
    }
    
    @Override
    public STOrientation.Enum getOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.ORIENTATION$16);
            }
            if (target == null) {
                return null;
            }
            return (STOrientation.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STOrientation xgetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOrientation target = null;
            target = (STOrientation)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$16);
            if (target == null) {
                target = (STOrientation)this.get_default_attribute_value(CTPageSetupImpl.ORIENTATION$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$16) != null;
        }
    }
    
    @Override
    public void setOrientation(final STOrientation.Enum orientation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.ORIENTATION$16);
            }
            target.setEnumValue(orientation);
        }
    }
    
    @Override
    public void xsetOrientation(final STOrientation orientation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOrientation target = null;
            target = (STOrientation)this.get_store().find_attribute_user(CTPageSetupImpl.ORIENTATION$16);
            if (target == null) {
                target = (STOrientation)this.get_store().add_attribute_user(CTPageSetupImpl.ORIENTATION$16);
            }
            target.set(orientation);
        }
    }
    
    @Override
    public void unsetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.ORIENTATION$16);
        }
    }
    
    @Override
    public boolean getUsePrinterDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUsePrinterDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUsePrinterDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.USEPRINTERDEFAULTS$18) != null;
        }
    }
    
    @Override
    public void setUsePrinterDefaults(final boolean usePrinterDefaults) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            }
            target.setBooleanValue(usePrinterDefaults);
        }
    }
    
    @Override
    public void xsetUsePrinterDefaults(final XmlBoolean usePrinterDefaults) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
            }
            target.set(usePrinterDefaults);
        }
    }
    
    @Override
    public void unsetUsePrinterDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.USEPRINTERDEFAULTS$18);
        }
    }
    
    @Override
    public boolean getBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.BLACKANDWHITE$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetupImpl.BLACKANDWHITE$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$20) != null;
        }
    }
    
    @Override
    public void setBlackAndWhite(final boolean blackAndWhite) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.BLACKANDWHITE$20);
            }
            target.setBooleanValue(blackAndWhite);
        }
    }
    
    @Override
    public void xsetBlackAndWhite(final XmlBoolean blackAndWhite) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.BLACKANDWHITE$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetupImpl.BLACKANDWHITE$20);
            }
            target.set(blackAndWhite);
        }
    }
    
    @Override
    public void unsetBlackAndWhite() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.BLACKANDWHITE$20);
        }
    }
    
    @Override
    public boolean getDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.DRAFT$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetupImpl.DRAFT$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$22) != null;
        }
    }
    
    @Override
    public void setDraft(final boolean draft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.DRAFT$22);
            }
            target.setBooleanValue(draft);
        }
    }
    
    @Override
    public void xsetDraft(final XmlBoolean draft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.DRAFT$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetupImpl.DRAFT$22);
            }
            target.set(draft);
        }
    }
    
    @Override
    public void unsetDraft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.DRAFT$22);
        }
    }
    
    @Override
    public STCellComments.Enum getCellComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.CELLCOMMENTS$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.CELLCOMMENTS$24);
            }
            if (target == null) {
                return null;
            }
            return (STCellComments.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCellComments xgetCellComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellComments target = null;
            target = (STCellComments)this.get_store().find_attribute_user(CTPageSetupImpl.CELLCOMMENTS$24);
            if (target == null) {
                target = (STCellComments)this.get_default_attribute_value(CTPageSetupImpl.CELLCOMMENTS$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCellComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.CELLCOMMENTS$24) != null;
        }
    }
    
    @Override
    public void setCellComments(final STCellComments.Enum cellComments) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.CELLCOMMENTS$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.CELLCOMMENTS$24);
            }
            target.setEnumValue(cellComments);
        }
    }
    
    @Override
    public void xsetCellComments(final STCellComments cellComments) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellComments target = null;
            target = (STCellComments)this.get_store().find_attribute_user(CTPageSetupImpl.CELLCOMMENTS$24);
            if (target == null) {
                target = (STCellComments)this.get_store().add_attribute_user(CTPageSetupImpl.CELLCOMMENTS$24);
            }
            target.set(cellComments);
        }
    }
    
    @Override
    public void unsetCellComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.CELLCOMMENTS$24);
        }
    }
    
    @Override
    public boolean getUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$26) != null;
        }
    }
    
    @Override
    public void setUseFirstPageNumber(final boolean useFirstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            }
            target.setBooleanValue(useFirstPageNumber);
        }
    }
    
    @Override
    public void xsetUseFirstPageNumber(final XmlBoolean useFirstPageNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
            }
            target.set(useFirstPageNumber);
        }
    }
    
    @Override
    public void unsetUseFirstPageNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.USEFIRSTPAGENUMBER$26);
        }
    }
    
    @Override
    public STPrintError.Enum getErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ERRORS$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.ERRORS$28);
            }
            if (target == null) {
                return null;
            }
            return (STPrintError.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPrintError xgetErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPrintError target = null;
            target = (STPrintError)this.get_store().find_attribute_user(CTPageSetupImpl.ERRORS$28);
            if (target == null) {
                target = (STPrintError)this.get_default_attribute_value(CTPageSetupImpl.ERRORS$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.ERRORS$28) != null;
        }
    }
    
    @Override
    public void setErrors(final STPrintError.Enum errors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ERRORS$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.ERRORS$28);
            }
            target.setEnumValue((StringEnumAbstractBase)errors);
        }
    }
    
    @Override
    public void xsetErrors(final STPrintError errors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPrintError target = null;
            target = (STPrintError)this.get_store().find_attribute_user(CTPageSetupImpl.ERRORS$28);
            if (target == null) {
                target = (STPrintError)this.get_store().add_attribute_user(CTPageSetupImpl.ERRORS$28);
            }
            target.set((XmlObject)errors);
        }
    }
    
    @Override
    public void unsetErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.ERRORS$28);
        }
    }
    
    @Override
    public long getHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.HORIZONTALDPI$30);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$30);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.HORIZONTALDPI$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$30) != null;
        }
    }
    
    @Override
    public void setHorizontalDpi(final long horizontalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.HORIZONTALDPI$30);
            }
            target.setLongValue(horizontalDpi);
        }
    }
    
    @Override
    public void xsetHorizontalDpi(final XmlUnsignedInt horizontalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.HORIZONTALDPI$30);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.HORIZONTALDPI$30);
            }
            target.set(horizontalDpi);
        }
    }
    
    @Override
    public void unsetHorizontalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.HORIZONTALDPI$30);
        }
    }
    
    @Override
    public long getVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.VERTICALDPI$32);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$32);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.VERTICALDPI$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$32) != null;
        }
    }
    
    @Override
    public void setVerticalDpi(final long verticalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.VERTICALDPI$32);
            }
            target.setLongValue(verticalDpi);
        }
    }
    
    @Override
    public void xsetVerticalDpi(final XmlUnsignedInt verticalDpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.VERTICALDPI$32);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.VERTICALDPI$32);
            }
            target.set(verticalDpi);
        }
    }
    
    @Override
    public void unsetVerticalDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.VERTICALDPI$32);
        }
    }
    
    @Override
    public long getCopies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageSetupImpl.COPIES$34);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$34);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageSetupImpl.COPIES$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCopies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$34) != null;
        }
    }
    
    @Override
    public void setCopies(final long copies) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.COPIES$34);
            }
            target.setLongValue(copies);
        }
    }
    
    @Override
    public void xsetCopies(final XmlUnsignedInt copies) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageSetupImpl.COPIES$34);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageSetupImpl.COPIES$34);
            }
            target.set(copies);
        }
    }
    
    @Override
    public void unsetCopies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.COPIES$34);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ID$36);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTPageSetupImpl.ID$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageSetupImpl.ID$36) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageSetupImpl.ID$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageSetupImpl.ID$36);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTPageSetupImpl.ID$36);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTPageSetupImpl.ID$36);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageSetupImpl.ID$36);
        }
    }
    
    static {
        PAPERSIZE$0 = new QName("", "paperSize");
        PAPERHEIGHT$2 = new QName("", "paperHeight");
        PAPERWIDTH$4 = new QName("", "paperWidth");
        SCALE$6 = new QName("", "scale");
        FIRSTPAGENUMBER$8 = new QName("", "firstPageNumber");
        FITTOWIDTH$10 = new QName("", "fitToWidth");
        FITTOHEIGHT$12 = new QName("", "fitToHeight");
        PAGEORDER$14 = new QName("", "pageOrder");
        ORIENTATION$16 = new QName("", "orientation");
        USEPRINTERDEFAULTS$18 = new QName("", "usePrinterDefaults");
        BLACKANDWHITE$20 = new QName("", "blackAndWhite");
        DRAFT$22 = new QName("", "draft");
        CELLCOMMENTS$24 = new QName("", "cellComments");
        USEFIRSTPAGENUMBER$26 = new QName("", "useFirstPageNumber");
        ERRORS$28 = new QName("", "errors");
        HORIZONTALDPI$30 = new QName("", "horizontalDpi");
        VERTICALDPI$32 = new QName("", "verticalDpi");
        COPIES$34 = new QName("", "copies");
        ID$36 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
