// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import java.io.IOException;
import org.apache.xmlgraphics.ps.dsc.events.DSCEvent;
import org.apache.xmlgraphics.ps.PSGenerator;

public class DefaultNestedDocumentHandler implements DSCParserConstants, NestedDocumentHandler, DSCListener
{
    private PSGenerator gen;
    
    public DefaultNestedDocumentHandler(final PSGenerator gen) {
        this.gen = gen;
    }
    
    @Override
    public void handle(final DSCEvent event, final DSCParser parser) throws IOException, DSCException {
        this.processEvent(event, parser);
    }
    
    @Override
    public void processEvent(final DSCEvent event, final DSCParser parser) throws IOException, DSCException {
        if (event.isDSCComment()) {
            DSCComment comment = event.asDSCComment();
            if ("BeginDocument".equals(comment.getName())) {
                if (this.gen != null) {
                    comment.generate(this.gen);
                }
                final boolean checkEOF = parser.isCheckEOF();
                parser.setCheckEOF(false);
                parser.setListenersDisabled(true);
                comment = parser.nextDSCComment("EndDocument", this.gen);
                if (comment == null) {
                    throw new DSCException("File is not DSC-compliant: Didn't find an EndDocument");
                }
                if (this.gen != null) {
                    comment.generate(this.gen);
                }
                parser.setCheckEOF(checkEOF);
                parser.setListenersDisabled(false);
                parser.next();
            }
            else if ("BeginData".equals(comment.getName())) {
                if (this.gen != null) {
                    comment.generate(this.gen);
                }
                final boolean checkEOF = parser.isCheckEOF();
                parser.setCheckEOF(false);
                parser.setListenersDisabled(true);
                comment = parser.nextDSCComment("EndData", this.gen);
                if (comment == null) {
                    throw new DSCException("File is not DSC-compliant: Didn't find an EndData");
                }
                if (this.gen != null) {
                    comment.generate(this.gen);
                }
                parser.setCheckEOF(checkEOF);
                parser.setListenersDisabled(false);
                parser.next();
            }
        }
    }
}
