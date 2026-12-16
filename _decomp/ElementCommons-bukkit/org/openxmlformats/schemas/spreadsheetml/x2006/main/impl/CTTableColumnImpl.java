// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDxfId;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STTotalsRowFunction;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlColumnPr;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableFormula;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumn;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableColumnImpl extends XmlComplexContentImpl implements CTTableColumn
{
    private static final long serialVersionUID = 1L;
    private static final QName CALCULATEDCOLUMNFORMULA$0;
    private static final QName TOTALSROWFORMULA$2;
    private static final QName XMLCOLUMNPR$4;
    private static final QName EXTLST$6;
    private static final QName ID$8;
    private static final QName UNIQUENAME$10;
    private static final QName NAME$12;
    private static final QName TOTALSROWFUNCTION$14;
    private static final QName TOTALSROWLABEL$16;
    private static final QName QUERYTABLEFIELDID$18;
    private static final QName HEADERROWDXFID$20;
    private static final QName DATADXFID$22;
    private static final QName TOTALSROWDXFID$24;
    private static final QName HEADERROWCELLSTYLE$26;
    private static final QName DATACELLSTYLE$28;
    private static final QName TOTALSROWCELLSTYLE$30;
    
    public CTTableColumnImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTableFormula getCalculatedColumnFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableFormula target = null;
            target = (CTTableFormula)this.get_store().find_element_user(CTTableColumnImpl.CALCULATEDCOLUMNFORMULA$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalculatedColumnFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableColumnImpl.CALCULATEDCOLUMNFORMULA$0) != 0;
        }
    }
    
    @Override
    public void setCalculatedColumnFormula(final CTTableFormula calculatedColumnFormula) {
        this.generatedSetterHelperImpl((XmlObject)calculatedColumnFormula, CTTableColumnImpl.CALCULATEDCOLUMNFORMULA$0, 0, (short)1);
    }
    
    @Override
    public CTTableFormula addNewCalculatedColumnFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableFormula target = null;
            target = (CTTableFormula)this.get_store().add_element_user(CTTableColumnImpl.CALCULATEDCOLUMNFORMULA$0);
            return target;
        }
    }
    
    @Override
    public void unsetCalculatedColumnFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableColumnImpl.CALCULATEDCOLUMNFORMULA$0, 0);
        }
    }
    
    @Override
    public CTTableFormula getTotalsRowFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableFormula target = null;
            target = (CTTableFormula)this.get_store().find_element_user(CTTableColumnImpl.TOTALSROWFORMULA$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableColumnImpl.TOTALSROWFORMULA$2) != 0;
        }
    }
    
    @Override
    public void setTotalsRowFormula(final CTTableFormula totalsRowFormula) {
        this.generatedSetterHelperImpl((XmlObject)totalsRowFormula, CTTableColumnImpl.TOTALSROWFORMULA$2, 0, (short)1);
    }
    
    @Override
    public CTTableFormula addNewTotalsRowFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableFormula target = null;
            target = (CTTableFormula)this.get_store().add_element_user(CTTableColumnImpl.TOTALSROWFORMULA$2);
            return target;
        }
    }
    
    @Override
    public void unsetTotalsRowFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableColumnImpl.TOTALSROWFORMULA$2, 0);
        }
    }
    
    @Override
    public CTXmlColumnPr getXmlColumnPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXmlColumnPr target = null;
            target = (CTXmlColumnPr)this.get_store().find_element_user(CTTableColumnImpl.XMLCOLUMNPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetXmlColumnPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableColumnImpl.XMLCOLUMNPR$4) != 0;
        }
    }
    
    @Override
    public void setXmlColumnPr(final CTXmlColumnPr xmlColumnPr) {
        this.generatedSetterHelperImpl(xmlColumnPr, CTTableColumnImpl.XMLCOLUMNPR$4, 0, (short)1);
    }
    
    @Override
    public CTXmlColumnPr addNewXmlColumnPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXmlColumnPr target = null;
            target = (CTXmlColumnPr)this.get_store().add_element_user(CTTableColumnImpl.XMLCOLUMNPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetXmlColumnPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableColumnImpl.XMLCOLUMNPR$4, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTTableColumnImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTTableColumnImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTTableColumnImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTTableColumnImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableColumnImpl.EXTLST$6, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.ID$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableColumnImpl.ID$8);
            return target;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.ID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.ID$8);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableColumnImpl.ID$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableColumnImpl.ID$8);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.UNIQUENAME$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.UNIQUENAME$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.UNIQUENAME$10) != null;
        }
    }
    
    @Override
    public void setUniqueName(final String uniqueName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.UNIQUENAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.UNIQUENAME$10);
            }
            target.setStringValue(uniqueName);
        }
    }
    
    @Override
    public void xsetUniqueName(final STXstring uniqueName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.UNIQUENAME$10);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableColumnImpl.UNIQUENAME$10);
            }
            target.set(uniqueName);
        }
    }
    
    @Override
    public void unsetUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.UNIQUENAME$10);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.NAME$12);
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
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.NAME$12);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.NAME$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.NAME$12);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.NAME$12);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableColumnImpl.NAME$12);
            }
            target.set(name);
        }
    }
    
    @Override
    public STTotalsRowFunction.Enum getTotalsRowFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            }
            if (target == null) {
                return null;
            }
            return (STTotalsRowFunction.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTotalsRowFunction xgetTotalsRowFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTotalsRowFunction target = null;
            target = (STTotalsRowFunction)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            if (target == null) {
                target = (STTotalsRowFunction)this.get_default_attribute_value(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWFUNCTION$14) != null;
        }
    }
    
    @Override
    public void setTotalsRowFunction(final STTotalsRowFunction.Enum totalsRowFunction) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            }
            target.setEnumValue((StringEnumAbstractBase)totalsRowFunction);
        }
    }
    
    @Override
    public void xsetTotalsRowFunction(final STTotalsRowFunction totalsRowFunction) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTotalsRowFunction target = null;
            target = (STTotalsRowFunction)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            if (target == null) {
                target = (STTotalsRowFunction)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWFUNCTION$14);
            }
            target.set((XmlObject)totalsRowFunction);
        }
    }
    
    @Override
    public void unsetTotalsRowFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.TOTALSROWFUNCTION$14);
        }
    }
    
    @Override
    public String getTotalsRowLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWLABEL$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetTotalsRowLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWLABEL$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWLABEL$16) != null;
        }
    }
    
    @Override
    public void setTotalsRowLabel(final String totalsRowLabel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWLABEL$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWLABEL$16);
            }
            target.setStringValue(totalsRowLabel);
        }
    }
    
    @Override
    public void xsetTotalsRowLabel(final STXstring totalsRowLabel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWLABEL$16);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWLABEL$16);
            }
            target.set(totalsRowLabel);
        }
    }
    
    @Override
    public void unsetTotalsRowLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.TOTALSROWLABEL$16);
        }
    }
    
    @Override
    public long getQueryTableFieldId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.QUERYTABLEFIELDID$18);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetQueryTableFieldId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableColumnImpl.QUERYTABLEFIELDID$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetQueryTableFieldId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.QUERYTABLEFIELDID$18) != null;
        }
    }
    
    @Override
    public void setQueryTableFieldId(final long queryTableFieldId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.QUERYTABLEFIELDID$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.QUERYTABLEFIELDID$18);
            }
            target.setLongValue(queryTableFieldId);
        }
    }
    
    @Override
    public void xsetQueryTableFieldId(final XmlUnsignedInt queryTableFieldId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableColumnImpl.QUERYTABLEFIELDID$18);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableColumnImpl.QUERYTABLEFIELDID$18);
            }
            target.set(queryTableFieldId);
        }
    }
    
    @Override
    public void unsetQueryTableFieldId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.QUERYTABLEFIELDID$18);
        }
    }
    
    @Override
    public long getHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWDXFID$20);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWDXFID$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWDXFID$20) != null;
        }
    }
    
    @Override
    public void setHeaderRowDxfId(final long headerRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWDXFID$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.HEADERROWDXFID$20);
            }
            target.setLongValue(headerRowDxfId);
        }
    }
    
    @Override
    public void xsetHeaderRowDxfId(final STDxfId headerRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWDXFID$20);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableColumnImpl.HEADERROWDXFID$20);
            }
            target.set(headerRowDxfId);
        }
    }
    
    @Override
    public void unsetHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.HEADERROWDXFID$20);
        }
    }
    
    @Override
    public long getDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.DATADXFID$22);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableColumnImpl.DATADXFID$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.DATADXFID$22) != null;
        }
    }
    
    @Override
    public void setDataDxfId(final long dataDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.DATADXFID$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.DATADXFID$22);
            }
            target.setLongValue(dataDxfId);
        }
    }
    
    @Override
    public void xsetDataDxfId(final STDxfId dataDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableColumnImpl.DATADXFID$22);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableColumnImpl.DATADXFID$22);
            }
            target.set(dataDxfId);
        }
    }
    
    @Override
    public void unsetDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.DATADXFID$22);
        }
    }
    
    @Override
    public long getTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWDXFID$24);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWDXFID$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWDXFID$24) != null;
        }
    }
    
    @Override
    public void setTotalsRowDxfId(final long totalsRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWDXFID$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWDXFID$24);
            }
            target.setLongValue(totalsRowDxfId);
        }
    }
    
    @Override
    public void xsetTotalsRowDxfId(final STDxfId totalsRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWDXFID$24);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWDXFID$24);
            }
            target.set(totalsRowDxfId);
        }
    }
    
    @Override
    public void unsetTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.TOTALSROWDXFID$24);
        }
    }
    
    @Override
    public String getHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWCELLSTYLE$26);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWCELLSTYLE$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWCELLSTYLE$26) != null;
        }
    }
    
    @Override
    public void setHeaderRowCellStyle(final String headerRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWCELLSTYLE$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.HEADERROWCELLSTYLE$26);
            }
            target.setStringValue(headerRowCellStyle);
        }
    }
    
    @Override
    public void xsetHeaderRowCellStyle(final STXstring headerRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.HEADERROWCELLSTYLE$26);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableColumnImpl.HEADERROWCELLSTYLE$26);
            }
            target.set(headerRowCellStyle);
        }
    }
    
    @Override
    public void unsetHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.HEADERROWCELLSTYLE$26);
        }
    }
    
    @Override
    public String getDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.DATACELLSTYLE$28);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.DATACELLSTYLE$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.DATACELLSTYLE$28) != null;
        }
    }
    
    @Override
    public void setDataCellStyle(final String dataCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.DATACELLSTYLE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.DATACELLSTYLE$28);
            }
            target.setStringValue(dataCellStyle);
        }
    }
    
    @Override
    public void xsetDataCellStyle(final STXstring dataCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.DATACELLSTYLE$28);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableColumnImpl.DATACELLSTYLE$28);
            }
            target.set(dataCellStyle);
        }
    }
    
    @Override
    public void unsetDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.DATACELLSTYLE$28);
        }
    }
    
    @Override
    public String getTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWCELLSTYLE$30);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWCELLSTYLE$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWCELLSTYLE$30) != null;
        }
    }
    
    @Override
    public void setTotalsRowCellStyle(final String totalsRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWCELLSTYLE$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWCELLSTYLE$30);
            }
            target.setStringValue(totalsRowCellStyle);
        }
    }
    
    @Override
    public void xsetTotalsRowCellStyle(final STXstring totalsRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableColumnImpl.TOTALSROWCELLSTYLE$30);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableColumnImpl.TOTALSROWCELLSTYLE$30);
            }
            target.set(totalsRowCellStyle);
        }
    }
    
    @Override
    public void unsetTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnImpl.TOTALSROWCELLSTYLE$30);
        }
    }
    
    static {
        CALCULATEDCOLUMNFORMULA$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "calculatedColumnFormula");
        TOTALSROWFORMULA$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "totalsRowFormula");
        XMLCOLUMNPR$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "xmlColumnPr");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        ID$8 = new QName("", "id");
        UNIQUENAME$10 = new QName("", "uniqueName");
        NAME$12 = new QName("", "name");
        TOTALSROWFUNCTION$14 = new QName("", "totalsRowFunction");
        TOTALSROWLABEL$16 = new QName("", "totalsRowLabel");
        QUERYTABLEFIELDID$18 = new QName("", "queryTableFieldId");
        HEADERROWDXFID$20 = new QName("", "headerRowDxfId");
        DATADXFID$22 = new QName("", "dataDxfId");
        TOTALSROWDXFID$24 = new QName("", "totalsRowDxfId");
        HEADERROWCELLSTYLE$26 = new QName("", "headerRowCellStyle");
        DATACELLSTYLE$28 = new QName("", "dataCellStyle");
        TOTALSROWCELLSTYLE$30 = new QName("", "totalsRowCellStyle");
    }
}
