// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PDDictionaryWrapper;

public class PDUserProperty extends PDDictionaryWrapper
{
    private final PDUserAttributeObject userAttributeObject;
    
    public PDUserProperty(final PDUserAttributeObject userAttributeObject) {
        this.userAttributeObject = userAttributeObject;
    }
    
    public PDUserProperty(final COSDictionary dictionary, final PDUserAttributeObject userAttributeObject) {
        super(dictionary);
        this.userAttributeObject = userAttributeObject;
    }
    
    public String getName() {
        return this.getCOSObject().getNameAsString(COSName.N);
    }
    
    public void setName(final String name) {
        this.potentiallyNotifyChanged(this.getName(), name);
        this.getCOSObject().setName(COSName.N, name);
    }
    
    public COSBase getValue() {
        return this.getCOSObject().getDictionaryObject(COSName.V);
    }
    
    public void setValue(final COSBase value) {
        this.potentiallyNotifyChanged(this.getValue(), value);
        this.getCOSObject().setItem(COSName.V, value);
    }
    
    public String getFormattedValue() {
        return this.getCOSObject().getString(COSName.F);
    }
    
    public void setFormattedValue(final String formattedValue) {
        this.potentiallyNotifyChanged(this.getFormattedValue(), formattedValue);
        this.getCOSObject().setString(COSName.F, formattedValue);
    }
    
    public boolean isHidden() {
        return this.getCOSObject().getBoolean(COSName.H, false);
    }
    
    public void setHidden(final boolean hidden) {
        this.potentiallyNotifyChanged(this.isHidden(), hidden);
        this.getCOSObject().setBoolean(COSName.H, hidden);
    }
    
    @Override
    public String toString() {
        return "Name=" + this.getName() + ", Value=" + this.getValue() + ", FormattedValue=" + this.getFormattedValue() + ", Hidden=" + this.isHidden();
    }
    
    private void potentiallyNotifyChanged(final Object oldEntry, final Object newEntry) {
        if (this.isEntryChanged(oldEntry, newEntry)) {
            this.userAttributeObject.userPropertyChanged(this);
        }
    }
    
    private boolean isEntryChanged(final Object oldEntry, final Object newEntry) {
        if (oldEntry == null) {
            return newEntry != null;
        }
        return !oldEntry.equals(newEntry);
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = 31 * result + ((this.userAttributeObject == null) ? 0 : this.userAttributeObject.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final PDUserProperty other = (PDUserProperty)obj;
        if (this.userAttributeObject == null) {
            if (other.userAttributeObject != null) {
                return false;
            }
        }
        else if (!this.userAttributeObject.equals(other.userAttributeObject)) {
            return false;
        }
        return true;
    }
}
