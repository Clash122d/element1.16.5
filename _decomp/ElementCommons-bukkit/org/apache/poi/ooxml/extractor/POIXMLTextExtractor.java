// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ooxml.extractor;

import org.apache.poi.openxml4j.util.ZipSecureFile;
import java.io.IOException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ooxml.POIXMLDocument;
import org.apache.poi.ooxml.POIXMLProperties;
import org.apache.poi.extractor.POITextExtractor;

public interface POIXMLTextExtractor extends POITextExtractor
{
    default POIXMLProperties.CoreProperties getCoreProperties() {
        return this.getDocument().getProperties().getCoreProperties();
    }
    
    default POIXMLProperties.ExtendedProperties getExtendedProperties() {
        return this.getDocument().getProperties().getExtendedProperties();
    }
    
    default POIXMLProperties.CustomProperties getCustomProperties() {
        return this.getDocument().getProperties().getCustomProperties();
    }
    
    POIXMLDocument getDocument();
    
    default OPCPackage getPackage() {
        final POIXMLDocument doc = this.getDocument();
        return (doc != null) ? doc.getPackage() : null;
    }
    
    default POIXMLPropertiesTextExtractor getMetadataTextExtractor() {
        return new POIXMLPropertiesTextExtractor(this.getDocument());
    }
    
    default void close() throws IOException {
        if (this.isCloseFilesystem()) {
            final OPCPackage pkg = this.getPackage();
            if (pkg != null) {
                pkg.revert();
            }
        }
    }
    
    default void checkMaxTextSize(final CharSequence text, final String string) {
        if (string == null) {
            return;
        }
        final int size = text.length() + string.length();
        if (size > ZipSecureFile.getMaxTextSize()) {
            throw new IllegalStateException("The text would exceed the max allowed overall size of extracted text. By default this is prevented as some documents may exhaust available memory and it may indicate that the file is used to inflate memory usage and thus could pose a security risk. You can adjust this limit via ZipSecureFile.setMaxTextSize() if you need to work with files which have a lot of text. Size: " + size + ", limit: MAX_TEXT_SIZE: " + ZipSecureFile.getMaxTextSize());
        }
    }
}
