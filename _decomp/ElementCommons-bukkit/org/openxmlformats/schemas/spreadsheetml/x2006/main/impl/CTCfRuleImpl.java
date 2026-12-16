// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STTimePeriod;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STConditionalFormattingOperator;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDxfId;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfType;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIconSet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataBar;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColorScale;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFormula;
import org.apache.xmlbeans.SimpleValue;
import java.util.AbstractList;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCfRuleImpl extends XmlComplexContentImpl implements CTCfRule
{
    private static final long serialVersionUID = 1L;
    private static final QName FORMULA$0;
    private static final QName COLORSCALE$2;
    private static final QName DATABAR$4;
    private static final QName ICONSET$6;
    private static final QName EXTLST$8;
    private static final QName TYPE$10;
    private static final QName DXFID$12;
    private static final QName PRIORITY$14;
    private static final QName STOPIFTRUE$16;
    private static final QName ABOVEAVERAGE$18;
    private static final QName PERCENT$20;
    private static final QName BOTTOM$22;
    private static final QName OPERATOR$24;
    private static final QName TEXT$26;
    private static final QName TIMEPERIOD$28;
    private static final QName RANK$30;
    private static final QName STDDEV$32;
    private static final QName EQUALAVERAGE$34;
    
    public CTCfRuleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<String> getFormulaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FormulaList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTCfRuleImpl.this.getFormulaArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTCfRuleImpl.this.getFormulaArray(i);
                    CTCfRuleImpl.this.setFormulaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTCfRuleImpl.this.insertFormula(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTCfRuleImpl.this.getFormulaArray(i);
                    CTCfRuleImpl.this.removeFormula(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCfRuleImpl.this.sizeOfFormulaArray();
                }
            }
            return new FormulaList();
        }
    }
    
    @Override
    public String[] getFormulaArray() {
        return this.getObjectArray(CTCfRuleImpl.FORMULA$0, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getFormulaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTCfRuleImpl.FORMULA$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<STFormula> xgetFormulaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FormulaList extends AbstractList<STFormula>
            {
                @Override
                public STFormula get(final int i) {
                    return CTCfRuleImpl.this.xgetFormulaArray(i);
                }
                
                @Override
                public STFormula set(final int i, final STFormula o) {
                    final STFormula old = CTCfRuleImpl.this.xgetFormulaArray(i);
                    CTCfRuleImpl.this.xsetFormulaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STFormula o) {
                    CTCfRuleImpl.this.insertNewFormula(i).set(o);
                }
                
                @Override
                public STFormula remove(final int i) {
                    final STFormula old = CTCfRuleImpl.this.xgetFormulaArray(i);
                    CTCfRuleImpl.this.removeFormula(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCfRuleImpl.this.sizeOfFormulaArray();
                }
            }
            return new FormulaList();
        }
    }
    
    @Override
    public STFormula[] xgetFormulaArray() {
        return this.xgetArray(CTCfRuleImpl.FORMULA$0, STFormula[]::new);
    }
    
    @Override
    public STFormula xgetFormulaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().find_element_user(CTCfRuleImpl.FORMULA$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFormulaArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCfRuleImpl.FORMULA$0);
        }
    }
    
    @Override
    public void setFormulaArray(final String[] formulaArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(formulaArray, CTCfRuleImpl.FORMULA$0);
        }
    }
    
    @Override
    public void setFormulaArray(final int i, final String formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTCfRuleImpl.FORMULA$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(formula);
        }
    }
    
    @Override
    public void xsetFormulaArray(final STFormula[] formulaArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(formulaArray, CTCfRuleImpl.FORMULA$0);
        }
    }
    
    @Override
    public void xsetFormulaArray(final int i, final STFormula formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().find_element_user(CTCfRuleImpl.FORMULA$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(formula);
        }
    }
    
    @Override
    public void insertFormula(final int i, final String formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTCfRuleImpl.FORMULA$0, i);
            target.setStringValue(formula);
        }
    }
    
    @Override
    public void addFormula(final String formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTCfRuleImpl.FORMULA$0);
            target.setStringValue(formula);
        }
    }
    
    @Override
    public STFormula insertNewFormula(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().insert_element_user(CTCfRuleImpl.FORMULA$0, i);
            return target;
        }
    }
    
    @Override
    public STFormula addNewFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormula target = null;
            target = (STFormula)this.get_store().add_element_user(CTCfRuleImpl.FORMULA$0);
            return target;
        }
    }
    
    @Override
    public void removeFormula(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCfRuleImpl.FORMULA$0, i);
        }
    }
    
    @Override
    public CTColorScale getColorScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorScale target = null;
            target = (CTColorScale)this.get_store().find_element_user(CTCfRuleImpl.COLORSCALE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColorScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCfRuleImpl.COLORSCALE$2) != 0;
        }
    }
    
    @Override
    public void setColorScale(final CTColorScale colorScale) {
        this.generatedSetterHelperImpl(colorScale, CTCfRuleImpl.COLORSCALE$2, 0, (short)1);
    }
    
    @Override
    public CTColorScale addNewColorScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorScale target = null;
            target = (CTColorScale)this.get_store().add_element_user(CTCfRuleImpl.COLORSCALE$2);
            return target;
        }
    }
    
    @Override
    public void unsetColorScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCfRuleImpl.COLORSCALE$2, 0);
        }
    }
    
    @Override
    public CTDataBar getDataBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataBar target = null;
            target = (CTDataBar)this.get_store().find_element_user(CTCfRuleImpl.DATABAR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCfRuleImpl.DATABAR$4) != 0;
        }
    }
    
    @Override
    public void setDataBar(final CTDataBar dataBar) {
        this.generatedSetterHelperImpl(dataBar, CTCfRuleImpl.DATABAR$4, 0, (short)1);
    }
    
    @Override
    public CTDataBar addNewDataBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataBar target = null;
            target = (CTDataBar)this.get_store().add_element_user(CTCfRuleImpl.DATABAR$4);
            return target;
        }
    }
    
    @Override
    public void unsetDataBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCfRuleImpl.DATABAR$4, 0);
        }
    }
    
    @Override
    public CTIconSet getIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIconSet target = null;
            target = (CTIconSet)this.get_store().find_element_user(CTCfRuleImpl.ICONSET$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCfRuleImpl.ICONSET$6) != 0;
        }
    }
    
    @Override
    public void setIconSet(final CTIconSet iconSet) {
        this.generatedSetterHelperImpl(iconSet, CTCfRuleImpl.ICONSET$6, 0, (short)1);
    }
    
    @Override
    public CTIconSet addNewIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIconSet target = null;
            target = (CTIconSet)this.get_store().add_element_user(CTCfRuleImpl.ICONSET$6);
            return target;
        }
    }
    
    @Override
    public void unsetIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCfRuleImpl.ICONSET$6, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCfRuleImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTCfRuleImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCfRuleImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCfRuleImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCfRuleImpl.EXTLST$8, 0);
        }
    }
    
    @Override
    public STCfType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.TYPE$10);
            if (target == null) {
                return null;
            }
            return (STCfType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCfType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCfType target = null;
            target = (STCfType)this.get_store().find_attribute_user(CTCfRuleImpl.TYPE$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.TYPE$10) != null;
        }
    }
    
    @Override
    public void setType(final STCfType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.TYPE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.TYPE$10);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STCfType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCfType target = null;
            target = (STCfType)this.get_store().find_attribute_user(CTCfRuleImpl.TYPE$10);
            if (target == null) {
                target = (STCfType)this.get_store().add_attribute_user(CTCfRuleImpl.TYPE$10);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.TYPE$10);
        }
    }
    
    @Override
    public long getDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.DXFID$12);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTCfRuleImpl.DXFID$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.DXFID$12) != null;
        }
    }
    
    @Override
    public void setDxfId(final long dxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.DXFID$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.DXFID$12);
            }
            target.setLongValue(dxfId);
        }
    }
    
    @Override
    public void xsetDxfId(final STDxfId dxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTCfRuleImpl.DXFID$12);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTCfRuleImpl.DXFID$12);
            }
            target.set(dxfId);
        }
    }
    
    @Override
    public void unsetDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.DXFID$12);
        }
    }
    
    @Override
    public int getPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.PRIORITY$14);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCfRuleImpl.PRIORITY$14);
            return target;
        }
    }
    
    @Override
    public void setPriority(final int priority) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.PRIORITY$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.PRIORITY$14);
            }
            target.setIntValue(priority);
        }
    }
    
    @Override
    public void xsetPriority(final XmlInt priority) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCfRuleImpl.PRIORITY$14);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTCfRuleImpl.PRIORITY$14);
            }
            target.set(priority);
        }
    }
    
    @Override
    public boolean getStopIfTrue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.STOPIFTRUE$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCfRuleImpl.STOPIFTRUE$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetStopIfTrue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.STOPIFTRUE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCfRuleImpl.STOPIFTRUE$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStopIfTrue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.STOPIFTRUE$16) != null;
        }
    }
    
    @Override
    public void setStopIfTrue(final boolean stopIfTrue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.STOPIFTRUE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.STOPIFTRUE$16);
            }
            target.setBooleanValue(stopIfTrue);
        }
    }
    
    @Override
    public void xsetStopIfTrue(final XmlBoolean stopIfTrue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.STOPIFTRUE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCfRuleImpl.STOPIFTRUE$16);
            }
            target.set(stopIfTrue);
        }
    }
    
    @Override
    public void unsetStopIfTrue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.STOPIFTRUE$16);
        }
    }
    
    @Override
    public boolean getAboveAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.ABOVEAVERAGE$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCfRuleImpl.ABOVEAVERAGE$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAboveAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.ABOVEAVERAGE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCfRuleImpl.ABOVEAVERAGE$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAboveAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.ABOVEAVERAGE$18) != null;
        }
    }
    
    @Override
    public void setAboveAverage(final boolean aboveAverage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.ABOVEAVERAGE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.ABOVEAVERAGE$18);
            }
            target.setBooleanValue(aboveAverage);
        }
    }
    
    @Override
    public void xsetAboveAverage(final XmlBoolean aboveAverage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.ABOVEAVERAGE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCfRuleImpl.ABOVEAVERAGE$18);
            }
            target.set(aboveAverage);
        }
    }
    
    @Override
    public void unsetAboveAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.ABOVEAVERAGE$18);
        }
    }
    
    @Override
    public boolean getPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.PERCENT$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCfRuleImpl.PERCENT$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.PERCENT$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCfRuleImpl.PERCENT$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.PERCENT$20) != null;
        }
    }
    
    @Override
    public void setPercent(final boolean percent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.PERCENT$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.PERCENT$20);
            }
            target.setBooleanValue(percent);
        }
    }
    
    @Override
    public void xsetPercent(final XmlBoolean percent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.PERCENT$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCfRuleImpl.PERCENT$20);
            }
            target.set(percent);
        }
    }
    
    @Override
    public void unsetPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.PERCENT$20);
        }
    }
    
    @Override
    public boolean getBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.BOTTOM$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCfRuleImpl.BOTTOM$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.BOTTOM$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCfRuleImpl.BOTTOM$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.BOTTOM$22) != null;
        }
    }
    
    @Override
    public void setBottom(final boolean bottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.BOTTOM$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.BOTTOM$22);
            }
            target.setBooleanValue(bottom);
        }
    }
    
    @Override
    public void xsetBottom(final XmlBoolean bottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.BOTTOM$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCfRuleImpl.BOTTOM$22);
            }
            target.set(bottom);
        }
    }
    
    @Override
    public void unsetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.BOTTOM$22);
        }
    }
    
    @Override
    public STConditionalFormattingOperator.Enum getOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.OPERATOR$24);
            if (target == null) {
                return null;
            }
            return (STConditionalFormattingOperator.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STConditionalFormattingOperator xgetOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConditionalFormattingOperator target = null;
            target = (STConditionalFormattingOperator)this.get_store().find_attribute_user(CTCfRuleImpl.OPERATOR$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.OPERATOR$24) != null;
        }
    }
    
    @Override
    public void setOperator(final STConditionalFormattingOperator.Enum operator) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.OPERATOR$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.OPERATOR$24);
            }
            target.setEnumValue(operator);
        }
    }
    
    @Override
    public void xsetOperator(final STConditionalFormattingOperator operator) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConditionalFormattingOperator target = null;
            target = (STConditionalFormattingOperator)this.get_store().find_attribute_user(CTCfRuleImpl.OPERATOR$24);
            if (target == null) {
                target = (STConditionalFormattingOperator)this.get_store().add_attribute_user(CTCfRuleImpl.OPERATOR$24);
            }
            target.set(operator);
        }
    }
    
    @Override
    public void unsetOperator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.OPERATOR$24);
        }
    }
    
    @Override
    public String getText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.TEXT$26);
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
            target = (XmlString)this.get_store().find_attribute_user(CTCfRuleImpl.TEXT$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.TEXT$26) != null;
        }
    }
    
    @Override
    public void setText(final String text) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.TEXT$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.TEXT$26);
            }
            target.setStringValue(text);
        }
    }
    
    @Override
    public void xsetText(final XmlString text) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTCfRuleImpl.TEXT$26);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTCfRuleImpl.TEXT$26);
            }
            target.set(text);
        }
    }
    
    @Override
    public void unsetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.TEXT$26);
        }
    }
    
    @Override
    public STTimePeriod.Enum getTimePeriod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.TIMEPERIOD$28);
            if (target == null) {
                return null;
            }
            return (STTimePeriod.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTimePeriod xgetTimePeriod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTimePeriod target = null;
            target = (STTimePeriod)this.get_store().find_attribute_user(CTCfRuleImpl.TIMEPERIOD$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetTimePeriod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.TIMEPERIOD$28) != null;
        }
    }
    
    @Override
    public void setTimePeriod(final STTimePeriod.Enum timePeriod) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.TIMEPERIOD$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.TIMEPERIOD$28);
            }
            target.setEnumValue((StringEnumAbstractBase)timePeriod);
        }
    }
    
    @Override
    public void xsetTimePeriod(final STTimePeriod timePeriod) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTimePeriod target = null;
            target = (STTimePeriod)this.get_store().find_attribute_user(CTCfRuleImpl.TIMEPERIOD$28);
            if (target == null) {
                target = (STTimePeriod)this.get_store().add_attribute_user(CTCfRuleImpl.TIMEPERIOD$28);
            }
            target.set((XmlObject)timePeriod);
        }
    }
    
    @Override
    public void unsetTimePeriod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.TIMEPERIOD$28);
        }
    }
    
    @Override
    public long getRank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.RANK$30);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetRank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCfRuleImpl.RANK$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetRank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.RANK$30) != null;
        }
    }
    
    @Override
    public void setRank(final long rank) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.RANK$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.RANK$30);
            }
            target.setLongValue(rank);
        }
    }
    
    @Override
    public void xsetRank(final XmlUnsignedInt rank) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCfRuleImpl.RANK$30);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCfRuleImpl.RANK$30);
            }
            target.set(rank);
        }
    }
    
    @Override
    public void unsetRank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.RANK$30);
        }
    }
    
    @Override
    public int getStdDev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.STDDEV$32);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetStdDev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCfRuleImpl.STDDEV$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetStdDev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.STDDEV$32) != null;
        }
    }
    
    @Override
    public void setStdDev(final int stdDev) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.STDDEV$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.STDDEV$32);
            }
            target.setIntValue(stdDev);
        }
    }
    
    @Override
    public void xsetStdDev(final XmlInt stdDev) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCfRuleImpl.STDDEV$32);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTCfRuleImpl.STDDEV$32);
            }
            target.set(stdDev);
        }
    }
    
    @Override
    public void unsetStdDev() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.STDDEV$32);
        }
    }
    
    @Override
    public boolean getEqualAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.EQUALAVERAGE$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCfRuleImpl.EQUALAVERAGE$34);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEqualAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.EQUALAVERAGE$34);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCfRuleImpl.EQUALAVERAGE$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEqualAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfRuleImpl.EQUALAVERAGE$34) != null;
        }
    }
    
    @Override
    public void setEqualAverage(final boolean equalAverage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfRuleImpl.EQUALAVERAGE$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfRuleImpl.EQUALAVERAGE$34);
            }
            target.setBooleanValue(equalAverage);
        }
    }
    
    @Override
    public void xsetEqualAverage(final XmlBoolean equalAverage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfRuleImpl.EQUALAVERAGE$34);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCfRuleImpl.EQUALAVERAGE$34);
            }
            target.set(equalAverage);
        }
    }
    
    @Override
    public void unsetEqualAverage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfRuleImpl.EQUALAVERAGE$34);
        }
    }
    
    static {
        FORMULA$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "formula");
        COLORSCALE$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "colorScale");
        DATABAR$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dataBar");
        ICONSET$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "iconSet");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        TYPE$10 = new QName("", "type");
        DXFID$12 = new QName("", "dxfId");
        PRIORITY$14 = new QName("", "priority");
        STOPIFTRUE$16 = new QName("", "stopIfTrue");
        ABOVEAVERAGE$18 = new QName("", "aboveAverage");
        PERCENT$20 = new QName("", "percent");
        BOTTOM$22 = new QName("", "bottom");
        OPERATOR$24 = new QName("", "operator");
        TEXT$26 = new QName("", "text");
        TIMEPERIOD$28 = new QName("", "timePeriod");
        RANK$30 = new QName("", "rank");
        STDDEV$32 = new QName("", "stdDev");
        EQUALAVERAGE$34 = new QName("", "equalAverage");
    }
}
