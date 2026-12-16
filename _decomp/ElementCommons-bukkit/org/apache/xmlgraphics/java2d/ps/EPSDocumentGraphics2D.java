// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.ps;

import java.io.IOException;
import org.apache.xmlgraphics.ps.DSCConstants;
import java.util.Date;

public class EPSDocumentGraphics2D extends AbstractPSDocumentGraphics2D
{
    public EPSDocumentGraphics2D(final boolean textAsShapes) {
        super(textAsShapes);
    }
    
    @Override
    protected void writeFileHeader() throws IOException {
        final Long pagewidth = (Long)this.width;
        final Long pageheight = (Long)this.height;
        this.gen.writeln("%!PS-Adobe-3.0 EPSF-3.0");
        this.gen.writeDSCComment("Creator", new String[] { "Apache XML Graphics Commons: EPS Generator for Java2D" });
        this.gen.writeDSCComment("CreationDate", new Object[] { new Date() });
        this.gen.writeDSCComment("Pages", DSCConstants.ATEND);
        this.gen.writeDSCComment("BoundingBox", new Object[] { EPSDocumentGraphics2D.ZERO, EPSDocumentGraphics2D.ZERO, pagewidth, pageheight });
        this.gen.writeDSCComment("LanguageLevel", this.gen.getPSLevel());
        this.gen.writeDSCComment("EndComments");
        this.gen.writeDSCComment("BeginProlog");
        this.writeProcSets();
        if (this.customTextHandler instanceof PSTextHandler) {
            ((PSTextHandler)this.customTextHandler).writeSetup();
        }
        this.gen.writeDSCComment("EndProlog");
    }
    
    @Override
    protected void writePageHeader() throws IOException {
        final Integer pageNumber = this.pagecount;
        this.gen.writeDSCComment("Page", new Object[] { pageNumber.toString(), pageNumber });
        this.gen.writeDSCComment("PageBoundingBox", new Object[] { EPSDocumentGraphics2D.ZERO, EPSDocumentGraphics2D.ZERO, this.width, this.height });
        this.gen.writeDSCComment("BeginPageSetup");
        if (this.customTextHandler instanceof PSTextHandler) {
            ((PSTextHandler)this.customTextHandler).writePageSetup();
        }
    }
    
    @Override
    protected void writePageTrailer() throws IOException {
    }
}
