// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Collections;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.cos.COSArray;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSString;
import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;

public abstract class PDButton extends PDTerminalField
{
    static final int FLAG_RADIO = 32768;
    static final int FLAG_PUSHBUTTON = 65536;
    static final int FLAG_RADIOS_IN_UNISON = 33554432;
    
    public PDButton(final PDAcroForm acroForm) {
        super(acroForm);
        this.getCOSObject().setItem(COSName.FT, COSName.BTN);
    }
    
    PDButton(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public boolean isPushButton() {
        return this.getCOSObject().getFlag(COSName.FF, 65536);
    }
    
    @Deprecated
    public void setPushButton(final boolean pushbutton) {
        this.getCOSObject().setFlag(COSName.FF, 65536, pushbutton);
        if (pushbutton) {
            this.setRadioButton(false);
        }
    }
    
    public boolean isRadioButton() {
        return this.getCOSObject().getFlag(COSName.FF, 32768);
    }
    
    @Deprecated
    public void setRadioButton(final boolean radiobutton) {
        this.getCOSObject().setFlag(COSName.FF, 32768, radiobutton);
        if (radiobutton) {
            this.setPushButton(false);
        }
    }
    
    public String getValue() {
        final COSBase value = this.getInheritableAttribute(COSName.V);
        if (value instanceof COSName) {
            final String stringValue = ((COSName)value).getName();
            final List<String> exportValues = this.getExportValues();
            if (!exportValues.isEmpty()) {
                try {
                    final int idx = Integer.parseInt(stringValue, 10);
                    if (idx >= 0 && idx < exportValues.size()) {
                        return exportValues.get(idx);
                    }
                }
                catch (final NumberFormatException nfe) {
                    return stringValue;
                }
            }
            return stringValue;
        }
        return "Off";
    }
    
    @Override
    public void setValue(final String value) throws IOException {
        this.checkValue(value);
        final boolean hasExportValues = this.getExportValues().size() > 0;
        if (hasExportValues) {
            this.updateByOption(value);
        }
        else {
            this.updateByValue(value);
        }
        this.applyChange();
    }
    
    public void setValue(final int index) throws IOException {
        if (this.getExportValues().isEmpty() || index < 0 || index >= this.getExportValues().size()) {
            throw new IllegalArgumentException("index '" + index + "' is not a valid index for the field " + this.getFullyQualifiedName() + ", valid indizes are from 0 to " + (this.getExportValues().size() - 1));
        }
        this.updateByValue(String.valueOf(index));
        this.applyChange();
    }
    
    public String getDefaultValue() {
        final COSBase value = this.getInheritableAttribute(COSName.DV);
        if (value instanceof COSName) {
            return ((COSName)value).getName();
        }
        return "";
    }
    
    public void setDefaultValue(final String value) {
        this.checkValue(value);
        this.getCOSObject().setName(COSName.DV, value);
    }
    
    @Override
    public String getValueAsString() {
        return this.getValue();
    }
    
    public List<String> getExportValues() {
        final COSBase value = this.getInheritableAttribute(COSName.OPT);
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
    
    public void setExportValues(final List<String> values) {
        if (values != null && !values.isEmpty()) {
            final COSArray cosValues = COSArrayList.convertStringListToCOSStringCOSArray(values);
            this.getCOSObject().setItem(COSName.OPT, cosValues);
        }
        else {
            this.getCOSObject().removeItem(COSName.OPT);
        }
    }
    
    @Override
    void constructAppearances() throws IOException {
        final List<String> exportValues = this.getExportValues();
        if (exportValues.size() > 0) {
            try {
                final int optionsIndex = Integer.parseInt(this.getValue());
                if (optionsIndex < exportValues.size()) {
                    this.updateByOption(exportValues.get(optionsIndex));
                }
            }
            catch (final NumberFormatException ex) {}
        }
        else {
            this.updateByValue(this.getValue());
        }
    }
    
    public Set<String> getOnValues() {
        final Set<String> onValues = new LinkedHashSet<String>();
        if (this.getExportValues().size() > 0) {
            onValues.addAll(this.getExportValues());
            return onValues;
        }
        final List<PDAnnotationWidget> widgets = this.getWidgets();
        for (final PDAnnotationWidget widget : widgets) {
            onValues.add(this.getOnValueForWidget(widget));
        }
        return onValues;
    }
    
    private String getOnValue(final int index) {
        final List<PDAnnotationWidget> widgets = this.getWidgets();
        if (index < widgets.size()) {
            return this.getOnValueForWidget(widgets.get(index));
        }
        return "";
    }
    
    private String getOnValueForWidget(final PDAnnotationWidget widget) {
        final PDAppearanceDictionary apDictionary = widget.getAppearance();
        if (apDictionary != null) {
            final PDAppearanceEntry normalAppearance = apDictionary.getNormalAppearance();
            if (normalAppearance != null) {
                final Set<COSName> entries = normalAppearance.getSubDictionary().keySet();
                for (final COSName entry : entries) {
                    if (COSName.Off.compareTo(entry) != 0) {
                        return entry.getName();
                    }
                }
            }
        }
        return "";
    }
    
    void checkValue(final String value) {
        final Set<String> onValues = this.getOnValues();
        if (COSName.Off.getName().compareTo(value) != 0 && !onValues.contains(value)) {
            throw new IllegalArgumentException("value '" + value + "' is not a valid option for the field " + this.getFullyQualifiedName() + ", valid values are: " + onValues + " and " + COSName.Off.getName());
        }
    }
    
    private void updateByValue(final String value) throws IOException {
        this.getCOSObject().setName(COSName.V, value);
        for (final PDAnnotationWidget widget : this.getWidgets()) {
            if (widget.getAppearance() == null) {
                continue;
            }
            final PDAppearanceEntry appearanceEntry = widget.getAppearance().getNormalAppearance();
            if (((COSDictionary)appearanceEntry.getCOSObject()).containsKey(value)) {
                widget.setAppearanceState(value);
            }
            else {
                widget.setAppearanceState(COSName.Off.getName());
            }
        }
    }
    
    private void updateByOption(final String value) throws IOException {
        final List<PDAnnotationWidget> widgets = this.getWidgets();
        final List<String> options = this.getExportValues();
        if (widgets.size() != options.size()) {
            throw new IllegalArgumentException("The number of options doesn't match the number of widgets");
        }
        if (value.equals(COSName.Off.getName())) {
            this.updateByValue(value);
        }
        else {
            final int optionsIndex = options.indexOf(value);
            if (optionsIndex != -1) {
                this.updateByValue(this.getOnValue(optionsIndex));
            }
        }
    }
}
