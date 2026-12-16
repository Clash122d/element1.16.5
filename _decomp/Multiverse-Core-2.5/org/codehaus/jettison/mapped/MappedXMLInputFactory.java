// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.mapped;

import org.codehaus.jettison.json.JSONObject;
import org.codehaus.jettison.json.JSONException;
import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.codehaus.jettison.json.JSONTokener;
import java.util.Map;
import org.codehaus.jettison.AbstractXMLInputFactory;

public class MappedXMLInputFactory extends AbstractXMLInputFactory
{
    private MappedNamespaceConvention convention;
    
    public MappedXMLInputFactory(final Map nstojns) {
        this(new Configuration(nstojns));
    }
    
    public MappedXMLInputFactory(final Configuration config) {
        this.convention = new MappedNamespaceConvention(config);
    }
    
    @Override
    public XMLStreamReader createXMLStreamReader(final JSONTokener tokener) throws XMLStreamException {
        try {
            final JSONObject root = this.createJSONObject(tokener);
            return new MappedXMLStreamReader(root, this.convention);
        }
        catch (final JSONException e) {
            final int column = e.getColumn();
            if (column == -1) {
                throw new XMLStreamException(e);
            }
            throw new XMLStreamException(e.getMessage(), new ErrorLocation(e.getLine(), e.getColumn()), e);
        }
    }
    
    protected JSONObject createJSONObject(final JSONTokener tokener) throws JSONException {
        return new JSONObject(tokener);
    }
    
    private static class ErrorLocation implements Location
    {
        private int line;
        private int column;
        
        public ErrorLocation(final int line, final int column) {
            this.line = -1;
            this.column = -1;
            this.line = line;
            this.column = column;
        }
        
        @Override
        public int getCharacterOffset() {
            return 0;
        }
        
        @Override
        public int getColumnNumber() {
            return this.column;
        }
        
        @Override
        public int getLineNumber() {
            return this.line;
        }
        
        @Override
        public String getPublicId() {
            return null;
        }
        
        @Override
        public String getSystemId() {
            return null;
        }
    }
}
