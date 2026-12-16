// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;

public class DictionaryEncoding extends Encoding
{
    private final COSDictionary encoding;
    private final Encoding baseEncoding;
    private final Map<Integer, String> differences;
    
    public DictionaryEncoding(final COSName baseEncoding, final COSArray differences) {
        this.differences = new HashMap<Integer, String>();
        (this.encoding = new COSDictionary()).setItem(COSName.NAME, COSName.ENCODING);
        this.encoding.setItem(COSName.DIFFERENCES, differences);
        if (baseEncoding != COSName.STANDARD_ENCODING) {
            this.encoding.setItem(COSName.BASE_ENCODING, baseEncoding);
            this.baseEncoding = Encoding.getInstance(baseEncoding);
        }
        else {
            this.baseEncoding = Encoding.getInstance(baseEncoding);
        }
        if (this.baseEncoding == null) {
            throw new IllegalArgumentException("Invalid encoding: " + baseEncoding);
        }
        this.codeToName.putAll(this.baseEncoding.codeToName);
        this.inverted.putAll(this.baseEncoding.inverted);
        this.applyDifferences();
    }
    
    public DictionaryEncoding(final COSDictionary fontEncoding) {
        this.differences = new HashMap<Integer, String>();
        this.encoding = fontEncoding;
        this.baseEncoding = null;
        this.applyDifferences();
    }
    
    public DictionaryEncoding(final COSDictionary fontEncoding, final boolean isNonSymbolic, final Encoding builtIn) {
        this.differences = new HashMap<Integer, String>();
        this.encoding = fontEncoding;
        Encoding base = null;
        final boolean hasBaseEncoding = this.encoding.containsKey(COSName.BASE_ENCODING);
        if (hasBaseEncoding) {
            final COSName name = this.encoding.getCOSName(COSName.BASE_ENCODING);
            base = Encoding.getInstance(name);
        }
        if (base == null) {
            if (isNonSymbolic) {
                base = StandardEncoding.INSTANCE;
            }
            else {
                if (builtIn == null) {
                    throw new IllegalArgumentException("Symbolic fonts must have a built-in encoding");
                }
                base = builtIn;
            }
        }
        this.baseEncoding = base;
        this.codeToName.putAll(this.baseEncoding.codeToName);
        this.inverted.putAll(this.baseEncoding.inverted);
        this.applyDifferences();
    }
    
    private void applyDifferences() {
        final COSBase base = this.encoding.getDictionaryObject(COSName.DIFFERENCES);
        if (!(base instanceof COSArray)) {
            return;
        }
        final COSArray diffArray = (COSArray)base;
        int currentIndex = -1;
        for (int i = 0; i < diffArray.size(); ++i) {
            final COSBase next = diffArray.getObject(i);
            if (next instanceof COSNumber) {
                currentIndex = ((COSNumber)next).intValue();
            }
            else if (next instanceof COSName) {
                final COSName name = (COSName)next;
                this.overwrite(currentIndex, name.getName());
                this.differences.put(currentIndex, name.getName());
                ++currentIndex;
            }
        }
    }
    
    public Encoding getBaseEncoding() {
        return this.baseEncoding;
    }
    
    public Map<Integer, String> getDifferences() {
        return this.differences;
    }
    
    @Override
    public COSBase getCOSObject() {
        return this.encoding;
    }
    
    @Override
    public String getEncodingName() {
        if (this.baseEncoding == null) {
            return "differences";
        }
        return this.baseEncoding.getEncodingName() + " with differences";
    }
}
