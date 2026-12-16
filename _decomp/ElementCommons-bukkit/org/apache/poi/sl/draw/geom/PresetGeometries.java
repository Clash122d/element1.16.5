// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import org.apache.poi.util.POILogFactory;
import java.util.Objects;
import java.util.Set;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLInputFactory;
import java.io.InputStream;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.util.function.BiConsumer;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import org.apache.poi.util.XMLHelper;
import java.util.TreeMap;
import java.util.Map;
import org.apache.poi.util.POILogger;

public final class PresetGeometries
{
    private static final POILogger LOG;
    private final Map<String, CustomGeometry> map;
    
    public static PresetGeometries getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    private PresetGeometries() {
        this.map = new TreeMap<String, CustomGeometry>();
        try (final InputStream is = PresetGeometries.class.getResourceAsStream("presetShapeDefinitions.xml")) {
            final XMLInputFactory staxFactory = XMLHelper.newXMLInputFactory();
            final XMLStreamReader sr = staxFactory.createXMLStreamReader(new StreamSource(is));
            try {
                final PresetParser p = new PresetParser(PresetParser.Mode.FILE);
                p.parse(sr);
                p.getGeom().forEach(this.map::put);
            }
            finally {
                sr.close();
            }
        }
        catch (final IOException | XMLStreamException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static CustomGeometry convertCustomGeometry(final XMLStreamReader staxReader) {
        try {
            final PresetParser p = new PresetParser(PresetParser.Mode.SHAPE);
            p.parse(staxReader);
            return p.getGeom().values().stream().findFirst().orElse(null);
        }
        catch (final XMLStreamException e) {
            PresetGeometries.LOG.log(7, "Unable to parse single custom geometry", e);
            return null;
        }
    }
    
    public CustomGeometry get(final String name) {
        return (name == null) ? null : this.map.get(name);
    }
    
    public Set<String> keySet() {
        return this.map.keySet();
    }
    
    public int size() {
        return this.map.size();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.map);
    }
    
    static {
        LOG = POILogFactory.getLogger(PresetGeometries.class);
    }
    
    private static class SingletonHelper
    {
        private static final PresetGeometries INSTANCE;
        
        static {
            INSTANCE = new PresetGeometries(null);
        }
    }
}
