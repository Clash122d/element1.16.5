// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.util.Iterator;
import org.apache.pdfbox.cos.COSArray;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDDeviceNProcess
{
    private final COSDictionary dictionary;
    
    public PDDeviceNProcess() {
        this.dictionary = new COSDictionary();
    }
    
    public PDDeviceNProcess(final COSDictionary attributes) {
        this.dictionary = attributes;
    }
    
    public COSDictionary getCOSDictionary() {
        return this.dictionary;
    }
    
    public PDColorSpace getColorSpace() throws IOException {
        final COSBase cosColorSpace = this.dictionary.getDictionaryObject(COSName.COLORSPACE);
        if (cosColorSpace == null) {
            return null;
        }
        return PDColorSpace.create(cosColorSpace);
    }
    
    public List<String> getComponents() {
        final List<String> components = new ArrayList<String>();
        final COSArray cosComponents = (COSArray)this.dictionary.getDictionaryObject(COSName.COMPONENTS);
        if (cosComponents == null) {
            return components;
        }
        for (final COSBase name : cosComponents) {
            components.add(((COSName)name).getName());
        }
        return components;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Process{");
        try {
            sb.append(this.getColorSpace());
            for (final String component : this.getComponents()) {
                sb.append(" \"");
                sb.append(component);
                sb.append('\"');
            }
        }
        catch (final IOException e) {
            sb.append("ERROR");
        }
        sb.append('}');
        return sb.toString();
    }
}
