// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.stream;

import java.io.EOFException;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.DataInputStream;
import java.io.DataInput;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.util.Objects;
import java.util.ArrayList;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import java.io.OutputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.io.IOException;
import java.io.File;
import com.saicone.rtag.RtagMirror;
import java.util.Map;
import java.util.Iterator;
import java.util.List;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.tag.TagBase;
import java.util.function.Consumer;
import com.saicone.rtag.tag.TagCompound;

public class TStream<T>
{
    public static final TStream<Object> COMPOUND;
    
    public T clone(final T object) {
        return this.fromCompound(this.toCompound(object));
    }
    
    public Object extract(final T object) {
        return object;
    }
    
    public T build(final Object compound) {
        return (T)compound;
    }
    
    public Object toCompound(final T object) {
        if (object == null) {
            return null;
        }
        final Object compound = this.extract(object);
        if (TagCompound.isTagCompound(compound)) {
            return compound;
        }
        return null;
    }
    
    public void fromBase(final Object nbt, final Consumer<T> consumer) {
        switch (TagBase.getTypeId(nbt)) {
            case 7: {
                this.fromBytes((byte[])TagBase.getValue(nbt), consumer);
                break;
            }
            case 9: {
                this.fromList(nbt, consumer);
                break;
            }
            case 10: {
                this.fromCompound(nbt, consumer);
                break;
            }
        }
    }
    
    public T fromCompound(final Object compound) {
        if (TagCompound.isTagCompound(compound)) {
            try {
                return this.build(compound);
            }
            catch (final Throwable t) {
                return null;
            }
        }
        if (TagList.isTagList(compound)) {
            final List<Object> list = TagList.getValue(compound);
            if (!list.isEmpty()) {
                return this.fromCompound(list.get(0));
            }
        }
        return null;
    }
    
    public void fromCompound(final Object compound, final Consumer<T> consumer) {
        final T t = this.fromCompound(compound);
        if (t != null) {
            consumer.accept(t);
        }
    }
    
    public void fromList(final Object list, final Consumer<T> consumer) {
        switch (TagList.getType(list)) {
            case 7: {
                for (final Object o : TagList.getValue(list)) {
                    this.fromBytes((byte[])TagBase.getValue(o), consumer);
                }
                break;
            }
            case 9: {
                for (final Object o : TagList.getValue(list)) {
                    this.fromList(o, consumer);
                }
                break;
            }
            case 10: {
                for (final Object o : TagList.getValue(list)) {
                    this.fromCompound(o, consumer);
                }
                break;
            }
        }
    }
    
    public Map<String, Object> toMap(final T object) {
        return TagCompound.getValue(RtagMirror.INSTANCE, this.toCompound(object));
    }
    
    public String toString(final T object) {
        return this.toCompound(object).toString();
    }
    
    public File toFile(final T object, final File file) {
        try {
            TStreamTools.write(this.toCompound(object), file);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return file;
    }
    
    @SafeVarargs
    public final String toBase64(final T... object) {
        return this.listToBase64(Arrays.asList(object));
    }
    
    public String listToBase64(final List<T> objects) {
        String data = "";
        if (!objects.isEmpty()) {
            try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
                 final BukkitObjectOutputStream output = new BukkitObjectOutputStream((OutputStream)out)) {
                for (final T object : objects) {
                    final byte[] bytes = this.toBytes(object);
                    if (bytes != null) {
                        output.writeObject((Object)bytes);
                    }
                }
                output.writeObject((Object)null);
                data = Base64Coder.encodeLines(out.toByteArray());
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return data;
    }
    
    public byte[] toBytes(final T object) {
        final Object compound = this.toCompound(object);
        if (compound == null) {
            return null;
        }
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            TStreamTools.write(compound, out);
            return out.toByteArray();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public T fromMap(final Map<String, Object> map) {
        return this.fromCompound(TagCompound.newTag(RtagMirror.INSTANCE, map));
    }
    
    public T fromString(final String snbt) {
        return this.fromCompound(TagCompound.newTag(snbt));
    }
    
    public T fromFile(final File file) {
        try {
            return this.fromCompound(TStreamTools.read(file));
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void fromFile(final File file, final Consumer<T> consumer) {
        try {
            this.fromBase(TStreamTools.read(file), consumer);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public T[] fromBase64(final String base64) {
        return (T[])this.listFromBase64(base64).toArray();
    }
    
    public void fromBase64(final String base64, final Consumer<T> consumer) {
        if (base64.equalsIgnoreCase("null")) {
            return;
        }
        this.fromBytes(Base64Coder.decodeLines(base64), consumer);
    }
    
    public List<T> listFromBase64(final String base64) {
        if (base64.equalsIgnoreCase("null")) {
            return new ArrayList<T>();
        }
        return this.listFromBytes(Base64Coder.decodeLines(base64));
    }
    
    public List<T> listFromBytes(final byte[] bytes) {
        final ArrayList obj;
        final List<T> list = obj = new ArrayList();
        Objects.requireNonNull(obj);
        this.fromBytes(bytes, (Consumer<T>)obj::add);
        return list;
    }
    
    public T fromBytes(final byte[] bytes) {
        try {
            return this.fromCompound(TStreamTools.read(bytes));
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void fromBytes(final byte[] bytes, final Consumer<T> consumer) {
        if (bytes.length < 3) {
            return;
        }
        final Boolean gzip = TStreamTools.isGzipHeader(bytes) ? Boolean.TRUE : (TStreamTools.isNbtHeader(bytes) ? Boolean.FALSE : null);
        if (gzip != null) {
            Object nbt;
            try (final DataInputStream in = TStreamTools.getDataInput(new ByteArrayInputStream(bytes), gzip)) {
                nbt = TStreamTools.read((DataInput)in);
            }
            catch (final IOException e) {
                e.printStackTrace();
                return;
            }
            if (nbt != null) {
                this.fromBase(nbt, consumer);
            }
            return;
        }
        this.fromBukkitObject(bytes, consumer);
    }
    
    public void fromBukkitObject(final byte[] bytes, final Consumer<T> consumer) {
        try (final ByteArrayInputStream in = new ByteArrayInputStream(bytes);
             final BukkitObjectInputStream input = new BukkitObjectInputStream((InputStream)in)) {
            Object o;
            while ((o = input.readObject()) != null) {
                if (o instanceof byte[]) {
                    this.fromBytes((byte[])o, consumer);
                }
                else {
                    try {
                        final T t = (T)o;
                        consumer.accept(t);
                    }
                    catch (final ClassCastException ex) {}
                }
            }
        }
        catch (final EOFException ex2) {}
        catch (final ClassNotFoundException | IOException e) {
            if (e.getMessage().contains("invalid stream header")) {
                throw new IllegalArgumentException("Unsupported serialization format", e);
            }
            e.printStackTrace();
        }
    }
    
    static {
        COMPOUND = new TStream<Object>() {
            @Override
            public Object clone(final Object object) {
                return TagCompound.safeClone(object);
            }
        };
    }
}
