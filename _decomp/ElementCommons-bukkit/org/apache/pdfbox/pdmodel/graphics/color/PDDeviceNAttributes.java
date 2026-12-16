// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.common.COSDictionaryMap;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;

public final class PDDeviceNAttributes
{
    private final COSDictionary dictionary;
    
    public PDDeviceNAttributes() {
        this.dictionary = new COSDictionary();
    }
    
    public PDDeviceNAttributes(final COSDictionary attributes) {
        this.dictionary = attributes;
    }
    
    public COSDictionary getCOSDictionary() {
        return this.dictionary;
    }
    
    public Map<String, PDSeparation> getColorants() throws IOException {
        final Map<String, PDSeparation> actuals = new HashMap<String, PDSeparation>();
        COSDictionary colorants = this.dictionary.getCOSDictionary(COSName.COLORANTS);
        if (colorants == null) {
            colorants = new COSDictionary();
            this.dictionary.setItem(COSName.COLORANTS, colorants);
        }
        for (final COSName name : colorants.keySet()) {
            final COSBase value = colorants.getDictionaryObject(name);
            actuals.put(name.getName(), (PDSeparation)PDColorSpace.create(value));
        }
        return new COSDictionaryMap<String, PDSeparation>(actuals, colorants);
    }
    
    public PDDeviceNProcess getProcess() {
        final COSDictionary process = this.dictionary.getCOSDictionary(COSName.PROCESS);
        if (process == null) {
            return null;
        }
        return new PDDeviceNProcess(process);
    }
    
    public boolean isNChannel() {
        return "NChannel".equals(this.dictionary.getNameAsString(COSName.SUBTYPE));
    }
    
    public void setColorants(final Map<String, PDColorSpace> colorants) {
        COSDictionary colorantDict = null;
        if (colorants != null) {
            colorantDict = COSDictionaryMap.convert(colorants);
        }
        this.dictionary.setItem(COSName.COLORANTS, colorantDict);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(this.dictionary.getNameAsString(COSName.SUBTYPE));
        sb.append('{');
        final PDDeviceNProcess process = this.getProcess();
        if (process != null) {
            sb.append(this.getProcess());
            sb.append(' ');
        }
        try {
            final Map<String, PDSeparation> colorants = this.getColorants();
            sb.append("Colorants{");
            for (final Map.Entry<String, PDSeparation> col : colorants.entrySet()) {
                sb.append('\"');
                sb.append(col.getKey());
                sb.append("\": ");
                sb.append(col.getValue());
                sb.append(' ');
            }
            sb.append('}');
        }
        catch (final IOException e) {
            sb.append("ERROR");
        }
        sb.append('}');
        return sb.toString();
    }
}
