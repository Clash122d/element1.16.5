// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import net.citizensnpcs.api.jnbt.NBTUtils;
import java.util.Queue;
import java.util.Collection;
import java.util.ArrayDeque;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.jnbt.StringTag;
import com.google.common.collect.Iterables;
import com.google.common.base.Splitter;
import java.util.Collections;
import net.citizensnpcs.api.jnbt.LongTag;
import net.citizensnpcs.api.jnbt.FloatTag;
import net.citizensnpcs.api.jnbt.ByteTag;
import net.citizensnpcs.api.jnbt.ShortTag;
import net.citizensnpcs.api.jnbt.IntTag;
import net.citizensnpcs.api.jnbt.DoubleTag;
import java.io.OutputStream;
import net.citizensnpcs.api.jnbt.NBTOutputStream;
import java.io.FileOutputStream;
import net.citizensnpcs.api.jnbt.CompoundTag;
import net.citizensnpcs.api.jnbt.NBTInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import com.google.common.io.Files;
import com.google.common.collect.Maps;
import net.citizensnpcs.api.jnbt.Tag;
import java.util.Map;
import java.io.File;

public class NBTStorage implements FileStorage
{
    private final File file;
    private final String name;
    private final Map<String, Tag> root;
    
    public NBTStorage(final File file) {
        this(file, "root");
    }
    
    public NBTStorage(final File file, final String name) {
        this.root = Maps.newHashMap();
        this.file = file;
        if (!this.file.exists()) {
            this.create();
        }
        this.name = name;
    }
    
    public NBTStorage(final String file) {
        this(new File(file), "root");
    }
    
    private void create() {
        try {
            Messaging.log("Creating file: " + this.file.getName());
            Files.createParentDirs(this.file);
            this.file.createNewFile();
        }
        catch (final IOException ex) {
            Messaging.severe("Could not create file: " + this.file.getName());
            ex.printStackTrace();
        }
    }
    
    @Override
    public File getFile() {
        return this.file;
    }
    
    @Override
    public NBTKey getKey(final String root) {
        return new NBTKey(root);
    }
    
    @Override
    public boolean load() {
        NBTInputStream stream = null;
        try {
            stream = new NBTInputStream(new GZIPInputStream(new FileInputStream(this.file)));
            final Tag tag = stream.readTag();
            if (tag == null || !(tag instanceof CompoundTag)) {
                return false;
            }
            this.root.clear();
            this.root.putAll(((CompoundTag)tag).getValue());
        }
        catch (final IOException ex) {
            ex.printStackTrace();
            return false;
        }
        finally {
            try {
                if (stream != null) {
                    stream.close();
                }
            }
            catch (final Exception e) {
                e.getCause();
            }
        }
        return true;
    }
    
    @Override
    public void save() {
        NBTOutputStream stream = null;
        try {
            Files.createParentDirs(this.file);
            final File temporaryFile = File.createTempFile(this.file.getName(), null, this.file.getParentFile());
            temporaryFile.deleteOnExit();
            stream = new NBTOutputStream(new FileOutputStream(temporaryFile));
            stream.writeTag(new CompoundTag(this.name, this.root));
            stream.close();
            this.file.delete();
            temporaryFile.renameTo(this.file);
            temporaryFile.delete();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
            try {
                if (stream != null) {
                    stream.close();
                }
            }
            catch (final Exception e) {
                e.getCause();
            }
        }
        finally {
            try {
                if (stream != null) {
                    stream.close();
                }
            }
            catch (final Exception e2) {
                e2.getCause();
            }
        }
    }
    
    @Override
    public String toString() {
        return "NBTStorage {file=" + this.file + "}";
    }
    
    public class NBTKey extends DataKey
    {
        public NBTKey(final String root) {
            super(root);
        }
        
        private String createRelativeKey(final String parent, final String sub) {
            if (sub.isEmpty()) {
                return parent;
            }
            if (sub.charAt(0) == '.') {
                return parent.isEmpty() ? sub.substring(1, sub.length()) : (parent + sub);
            }
            return parent.isEmpty() ? sub : (parent + "." + sub);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final NBTKey other = (NBTKey)obj;
            if (!this.getOuterType().equals(other.getOuterType())) {
                return false;
            }
            if (this.path == null) {
                if (other.path != null) {
                    return false;
                }
            }
            else if (!this.path.equals(other.path)) {
                return false;
            }
            return true;
        }
        
        private Number extractNumber(final Tag tag) {
            if (tag == null) {
                return null;
            }
            if (tag instanceof DoubleTag) {
                return ((DoubleTag)tag).getValue();
            }
            if (tag instanceof IntTag) {
                return ((IntTag)tag).getValue();
            }
            if (tag instanceof ShortTag) {
                return ((ShortTag)tag).getValue();
            }
            if (tag instanceof ByteTag) {
                return ((ByteTag)tag).getValue();
            }
            if (tag instanceof FloatTag) {
                return ((FloatTag)tag).getValue();
            }
            if (tag instanceof LongTag) {
                return ((LongTag)tag).getValue();
            }
            return null;
        }
        
        private Map<String, Tag> findLastParent(final String[] parts) {
            Map<String, Tag> map = NBTStorage.this.root;
            for (int i = 0; i < parts.length - 1; ++i) {
                if (!map.containsKey(parts[i]) || !(map.get(parts[i]) instanceof CompoundTag)) {
                    return Collections.emptyMap();
                }
                map = map.get(parts[i]).getValue();
            }
            return map;
        }
        
        private Tag findLastTag(final String key) {
            return this.findLastTag(key, true);
        }
        
        private Tag findLastTag(final String key, final boolean relative) {
            final String[] parts = (String[])Iterables.toArray(Splitter.on('.').omitEmptyStrings().split((CharSequence)(relative ? this.createRelativeKey(key) : key)), (Class)String.class);
            if (parts.length == 0) {
                return new CompoundTag(NBTStorage.this.name, NBTStorage.this.root);
            }
            final Map<String, Tag> map = this.findLastParent(parts);
            if (!map.containsKey(parts[parts.length - 1])) {
                return null;
            }
            return map.get(parts[parts.length - 1]);
        }
        
        @Override
        public boolean getBoolean(final String key) {
            final Number number = this.extractNumber(this.findLastTag(key));
            return number != null && number.byteValue() >= 1;
        }
        
        @Override
        public double getDouble(final String key) {
            final Number number = this.extractNumber(this.findLastTag(key));
            if (number == null) {
                return 0.0;
            }
            return number.doubleValue();
        }
        
        @Override
        public DataKey getFromRoot(final String path) {
            return new NBTKey(path);
        }
        
        @Override
        public int getInt(final String key) {
            final Number number = this.extractNumber(this.findLastTag(key));
            if (number == null) {
                return 0;
            }
            return number.intValue();
        }
        
        @Override
        public long getLong(final String key) {
            final Number number = this.extractNumber(this.findLastTag(key));
            if (number == null) {
                return 0L;
            }
            return number.longValue();
        }
        
        private String getNameFor(final String key) {
            final String[] parts = (String[])Iterables.toArray(Splitter.on('.').split((CharSequence)this.createRelativeKey(key)), (Class)String.class);
            return parts[parts.length - 1];
        }
        
        private NBTStorage getOuterType() {
            return NBTStorage.this;
        }
        
        @Override
        public Object getRaw(final String key) {
            final Tag tag = this.findLastTag(key);
            if (tag == null) {
                return null;
            }
            return tag.getValue();
        }
        
        @Override
        public DataKey getRelative(final String relative) {
            return new NBTKey(this.createRelativeKey(relative));
        }
        
        @Override
        public String getString(final String key) {
            final Tag tag = this.findLastTag(key);
            if (tag == null || !(tag instanceof StringTag)) {
                return "";
            }
            return ((StringTag)tag).getValue();
        }
        
        @Override
        public Iterable<DataKey> getSubKeys() {
            final Tag tag = this.findLastTag(this.path, false);
            if (!(tag instanceof CompoundTag)) {
                return (Iterable<DataKey>)Collections.emptyList();
            }
            final List<DataKey> subKeys = Lists.newArrayList();
            for (final String name : ((CompoundTag)tag).getValue().keySet()) {
                subKeys.add(new NBTKey(this.createRelativeKey(name)));
            }
            return subKeys;
        }
        
        @Override
        public Map<String, Object> getValuesDeep() {
            final Tag tag = this.findLastTag(this.path, false);
            if (!(tag instanceof CompoundTag)) {
                return Collections.emptyMap();
            }
            final Queue<Node> node = new ArrayDeque<Node>((Collection<? extends Node>)ImmutableList.of((Object)new Node(tag)));
            final Map<String, Object> values = Maps.newHashMap();
            while (!node.isEmpty()) {
                final Node root = node.poll();
                for (final Map.Entry<String, Tag> entry : root.values.entrySet()) {
                    final String key = this.createRelativeKey(root.parent, entry.getKey());
                    if (entry.getValue() instanceof CompoundTag) {
                        node.add(new Node(key, entry.getValue()));
                    }
                    else {
                        values.put(key, entry.getValue().getValue());
                    }
                }
            }
            return values;
        }
        
        @Override
        public int hashCode() {
            return 31 * (31 + this.getOuterType().hashCode()) + ((this.path == null) ? 0 : this.path.hashCode());
        }
        
        @Override
        public boolean keyExists(final String key) {
            return this.findLastTag(this.createRelativeKey(key), false) != null;
        }
        
        @Override
        public String name() {
            final int last = this.path.lastIndexOf(46);
            return this.path.substring((last == 0) ? 0 : (last + 1));
        }
        
        private void putTag(final String key, final Tag tag) {
            final String[] parts = (String[])Iterables.toArray(Splitter.on('.').split((CharSequence)this.createRelativeKey(key)), (Class)String.class);
            Map<String, Tag> parent = NBTStorage.this.root;
            for (int i = 0; i < parts.length - 1; ++i) {
                if (!parent.containsKey(parts[i]) || !(parent.get(parts[i]) instanceof CompoundTag)) {
                    parent.put(parts[i], new CompoundTag(parts[i]));
                }
                parent = parent.get(parts[i]).getValue();
            }
            parent.put(tag.getName(), tag);
        }
        
        @Override
        public void removeKey(final String key) {
            final String[] parts = (String[])Iterables.toArray(Splitter.on('.').split((CharSequence)this.createRelativeKey(key)), (Class)String.class);
            final Map<String, Tag> parent = this.findLastParent(parts);
            parent.remove(parts[parts.length - 1]);
        }
        
        @Override
        public void setBoolean(final String key, final boolean value) {
            this.putTag(key, new ByteTag(this.getNameFor(key), (byte)(value ? 1 : 0)));
        }
        
        @Override
        public void setDouble(final String key, final double value) {
            this.putTag(key, new DoubleTag(this.getNameFor(key), value));
        }
        
        @Override
        public void setInt(final String key, final int value) {
            this.putTag(key, new IntTag(this.getNameFor(key), value));
        }
        
        @Override
        public void setLong(final String key, final long value) {
            this.putTag(key, new LongTag(this.getNameFor(key), value));
        }
        
        @Override
        public void setRaw(final String key, final Object value) {
            final Tag tag = NBTUtils.createTag(this.getNameFor(key), value);
            if (tag == null) {
                throw new IllegalArgumentException("could not convert value to tag");
            }
            this.putTag(key, tag);
        }
        
        @Override
        public void setString(final String key, final String value) {
            this.putTag(key, new StringTag(this.getNameFor(key), value));
        }
    }
    
    private static class Node
    {
        final String parent;
        final Map<String, Tag> values;
        
        public Node(final String parent, final Tag tag) {
            this.parent = parent;
            this.values = ((CompoundTag)tag).getValue();
        }
        
        public Node(final Tag tag) {
            this("", tag);
        }
    }
}
