// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.gson;

import java.util.function.Supplier;
import java.util.Objects;
import me.lucko.helper.config.ConfigurationNode;
import java.io.IOException;
import com.google.gson.stream.JsonWriter;
import me.lucko.helper.config.ConfigurationVisitor;

class GsonVisitor implements ConfigurationVisitor<JsonWriter, Void, IOException>
{
    static ThreadLocal<GsonVisitor> INSTANCE;
    private ConfigurationNode start;
    
    @Override
    public JsonWriter newState() {
        throw new UnsupportedOperationException("Writer must be provided");
    }
    
    @Override
    public void beginVisit(final ConfigurationNode node, final JsonWriter state) throws IOException {
        if (node.isEmpty()) {
            state.beginObject();
            state.endObject();
        }
        else {
            this.start = node;
        }
    }
    
    @Override
    public void enterNode(final ConfigurationNode node, final JsonWriter state) throws IOException {
        final ConfigurationNode parent = node.getParent();
        if (node != this.start && parent != null && parent.isMap()) {
            state.name(Objects.requireNonNull(node.getKey(), "Node must have key to be a value in a mapping").toString());
        }
    }
    
    @Override
    public void enterMappingNode(final ConfigurationNode node, final JsonWriter state) throws IOException {
        state.beginObject();
    }
    
    @Override
    public void enterListNode(final ConfigurationNode node, final JsonWriter state) throws IOException {
        state.beginArray();
    }
    
    @Override
    public void enterScalarNode(final ConfigurationNode node, final JsonWriter writer) throws IOException {
        final Object value = node.getValue();
        if (value == null) {
            writer.nullValue();
        }
        else if (value instanceof Double) {
            writer.value((Number)value);
        }
        else if (value instanceof Float) {
            writer.value((Number)value);
        }
        else if (value instanceof Long) {
            writer.value((Number)value);
        }
        else if (value instanceof Integer) {
            writer.value((Number)value);
        }
        else if (value instanceof Boolean) {
            writer.value((Boolean)value);
        }
        else {
            writer.value(value.toString());
        }
    }
    
    @Override
    public void exitMappingNode(final ConfigurationNode node, final JsonWriter state) throws IOException {
        state.endObject();
    }
    
    @Override
    public void exitListNode(final ConfigurationNode node, final JsonWriter state) throws IOException {
        state.endArray();
    }
    
    @Override
    public Void endVisit(final JsonWriter state) throws IOException {
        state.flush();
        this.start = null;
        return null;
    }
    
    static {
        GsonVisitor.INSTANCE = ThreadLocal.withInitial((Supplier<? extends GsonVisitor>)GsonVisitor::new);
    }
}
