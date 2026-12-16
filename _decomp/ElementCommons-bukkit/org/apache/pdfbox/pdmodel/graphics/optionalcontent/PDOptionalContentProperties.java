// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDOptionalContentProperties implements COSObjectable
{
    private final COSDictionary dict;
    
    public PDOptionalContentProperties() {
        (this.dict = new COSDictionary()).setItem(COSName.OCGS, new COSArray());
        final COSDictionary d = new COSDictionary();
        d.setString(COSName.NAME, "Top");
        this.dict.setItem(COSName.D, d);
    }
    
    public PDOptionalContentProperties(final COSDictionary props) {
        this.dict = props;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }
    
    private COSArray getOCGs() {
        COSArray ocgs = this.dict.getCOSArray(COSName.OCGS);
        if (ocgs == null) {
            ocgs = new COSArray();
            this.dict.setItem(COSName.OCGS, ocgs);
        }
        return ocgs;
    }
    
    private COSDictionary getD() {
        final COSBase base = this.dict.getDictionaryObject(COSName.D);
        if (base instanceof COSDictionary) {
            return (COSDictionary)base;
        }
        final COSDictionary d = new COSDictionary();
        d.setString(COSName.NAME, "Top");
        this.dict.setItem(COSName.D, d);
        return d;
    }
    
    public PDOptionalContentGroup getGroup(final String name) {
        final COSArray ocgs = this.getOCGs();
        for (final COSBase o : ocgs) {
            final COSDictionary ocg = this.toDictionary(o);
            final String groupName = ocg.getString(COSName.NAME);
            if (groupName.equals(name)) {
                return new PDOptionalContentGroup(ocg);
            }
        }
        return null;
    }
    
    public void addGroup(final PDOptionalContentGroup ocg) {
        final COSArray ocgs = this.getOCGs();
        ocgs.add(ocg.getCOSObject());
        COSArray order = (COSArray)this.getD().getDictionaryObject(COSName.ORDER);
        if (order == null) {
            order = new COSArray();
            this.getD().setItem(COSName.ORDER, order);
        }
        order.add(ocg);
    }
    
    public Collection<PDOptionalContentGroup> getOptionalContentGroups() {
        final Collection<PDOptionalContentGroup> coll = new ArrayList<PDOptionalContentGroup>();
        final COSArray ocgs = this.getOCGs();
        for (final COSBase base : ocgs) {
            coll.add(new PDOptionalContentGroup(this.toDictionary(base)));
        }
        return coll;
    }
    
    public BaseState getBaseState() {
        final COSDictionary d = this.getD();
        final COSName name = (COSName)d.getItem(COSName.BASE_STATE);
        return BaseState.valueOf(name);
    }
    
    public void setBaseState(final BaseState state) {
        final COSDictionary d = this.getD();
        d.setItem(COSName.BASE_STATE, state.getName());
    }
    
    public String[] getGroupNames() {
        final COSArray ocgs = this.dict.getCOSArray(COSName.OCGS);
        if (ocgs == null) {
            return new String[0];
        }
        final int size = ocgs.size();
        final String[] groups = new String[size];
        for (int i = 0; i < size; ++i) {
            final COSBase obj = ocgs.get(i);
            final COSDictionary ocg = this.toDictionary(obj);
            groups[i] = ocg.getString(COSName.NAME);
        }
        return groups;
    }
    
    public boolean hasGroup(final String groupName) {
        final String[] groupNames;
        final String[] layers = groupNames = this.getGroupNames();
        for (final String layer : groupNames) {
            if (layer.equals(groupName)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isGroupEnabled(final String groupName) {
        boolean result = false;
        final COSArray ocgs = this.getOCGs();
        for (final COSBase o : ocgs) {
            final COSDictionary ocg = this.toDictionary(o);
            final String name = ocg.getString(COSName.NAME);
            if (groupName.equals(name) && this.isGroupEnabled(new PDOptionalContentGroup(ocg))) {
                result = true;
            }
        }
        return result;
    }
    
    public boolean isGroupEnabled(final PDOptionalContentGroup group) {
        final BaseState baseState = this.getBaseState();
        final boolean enabled = !baseState.equals(BaseState.OFF);
        if (group == null) {
            return enabled;
        }
        final COSDictionary d = this.getD();
        COSBase base = d.getDictionaryObject(COSName.ON);
        if (base instanceof COSArray) {
            for (final COSBase o : (COSArray)base) {
                final COSDictionary dictionary = this.toDictionary(o);
                if (dictionary == group.getCOSObject()) {
                    return true;
                }
            }
        }
        base = d.getDictionaryObject(COSName.OFF);
        if (base instanceof COSArray) {
            for (final COSBase o : (COSArray)base) {
                final COSDictionary dictionary = this.toDictionary(o);
                if (dictionary == group.getCOSObject()) {
                    return false;
                }
            }
        }
        return enabled;
    }
    
    private COSDictionary toDictionary(final COSBase o) {
        if (o instanceof COSObject) {
            return (COSDictionary)((COSObject)o).getObject();
        }
        return (COSDictionary)o;
    }
    
    public boolean setGroupEnabled(final String groupName, final boolean enable) {
        boolean result = false;
        final COSArray ocgs = this.getOCGs();
        for (final COSBase o : ocgs) {
            final COSDictionary ocg = this.toDictionary(o);
            final String name = ocg.getString(COSName.NAME);
            if (groupName.equals(name) && this.setGroupEnabled(new PDOptionalContentGroup(ocg), enable)) {
                result = true;
            }
        }
        return result;
    }
    
    public boolean setGroupEnabled(final PDOptionalContentGroup group, final boolean enable) {
        final COSDictionary d = this.getD();
        COSBase base = d.getDictionaryObject(COSName.ON);
        COSArray on;
        if (!(base instanceof COSArray)) {
            on = new COSArray();
            d.setItem(COSName.ON, on);
        }
        else {
            on = (COSArray)base;
        }
        base = d.getDictionaryObject(COSName.OFF);
        COSArray off;
        if (!(base instanceof COSArray)) {
            off = new COSArray();
            d.setItem(COSName.OFF, off);
        }
        else {
            off = (COSArray)base;
        }
        boolean found = false;
        if (enable) {
            for (final COSBase o : off) {
                final COSDictionary groupDictionary = this.toDictionary(o);
                if (groupDictionary == group.getCOSObject()) {
                    off.remove(o);
                    on.add(o);
                    found = true;
                    break;
                }
            }
        }
        else {
            for (final COSBase o : on) {
                final COSDictionary groupDictionary = this.toDictionary(o);
                if (groupDictionary == group.getCOSObject()) {
                    on.remove(o);
                    off.add(o);
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            if (enable) {
                on.add(group.getCOSObject());
            }
            else {
                off.add(group.getCOSObject());
            }
        }
        return found;
    }
    
    public enum BaseState
    {
        ON(COSName.ON), 
        OFF(COSName.OFF), 
        UNCHANGED(COSName.UNCHANGED);
        
        private final COSName name;
        
        private BaseState(final COSName value) {
            this.name = value;
        }
        
        public COSName getName() {
            return this.name;
        }
        
        public static BaseState valueOf(final COSName state) {
            if (state == null) {
                return BaseState.ON;
            }
            return valueOf(state.getName().toUpperCase());
        }
    }
}
