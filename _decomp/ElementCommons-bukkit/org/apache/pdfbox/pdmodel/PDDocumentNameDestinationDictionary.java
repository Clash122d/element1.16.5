// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDDocumentNameDestinationDictionary implements COSObjectable
{
    private final COSDictionary nameDictionary;
    
    public PDDocumentNameDestinationDictionary(final COSDictionary dict) {
        this.nameDictionary = dict;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.nameDictionary;
    }
    
    public PDDestination getDestination(final String name) throws IOException {
        final COSBase item = this.nameDictionary.getDictionaryObject(name);
        if (item instanceof COSArray) {
            return PDDestination.create(item);
        }
        if (item instanceof COSDictionary) {
            final COSDictionary dict = (COSDictionary)item;
            if (dict.containsKey(COSName.D)) {
                return PDDestination.create(dict.getDictionaryObject(COSName.D));
            }
        }
        return null;
    }
}
