// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.Iterator;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collection;
import java.io.IOException;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;

public abstract class PDChoice extends PDVariableText
{
    static final int FLAG_COMBO = 131072;
    private static final int FLAG_SORT = 524288;
    private static final int FLAG_MULTI_SELECT = 2097152;
    private static final int FLAG_DO_NOT_SPELL_CHECK = 4194304;
    private static final int FLAG_COMMIT_ON_SEL_CHANGE = 67108864;
    
    public PDChoice(final PDAcroForm acroForm) {
        super(acroForm);
        this.getCOSObject().setItem(COSName.FT, COSName.CH);
    }
    
    PDChoice(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public List<String> getOptions() {
        final COSBase values = this.getCOSObject().getDictionaryObject(COSName.OPT);
        return FieldUtils.getPairableItems(values, 0);
    }
    
    public void setOptions(final List<String> displayValues) {
        if (displayValues != null && !displayValues.isEmpty()) {
            if (this.isSort()) {
                Collections.sort(displayValues);
            }
            this.getCOSObject().setItem(COSName.OPT, COSArrayList.convertStringListToCOSStringCOSArray(displayValues));
        }
        else {
            this.getCOSObject().removeItem(COSName.OPT);
        }
    }
    
    public void setOptions(final List<String> exportValues, final List<String> displayValues) {
        if (exportValues != null && displayValues != null && !exportValues.isEmpty() && !displayValues.isEmpty()) {
            if (exportValues.size() != displayValues.size()) {
                throw new IllegalArgumentException("The number of entries for exportValue and displayValue shall be the same.");
            }
            final List<FieldUtils.KeyValue> keyValuePairs = FieldUtils.toKeyValueList(exportValues, displayValues);
            if (this.isSort()) {
                FieldUtils.sortByValue(keyValuePairs);
            }
            final COSArray options = new COSArray();
            for (int i = 0; i < exportValues.size(); ++i) {
                final COSArray entry = new COSArray();
                entry.add(new COSString(keyValuePairs.get(i).getKey()));
                entry.add(new COSString(keyValuePairs.get(i).getValue()));
                options.add(entry);
            }
            this.getCOSObject().setItem(COSName.OPT, options);
        }
        else {
            this.getCOSObject().removeItem(COSName.OPT);
        }
    }
    
    public List<String> getOptionsDisplayValues() {
        final COSBase values = this.getCOSObject().getDictionaryObject(COSName.OPT);
        return FieldUtils.getPairableItems(values, 1);
    }
    
    public List<String> getOptionsExportValues() {
        return this.getOptions();
    }
    
    public List<Integer> getSelectedOptionsIndex() {
        final COSBase value = this.getCOSObject().getDictionaryObject(COSName.I);
        if (value != null) {
            return COSArrayList.convertIntegerCOSArrayToList((COSArray)value);
        }
        return Collections.emptyList();
    }
    
    public void setSelectedOptionsIndex(final List<Integer> values) {
        if (values != null && !values.isEmpty()) {
            if (!this.isMultiSelect()) {
                throw new IllegalArgumentException("Setting the indices is not allowed for choice fields not allowing multiple selections.");
            }
            this.getCOSObject().setItem(COSName.I, COSArrayList.converterToCOSArray(values));
        }
        else {
            this.getCOSObject().removeItem(COSName.I);
        }
    }
    
    public boolean isSort() {
        return this.getCOSObject().getFlag(COSName.FF, 524288);
    }
    
    public void setSort(final boolean sort) {
        this.getCOSObject().setFlag(COSName.FF, 524288, sort);
    }
    
    public boolean isMultiSelect() {
        return this.getCOSObject().getFlag(COSName.FF, 2097152);
    }
    
    public void setMultiSelect(final boolean multiSelect) {
        this.getCOSObject().setFlag(COSName.FF, 2097152, multiSelect);
    }
    
    public boolean isDoNotSpellCheck() {
        return this.getCOSObject().getFlag(COSName.FF, 4194304);
    }
    
    public void setDoNotSpellCheck(final boolean doNotSpellCheck) {
        this.getCOSObject().setFlag(COSName.FF, 4194304, doNotSpellCheck);
    }
    
    public boolean isCommitOnSelChange() {
        return this.getCOSObject().getFlag(COSName.FF, 67108864);
    }
    
    public void setCommitOnSelChange(final boolean commitOnSelChange) {
        this.getCOSObject().setFlag(COSName.FF, 67108864, commitOnSelChange);
    }
    
    public boolean isCombo() {
        return this.getCOSObject().getFlag(COSName.FF, 131072);
    }
    
    public void setCombo(final boolean combo) {
        this.getCOSObject().setFlag(COSName.FF, 131072, combo);
    }
    
    @Override
    public void setValue(final String value) throws IOException {
        this.getCOSObject().setString(COSName.V, value);
        this.setSelectedOptionsIndex(null);
        this.applyChange();
    }
    
    public void setDefaultValue(final String value) throws IOException {
        this.getCOSObject().setString(COSName.DV, value);
    }
    
    public void setValue(final List<String> values) throws IOException {
        if (values != null && !values.isEmpty()) {
            if (!this.isMultiSelect()) {
                throw new IllegalArgumentException("The list box does not allow multiple selections.");
            }
            if (!this.getOptions().containsAll(values)) {
                throw new IllegalArgumentException("The values are not contained in the selectable options.");
            }
            this.getCOSObject().setItem(COSName.V, COSArrayList.convertStringListToCOSStringCOSArray(values));
            this.updateSelectedOptionsIndex(values);
        }
        else {
            this.getCOSObject().removeItem(COSName.V);
            this.getCOSObject().removeItem(COSName.I);
        }
        this.applyChange();
    }
    
    public List<String> getValue() {
        return this.getValueFor(COSName.V);
    }
    
    public List<String> getDefaultValue() {
        return this.getValueFor(COSName.DV);
    }
    
    private List<String> getValueFor(final COSName name) {
        final COSBase value = this.getCOSObject().getDictionaryObject(name);
        if (value instanceof COSString) {
            final List<String> array = new ArrayList<String>();
            array.add(((COSString)value).getString());
            return array;
        }
        if (value instanceof COSArray) {
            return COSArrayList.convertCOSStringCOSArrayToList((COSArray)value);
        }
        return Collections.emptyList();
    }
    
    @Override
    public String getValueAsString() {
        return Arrays.toString(this.getValue().toArray());
    }
    
    private void updateSelectedOptionsIndex(final List<String> values) {
        final List<String> options = this.getOptions();
        final List<Integer> indices = new ArrayList<Integer>();
        for (final String value : values) {
            indices.add(options.indexOf(value));
        }
        Collections.sort(indices);
        this.setSelectedOptionsIndex(indices);
    }
    
    @Override
    abstract void constructAppearances() throws IOException;
}
