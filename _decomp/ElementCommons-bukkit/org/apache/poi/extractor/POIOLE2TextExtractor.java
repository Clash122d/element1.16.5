// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.extractor;

import org.apache.poi.POIDocument;
import org.apache.poi.poifs.filesystem.DirectoryEntry;
import org.apache.poi.hpsf.extractor.HPSFPropertiesExtractor;
import org.apache.poi.hpsf.SummaryInformation;
import org.apache.poi.hpsf.DocumentSummaryInformation;

public interface POIOLE2TextExtractor extends POITextExtractor
{
    default DocumentSummaryInformation getDocSummaryInformation() {
        return this.getDocument().getDocumentSummaryInformation();
    }
    
    default SummaryInformation getSummaryInformation() {
        return this.getDocument().getSummaryInformation();
    }
    
    default POITextExtractor getMetadataTextExtractor() {
        return new HPSFPropertiesExtractor(this);
    }
    
    default DirectoryEntry getRoot() {
        return this.getDocument().getDirectory();
    }
    
    POIDocument getDocument();
}
