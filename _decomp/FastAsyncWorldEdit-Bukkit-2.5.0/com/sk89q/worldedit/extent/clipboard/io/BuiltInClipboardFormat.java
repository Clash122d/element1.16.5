// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import com.fastasyncworldedit.core.extent.clipboard.io.schematic.PNGWriter;
import com.fastasyncworldedit.core.extent.clipboard.io.schematic.MinecraftStructure;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.jnbt.NamedTag;
import com.sk89q.jnbt.CompoundTag;
import java.util.Locale;
import java.io.File;
import com.fastasyncworldedit.core.extent.clipboard.io.FastSchematicWriter;
import com.sk89q.jnbt.NBTOutputStream;
import java.io.BufferedOutputStream;
import java.util.zip.GZIPOutputStream;
import com.fastasyncworldedit.core.internal.io.parallelgzip.ParallelGZIPOutputStream;
import java.io.OutputStream;
import java.io.IOException;
import com.fastasyncworldedit.core.extent.clipboard.io.FastSchematicReader;
import com.sk89q.jnbt.NBTInputStream;
import java.util.zip.GZIPInputStream;
import java.io.BufferedInputStream;
import com.fastasyncworldedit.core.internal.io.ResettableFileInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Set;
import com.google.common.collect.ImmutableSet;

public enum BuiltInClipboardFormat implements ClipboardFormat permits BuiltInClipboardFormat$1, BuiltInClipboardFormat$2, BuiltInClipboardFormat$3, BuiltInClipboardFormat$4, BuiltInClipboardFormat$5, BuiltInClipboardFormat$6
{
    FAST(new String[] { "fast", "fawe", "sponge", "schem" }) {
        @Override
        public String getPrimaryFileExtension() {
            return "schem";
        }
        
        @Override
        public ClipboardReader getReader(InputStream inputStream) throws IOException {
            if (inputStream instanceof final FileInputStream fileInputStream) {
                inputStream = new ResettableFileInputStream(fileInputStream);
            }
            final BufferedInputStream buffered = new BufferedInputStream(inputStream);
            final NBTInputStream nbtStream = new NBTInputStream(new BufferedInputStream(new GZIPInputStream(buffered)));
            return new FastSchematicReader(nbtStream);
        }
        
        @Override
        public ClipboardWriter getWriter(OutputStream outputStream) throws IOException {
            OutputStream gzip;
            if (outputStream instanceof ParallelGZIPOutputStream || outputStream instanceof GZIPOutputStream) {
                gzip = outputStream;
            }
            else {
                outputStream = new BufferedOutputStream(outputStream);
                gzip = new ParallelGZIPOutputStream(outputStream);
            }
            final NBTOutputStream nbtStream = new NBTOutputStream(new BufferedOutputStream(gzip));
            return new FastSchematicWriter(nbtStream);
        }
        
        @Override
        public boolean isFormat(final File file) {
            final String name = file.getName().toLowerCase(Locale.ROOT);
            return name.endsWith(".schem") || name.endsWith(".sponge");
        }
    }, 
    MCEDIT_SCHEMATIC(new String[] { "mcedit", "mce", "schematic" }) {
        @Override
        public String getPrimaryFileExtension() {
            return "schematic";
        }
        
        @Override
        public ClipboardReader getReader(final InputStream inputStream) throws IOException {
            final NBTInputStream nbtStream = new NBTInputStream(new GZIPInputStream(inputStream));
            return new MCEditSchematicReader(nbtStream);
        }
        
        @Override
        public ClipboardWriter getWriter(final OutputStream outputStream) throws IOException {
            throw new IOException("The formats `.schematic`, `.mcedit` and `.mce` are discontinued on versions newer than 1.12 and superseded by the sponge schematic implementation known for `.schem` files.");
        }
        
        @Override
        public boolean isFormat(final File file) {
            final String name = file.getName().toLowerCase(Locale.ROOT);
            return name.endsWith(".schematic") || name.endsWith(".mcedit") || name.endsWith(".mce");
        }
    }, 
    @Deprecated
    SPONGE_SCHEMATIC(new String[] { "slow", "safe" }) {
        @Override
        public String getPrimaryFileExtension() {
            return "schem";
        }
        
        @Override
        public ClipboardReader getReader(final InputStream inputStream) throws IOException {
            final NBTInputStream nbtStream = new NBTInputStream(new GZIPInputStream(inputStream));
            return new SpongeSchematicReader(nbtStream);
        }
        
        @Override
        public ClipboardWriter getWriter(final OutputStream outputStream) throws IOException {
            final NBTOutputStream nbtStream = new NBTOutputStream(new GZIPOutputStream(outputStream));
            return new SpongeSchematicWriter(nbtStream);
        }
        
        @Override
        public boolean isFormat(final File file) {
            try (final NBTInputStream str = new NBTInputStream(new GZIPInputStream(new FileInputStream(file)))) {
                final NamedTag rootTag = str.readNamedTag();
                if (!rootTag.getName().equals("Schematic")) {
                    final boolean b = false;
                    str.close();
                    return b;
                }
                final CompoundTag schematicTag = (CompoundTag)rootTag.getTag();
                final Map<String, Tag> schematic = schematicTag.getValue();
                if (!schematic.containsKey("Version")) {
                    final boolean b2 = false;
                    str.close();
                    return b2;
                }
            }
            catch (final Exception e) {
                return false;
            }
            return true;
        }
    }, 
    BROKENENTITY(new String[] { "brokenentity", "legacyentity", "le", "be", "brokenentities", "legacyentities" }) {
        @Override
        public String getPrimaryFileExtension() {
            return "schem";
        }
        
        @Override
        public ClipboardReader getReader(InputStream inputStream) throws IOException {
            if (inputStream instanceof final FileInputStream fileInputStream) {
                inputStream = new ResettableFileInputStream(fileInputStream);
            }
            final BufferedInputStream buffered = new BufferedInputStream(inputStream);
            final NBTInputStream nbtStream = new NBTInputStream(new BufferedInputStream(new GZIPInputStream(buffered)));
            final FastSchematicReader reader = new FastSchematicReader(nbtStream);
            reader.setBrokenEntities(true);
            return reader;
        }
        
        @Override
        public ClipboardWriter getWriter(OutputStream outputStream) throws IOException {
            OutputStream gzip;
            if (outputStream instanceof ParallelGZIPOutputStream || outputStream instanceof GZIPOutputStream) {
                gzip = outputStream;
            }
            else {
                outputStream = new BufferedOutputStream(outputStream);
                gzip = new ParallelGZIPOutputStream(outputStream);
            }
            final NBTOutputStream nbtStream = new NBTOutputStream(new BufferedOutputStream(gzip));
            final FastSchematicWriter writer = new FastSchematicWriter(nbtStream);
            writer.setBrokenEntities(true);
            return writer;
        }
        
        @Override
        public boolean isFormat(final File file) {
            return false;
        }
    }, 
    MINECRAFT_STRUCTURE(new String[] { "structure" }) {
        @Override
        public String getPrimaryFileExtension() {
            return "nbt";
        }
        
        @Override
        public ClipboardReader getReader(InputStream inputStream) throws IOException {
            inputStream = new BufferedInputStream(inputStream);
            final NBTInputStream nbtStream = new NBTInputStream(new BufferedInputStream(new GZIPInputStream(inputStream)));
            return new MinecraftStructure(nbtStream);
        }
        
        @Override
        public ClipboardWriter getWriter(OutputStream outputStream) throws IOException {
            outputStream = new BufferedOutputStream(outputStream);
            final OutputStream gzip = new ParallelGZIPOutputStream(outputStream);
            final NBTOutputStream nbtStream = new NBTOutputStream(new BufferedOutputStream(gzip));
            return new MinecraftStructure(nbtStream);
        }
        
        @Override
        public boolean isFormat(final File file) {
            final String name = file.getName().toLowerCase(Locale.ROOT);
            return name.endsWith(".nbt");
        }
    }, 
    PNG(new String[] { "png", "image" }) {
        @Override
        public ClipboardReader getReader(final InputStream inputStream) {
            return null;
        }
        
        @Override
        public ClipboardWriter getWriter(final OutputStream outputStream) throws IOException {
            return new PNGWriter(new BufferedOutputStream(outputStream));
        }
        
        @Override
        public boolean isFormat(final File file) {
            return file.getName().endsWith(".png");
        }
        
        @Override
        public String getPrimaryFileExtension() {
            return "png";
        }
    };
    
    private final ImmutableSet<String> aliases;
    
    private BuiltInClipboardFormat(final String[] aliases) {
        this.aliases = (ImmutableSet<String>)ImmutableSet.copyOf((Object[])aliases);
    }
    
    @Override
    public String getName() {
        return this.name();
    }
    
    @Override
    public Set<String> getAliases() {
        return (Set<String>)this.aliases;
    }
    
    @Override
    public Set<String> getFileExtensions() {
        return (Set<String>)ImmutableSet.of((Object)this.getPrimaryFileExtension());
    }
}
