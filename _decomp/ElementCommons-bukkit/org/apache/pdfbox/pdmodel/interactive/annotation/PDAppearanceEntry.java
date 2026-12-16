// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.common.COSDictionaryMap;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDAppearanceEntry implements COSObjectable
{
    private COSBase entry;
    
    private PDAppearanceEntry() {
    }
    
    public PDAppearanceEntry(final COSBase entry) {
        this.entry = entry;
    }
    
    @Override
    public COSBase getCOSObject() {
        return this.entry;
    }
    
    public boolean isSubDictionary() {
        return !(this.entry instanceof COSStream);
    }
    
    public boolean isStream() {
        return this.entry instanceof COSStream;
    }
    
    public PDAppearanceStream getAppearanceStream() {
        if (!this.isStream()) {
            throw new IllegalStateException("This entry is not an appearance stream");
        }
        return new PDAppearanceStream((COSStream)this.entry);
    }
    
    public Map<COSName, PDAppearanceStream> getSubDictionary() {
        if (!this.isSubDictionary()) {
            throw new IllegalStateException("This entry is not an appearance subdictionary");
        }
        final COSDictionary dict = (COSDictionary)this.entry;
        final Map<COSName, PDAppearanceStream> map = new HashMap<COSName, PDAppearanceStream>();
        for (final COSName name : dict.keySet()) {
            final COSBase value = dict.getDictionaryObject(name);
            if (value instanceof COSStream) {
                map.put(name, new PDAppearanceStream((COSStream)value));
            }
        }
        return new COSDictionaryMap<COSName, PDAppearanceStream>(map, dict);
    }
}
