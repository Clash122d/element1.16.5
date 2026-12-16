// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.ps;

import org.apache.xmlgraphics.ps.DSCConstants;
import java.util.Date;
import java.io.IOException;
import java.io.OutputStream;

public class PSDocumentGraphics2D extends AbstractPSDocumentGraphics2D
{
    public PSDocumentGraphics2D(final boolean textAsShapes) {
        super(textAsShapes);
    }
    
    public PSDocumentGraphics2D(final boolean textAsShapes, final OutputStream stream, final int width, final int height) throws IOException {
        this(textAsShapes);
        this.setupDocument(stream, width, height);
    }
    
    @Override
    public void nextPage() throws IOException {
        this.closePage();
    }
    
    @Override
    protected void writeFileHeader() throws IOException {
        final Long pagewidth = (Long)this.width;
        final Long pageheight = (Long)this.height;
        this.gen.writeln("%!PS-Adobe-3.0");
        this.gen.writeDSCComment("Creator", new String[] { "Apache XML Graphics Commons: PostScript Generator for Java2D" });
        this.gen.writeDSCComment("CreationDate", new Object[] { new Date() });
        this.gen.writeDSCComment("Pages", DSCConstants.ATEND);
        this.gen.writeDSCComment("BoundingBox", new Object[] { PSDocumentGraphics2D.ZERO, PSDocumentGraphics2D.ZERO, pagewidth, pageheight });
        this.gen.writeDSCComment("LanguageLevel", this.gen.getPSLevel());
        this.gen.writeDSCComment("EndComments");
        this.gen.writeDSCComment("BeginDefaults");
        this.gen.writeDSCComment("EndDefaults");
        this.gen.writeDSCComment("BeginProlog");
        this.gen.writeDSCComment("EndProlog");
        this.gen.writeDSCComment("BeginSetup");
        this.writeProcSets();
        if (this.customTextHandler instanceof PSTextHandler) {
            ((PSTextHandler)this.customTextHandler).writeSetup();
        }
        this.gen.writeDSCComment("EndSetup");
    }
    
    @Override
    protected void writePageHeader() throws IOException {
        final Integer pageNumber = this.pagecount;
        this.gen.writeDSCComment("Page", new Object[] { pageNumber.toString(), pageNumber });
        this.gen.writeDSCComment("PageBoundingBox", new Object[] { PSDocumentGraphics2D.ZERO, PSDocumentGraphics2D.ZERO, this.width, this.height });
        this.gen.writeDSCComment("BeginPageSetup");
        this.gen.writeln("<<");
        this.gen.writeln("/PageSize [" + this.width + " " + this.height + "]");
        this.gen.writeln("/ImagingBBox null");
        this.gen.writeln(">> setpagedevice");
        if (this.customTextHandler instanceof PSTextHandler) {
            ((PSTextHandler)this.customTextHandler).writePageSetup();
        }
    }
    
    @Override
    protected void writePageTrailer() throws IOException {
        this.gen.showPage();
    }
    
    public PSDocumentGraphics2D(final PSDocumentGraphics2D g) {
        super(g);
    }
}
