// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.Iterator;
import java.nio.file.FileSystems;
import java.util.List;
import java.net.URI;
import java.nio.file.Paths;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import java.nio.file.Path;

final class PathSerializer implements TypeSerializer<Path>
{
    private static final String[] EMPTY_STRING_ARRAY;
    static final PathSerializer INSTANCE;
    static final Class<Path> TYPE;
    
    private PathSerializer() {
    }
    
    @Override
    public Path deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        if (node.isList()) {
            final List<String> elements = node.getList(String.class);
            if (elements == null || elements.isEmpty()) {
                return Paths.get(".", new String[0]);
            }
            if (elements.size() == 1) {
                return Paths.get(elements.get(0), new String[0]);
            }
            return Paths.get(elements.get(0), (String[])elements.subList(1, elements.size()).toArray(PathSerializer.EMPTY_STRING_ARRAY));
        }
        else {
            if (node.isMap()) {
                throw new SerializationException("Paths must be a list of strings, or a single string");
            }
            final Object value = node.rawScalar();
            if (value == null) {
                throw new SerializationException("must have scalar value");
            }
            if (value instanceof URI) {
                return Paths.get((URI)value);
            }
            return Paths.get(value.toString(), new String[0]);
        }
    }
    
    @Override
    public void serialize(final Type type, final Path obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null) {
            node.set(null);
            return;
        }
        if (node.isList()) {
            node.set(null);
            for (final Path element : obj) {
                node.appendListNode().set(element.toString());
            }
        }
        else if (!obj.getFileSystem().equals(FileSystems.getDefault())) {
            node.set(URI.class, obj.toUri());
        }
        else {
            node.raw(obj.toString());
        }
    }
    
    static {
        EMPTY_STRING_ARRAY = new String[0];
        INSTANCE = new PathSerializer();
        TYPE = Path.class;
    }
}
