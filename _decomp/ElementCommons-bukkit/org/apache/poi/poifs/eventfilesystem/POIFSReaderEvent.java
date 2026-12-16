// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.eventfilesystem;

import org.apache.poi.hpsf.ClassID;
import org.apache.poi.poifs.filesystem.POIFSDocumentPath;
import org.apache.poi.poifs.filesystem.DocumentInputStream;

public class POIFSReaderEvent
{
    private final DocumentInputStream stream;
    private final POIFSDocumentPath path;
    private final String documentName;
    private final ClassID storageClassId;
    
    POIFSReaderEvent(final DocumentInputStream stream, final POIFSDocumentPath path, final String documentName, final ClassID storageClassId) {
        this.stream = stream;
        this.path = path;
        this.documentName = documentName;
        this.storageClassId = storageClassId;
    }
    
    public DocumentInputStream getStream() {
        return this.stream;
    }
    
    public POIFSDocumentPath getPath() {
        return this.path;
    }
    
    public String getName() {
        return this.documentName;
    }
    
    public ClassID getStorageClassId() {
        return this.storageClassId;
    }
}
