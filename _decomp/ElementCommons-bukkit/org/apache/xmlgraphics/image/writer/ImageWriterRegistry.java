// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer;

import java.util.ListIterator;
import java.util.ArrayList;
import org.apache.xmlgraphics.util.Service;
import java.util.Iterator;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ImageWriterRegistry
{
    private static volatile ImageWriterRegistry instance;
    private Map<String, List<ImageWriter>> imageWriterMap;
    private Map<String, Integer> preferredOrder;
    
    public ImageWriterRegistry() {
        this.imageWriterMap = new HashMap<String, List<ImageWriter>>();
        final Properties props = new Properties();
        final InputStream in = this.getClass().getResourceAsStream("default-preferred-order.properties");
        if (in != null) {
            try {
                try {
                    props.load(in);
                }
                finally {
                    in.close();
                }
            }
            catch (final IOException ioe) {
                throw new RuntimeException("Could not load default preferred order due to I/O error: " + ioe.getMessage());
            }
        }
        this.setPreferredOrder(props);
        this.setup();
    }
    
    public ImageWriterRegistry(final Properties preferredOrder) {
        this.imageWriterMap = new HashMap<String, List<ImageWriter>>();
        this.setPreferredOrder(preferredOrder);
        this.setup();
    }
    
    private void setPreferredOrder(final Properties preferredOrder) {
        final Map<String, Integer> order = new HashMap<String, Integer>();
        for (final Map.Entry<Object, Object> entry : preferredOrder.entrySet()) {
            order.put(entry.getKey().toString(), Integer.parseInt(entry.getValue().toString()));
        }
        this.preferredOrder = order;
    }
    
    public static ImageWriterRegistry getInstance() {
        if (ImageWriterRegistry.instance == null) {
            ImageWriterRegistry.instance = new ImageWriterRegistry();
        }
        return ImageWriterRegistry.instance;
    }
    
    private void setup() {
        final Iterator iter = Service.providers(ImageWriter.class);
        while (iter.hasNext()) {
            final ImageWriter writer = iter.next();
            this.register(writer);
        }
    }
    
    private int getPriority(final ImageWriter writer) {
        String key;
        Integer value;
        int pos;
        for (key = writer.getClass().getName(), value = this.preferredOrder.get(key); value == null; value = this.preferredOrder.get(key)) {
            pos = key.lastIndexOf(".");
            if (pos < 0) {
                break;
            }
            key = key.substring(0, pos);
        }
        return (value != null) ? value : 0;
    }
    
    public void register(final ImageWriter writer, final int priority) {
        final String key = writer.getClass().getName();
        this.preferredOrder.put(key, priority);
        this.register(writer);
    }
    
    public synchronized void register(final ImageWriter writer) {
        List<ImageWriter> entries = this.imageWriterMap.get(writer.getMIMEType());
        if (entries == null) {
            entries = new ArrayList<ImageWriter>();
            this.imageWriterMap.put(writer.getMIMEType(), entries);
        }
        final int priority = this.getPriority(writer);
        final ListIterator<ImageWriter> li = entries.listIterator();
        while (li.hasNext()) {
            final ImageWriter w = li.next();
            if (this.getPriority(w) < priority) {
                li.previous();
                break;
            }
        }
        li.add(writer);
    }
    
    public synchronized ImageWriter getWriterFor(final String mime) {
        final List<ImageWriter> entries = this.imageWriterMap.get(mime);
        if (entries == null) {
            return null;
        }
        for (final ImageWriter writer : entries) {
            if (writer.isFunctional()) {
                return writer;
            }
        }
        return null;
    }
}
