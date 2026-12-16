// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.tools;

import java.io.IOException;
import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import org.apache.xmlgraphics.ps.dsc.events.DSCHeaderComment;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPage;
import org.apache.xmlgraphics.ps.dsc.DSCException;
import org.apache.xmlgraphics.ps.dsc.events.DSCEvent;
import org.apache.xmlgraphics.ps.dsc.DSCFilter;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPages;
import org.apache.xmlgraphics.ps.dsc.DSCListener;
import org.apache.xmlgraphics.ps.dsc.DefaultNestedDocumentHandler;
import org.apache.xmlgraphics.ps.PSGenerator;
import org.apache.xmlgraphics.ps.dsc.DSCParser;
import java.io.OutputStream;
import java.io.InputStream;
import org.apache.xmlgraphics.ps.dsc.DSCParserConstants;

public final class PageExtractor implements DSCParserConstants
{
    private PageExtractor() {
    }
    
    public static void extractPages(final InputStream in, final OutputStream out, final int from, final int to) throws IOException, DSCException {
        if (from <= 0) {
            throw new IllegalArgumentException("'from' page number must be 1 or higher");
        }
        if (to < from) {
            throw new IllegalArgumentException("'to' page number must be equal or larger than the 'from' page number");
        }
        final DSCParser parser = new DSCParser(in);
        final PSGenerator gen = new PSGenerator(out);
        parser.addListener(new DefaultNestedDocumentHandler(gen));
        int pageCount = 0;
        final DSCHeaderComment header = DSCTools.checkAndSkipDSC30Header(parser);
        header.generate(gen);
        final DSCCommentPages pages = new DSCCommentPages(to - from + 1);
        pages.generate(gen);
        parser.setFilter(new DSCFilter() {
            @Override
            public boolean accept(final DSCEvent event) {
                return !event.isDSCComment() || !event.asDSCComment().getName().equals("Pages");
            }
        });
        DSCComment pageOrTrailer = parser.nextDSCComment("Page", gen);
        if (pageOrTrailer == null) {
            throw new DSCException("Page expected, but none found");
        }
        parser.setFilter(null);
        while (true) {
            final DSCCommentPage page = (DSCCommentPage)pageOrTrailer;
            final boolean validPage = page.getPagePosition() >= from && page.getPagePosition() <= to;
            if (validPage) {
                page.setPagePosition(page.getPagePosition() - from + 1);
                page.generate(gen);
                ++pageCount;
            }
            pageOrTrailer = DSCTools.nextPageOrTrailer(parser, validPage ? gen : null);
            if (pageOrTrailer == null) {
                throw new DSCException("File is not DSC-compliant: Unexpected end of file");
            }
            if (!"Page".equals(pageOrTrailer.getName())) {
                pageOrTrailer.generate(gen);
                while (parser.hasNext()) {
                    final DSCEvent event = parser.nextEvent();
                    event.generate(gen);
                }
            }
        }
    }
}
