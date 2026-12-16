// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.ArrayList;
import org.apache.xmlgraphics.ps.PSGenerator;
import org.apache.xmlgraphics.ps.dsc.events.PostScriptLine;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.xmlgraphics.ps.dsc.events.PostScriptComment;
import org.apache.xmlgraphics.ps.dsc.events.DSCHeaderComment;
import org.apache.xmlgraphics.ps.dsc.tools.DSCTools;
import org.apache.xmlgraphics.ps.dsc.events.UnparsedDSCComment;
import org.apache.xmlgraphics.ps.dsc.events.DSCAtend;
import org.apache.xmlgraphics.ps.DSCConstants;
import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedInputStream;
import java.util.List;
import org.apache.xmlgraphics.ps.dsc.events.DSCEvent;
import java.io.BufferedReader;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class DSCParser implements DSCParserConstants
{
    private static final Log LOG;
    private InputStream in;
    private BufferedReader reader;
    private boolean eofFound;
    private boolean checkEOF;
    private DSCEvent currentEvent;
    private DSCEvent nextEvent;
    private DSCListener nestedDocumentHandler;
    private DSCListener filterListener;
    private List listeners;
    private boolean listenersDisabled;
    
    public DSCParser(final InputStream in) throws IOException, DSCException {
        this.checkEOF = true;
        if (in.markSupported()) {
            this.in = in;
        }
        else {
            this.in = new BufferedInputStream(this.in);
        }
        final String encoding = "US-ASCII";
        try {
            this.reader = new BufferedReader(new InputStreamReader(this.in, encoding));
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException("Incompatible VM! " + e.getMessage());
        }
        this.parseNext();
    }
    
    public InputStream getInputStream() {
        return this.in;
    }
    
    protected void warn(final String msg) {
        DSCParser.LOG.warn(msg);
    }
    
    protected String readLine() throws IOException, DSCException {
        final String line = this.reader.readLine();
        this.checkLine(line);
        return line;
    }
    
    private void checkLine(final String line) throws DSCException {
        if (line == null) {
            if (!this.eofFound) {
                throw new DSCException("%%EOF not found. File is not well-formed.");
            }
        }
        else if (line.length() > 255) {
            this.warn("Line longer than 255 characters. This file is not fully PostScript conforming.");
        }
    }
    
    private boolean isWhitespace(final char c) {
        return c == ' ' || c == '\t';
    }
    
    private DSCComment parseDSCLine(final String line) throws IOException, DSCException {
        final int colon = line.indexOf(58);
        StringBuilder value = new StringBuilder();
        if (colon > 0) {
            final String name = line.substring(2, colon);
            int startOfValue = colon + 1;
            if (startOfValue < line.length()) {
                if (this.isWhitespace(line.charAt(startOfValue))) {
                    ++startOfValue;
                }
                value = new StringBuilder(line.substring(startOfValue).trim());
                if (value.toString().equals(DSCConstants.ATEND.toString())) {
                    return new DSCAtend(name);
                }
            }
            while (true) {
                this.reader.mark(512);
                final String nextLine = this.readLine();
                if (nextLine == null) {
                    break;
                }
                if (!nextLine.startsWith("%%+")) {
                    break;
                }
                value.append(nextLine.substring(3));
            }
            this.reader.reset();
            return this.parseDSCComment(name, value.toString());
        }
        final String name = line.substring(2);
        return this.parseDSCComment(name, null);
    }
    
    private DSCComment parseDSCComment(final String name, final String value) {
        final DSCComment parsed = DSCCommentFactory.createDSCCommentFor(name);
        if (parsed != null) {
            try {
                parsed.parseValue(value);
                return parsed;
            }
            catch (final Exception ex) {}
        }
        final UnparsedDSCComment unparsed = new UnparsedDSCComment(name);
        unparsed.parseValue(value);
        return unparsed;
    }
    
    public void parse(final DSCHandler handler) throws IOException, DSCException {
        final DSCHeaderComment header = DSCTools.checkAndSkipDSC30Header(this);
        handler.startDocument("%!" + header.getComment());
        while (this.hasNext()) {
            final DSCEvent event = this.nextEvent();
            switch (event.getEventType()) {
                case 0: {
                    handler.startDocument("%!" + ((DSCHeaderComment)event).getComment());
                    continue;
                }
                case 1: {
                    handler.handleDSCComment(event.asDSCComment());
                    continue;
                }
                case 2: {
                    handler.comment(((PostScriptComment)event).getComment());
                    continue;
                }
                case 3: {
                    handler.line(this.getLine());
                    continue;
                }
                case 4: {
                    handler.endDocument();
                    continue;
                }
                default: {
                    throw new IllegalStateException("Illegal event type: " + event.getEventType());
                }
            }
        }
    }
    
    public boolean hasNext() {
        return this.nextEvent != null;
    }
    
    public int next() throws IOException, DSCException {
        if (this.hasNext()) {
            this.currentEvent = this.nextEvent;
            this.parseNext();
            this.processListeners();
            return this.currentEvent.getEventType();
        }
        throw new NoSuchElementException("There are no more events");
    }
    
    private void processListeners() throws IOException, DSCException {
        if (this.isListenersDisabled()) {
            return;
        }
        if (this.filterListener != null) {
            this.filterListener.processEvent(this.currentEvent, this);
        }
        if (this.listeners != null) {
            for (final Object listener : this.listeners) {
                ((DSCListener)listener).processEvent(this.currentEvent, this);
            }
        }
    }
    
    public DSCEvent nextEvent() throws IOException, DSCException {
        this.next();
        return this.getCurrentEvent();
    }
    
    public DSCEvent getCurrentEvent() {
        return this.currentEvent;
    }
    
    public DSCEvent peek() {
        return this.nextEvent;
    }
    
    protected void parseNext() throws IOException, DSCException {
        final String line = this.readLine();
        if (line != null) {
            if (this.isCheckEOF() && this.eofFound && line.length() > 0) {
                throw new DSCException("Content found after EOF");
            }
            if (line.startsWith("%%")) {
                final DSCComment comment = this.parseDSCLine(line);
                if (comment.getEventType() == 4) {
                    this.eofFound = true;
                }
                this.nextEvent = comment;
            }
            else if (line.startsWith("%!")) {
                this.nextEvent = new DSCHeaderComment(line.substring(2));
            }
            else if (line.startsWith("%")) {
                this.nextEvent = new PostScriptComment(line.substring(1));
            }
            else {
                this.nextEvent = new PostScriptLine(line);
            }
        }
        else {
            this.nextEvent = null;
        }
    }
    
    public String getLine() {
        if (this.currentEvent.getEventType() == 3) {
            return ((PostScriptLine)this.currentEvent).getLine();
        }
        throw new IllegalStateException("Current event is not a PostScript line");
    }
    
    public DSCComment nextDSCComment(final String name) throws IOException, DSCException {
        return this.nextDSCComment(name, null);
    }
    
    public DSCComment nextDSCComment(final String name, final PSGenerator gen) throws IOException, DSCException {
        while (this.hasNext()) {
            final DSCEvent event = this.nextEvent();
            if (event.isDSCComment()) {
                final DSCComment comment = event.asDSCComment();
                if (name.equals(comment.getName())) {
                    return comment;
                }
            }
            if (gen != null) {
                event.generate(gen);
            }
        }
        return null;
    }
    
    public PostScriptComment nextPSComment(final String prefix, final PSGenerator gen) throws IOException, DSCException {
        while (this.hasNext()) {
            final DSCEvent event = this.nextEvent();
            if (event.isComment()) {
                final PostScriptComment comment = (PostScriptComment)event;
                if (comment.getComment().startsWith(prefix)) {
                    return comment;
                }
            }
            if (gen != null) {
                event.generate(gen);
            }
        }
        return null;
    }
    
    public void setFilter(final DSCFilter filter) {
        if (filter != null) {
            this.filterListener = new FilteringEventListener(filter);
        }
        else {
            this.filterListener = null;
        }
    }
    
    public void addListener(final DSCListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener must not be null");
        }
        if (this.listeners == null) {
            this.listeners = new ArrayList();
        }
        this.listeners.add(listener);
    }
    
    public void removeListener(final DSCListener listener) {
        if (this.listeners != null) {
            this.listeners.remove(listener);
        }
    }
    
    public void setListenersDisabled(final boolean value) {
        this.listenersDisabled = value;
    }
    
    public boolean isListenersDisabled() {
        return this.listenersDisabled;
    }
    
    public void setNestedDocumentHandler(final NestedDocumentHandler handler) {
        if (handler == null) {
            this.removeListener(this.nestedDocumentHandler);
        }
        else {
            final MyDSCListener l = new MyDSCListener();
            l.handler = handler;
            this.addListener(l);
        }
    }
    
    public void setCheckEOF(final boolean value) {
        this.checkEOF = value;
    }
    
    public boolean isCheckEOF() {
        return this.checkEOF;
    }
    
    static {
        LOG = LogFactory.getLog(DSCParser.class);
    }
    
    static class MyDSCListener implements DSCListener
    {
        private NestedDocumentHandler handler;
        
        @Override
        public void processEvent(final DSCEvent event, final DSCParser parser) throws IOException, DSCException {
            this.handler.handle(event, parser);
        }
    }
}
