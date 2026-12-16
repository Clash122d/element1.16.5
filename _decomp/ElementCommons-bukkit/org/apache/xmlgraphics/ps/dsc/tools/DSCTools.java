// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.tools;

import org.apache.xmlgraphics.ps.PSGenerator;
import java.io.IOException;
import org.apache.xmlgraphics.ps.dsc.DSCException;
import org.apache.xmlgraphics.ps.dsc.events.DSCHeaderComment;
import org.apache.xmlgraphics.ps.dsc.DSCParser;
import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import org.apache.xmlgraphics.ps.dsc.events.PostScriptComment;
import org.apache.xmlgraphics.ps.dsc.events.DSCEvent;
import org.apache.xmlgraphics.ps.dsc.DSCParserConstants;

public final class DSCTools implements DSCParserConstants
{
    private DSCTools() {
    }
    
    public static boolean headerCommentsEndHere(final DSCEvent event) {
        switch (event.getEventType()) {
            case 1: {
                final DSCComment comment = event.asDSCComment();
                return comment.getName().equals("EndComments");
            }
            case 2: {
                assert event instanceof PostScriptComment;
                final String s = ((PostScriptComment)event).getComment();
                if (s == null || s.length() == 0) {
                    return true;
                }
                final char c = s.charAt(0);
                return "\n\t ".indexOf(c) >= 0;
            }
            default: {
                return true;
            }
        }
    }
    
    public static DSCHeaderComment checkAndSkipDSC30Header(final DSCParser parser) throws DSCException, IOException {
        if (!parser.hasNext()) {
            throw new DSCException("File has no content");
        }
        final DSCEvent event = parser.nextEvent();
        if (event.getEventType() != 0) {
            throw new DSCException("PostScript file does not start with '%!PS-Adobe-3.0'");
        }
        final DSCHeaderComment header = (DSCHeaderComment)event;
        if (!header.isPSAdobe30()) {
            throw new DSCException("PostScript file does not start with '%!PS-Adobe-3.0'");
        }
        return header;
    }
    
    public static DSCComment nextPageOrTrailer(final DSCParser parser, final PSGenerator gen) throws IOException, DSCException {
        while (parser.hasNext()) {
            final DSCEvent event = parser.nextEvent();
            if (event.getEventType() == 1) {
                final DSCComment comment = event.asDSCComment();
                if ("Page".equals(comment.getName())) {
                    return comment;
                }
                if ("Trailer".equals(comment.getName())) {
                    return comment;
                }
            }
            else if (event.getEventType() == 4) {
                return event.asDSCComment();
            }
            if (gen != null) {
                event.generate(gen);
            }
        }
        return null;
    }
}
