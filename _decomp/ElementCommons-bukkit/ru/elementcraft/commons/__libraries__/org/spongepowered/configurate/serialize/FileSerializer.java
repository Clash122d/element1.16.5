// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.Objects;
import java.nio.file.Path;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import java.io.File;

final class FileSerializer implements TypeSerializer<File>
{
    static final FileSerializer INSTANCE;
    static final Class<File> TYPE;
    
    private FileSerializer() {
    }
    
    @Override
    public File deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        return Objects.requireNonNull((Path)node.get((Class<T>)Path.class), "node did not contain a valid path").toFile();
    }
    
    @Override
    public void serialize(final Type type, final File obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null) {
            node.set(null);
        }
        else {
            node.set(Path.class, obj.toPath());
        }
    }
    
    static {
        INSTANCE = new FileSerializer();
        TYPE = File.class;
    }
}
