// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFTextInput;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFDDList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFCheckBox;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFStatusText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFHelpText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMacroName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTUnsignedDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFName;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFFDataImpl extends XmlComplexContentImpl implements CTFFData
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName LABEL$2;
    private static final QName TABINDEX$4;
    private static final QName ENABLED$6;
    private static final QName CALCONEXIT$8;
    private static final QName ENTRYMACRO$10;
    private static final QName EXITMACRO$12;
    private static final QName HELPTEXT$14;
    private static final QName STATUSTEXT$16;
    private static final QName CHECKBOX$18;
    private static final QName DDLIST$20;
    private static final QName TEXTINPUT$22;
    
    public CTFFDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFFName> getNameList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NameList extends AbstractList<CTFFName>
            {
                @Override
                public CTFFName get(final int i) {
                    return CTFFDataImpl.this.getNameArray(i);
                }
                
                @Override
                public CTFFName set(final int i, final CTFFName o) {
                    final CTFFName old = CTFFDataImpl.this.getNameArray(i);
                    CTFFDataImpl.this.setNameArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFFName o) {
                    CTFFDataImpl.this.insertNewName(i).set((XmlObject)o);
                }
                
                @Override
                public CTFFName remove(final int i) {
                    final CTFFName old = CTFFDataImpl.this.getNameArray(i);
                    CTFFDataImpl.this.removeName(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfNameArray();
                }
            }
            return new NameList();
        }
    }
    
    @Override
    public CTFFName[] getNameArray() {
        return this.getXmlObjectArray(CTFFDataImpl.NAME$0, new CTFFName[0]);
    }
    
    @Override
    public CTFFName getNameArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFName target = null;
            target = (CTFFName)this.get_store().find_element_user(CTFFDataImpl.NAME$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNameArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.NAME$0);
        }
    }
    
    @Override
    public void setNameArray(final CTFFName[] nameArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])nameArray, CTFFDataImpl.NAME$0);
    }
    
    @Override
    public void setNameArray(final int i, final CTFFName name) {
        this.generatedSetterHelperImpl((XmlObject)name, CTFFDataImpl.NAME$0, i, (short)2);
    }
    
    @Override
    public CTFFName insertNewName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFName target = null;
            target = (CTFFName)this.get_store().insert_element_user(CTFFDataImpl.NAME$0, i);
            return target;
        }
    }
    
    @Override
    public CTFFName addNewName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFName target = null;
            target = (CTFFName)this.get_store().add_element_user(CTFFDataImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void removeName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.NAME$0, i);
        }
    }
    
    @Override
    public List<CTDecimalNumber> getLabelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LabelList extends AbstractList<CTDecimalNumber>
            {
                @Override
                public CTDecimalNumber get(final int i) {
                    return CTFFDataImpl.this.getLabelArray(i);
                }
                
                @Override
                public CTDecimalNumber set(final int i, final CTDecimalNumber o) {
                    final CTDecimalNumber old = CTFFDataImpl.this.getLabelArray(i);
                    CTFFDataImpl.this.setLabelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDecimalNumber o) {
                    CTFFDataImpl.this.insertNewLabel(i).set(o);
                }
                
                @Override
                public CTDecimalNumber remove(final int i) {
                    final CTDecimalNumber old = CTFFDataImpl.this.getLabelArray(i);
                    CTFFDataImpl.this.removeLabel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfLabelArray();
                }
            }
            return new LabelList();
        }
    }
    
    @Override
    public CTDecimalNumber[] getLabelArray() {
        return this.getXmlObjectArray(CTFFDataImpl.LABEL$2, new CTDecimalNumber[0]);
    }
    
    @Override
    public CTDecimalNumber getLabelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTFFDataImpl.LABEL$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLabelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.LABEL$2);
        }
    }
    
    @Override
    public void setLabelArray(final CTDecimalNumber[] labelArray) {
        this.check_orphaned();
        this.arraySetterHelper(labelArray, CTFFDataImpl.LABEL$2);
    }
    
    @Override
    public void setLabelArray(final int i, final CTDecimalNumber label) {
        this.generatedSetterHelperImpl(label, CTFFDataImpl.LABEL$2, i, (short)2);
    }
    
    @Override
    public CTDecimalNumber insertNewLabel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().insert_element_user(CTFFDataImpl.LABEL$2, i);
            return target;
        }
    }
    
    @Override
    public CTDecimalNumber addNewLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTFFDataImpl.LABEL$2);
            return target;
        }
    }
    
    @Override
    public void removeLabel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.LABEL$2, i);
        }
    }
    
    @Override
    public List<CTUnsignedDecimalNumber> getTabIndexList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TabIndexList extends AbstractList<CTUnsignedDecimalNumber>
            {
                @Override
                public CTUnsignedDecimalNumber get(final int i) {
                    return CTFFDataImpl.this.getTabIndexArray(i);
                }
                
                @Override
                public CTUnsignedDecimalNumber set(final int i, final CTUnsignedDecimalNumber o) {
                    final CTUnsignedDecimalNumber old = CTFFDataImpl.this.getTabIndexArray(i);
                    CTFFDataImpl.this.setTabIndexArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedDecimalNumber o) {
                    CTFFDataImpl.this.insertNewTabIndex(i).set((XmlObject)o);
                }
                
                @Override
                public CTUnsignedDecimalNumber remove(final int i) {
                    final CTUnsignedDecimalNumber old = CTFFDataImpl.this.getTabIndexArray(i);
                    CTFFDataImpl.this.removeTabIndex(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfTabIndexArray();
                }
            }
            return new TabIndexList();
        }
    }
    
    @Override
    public CTUnsignedDecimalNumber[] getTabIndexArray() {
        return this.getXmlObjectArray(CTFFDataImpl.TABINDEX$4, new CTUnsignedDecimalNumber[0]);
    }
    
    @Override
    public CTUnsignedDecimalNumber getTabIndexArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedDecimalNumber target = null;
            target = (CTUnsignedDecimalNumber)this.get_store().find_element_user(CTFFDataImpl.TABINDEX$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTabIndexArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.TABINDEX$4);
        }
    }
    
    @Override
    public void setTabIndexArray(final CTUnsignedDecimalNumber[] tabIndexArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])tabIndexArray, CTFFDataImpl.TABINDEX$4);
    }
    
    @Override
    public void setTabIndexArray(final int i, final CTUnsignedDecimalNumber tabIndex) {
        this.generatedSetterHelperImpl((XmlObject)tabIndex, CTFFDataImpl.TABINDEX$4, i, (short)2);
    }
    
    @Override
    public CTUnsignedDecimalNumber insertNewTabIndex(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedDecimalNumber target = null;
            target = (CTUnsignedDecimalNumber)this.get_store().insert_element_user(CTFFDataImpl.TABINDEX$4, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedDecimalNumber addNewTabIndex() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedDecimalNumber target = null;
            target = (CTUnsignedDecimalNumber)this.get_store().add_element_user(CTFFDataImpl.TABINDEX$4);
            return target;
        }
    }
    
    @Override
    public void removeTabIndex(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.TABINDEX$4, i);
        }
    }
    
    @Override
    public List<CTOnOff> getEnabledList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EnabledList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTFFDataImpl.this.getEnabledArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTFFDataImpl.this.getEnabledArray(i);
                    CTFFDataImpl.this.setEnabledArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTFFDataImpl.this.insertNewEnabled(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTFFDataImpl.this.getEnabledArray(i);
                    CTFFDataImpl.this.removeEnabled(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfEnabledArray();
                }
            }
            return new EnabledList();
        }
    }
    
    @Override
    public CTOnOff[] getEnabledArray() {
        return this.getXmlObjectArray(CTFFDataImpl.ENABLED$6, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getEnabledArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTFFDataImpl.ENABLED$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEnabledArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.ENABLED$6);
        }
    }
    
    @Override
    public void setEnabledArray(final CTOnOff[] enabledArray) {
        this.check_orphaned();
        this.arraySetterHelper(enabledArray, CTFFDataImpl.ENABLED$6);
    }
    
    @Override
    public void setEnabledArray(final int i, final CTOnOff enabled) {
        this.generatedSetterHelperImpl(enabled, CTFFDataImpl.ENABLED$6, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewEnabled(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTFFDataImpl.ENABLED$6, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewEnabled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTFFDataImpl.ENABLED$6);
            return target;
        }
    }
    
    @Override
    public void removeEnabled(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.ENABLED$6, i);
        }
    }
    
    @Override
    public List<CTOnOff> getCalcOnExitList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CalcOnExitList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTFFDataImpl.this.getCalcOnExitArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTFFDataImpl.this.getCalcOnExitArray(i);
                    CTFFDataImpl.this.setCalcOnExitArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTFFDataImpl.this.insertNewCalcOnExit(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTFFDataImpl.this.getCalcOnExitArray(i);
                    CTFFDataImpl.this.removeCalcOnExit(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfCalcOnExitArray();
                }
            }
            return new CalcOnExitList();
        }
    }
    
    @Override
    public CTOnOff[] getCalcOnExitArray() {
        return this.getXmlObjectArray(CTFFDataImpl.CALCONEXIT$8, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getCalcOnExitArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTFFDataImpl.CALCONEXIT$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCalcOnExitArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.CALCONEXIT$8);
        }
    }
    
    @Override
    public void setCalcOnExitArray(final CTOnOff[] calcOnExitArray) {
        this.check_orphaned();
        this.arraySetterHelper(calcOnExitArray, CTFFDataImpl.CALCONEXIT$8);
    }
    
    @Override
    public void setCalcOnExitArray(final int i, final CTOnOff calcOnExit) {
        this.generatedSetterHelperImpl(calcOnExit, CTFFDataImpl.CALCONEXIT$8, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewCalcOnExit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTFFDataImpl.CALCONEXIT$8, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewCalcOnExit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTFFDataImpl.CALCONEXIT$8);
            return target;
        }
    }
    
    @Override
    public void removeCalcOnExit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.CALCONEXIT$8, i);
        }
    }
    
    @Override
    public List<CTMacroName> getEntryMacroList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EntryMacroList extends AbstractList<CTMacroName>
            {
                @Override
                public CTMacroName get(final int i) {
                    return CTFFDataImpl.this.getEntryMacroArray(i);
                }
                
                @Override
                public CTMacroName set(final int i, final CTMacroName o) {
                    final CTMacroName old = CTFFDataImpl.this.getEntryMacroArray(i);
                    CTFFDataImpl.this.setEntryMacroArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMacroName o) {
                    CTFFDataImpl.this.insertNewEntryMacro(i).set((XmlObject)o);
                }
                
                @Override
                public CTMacroName remove(final int i) {
                    final CTMacroName old = CTFFDataImpl.this.getEntryMacroArray(i);
                    CTFFDataImpl.this.removeEntryMacro(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfEntryMacroArray();
                }
            }
            return new EntryMacroList();
        }
    }
    
    @Override
    public CTMacroName[] getEntryMacroArray() {
        return this.getXmlObjectArray(CTFFDataImpl.ENTRYMACRO$10, new CTMacroName[0]);
    }
    
    @Override
    public CTMacroName getEntryMacroArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMacroName target = null;
            target = (CTMacroName)this.get_store().find_element_user(CTFFDataImpl.ENTRYMACRO$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEntryMacroArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.ENTRYMACRO$10);
        }
    }
    
    @Override
    public void setEntryMacroArray(final CTMacroName[] entryMacroArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])entryMacroArray, CTFFDataImpl.ENTRYMACRO$10);
    }
    
    @Override
    public void setEntryMacroArray(final int i, final CTMacroName entryMacro) {
        this.generatedSetterHelperImpl((XmlObject)entryMacro, CTFFDataImpl.ENTRYMACRO$10, i, (short)2);
    }
    
    @Override
    public CTMacroName insertNewEntryMacro(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMacroName target = null;
            target = (CTMacroName)this.get_store().insert_element_user(CTFFDataImpl.ENTRYMACRO$10, i);
            return target;
        }
    }
    
    @Override
    public CTMacroName addNewEntryMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMacroName target = null;
            target = (CTMacroName)this.get_store().add_element_user(CTFFDataImpl.ENTRYMACRO$10);
            return target;
        }
    }
    
    @Override
    public void removeEntryMacro(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.ENTRYMACRO$10, i);
        }
    }
    
    @Override
    public List<CTMacroName> getExitMacroList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ExitMacroList extends AbstractList<CTMacroName>
            {
                @Override
                public CTMacroName get(final int i) {
                    return CTFFDataImpl.this.getExitMacroArray(i);
                }
                
                @Override
                public CTMacroName set(final int i, final CTMacroName o) {
                    final CTMacroName old = CTFFDataImpl.this.getExitMacroArray(i);
                    CTFFDataImpl.this.setExitMacroArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMacroName o) {
                    CTFFDataImpl.this.insertNewExitMacro(i).set((XmlObject)o);
                }
                
                @Override
                public CTMacroName remove(final int i) {
                    final CTMacroName old = CTFFDataImpl.this.getExitMacroArray(i);
                    CTFFDataImpl.this.removeExitMacro(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfExitMacroArray();
                }
            }
            return new ExitMacroList();
        }
    }
    
    @Override
    public CTMacroName[] getExitMacroArray() {
        return this.getXmlObjectArray(CTFFDataImpl.EXITMACRO$12, new CTMacroName[0]);
    }
    
    @Override
    public CTMacroName getExitMacroArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMacroName target = null;
            target = (CTMacroName)this.get_store().find_element_user(CTFFDataImpl.EXITMACRO$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfExitMacroArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.EXITMACRO$12);
        }
    }
    
    @Override
    public void setExitMacroArray(final CTMacroName[] exitMacroArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])exitMacroArray, CTFFDataImpl.EXITMACRO$12);
    }
    
    @Override
    public void setExitMacroArray(final int i, final CTMacroName exitMacro) {
        this.generatedSetterHelperImpl((XmlObject)exitMacro, CTFFDataImpl.EXITMACRO$12, i, (short)2);
    }
    
    @Override
    public CTMacroName insertNewExitMacro(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMacroName target = null;
            target = (CTMacroName)this.get_store().insert_element_user(CTFFDataImpl.EXITMACRO$12, i);
            return target;
        }
    }
    
    @Override
    public CTMacroName addNewExitMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMacroName target = null;
            target = (CTMacroName)this.get_store().add_element_user(CTFFDataImpl.EXITMACRO$12);
            return target;
        }
    }
    
    @Override
    public void removeExitMacro(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.EXITMACRO$12, i);
        }
    }
    
    @Override
    public List<CTFFHelpText> getHelpTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HelpTextList extends AbstractList<CTFFHelpText>
            {
                @Override
                public CTFFHelpText get(final int i) {
                    return CTFFDataImpl.this.getHelpTextArray(i);
                }
                
                @Override
                public CTFFHelpText set(final int i, final CTFFHelpText o) {
                    final CTFFHelpText old = CTFFDataImpl.this.getHelpTextArray(i);
                    CTFFDataImpl.this.setHelpTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFFHelpText o) {
                    CTFFDataImpl.this.insertNewHelpText(i).set((XmlObject)o);
                }
                
                @Override
                public CTFFHelpText remove(final int i) {
                    final CTFFHelpText old = CTFFDataImpl.this.getHelpTextArray(i);
                    CTFFDataImpl.this.removeHelpText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfHelpTextArray();
                }
            }
            return new HelpTextList();
        }
    }
    
    @Override
    public CTFFHelpText[] getHelpTextArray() {
        return this.getXmlObjectArray(CTFFDataImpl.HELPTEXT$14, new CTFFHelpText[0]);
    }
    
    @Override
    public CTFFHelpText getHelpTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFHelpText target = null;
            target = (CTFFHelpText)this.get_store().find_element_user(CTFFDataImpl.HELPTEXT$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHelpTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.HELPTEXT$14);
        }
    }
    
    @Override
    public void setHelpTextArray(final CTFFHelpText[] helpTextArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])helpTextArray, CTFFDataImpl.HELPTEXT$14);
    }
    
    @Override
    public void setHelpTextArray(final int i, final CTFFHelpText helpText) {
        this.generatedSetterHelperImpl((XmlObject)helpText, CTFFDataImpl.HELPTEXT$14, i, (short)2);
    }
    
    @Override
    public CTFFHelpText insertNewHelpText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFHelpText target = null;
            target = (CTFFHelpText)this.get_store().insert_element_user(CTFFDataImpl.HELPTEXT$14, i);
            return target;
        }
    }
    
    @Override
    public CTFFHelpText addNewHelpText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFHelpText target = null;
            target = (CTFFHelpText)this.get_store().add_element_user(CTFFDataImpl.HELPTEXT$14);
            return target;
        }
    }
    
    @Override
    public void removeHelpText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.HELPTEXT$14, i);
        }
    }
    
    @Override
    public List<CTFFStatusText> getStatusTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class StatusTextList extends AbstractList<CTFFStatusText>
            {
                @Override
                public CTFFStatusText get(final int i) {
                    return CTFFDataImpl.this.getStatusTextArray(i);
                }
                
                @Override
                public CTFFStatusText set(final int i, final CTFFStatusText o) {
                    final CTFFStatusText old = CTFFDataImpl.this.getStatusTextArray(i);
                    CTFFDataImpl.this.setStatusTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFFStatusText o) {
                    CTFFDataImpl.this.insertNewStatusText(i).set((XmlObject)o);
                }
                
                @Override
                public CTFFStatusText remove(final int i) {
                    final CTFFStatusText old = CTFFDataImpl.this.getStatusTextArray(i);
                    CTFFDataImpl.this.removeStatusText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfStatusTextArray();
                }
            }
            return new StatusTextList();
        }
    }
    
    @Override
    public CTFFStatusText[] getStatusTextArray() {
        return this.getXmlObjectArray(CTFFDataImpl.STATUSTEXT$16, new CTFFStatusText[0]);
    }
    
    @Override
    public CTFFStatusText getStatusTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFStatusText target = null;
            target = (CTFFStatusText)this.get_store().find_element_user(CTFFDataImpl.STATUSTEXT$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfStatusTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.STATUSTEXT$16);
        }
    }
    
    @Override
    public void setStatusTextArray(final CTFFStatusText[] statusTextArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])statusTextArray, CTFFDataImpl.STATUSTEXT$16);
    }
    
    @Override
    public void setStatusTextArray(final int i, final CTFFStatusText statusText) {
        this.generatedSetterHelperImpl((XmlObject)statusText, CTFFDataImpl.STATUSTEXT$16, i, (short)2);
    }
    
    @Override
    public CTFFStatusText insertNewStatusText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFStatusText target = null;
            target = (CTFFStatusText)this.get_store().insert_element_user(CTFFDataImpl.STATUSTEXT$16, i);
            return target;
        }
    }
    
    @Override
    public CTFFStatusText addNewStatusText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFStatusText target = null;
            target = (CTFFStatusText)this.get_store().add_element_user(CTFFDataImpl.STATUSTEXT$16);
            return target;
        }
    }
    
    @Override
    public void removeStatusText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.STATUSTEXT$16, i);
        }
    }
    
    @Override
    public List<CTFFCheckBox> getCheckBoxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CheckBoxList extends AbstractList<CTFFCheckBox>
            {
                @Override
                public CTFFCheckBox get(final int i) {
                    return CTFFDataImpl.this.getCheckBoxArray(i);
                }
                
                @Override
                public CTFFCheckBox set(final int i, final CTFFCheckBox o) {
                    final CTFFCheckBox old = CTFFDataImpl.this.getCheckBoxArray(i);
                    CTFFDataImpl.this.setCheckBoxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFFCheckBox o) {
                    CTFFDataImpl.this.insertNewCheckBox(i).set(o);
                }
                
                @Override
                public CTFFCheckBox remove(final int i) {
                    final CTFFCheckBox old = CTFFDataImpl.this.getCheckBoxArray(i);
                    CTFFDataImpl.this.removeCheckBox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfCheckBoxArray();
                }
            }
            return new CheckBoxList();
        }
    }
    
    @Override
    public CTFFCheckBox[] getCheckBoxArray() {
        return this.getXmlObjectArray(CTFFDataImpl.CHECKBOX$18, new CTFFCheckBox[0]);
    }
    
    @Override
    public CTFFCheckBox getCheckBoxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFCheckBox target = null;
            target = (CTFFCheckBox)this.get_store().find_element_user(CTFFDataImpl.CHECKBOX$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCheckBoxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.CHECKBOX$18);
        }
    }
    
    @Override
    public void setCheckBoxArray(final CTFFCheckBox[] checkBoxArray) {
        this.check_orphaned();
        this.arraySetterHelper(checkBoxArray, CTFFDataImpl.CHECKBOX$18);
    }
    
    @Override
    public void setCheckBoxArray(final int i, final CTFFCheckBox checkBox) {
        this.generatedSetterHelperImpl(checkBox, CTFFDataImpl.CHECKBOX$18, i, (short)2);
    }
    
    @Override
    public CTFFCheckBox insertNewCheckBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFCheckBox target = null;
            target = (CTFFCheckBox)this.get_store().insert_element_user(CTFFDataImpl.CHECKBOX$18, i);
            return target;
        }
    }
    
    @Override
    public CTFFCheckBox addNewCheckBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFCheckBox target = null;
            target = (CTFFCheckBox)this.get_store().add_element_user(CTFFDataImpl.CHECKBOX$18);
            return target;
        }
    }
    
    @Override
    public void removeCheckBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.CHECKBOX$18, i);
        }
    }
    
    @Override
    public List<CTFFDDList> getDdListList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DdListList extends AbstractList<CTFFDDList>
            {
                @Override
                public CTFFDDList get(final int i) {
                    return CTFFDataImpl.this.getDdListArray(i);
                }
                
                @Override
                public CTFFDDList set(final int i, final CTFFDDList o) {
                    final CTFFDDList old = CTFFDataImpl.this.getDdListArray(i);
                    CTFFDataImpl.this.setDdListArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFFDDList o) {
                    CTFFDataImpl.this.insertNewDdList(i).set((XmlObject)o);
                }
                
                @Override
                public CTFFDDList remove(final int i) {
                    final CTFFDDList old = CTFFDataImpl.this.getDdListArray(i);
                    CTFFDataImpl.this.removeDdList(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfDdListArray();
                }
            }
            return new DdListList();
        }
    }
    
    @Override
    public CTFFDDList[] getDdListArray() {
        return this.getXmlObjectArray(CTFFDataImpl.DDLIST$20, new CTFFDDList[0]);
    }
    
    @Override
    public CTFFDDList getDdListArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFDDList target = null;
            target = (CTFFDDList)this.get_store().find_element_user(CTFFDataImpl.DDLIST$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDdListArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.DDLIST$20);
        }
    }
    
    @Override
    public void setDdListArray(final CTFFDDList[] ddListArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])ddListArray, CTFFDataImpl.DDLIST$20);
    }
    
    @Override
    public void setDdListArray(final int i, final CTFFDDList ddList) {
        this.generatedSetterHelperImpl((XmlObject)ddList, CTFFDataImpl.DDLIST$20, i, (short)2);
    }
    
    @Override
    public CTFFDDList insertNewDdList(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFDDList target = null;
            target = (CTFFDDList)this.get_store().insert_element_user(CTFFDataImpl.DDLIST$20, i);
            return target;
        }
    }
    
    @Override
    public CTFFDDList addNewDdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFDDList target = null;
            target = (CTFFDDList)this.get_store().add_element_user(CTFFDataImpl.DDLIST$20);
            return target;
        }
    }
    
    @Override
    public void removeDdList(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.DDLIST$20, i);
        }
    }
    
    @Override
    public List<CTFFTextInput> getTextInputList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextInputList extends AbstractList<CTFFTextInput>
            {
                @Override
                public CTFFTextInput get(final int i) {
                    return CTFFDataImpl.this.getTextInputArray(i);
                }
                
                @Override
                public CTFFTextInput set(final int i, final CTFFTextInput o) {
                    final CTFFTextInput old = CTFFDataImpl.this.getTextInputArray(i);
                    CTFFDataImpl.this.setTextInputArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFFTextInput o) {
                    CTFFDataImpl.this.insertNewTextInput(i).set((XmlObject)o);
                }
                
                @Override
                public CTFFTextInput remove(final int i) {
                    final CTFFTextInput old = CTFFDataImpl.this.getTextInputArray(i);
                    CTFFDataImpl.this.removeTextInput(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFFDataImpl.this.sizeOfTextInputArray();
                }
            }
            return new TextInputList();
        }
    }
    
    @Override
    public CTFFTextInput[] getTextInputArray() {
        return this.getXmlObjectArray(CTFFDataImpl.TEXTINPUT$22, new CTFFTextInput[0]);
    }
    
    @Override
    public CTFFTextInput getTextInputArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFTextInput target = null;
            target = (CTFFTextInput)this.get_store().find_element_user(CTFFDataImpl.TEXTINPUT$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTextInputArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFFDataImpl.TEXTINPUT$22);
        }
    }
    
    @Override
    public void setTextInputArray(final CTFFTextInput[] textInputArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])textInputArray, CTFFDataImpl.TEXTINPUT$22);
    }
    
    @Override
    public void setTextInputArray(final int i, final CTFFTextInput textInput) {
        this.generatedSetterHelperImpl((XmlObject)textInput, CTFFDataImpl.TEXTINPUT$22, i, (short)2);
    }
    
    @Override
    public CTFFTextInput insertNewTextInput(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFTextInput target = null;
            target = (CTFFTextInput)this.get_store().insert_element_user(CTFFDataImpl.TEXTINPUT$22, i);
            return target;
        }
    }
    
    @Override
    public CTFFTextInput addNewTextInput() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFTextInput target = null;
            target = (CTFFTextInput)this.get_store().add_element_user(CTFFDataImpl.TEXTINPUT$22);
            return target;
        }
    }
    
    @Override
    public void removeTextInput(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFFDataImpl.TEXTINPUT$22, i);
        }
    }
    
    static {
        NAME$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "name");
        LABEL$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "label");
        TABINDEX$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tabIndex");
        ENABLED$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "enabled");
        CALCONEXIT$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "calcOnExit");
        ENTRYMACRO$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "entryMacro");
        EXITMACRO$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "exitMacro");
        HELPTEXT$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "helpText");
        STATUSTEXT$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "statusText");
        CHECKBOX$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "checkBox");
        DDLIST$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ddList");
        TEXTINPUT$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "textInput");
    }
}
