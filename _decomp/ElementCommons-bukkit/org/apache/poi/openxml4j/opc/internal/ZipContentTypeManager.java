// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.openxml4j.opc.internal;

import org.apache.poi.util.POILogFactory;
import java.io.IOException;
import org.apache.poi.openxml4j.opc.StreamHelper;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.ArchiveEntry;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream;
import java.io.OutputStream;
import org.w3c.dom.Document;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import java.io.InputStream;
import org.apache.poi.util.POILogger;

public class ZipContentTypeManager extends ContentTypeManager
{
    private static final POILogger logger;
    
    public ZipContentTypeManager(final InputStream in, final OPCPackage pkg) throws InvalidFormatException {
        super(in, pkg);
    }
    
    @Override
    public boolean saveImpl(final Document content, final OutputStream out) {
        final ZipArchiveOutputStream zos = (ZipArchiveOutputStream)((out instanceof ZipArchiveOutputStream) ? out : new ZipArchiveOutputStream(out));
        final ZipArchiveEntry partEntry = new ZipArchiveEntry("[Content_Types].xml");
        try {
            zos.putArchiveEntry(partEntry);
            try {
                return StreamHelper.saveXmlInStream(content, zos);
            }
            finally {
                zos.closeArchiveEntry();
            }
        }
        catch (final IOException ioe) {
            ZipContentTypeManager.logger.log(7, "Cannot write: ", "[Content_Types].xml", " in Zip !", ioe);
            return false;
        }
    }
    
    static {
        logger = POILogFactory.getLogger(ZipContentTypeManager.class);
    }
}
