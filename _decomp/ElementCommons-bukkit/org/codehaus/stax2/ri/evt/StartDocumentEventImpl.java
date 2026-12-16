// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.Location;
import javax.xml.stream.events.StartDocument;

public class StartDocumentEventImpl extends BaseEventImpl implements StartDocument
{
    private final boolean mStandaloneSet;
    private final boolean mIsStandalone;
    private final String mVersion;
    private final boolean mEncodingSet;
    private final String mEncodingScheme;
    private final String mSystemId;
    
    public StartDocumentEventImpl(final Location loc, final XMLStreamReader r) {
        super(loc);
        this.mStandaloneSet = r.standaloneSet();
        this.mIsStandalone = r.isStandalone();
        String version = r.getVersion();
        if (version == null || version.length() == 0) {
            version = "1.0";
        }
        this.mVersion = version;
        this.mEncodingScheme = r.getCharacterEncodingScheme();
        this.mEncodingSet = (this.mEncodingScheme != null && this.mEncodingScheme.length() > 0);
        this.mSystemId = ((loc != null) ? loc.getSystemId() : "");
    }
    
    public StartDocumentEventImpl(final Location loc) {
        this(loc, (String)null);
    }
    
    public StartDocumentEventImpl(final Location loc, final String encoding) {
        this(loc, encoding, null);
    }
    
    public StartDocumentEventImpl(final Location loc, final String encoding, final String version) {
        this(loc, encoding, version, false, false);
    }
    
    public StartDocumentEventImpl(final Location loc, final String encoding, final String version, final boolean standaloneSet, final boolean isStandalone) {
        super(loc);
        this.mEncodingScheme = encoding;
        this.mEncodingSet = (encoding != null && encoding.length() > 0);
        this.mVersion = version;
        this.mStandaloneSet = standaloneSet;
        this.mIsStandalone = isStandalone;
        this.mSystemId = "";
    }
    
    @Override
    public boolean encodingSet() {
        return this.mEncodingSet;
    }
    
    @Override
    public String getCharacterEncodingScheme() {
        return this.mEncodingScheme;
    }
    
    @Override
    public String getSystemId() {
        return this.mSystemId;
    }
    
    @Override
    public String getVersion() {
        return this.mVersion;
    }
    
    @Override
    public boolean isStandalone() {
        return this.mIsStandalone;
    }
    
    @Override
    public boolean standaloneSet() {
        return this.mStandaloneSet;
    }
    
    @Override
    public int getEventType() {
        return 7;
    }
    
    @Override
    public boolean isStartDocument() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        try {
            w.write("<?xml version=\"");
            if (this.mVersion == null || this.mVersion.length() == 0) {
                w.write("1.0");
            }
            else {
                w.write(this.mVersion);
            }
            w.write(34);
            if (this.mEncodingSet) {
                w.write(" encoding=\"");
                w.write(this.mEncodingScheme);
                w.write(34);
            }
            if (this.mStandaloneSet) {
                if (this.mIsStandalone) {
                    w.write(" standalone=\"yes\"");
                }
                else {
                    w.write(" standalone=\"no\"");
                }
            }
            w.write(" ?>");
        }
        catch (final IOException ie) {
            this.throwFromIOE(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 w) throws XMLStreamException {
        w.writeStartDocument();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof StartDocument)) {
            return false;
        }
        final StartDocument other = (StartDocument)o;
        return this.encodingSet() == other.encodingSet() && this.isStandalone() == other.isStandalone() && this.standaloneSet() == other.standaloneSet() && BaseEventImpl.stringsWithNullsEqual(this.getCharacterEncodingScheme(), other.getCharacterEncodingScheme()) && BaseEventImpl.stringsWithNullsEqual(this.getSystemId(), other.getSystemId()) && BaseEventImpl.stringsWithNullsEqual(this.getVersion(), other.getVersion());
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        if (this.encodingSet()) {
            ++hash;
        }
        if (this.isStandalone()) {
            --hash;
        }
        if (this.standaloneSet()) {
            hash ^= 0x1;
        }
        if (this.mVersion != null) {
            hash ^= this.mVersion.hashCode();
        }
        if (this.mEncodingScheme != null) {
            hash ^= this.mEncodingScheme.hashCode();
        }
        if (this.mSystemId != null) {
            hash ^= this.mSystemId.hashCode();
        }
        return hash;
    }
}
