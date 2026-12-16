// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.cos.COSArray;
import java.util.LinkedHashMap;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionJavaScript;
import java.util.Map;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class FDFJavaScript implements COSObjectable
{
    private final COSDictionary dictionary;
    
    public FDFJavaScript() {
        this.dictionary = new COSDictionary();
    }
    
    public FDFJavaScript(final COSDictionary javaScript) {
        this.dictionary = javaScript;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public String getBefore() {
        final COSBase base = this.dictionary.getDictionaryObject(COSName.BEFORE);
        if (base instanceof COSString) {
            return ((COSString)base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream)base).toTextString();
        }
        return null;
    }
    
    public void setBefore(final String before) {
        this.dictionary.setItem(COSName.BEFORE, new COSString(before));
    }
    
    public String getAfter() {
        final COSBase base = this.dictionary.getDictionaryObject(COSName.AFTER);
        if (base instanceof COSString) {
            return ((COSString)base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream)base).toTextString();
        }
        return null;
    }
    
    public void setAfter(final String after) {
        this.dictionary.setItem(COSName.AFTER, new COSString(after));
    }
    
    public Map<String, PDActionJavaScript> getDoc() {
        final Map<String, PDActionJavaScript> map = new LinkedHashMap<String, PDActionJavaScript>();
        final COSArray array = (COSArray)this.dictionary.getDictionaryObject(COSName.DOC);
        if (array == null) {
            return null;
        }
        for (int i = 0; i < array.size(); ++i) {
            PDActionFactory.createAction((COSDictionary)array.getObject(i));
        }
        return map;
    }
    
    public void setDoc(final Map<String, PDActionJavaScript> map) {
        final COSArray array = new COSArray();
        for (final Map.Entry<String, PDActionJavaScript> entry : map.entrySet()) {
            array.add(new COSString(entry.getKey()));
            array.add(entry.getValue());
        }
        this.dictionary.setItem(COSName.DOC, array);
    }
}
