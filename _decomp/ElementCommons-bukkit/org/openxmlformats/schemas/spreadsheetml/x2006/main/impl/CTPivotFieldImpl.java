// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFieldSortType;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STNumFmtId;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STAxis;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTAutoSortScope;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTItems;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotField;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotFieldImpl extends XmlComplexContentImpl implements CTPivotField
{
    private static final long serialVersionUID = 1L;
    private static final QName ITEMS$0;
    private static final QName AUTOSORTSCOPE$2;
    private static final QName EXTLST$4;
    private static final QName NAME$6;
    private static final QName AXIS$8;
    private static final QName DATAFIELD$10;
    private static final QName SUBTOTALCAPTION$12;
    private static final QName SHOWDROPDOWNS$14;
    private static final QName HIDDENLEVEL$16;
    private static final QName UNIQUEMEMBERPROPERTY$18;
    private static final QName COMPACT$20;
    private static final QName ALLDRILLED$22;
    private static final QName NUMFMTID$24;
    private static final QName OUTLINE$26;
    private static final QName SUBTOTALTOP$28;
    private static final QName DRAGTOROW$30;
    private static final QName DRAGTOCOL$32;
    private static final QName MULTIPLEITEMSELECTIONALLOWED$34;
    private static final QName DRAGTOPAGE$36;
    private static final QName DRAGTODATA$38;
    private static final QName DRAGOFF$40;
    private static final QName SHOWALL$42;
    private static final QName INSERTBLANKROW$44;
    private static final QName SERVERFIELD$46;
    private static final QName INSERTPAGEBREAK$48;
    private static final QName AUTOSHOW$50;
    private static final QName TOPAUTOSHOW$52;
    private static final QName HIDENEWITEMS$54;
    private static final QName MEASUREFILTER$56;
    private static final QName INCLUDENEWITEMSINFILTER$58;
    private static final QName ITEMPAGECOUNT$60;
    private static final QName SORTTYPE$62;
    private static final QName DATASOURCESORT$64;
    private static final QName NONAUTOSORTDEFAULT$66;
    private static final QName RANKBY$68;
    private static final QName DEFAULTSUBTOTAL$70;
    private static final QName SUMSUBTOTAL$72;
    private static final QName COUNTASUBTOTAL$74;
    private static final QName AVGSUBTOTAL$76;
    private static final QName MAXSUBTOTAL$78;
    private static final QName MINSUBTOTAL$80;
    private static final QName PRODUCTSUBTOTAL$82;
    private static final QName COUNTSUBTOTAL$84;
    private static final QName STDDEVSUBTOTAL$86;
    private static final QName STDDEVPSUBTOTAL$88;
    private static final QName VARSUBTOTAL$90;
    private static final QName VARPSUBTOTAL$92;
    private static final QName SHOWPROPCELL$94;
    private static final QName SHOWPROPTIP$96;
    private static final QName SHOWPROPASCAPTION$98;
    private static final QName DEFAULTATTRIBUTEDRILLSTATE$100;
    
    public CTPivotFieldImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTItems getItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTItems target = null;
            target = (CTItems)this.get_store().find_element_user(CTPivotFieldImpl.ITEMS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotFieldImpl.ITEMS$0) != 0;
        }
    }
    
    @Override
    public void setItems(final CTItems items) {
        this.generatedSetterHelperImpl(items, CTPivotFieldImpl.ITEMS$0, 0, (short)1);
    }
    
    @Override
    public CTItems addNewItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTItems target = null;
            target = (CTItems)this.get_store().add_element_user(CTPivotFieldImpl.ITEMS$0);
            return target;
        }
    }
    
    @Override
    public void unsetItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotFieldImpl.ITEMS$0, 0);
        }
    }
    
    @Override
    public CTAutoSortScope getAutoSortScope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAutoSortScope target = null;
            target = (CTAutoSortScope)this.get_store().find_element_user(CTPivotFieldImpl.AUTOSORTSCOPE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoSortScope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotFieldImpl.AUTOSORTSCOPE$2) != 0;
        }
    }
    
    @Override
    public void setAutoSortScope(final CTAutoSortScope autoSortScope) {
        this.generatedSetterHelperImpl((XmlObject)autoSortScope, CTPivotFieldImpl.AUTOSORTSCOPE$2, 0, (short)1);
    }
    
    @Override
    public CTAutoSortScope addNewAutoSortScope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAutoSortScope target = null;
            target = (CTAutoSortScope)this.get_store().add_element_user(CTPivotFieldImpl.AUTOSORTSCOPE$2);
            return target;
        }
    }
    
    @Override
    public void unsetAutoSortScope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotFieldImpl.AUTOSORTSCOPE$2, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPivotFieldImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTPivotFieldImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTPivotFieldImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPivotFieldImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotFieldImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.NAME$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotFieldImpl.NAME$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.NAME$6) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.NAME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.NAME$6);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotFieldImpl.NAME$6);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotFieldImpl.NAME$6);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.NAME$6);
        }
    }
    
    @Override
    public STAxis.Enum getAxis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.AXIS$8);
            if (target == null) {
                return null;
            }
            return (STAxis.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STAxis xgetAxis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAxis target = null;
            target = (STAxis)this.get_store().find_attribute_user(CTPivotFieldImpl.AXIS$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetAxis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.AXIS$8) != null;
        }
    }
    
    @Override
    public void setAxis(final STAxis.Enum axis) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.AXIS$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.AXIS$8);
            }
            target.setEnumValue(axis);
        }
    }
    
    @Override
    public void xsetAxis(final STAxis axis) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAxis target = null;
            target = (STAxis)this.get_store().find_attribute_user(CTPivotFieldImpl.AXIS$8);
            if (target == null) {
                target = (STAxis)this.get_store().add_attribute_user(CTPivotFieldImpl.AXIS$8);
            }
            target.set(axis);
        }
    }
    
    @Override
    public void unsetAxis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.AXIS$8);
        }
    }
    
    @Override
    public boolean getDataField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DATAFIELD$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DATAFIELD$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDataField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DATAFIELD$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DATAFIELD$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DATAFIELD$10) != null;
        }
    }
    
    @Override
    public void setDataField(final boolean dataField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DATAFIELD$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DATAFIELD$10);
            }
            target.setBooleanValue(dataField);
        }
    }
    
    @Override
    public void xsetDataField(final XmlBoolean dataField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DATAFIELD$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DATAFIELD$10);
            }
            target.set(dataField);
        }
    }
    
    @Override
    public void unsetDataField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DATAFIELD$10);
        }
    }
    
    @Override
    public String getSubtotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALCAPTION$12);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetSubtotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALCAPTION$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetSubtotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALCAPTION$12) != null;
        }
    }
    
    @Override
    public void setSubtotalCaption(final String subtotalCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALCAPTION$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SUBTOTALCAPTION$12);
            }
            target.setStringValue(subtotalCaption);
        }
    }
    
    @Override
    public void xsetSubtotalCaption(final STXstring subtotalCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALCAPTION$12);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotFieldImpl.SUBTOTALCAPTION$12);
            }
            target.set(subtotalCaption);
        }
    }
    
    @Override
    public void unsetSubtotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SUBTOTALCAPTION$12);
        }
    }
    
    @Override
    public boolean getShowDropDowns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowDropDowns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDropDowns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWDROPDOWNS$14) != null;
        }
    }
    
    @Override
    public void setShowDropDowns(final boolean showDropDowns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            }
            target.setBooleanValue(showDropDowns);
        }
    }
    
    @Override
    public void xsetShowDropDowns(final XmlBoolean showDropDowns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWDROPDOWNS$14);
            }
            target.set(showDropDowns);
        }
    }
    
    @Override
    public void unsetShowDropDowns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SHOWDROPDOWNS$14);
        }
    }
    
    @Override
    public boolean getHiddenLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDDENLEVEL$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.HIDDENLEVEL$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHiddenLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDDENLEVEL$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.HIDDENLEVEL$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHiddenLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.HIDDENLEVEL$16) != null;
        }
    }
    
    @Override
    public void setHiddenLevel(final boolean hiddenLevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDDENLEVEL$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.HIDDENLEVEL$16);
            }
            target.setBooleanValue(hiddenLevel);
        }
    }
    
    @Override
    public void xsetHiddenLevel(final XmlBoolean hiddenLevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDDENLEVEL$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.HIDDENLEVEL$16);
            }
            target.set(hiddenLevel);
        }
    }
    
    @Override
    public void unsetHiddenLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.HIDDENLEVEL$16);
        }
    }
    
    @Override
    public String getUniqueMemberProperty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetUniqueMemberProperty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueMemberProperty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18) != null;
        }
    }
    
    @Override
    public void setUniqueMemberProperty(final String uniqueMemberProperty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18);
            }
            target.setStringValue(uniqueMemberProperty);
        }
    }
    
    @Override
    public void xsetUniqueMemberProperty(final STXstring uniqueMemberProperty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18);
            }
            target.set(uniqueMemberProperty);
        }
    }
    
    @Override
    public void unsetUniqueMemberProperty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.UNIQUEMEMBERPROPERTY$18);
        }
    }
    
    @Override
    public boolean getCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.COMPACT$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.COMPACT$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.COMPACT$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.COMPACT$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.COMPACT$20) != null;
        }
    }
    
    @Override
    public void setCompact(final boolean compact) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.COMPACT$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.COMPACT$20);
            }
            target.setBooleanValue(compact);
        }
    }
    
    @Override
    public void xsetCompact(final XmlBoolean compact) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.COMPACT$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.COMPACT$20);
            }
            target.set(compact);
        }
    }
    
    @Override
    public void unsetCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.COMPACT$20);
        }
    }
    
    @Override
    public boolean getAllDrilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.ALLDRILLED$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.ALLDRILLED$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAllDrilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.ALLDRILLED$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.ALLDRILLED$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAllDrilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.ALLDRILLED$22) != null;
        }
    }
    
    @Override
    public void setAllDrilled(final boolean allDrilled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.ALLDRILLED$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.ALLDRILLED$22);
            }
            target.setBooleanValue(allDrilled);
        }
    }
    
    @Override
    public void xsetAllDrilled(final XmlBoolean allDrilled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.ALLDRILLED$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.ALLDRILLED$22);
            }
            target.set(allDrilled);
        }
    }
    
    @Override
    public void unsetAllDrilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.ALLDRILLED$22);
        }
    }
    
    @Override
    public long getNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.NUMFMTID$24);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STNumFmtId xgetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTPivotFieldImpl.NUMFMTID$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.NUMFMTID$24) != null;
        }
    }
    
    @Override
    public void setNumFmtId(final long numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.NUMFMTID$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.NUMFMTID$24);
            }
            target.setLongValue(numFmtId);
        }
    }
    
    @Override
    public void xsetNumFmtId(final STNumFmtId numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTPivotFieldImpl.NUMFMTID$24);
            if (target == null) {
                target = (STNumFmtId)this.get_store().add_attribute_user(CTPivotFieldImpl.NUMFMTID$24);
            }
            target.set(numFmtId);
        }
    }
    
    @Override
    public void unsetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.NUMFMTID$24);
        }
    }
    
    @Override
    public boolean getOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.OUTLINE$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.OUTLINE$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.OUTLINE$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.OUTLINE$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.OUTLINE$26) != null;
        }
    }
    
    @Override
    public void setOutline(final boolean outline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.OUTLINE$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.OUTLINE$26);
            }
            target.setBooleanValue(outline);
        }
    }
    
    @Override
    public void xsetOutline(final XmlBoolean outline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.OUTLINE$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.OUTLINE$26);
            }
            target.set(outline);
        }
    }
    
    @Override
    public void unsetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.OUTLINE$26);
        }
    }
    
    @Override
    public boolean getSubtotalTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALTOP$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SUBTOTALTOP$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSubtotalTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALTOP$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SUBTOTALTOP$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSubtotalTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALTOP$28) != null;
        }
    }
    
    @Override
    public void setSubtotalTop(final boolean subtotalTop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALTOP$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SUBTOTALTOP$28);
            }
            target.setBooleanValue(subtotalTop);
        }
    }
    
    @Override
    public void xsetSubtotalTop(final XmlBoolean subtotalTop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SUBTOTALTOP$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SUBTOTALTOP$28);
            }
            target.set(subtotalTop);
        }
    }
    
    @Override
    public void unsetSubtotalTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SUBTOTALTOP$28);
        }
    }
    
    @Override
    public boolean getDragToRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOROW$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTOROW$30);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDragToRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOROW$30);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTOROW$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDragToRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOROW$30) != null;
        }
    }
    
    @Override
    public void setDragToRow(final boolean dragToRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOROW$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTOROW$30);
            }
            target.setBooleanValue(dragToRow);
        }
    }
    
    @Override
    public void xsetDragToRow(final XmlBoolean dragToRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOROW$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTOROW$30);
            }
            target.set(dragToRow);
        }
    }
    
    @Override
    public void unsetDragToRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DRAGTOROW$30);
        }
    }
    
    @Override
    public boolean getDragToCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOCOL$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTOCOL$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDragToCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOCOL$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTOCOL$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDragToCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOCOL$32) != null;
        }
    }
    
    @Override
    public void setDragToCol(final boolean dragToCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOCOL$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTOCOL$32);
            }
            target.setBooleanValue(dragToCol);
        }
    }
    
    @Override
    public void xsetDragToCol(final XmlBoolean dragToCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOCOL$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTOCOL$32);
            }
            target.set(dragToCol);
        }
    }
    
    @Override
    public void unsetDragToCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DRAGTOCOL$32);
        }
    }
    
    @Override
    public boolean getMultipleItemSelectionAllowed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMultipleItemSelectionAllowed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMultipleItemSelectionAllowed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34) != null;
        }
    }
    
    @Override
    public void setMultipleItemSelectionAllowed(final boolean multipleItemSelectionAllowed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            }
            target.setBooleanValue(multipleItemSelectionAllowed);
        }
    }
    
    @Override
    public void xsetMultipleItemSelectionAllowed(final XmlBoolean multipleItemSelectionAllowed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
            }
            target.set(multipleItemSelectionAllowed);
        }
    }
    
    @Override
    public void unsetMultipleItemSelectionAllowed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.MULTIPLEITEMSELECTIONALLOWED$34);
        }
    }
    
    @Override
    public boolean getDragToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOPAGE$36);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTOPAGE$36);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDragToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOPAGE$36);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTOPAGE$36);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDragToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOPAGE$36) != null;
        }
    }
    
    @Override
    public void setDragToPage(final boolean dragToPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOPAGE$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTOPAGE$36);
            }
            target.setBooleanValue(dragToPage);
        }
    }
    
    @Override
    public void xsetDragToPage(final XmlBoolean dragToPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTOPAGE$36);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTOPAGE$36);
            }
            target.set(dragToPage);
        }
    }
    
    @Override
    public void unsetDragToPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DRAGTOPAGE$36);
        }
    }
    
    @Override
    public boolean getDragToData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTODATA$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTODATA$38);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDragToData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTODATA$38);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DRAGTODATA$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDragToData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTODATA$38) != null;
        }
    }
    
    @Override
    public void setDragToData(final boolean dragToData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTODATA$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTODATA$38);
            }
            target.setBooleanValue(dragToData);
        }
    }
    
    @Override
    public void xsetDragToData(final XmlBoolean dragToData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGTODATA$38);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGTODATA$38);
            }
            target.set(dragToData);
        }
    }
    
    @Override
    public void unsetDragToData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DRAGTODATA$38);
        }
    }
    
    @Override
    public boolean getDragOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGOFF$40);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DRAGOFF$40);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDragOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGOFF$40);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DRAGOFF$40);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDragOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGOFF$40) != null;
        }
    }
    
    @Override
    public void setDragOff(final boolean dragOff) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGOFF$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGOFF$40);
            }
            target.setBooleanValue(dragOff);
        }
    }
    
    @Override
    public void xsetDragOff(final XmlBoolean dragOff) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DRAGOFF$40);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DRAGOFF$40);
            }
            target.set(dragOff);
        }
    }
    
    @Override
    public void unsetDragOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DRAGOFF$40);
        }
    }
    
    @Override
    public boolean getShowAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWALL$42);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SHOWALL$42);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWALL$42);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SHOWALL$42);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWALL$42) != null;
        }
    }
    
    @Override
    public void setShowAll(final boolean showAll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWALL$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWALL$42);
            }
            target.setBooleanValue(showAll);
        }
    }
    
    @Override
    public void xsetShowAll(final XmlBoolean showAll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWALL$42);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWALL$42);
            }
            target.set(showAll);
        }
    }
    
    @Override
    public void unsetShowAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SHOWALL$42);
        }
    }
    
    @Override
    public boolean getInsertBlankRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTBLANKROW$44);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.INSERTBLANKROW$44);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInsertBlankRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTBLANKROW$44);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.INSERTBLANKROW$44);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsertBlankRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTBLANKROW$44) != null;
        }
    }
    
    @Override
    public void setInsertBlankRow(final boolean insertBlankRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTBLANKROW$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.INSERTBLANKROW$44);
            }
            target.setBooleanValue(insertBlankRow);
        }
    }
    
    @Override
    public void xsetInsertBlankRow(final XmlBoolean insertBlankRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTBLANKROW$44);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.INSERTBLANKROW$44);
            }
            target.set(insertBlankRow);
        }
    }
    
    @Override
    public void unsetInsertBlankRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.INSERTBLANKROW$44);
        }
    }
    
    @Override
    public boolean getServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SERVERFIELD$46);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SERVERFIELD$46);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SERVERFIELD$46);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SERVERFIELD$46);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SERVERFIELD$46) != null;
        }
    }
    
    @Override
    public void setServerField(final boolean serverField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SERVERFIELD$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SERVERFIELD$46);
            }
            target.setBooleanValue(serverField);
        }
    }
    
    @Override
    public void xsetServerField(final XmlBoolean serverField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SERVERFIELD$46);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SERVERFIELD$46);
            }
            target.set(serverField);
        }
    }
    
    @Override
    public void unsetServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SERVERFIELD$46);
        }
    }
    
    @Override
    public boolean getInsertPageBreak() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInsertPageBreak() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsertPageBreak() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTPAGEBREAK$48) != null;
        }
    }
    
    @Override
    public void setInsertPageBreak(final boolean insertPageBreak) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            }
            target.setBooleanValue(insertPageBreak);
        }
    }
    
    @Override
    public void xsetInsertPageBreak(final XmlBoolean insertPageBreak) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.INSERTPAGEBREAK$48);
            }
            target.set(insertPageBreak);
        }
    }
    
    @Override
    public void unsetInsertPageBreak() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.INSERTPAGEBREAK$48);
        }
    }
    
    @Override
    public boolean getAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.AUTOSHOW$50);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.AUTOSHOW$50);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.AUTOSHOW$50);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.AUTOSHOW$50);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.AUTOSHOW$50) != null;
        }
    }
    
    @Override
    public void setAutoShow(final boolean autoShow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.AUTOSHOW$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.AUTOSHOW$50);
            }
            target.setBooleanValue(autoShow);
        }
    }
    
    @Override
    public void xsetAutoShow(final XmlBoolean autoShow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.AUTOSHOW$50);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.AUTOSHOW$50);
            }
            target.set(autoShow);
        }
    }
    
    @Override
    public void unsetAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.AUTOSHOW$50);
        }
    }
    
    @Override
    public boolean getTopAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.TOPAUTOSHOW$52);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.TOPAUTOSHOW$52);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTopAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.TOPAUTOSHOW$52);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.TOPAUTOSHOW$52);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTopAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.TOPAUTOSHOW$52) != null;
        }
    }
    
    @Override
    public void setTopAutoShow(final boolean topAutoShow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.TOPAUTOSHOW$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.TOPAUTOSHOW$52);
            }
            target.setBooleanValue(topAutoShow);
        }
    }
    
    @Override
    public void xsetTopAutoShow(final XmlBoolean topAutoShow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.TOPAUTOSHOW$52);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.TOPAUTOSHOW$52);
            }
            target.set(topAutoShow);
        }
    }
    
    @Override
    public void unsetTopAutoShow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.TOPAUTOSHOW$52);
        }
    }
    
    @Override
    public boolean getHideNewItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDENEWITEMS$54);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.HIDENEWITEMS$54);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHideNewItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDENEWITEMS$54);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.HIDENEWITEMS$54);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHideNewItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.HIDENEWITEMS$54) != null;
        }
    }
    
    @Override
    public void setHideNewItems(final boolean hideNewItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDENEWITEMS$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.HIDENEWITEMS$54);
            }
            target.setBooleanValue(hideNewItems);
        }
    }
    
    @Override
    public void xsetHideNewItems(final XmlBoolean hideNewItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.HIDENEWITEMS$54);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.HIDENEWITEMS$54);
            }
            target.set(hideNewItems);
        }
    }
    
    @Override
    public void unsetHideNewItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.HIDENEWITEMS$54);
        }
    }
    
    @Override
    public boolean getMeasureFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MEASUREFILTER$56);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.MEASUREFILTER$56);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMeasureFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MEASUREFILTER$56);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.MEASUREFILTER$56);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMeasureFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.MEASUREFILTER$56) != null;
        }
    }
    
    @Override
    public void setMeasureFilter(final boolean measureFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MEASUREFILTER$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.MEASUREFILTER$56);
            }
            target.setBooleanValue(measureFilter);
        }
    }
    
    @Override
    public void xsetMeasureFilter(final XmlBoolean measureFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MEASUREFILTER$56);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.MEASUREFILTER$56);
            }
            target.set(measureFilter);
        }
    }
    
    @Override
    public void unsetMeasureFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.MEASUREFILTER$56);
        }
    }
    
    @Override
    public boolean getIncludeNewItemsInFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIncludeNewItemsInFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIncludeNewItemsInFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58) != null;
        }
    }
    
    @Override
    public void setIncludeNewItemsInFilter(final boolean includeNewItemsInFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            }
            target.setBooleanValue(includeNewItemsInFilter);
        }
    }
    
    @Override
    public void xsetIncludeNewItemsInFilter(final XmlBoolean includeNewItemsInFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
            }
            target.set(includeNewItemsInFilter);
        }
    }
    
    @Override
    public void unsetIncludeNewItemsInFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.INCLUDENEWITEMSINFILTER$58);
        }
    }
    
    @Override
    public long getItemPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetItemPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetItemPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.ITEMPAGECOUNT$60) != null;
        }
    }
    
    @Override
    public void setItemPageCount(final long itemPageCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            }
            target.setLongValue(itemPageCount);
        }
    }
    
    @Override
    public void xsetItemPageCount(final XmlUnsignedInt itemPageCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotFieldImpl.ITEMPAGECOUNT$60);
            }
            target.set(itemPageCount);
        }
    }
    
    @Override
    public void unsetItemPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.ITEMPAGECOUNT$60);
        }
    }
    
    @Override
    public STFieldSortType.Enum getSortType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SORTTYPE$62);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SORTTYPE$62);
            }
            if (target == null) {
                return null;
            }
            return (STFieldSortType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STFieldSortType xgetSortType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFieldSortType target = null;
            target = (STFieldSortType)this.get_store().find_attribute_user(CTPivotFieldImpl.SORTTYPE$62);
            if (target == null) {
                target = (STFieldSortType)this.get_default_attribute_value(CTPivotFieldImpl.SORTTYPE$62);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSortType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SORTTYPE$62) != null;
        }
    }
    
    @Override
    public void setSortType(final STFieldSortType.Enum sortType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SORTTYPE$62);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SORTTYPE$62);
            }
            target.setEnumValue((StringEnumAbstractBase)sortType);
        }
    }
    
    @Override
    public void xsetSortType(final STFieldSortType sortType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFieldSortType target = null;
            target = (STFieldSortType)this.get_store().find_attribute_user(CTPivotFieldImpl.SORTTYPE$62);
            if (target == null) {
                target = (STFieldSortType)this.get_store().add_attribute_user(CTPivotFieldImpl.SORTTYPE$62);
            }
            target.set((XmlObject)sortType);
        }
    }
    
    @Override
    public void unsetSortType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SORTTYPE$62);
        }
    }
    
    @Override
    public boolean getDataSourceSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DATASOURCESORT$64);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDataSourceSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DATASOURCESORT$64);
            return target;
        }
    }
    
    @Override
    public boolean isSetDataSourceSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DATASOURCESORT$64) != null;
        }
    }
    
    @Override
    public void setDataSourceSort(final boolean dataSourceSort) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DATASOURCESORT$64);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DATASOURCESORT$64);
            }
            target.setBooleanValue(dataSourceSort);
        }
    }
    
    @Override
    public void xsetDataSourceSort(final XmlBoolean dataSourceSort) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DATASOURCESORT$64);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DATASOURCESORT$64);
            }
            target.set(dataSourceSort);
        }
    }
    
    @Override
    public void unsetDataSourceSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DATASOURCESORT$64);
        }
    }
    
    @Override
    public boolean getNonAutoSortDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNonAutoSortDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNonAutoSortDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66) != null;
        }
    }
    
    @Override
    public void setNonAutoSortDefault(final boolean nonAutoSortDefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            }
            target.setBooleanValue(nonAutoSortDefault);
        }
    }
    
    @Override
    public void xsetNonAutoSortDefault(final XmlBoolean nonAutoSortDefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
            }
            target.set(nonAutoSortDefault);
        }
    }
    
    @Override
    public void unsetNonAutoSortDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.NONAUTOSORTDEFAULT$66);
        }
    }
    
    @Override
    public long getRankBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.RANKBY$68);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetRankBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotFieldImpl.RANKBY$68);
            return target;
        }
    }
    
    @Override
    public boolean isSetRankBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.RANKBY$68) != null;
        }
    }
    
    @Override
    public void setRankBy(final long rankBy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.RANKBY$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.RANKBY$68);
            }
            target.setLongValue(rankBy);
        }
    }
    
    @Override
    public void xsetRankBy(final XmlUnsignedInt rankBy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotFieldImpl.RANKBY$68);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotFieldImpl.RANKBY$68);
            }
            target.set(rankBy);
        }
    }
    
    @Override
    public void unsetRankBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.RANKBY$68);
        }
    }
    
    @Override
    public boolean getDefaultSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDefaultSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTSUBTOTAL$70) != null;
        }
    }
    
    @Override
    public void setDefaultSubtotal(final boolean defaultSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            }
            target.setBooleanValue(defaultSubtotal);
        }
    }
    
    @Override
    public void xsetDefaultSubtotal(final XmlBoolean defaultSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
            }
            target.set(defaultSubtotal);
        }
    }
    
    @Override
    public void unsetDefaultSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DEFAULTSUBTOTAL$70);
        }
    }
    
    @Override
    public boolean getSumSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SUMSUBTOTAL$72);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SUMSUBTOTAL$72);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSumSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SUMSUBTOTAL$72);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SUMSUBTOTAL$72);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSumSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SUMSUBTOTAL$72) != null;
        }
    }
    
    @Override
    public void setSumSubtotal(final boolean sumSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SUMSUBTOTAL$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SUMSUBTOTAL$72);
            }
            target.setBooleanValue(sumSubtotal);
        }
    }
    
    @Override
    public void xsetSumSubtotal(final XmlBoolean sumSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SUMSUBTOTAL$72);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SUMSUBTOTAL$72);
            }
            target.set(sumSubtotal);
        }
    }
    
    @Override
    public void unsetSumSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SUMSUBTOTAL$72);
        }
    }
    
    @Override
    public boolean getCountASubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCountASubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCountASubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTASUBTOTAL$74) != null;
        }
    }
    
    @Override
    public void setCountASubtotal(final boolean countASubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            }
            target.setBooleanValue(countASubtotal);
        }
    }
    
    @Override
    public void xsetCountASubtotal(final XmlBoolean countASubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.COUNTASUBTOTAL$74);
            }
            target.set(countASubtotal);
        }
    }
    
    @Override
    public void unsetCountASubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.COUNTASUBTOTAL$74);
        }
    }
    
    @Override
    public boolean getAvgSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.AVGSUBTOTAL$76);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.AVGSUBTOTAL$76);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAvgSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.AVGSUBTOTAL$76);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.AVGSUBTOTAL$76);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAvgSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.AVGSUBTOTAL$76) != null;
        }
    }
    
    @Override
    public void setAvgSubtotal(final boolean avgSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.AVGSUBTOTAL$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.AVGSUBTOTAL$76);
            }
            target.setBooleanValue(avgSubtotal);
        }
    }
    
    @Override
    public void xsetAvgSubtotal(final XmlBoolean avgSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.AVGSUBTOTAL$76);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.AVGSUBTOTAL$76);
            }
            target.set(avgSubtotal);
        }
    }
    
    @Override
    public void unsetAvgSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.AVGSUBTOTAL$76);
        }
    }
    
    @Override
    public boolean getMaxSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MAXSUBTOTAL$78);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.MAXSUBTOTAL$78);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMaxSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MAXSUBTOTAL$78);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.MAXSUBTOTAL$78);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.MAXSUBTOTAL$78) != null;
        }
    }
    
    @Override
    public void setMaxSubtotal(final boolean maxSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MAXSUBTOTAL$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.MAXSUBTOTAL$78);
            }
            target.setBooleanValue(maxSubtotal);
        }
    }
    
    @Override
    public void xsetMaxSubtotal(final XmlBoolean maxSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MAXSUBTOTAL$78);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.MAXSUBTOTAL$78);
            }
            target.set(maxSubtotal);
        }
    }
    
    @Override
    public void unsetMaxSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.MAXSUBTOTAL$78);
        }
    }
    
    @Override
    public boolean getMinSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MINSUBTOTAL$80);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.MINSUBTOTAL$80);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMinSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MINSUBTOTAL$80);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.MINSUBTOTAL$80);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.MINSUBTOTAL$80) != null;
        }
    }
    
    @Override
    public void setMinSubtotal(final boolean minSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.MINSUBTOTAL$80);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.MINSUBTOTAL$80);
            }
            target.setBooleanValue(minSubtotal);
        }
    }
    
    @Override
    public void xsetMinSubtotal(final XmlBoolean minSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.MINSUBTOTAL$80);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.MINSUBTOTAL$80);
            }
            target.set(minSubtotal);
        }
    }
    
    @Override
    public void unsetMinSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.MINSUBTOTAL$80);
        }
    }
    
    @Override
    public boolean getProductSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetProductSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProductSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.PRODUCTSUBTOTAL$82) != null;
        }
    }
    
    @Override
    public void setProductSubtotal(final boolean productSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            }
            target.setBooleanValue(productSubtotal);
        }
    }
    
    @Override
    public void xsetProductSubtotal(final XmlBoolean productSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
            }
            target.set(productSubtotal);
        }
    }
    
    @Override
    public void unsetProductSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.PRODUCTSUBTOTAL$82);
        }
    }
    
    @Override
    public boolean getCountSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCountSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCountSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTSUBTOTAL$84) != null;
        }
    }
    
    @Override
    public void setCountSubtotal(final boolean countSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            }
            target.setBooleanValue(countSubtotal);
        }
    }
    
    @Override
    public void xsetCountSubtotal(final XmlBoolean countSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.COUNTSUBTOTAL$84);
            }
            target.set(countSubtotal);
        }
    }
    
    @Override
    public void unsetCountSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.COUNTSUBTOTAL$84);
        }
    }
    
    @Override
    public boolean getStdDevSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetStdDevSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStdDevSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVSUBTOTAL$86) != null;
        }
    }
    
    @Override
    public void setStdDevSubtotal(final boolean stdDevSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            }
            target.setBooleanValue(stdDevSubtotal);
        }
    }
    
    @Override
    public void xsetStdDevSubtotal(final XmlBoolean stdDevSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
            }
            target.set(stdDevSubtotal);
        }
    }
    
    @Override
    public void unsetStdDevSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.STDDEVSUBTOTAL$86);
        }
    }
    
    @Override
    public boolean getStdDevPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetStdDevPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStdDevPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVPSUBTOTAL$88) != null;
        }
    }
    
    @Override
    public void setStdDevPSubtotal(final boolean stdDevPSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            }
            target.setBooleanValue(stdDevPSubtotal);
        }
    }
    
    @Override
    public void xsetStdDevPSubtotal(final XmlBoolean stdDevPSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
            }
            target.set(stdDevPSubtotal);
        }
    }
    
    @Override
    public void unsetStdDevPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.STDDEVPSUBTOTAL$88);
        }
    }
    
    @Override
    public boolean getVarSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.VARSUBTOTAL$90);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.VARSUBTOTAL$90);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetVarSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.VARSUBTOTAL$90);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.VARSUBTOTAL$90);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVarSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.VARSUBTOTAL$90) != null;
        }
    }
    
    @Override
    public void setVarSubtotal(final boolean varSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.VARSUBTOTAL$90);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.VARSUBTOTAL$90);
            }
            target.setBooleanValue(varSubtotal);
        }
    }
    
    @Override
    public void xsetVarSubtotal(final XmlBoolean varSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.VARSUBTOTAL$90);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.VARSUBTOTAL$90);
            }
            target.set(varSubtotal);
        }
    }
    
    @Override
    public void unsetVarSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.VARSUBTOTAL$90);
        }
    }
    
    @Override
    public boolean getVarPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.VARPSUBTOTAL$92);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.VARPSUBTOTAL$92);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetVarPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.VARPSUBTOTAL$92);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.VARPSUBTOTAL$92);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVarPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.VARPSUBTOTAL$92) != null;
        }
    }
    
    @Override
    public void setVarPSubtotal(final boolean varPSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.VARPSUBTOTAL$92);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.VARPSUBTOTAL$92);
            }
            target.setBooleanValue(varPSubtotal);
        }
    }
    
    @Override
    public void xsetVarPSubtotal(final XmlBoolean varPSubtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.VARPSUBTOTAL$92);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.VARPSUBTOTAL$92);
            }
            target.set(varPSubtotal);
        }
    }
    
    @Override
    public void unsetVarPSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.VARPSUBTOTAL$92);
        }
    }
    
    @Override
    public boolean getShowPropCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPCELL$94);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SHOWPROPCELL$94);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowPropCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPCELL$94);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SHOWPROPCELL$94);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowPropCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPCELL$94) != null;
        }
    }
    
    @Override
    public void setShowPropCell(final boolean showPropCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPCELL$94);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWPROPCELL$94);
            }
            target.setBooleanValue(showPropCell);
        }
    }
    
    @Override
    public void xsetShowPropCell(final XmlBoolean showPropCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPCELL$94);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWPROPCELL$94);
            }
            target.set(showPropCell);
        }
    }
    
    @Override
    public void unsetShowPropCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SHOWPROPCELL$94);
        }
    }
    
    @Override
    public boolean getShowPropTip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPTIP$96);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SHOWPROPTIP$96);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowPropTip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPTIP$96);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SHOWPROPTIP$96);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowPropTip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPTIP$96) != null;
        }
    }
    
    @Override
    public void setShowPropTip(final boolean showPropTip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPTIP$96);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWPROPTIP$96);
            }
            target.setBooleanValue(showPropTip);
        }
    }
    
    @Override
    public void xsetShowPropTip(final XmlBoolean showPropTip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPTIP$96);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWPROPTIP$96);
            }
            target.set(showPropTip);
        }
    }
    
    @Override
    public void unsetShowPropTip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SHOWPROPTIP$96);
        }
    }
    
    @Override
    public boolean getShowPropAsCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowPropAsCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowPropAsCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPASCAPTION$98) != null;
        }
    }
    
    @Override
    public void setShowPropAsCaption(final boolean showPropAsCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            }
            target.setBooleanValue(showPropAsCaption);
        }
    }
    
    @Override
    public void xsetShowPropAsCaption(final XmlBoolean showPropAsCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
            }
            target.set(showPropAsCaption);
        }
    }
    
    @Override
    public void unsetShowPropAsCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.SHOWPROPASCAPTION$98);
        }
    }
    
    @Override
    public boolean getDefaultAttributeDrillState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDefaultAttributeDrillState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultAttributeDrillState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100) != null;
        }
    }
    
    @Override
    public void setDefaultAttributeDrillState(final boolean defaultAttributeDrillState) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            }
            target.setBooleanValue(defaultAttributeDrillState);
        }
    }
    
    @Override
    public void xsetDefaultAttributeDrillState(final XmlBoolean defaultAttributeDrillState) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
            }
            target.set(defaultAttributeDrillState);
        }
    }
    
    @Override
    public void unsetDefaultAttributeDrillState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldImpl.DEFAULTATTRIBUTEDRILLSTATE$100);
        }
    }
    
    static {
        ITEMS$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "items");
        AUTOSORTSCOPE$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "autoSortScope");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        NAME$6 = new QName("", "name");
        AXIS$8 = new QName("", "axis");
        DATAFIELD$10 = new QName("", "dataField");
        SUBTOTALCAPTION$12 = new QName("", "subtotalCaption");
        SHOWDROPDOWNS$14 = new QName("", "showDropDowns");
        HIDDENLEVEL$16 = new QName("", "hiddenLevel");
        UNIQUEMEMBERPROPERTY$18 = new QName("", "uniqueMemberProperty");
        COMPACT$20 = new QName("", "compact");
        ALLDRILLED$22 = new QName("", "allDrilled");
        NUMFMTID$24 = new QName("", "numFmtId");
        OUTLINE$26 = new QName("", "outline");
        SUBTOTALTOP$28 = new QName("", "subtotalTop");
        DRAGTOROW$30 = new QName("", "dragToRow");
        DRAGTOCOL$32 = new QName("", "dragToCol");
        MULTIPLEITEMSELECTIONALLOWED$34 = new QName("", "multipleItemSelectionAllowed");
        DRAGTOPAGE$36 = new QName("", "dragToPage");
        DRAGTODATA$38 = new QName("", "dragToData");
        DRAGOFF$40 = new QName("", "dragOff");
        SHOWALL$42 = new QName("", "showAll");
        INSERTBLANKROW$44 = new QName("", "insertBlankRow");
        SERVERFIELD$46 = new QName("", "serverField");
        INSERTPAGEBREAK$48 = new QName("", "insertPageBreak");
        AUTOSHOW$50 = new QName("", "autoShow");
        TOPAUTOSHOW$52 = new QName("", "topAutoShow");
        HIDENEWITEMS$54 = new QName("", "hideNewItems");
        MEASUREFILTER$56 = new QName("", "measureFilter");
        INCLUDENEWITEMSINFILTER$58 = new QName("", "includeNewItemsInFilter");
        ITEMPAGECOUNT$60 = new QName("", "itemPageCount");
        SORTTYPE$62 = new QName("", "sortType");
        DATASOURCESORT$64 = new QName("", "dataSourceSort");
        NONAUTOSORTDEFAULT$66 = new QName("", "nonAutoSortDefault");
        RANKBY$68 = new QName("", "rankBy");
        DEFAULTSUBTOTAL$70 = new QName("", "defaultSubtotal");
        SUMSUBTOTAL$72 = new QName("", "sumSubtotal");
        COUNTASUBTOTAL$74 = new QName("", "countASubtotal");
        AVGSUBTOTAL$76 = new QName("", "avgSubtotal");
        MAXSUBTOTAL$78 = new QName("", "maxSubtotal");
        MINSUBTOTAL$80 = new QName("", "minSubtotal");
        PRODUCTSUBTOTAL$82 = new QName("", "productSubtotal");
        COUNTSUBTOTAL$84 = new QName("", "countSubtotal");
        STDDEVSUBTOTAL$86 = new QName("", "stdDevSubtotal");
        STDDEVPSUBTOTAL$88 = new QName("", "stdDevPSubtotal");
        VARSUBTOTAL$90 = new QName("", "varSubtotal");
        VARPSUBTOTAL$92 = new QName("", "varPSubtotal");
        SHOWPROPCELL$94 = new QName("", "showPropCell");
        SHOWPROPTIP$96 = new QName("", "showPropTip");
        SHOWPROPASCAPTION$98 = new QName("", "showPropAsCaption");
        DEFAULTATTRIBUTEDRILLSTATE$100 = new QName("", "defaultAttributeDrillState");
    }
}
