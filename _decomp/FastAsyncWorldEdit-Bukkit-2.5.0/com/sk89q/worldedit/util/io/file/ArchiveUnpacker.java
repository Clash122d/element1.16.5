// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import java.util.concurrent.locks.ReentrantLock;
import java.nio.channels.SeekableByteChannel;
import java.util.zip.ZipEntry;
import java.nio.channels.WritableByteChannel;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.file.OpenOption;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import java.nio.file.StandardOpenOption;
import java.util.zip.ZipInputStream;
import java.nio.file.LinkOption;
import com.google.common.io.ByteStreams;
import com.google.common.hash.Hashing;
import com.google.common.hash.Hasher;
import com.google.common.io.ByteProcessor;
import java.net.URL;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Path;
import java.util.concurrent.locks.Lock;

public final class ArchiveUnpacker
{
    private static final String UNPACK_FINISHED = ".unpack_finished";
    private static final Lock lock;
    private final Path unpackDir;
    
    public ArchiveUnpacker(final Path unpackDir) throws IOException {
        Files.createDirectories(this.unpackDir = unpackDir, (FileAttribute<?>[])new FileAttribute[0]);
    }
    
    public Path unpackArchive(final URL archiveUrl) throws IOException {
        String hash;
        try (final InputStream data = archiveUrl.openStream()) {
            hash = (String)ByteStreams.readBytes(data, (ByteProcessor)new ByteProcessor<String>() {
                private final Hasher hasher = Hashing.crc32c().newHasher();
                
                public boolean processBytes(final byte[] buf, final int off, final int len) {
                    this.hasher.putBytes(buf, off, len);
                    return true;
                }
                
                public String getResult() {
                    return this.hasher.hash().toString();
                }
            });
        }
        final Path dest = this.unpackDir.resolve(hash);
        if (Files.exists(dest.resolve(".unpack_finished"), new LinkOption[0])) {
            return dest;
        }
        ArchiveUnpacker.lock.lock();
        try {
            if (Files.exists(dest.resolve(".unpack_finished"), new LinkOption[0])) {
                return dest;
            }
            try (final InputStream in = archiveUrl.openStream();
                 final ZipInputStream zipReader = new ZipInputStream(in)) {
                ZipEntry next;
                while ((next = zipReader.getNextEntry()) != null) {
                    final Path resolved = dest.resolve(next.getName());
                    if (!resolved.startsWith(dest)) {
                        continue;
                    }
                    if (next.isDirectory()) {
                        Files.createDirectories(resolved, SafeFiles.getOwnerOnlyFileAttributes(AttributeTarget.DIRECTORY));
                    }
                    else {
                        try (final SeekableByteChannel channel = Files.newByteChannel(resolved, (Set<? extends OpenOption>)ImmutableSet.of((Object)StandardOpenOption.CREATE, (Object)StandardOpenOption.WRITE, (Object)StandardOpenOption.TRUNCATE_EXISTING), SafeFiles.getOwnerOnlyFileAttributes(AttributeTarget.FILE))) {
                            ByteStreams.copy(Channels.newChannel(zipReader), (WritableByteChannel)channel);
                            if (channel == null) {
                                continue;
                            }
                        }
                    }
                }
            }
            Files.createFile(dest.resolve(".unpack_finished"), (FileAttribute<?>[])new FileAttribute[0]);
            return dest;
        }
        finally {
            ArchiveUnpacker.lock.unlock();
        }
    }
    
    static {
        lock = new ReentrantLock();
    }
}
