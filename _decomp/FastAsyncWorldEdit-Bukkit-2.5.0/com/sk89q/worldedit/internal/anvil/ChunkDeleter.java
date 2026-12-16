// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.anvil;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.TypeAdapter;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Iterator;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.util.HashMap;
import java.util.stream.Collector;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.List;
import java.nio.file.Paths;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.stream.Stream;
import java.nio.file.LinkOption;
import java.util.function.Predicate;
import java.util.HashSet;
import com.google.gson.JsonIOException;
import java.io.BufferedWriter;
import java.nio.file.OpenOption;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import com.google.gson.Gson;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Comparator;
import org.apache.logging.log4j.Logger;

public final class ChunkDeleter
{
    public static final String DELCHUNKS_FILE_NAME = "delete_chunks.json";
    private static final Logger LOGGER;
    private static final Comparator<BlockVector2> chunkSorter;
    private static final Gson chunkDeleterGson;
    private final ChunkDeletionInfo chunkDeletionInfo;
    private final Set<Path> backedUpRegions;
    private boolean shouldPreload;
    private int debugRate;
    private int totalChunksDeleted;
    private int deletionsRequested;
    
    public static ChunkDeletionInfo readInfo(final Path chunkFile) throws IOException, JsonSyntaxException {
        final String json = Files.readString(chunkFile);
        return (ChunkDeletionInfo)ChunkDeleter.chunkDeleterGson.fromJson(json, (Class)ChunkDeletionInfo.class);
    }
    
    public static void writeInfo(final ChunkDeletionInfo info, final Path chunkFile) throws IOException, JsonIOException {
        final String json = ChunkDeleter.chunkDeleterGson.toJson((Object)info, new TypeToken<ChunkDeletionInfo>() {}.getType());
        try (final BufferedWriter writer = Files.newBufferedWriter(chunkFile, new OpenOption[0])) {
            writer.write(json);
        }
    }
    
    public static void runFromFile(final Path chunkFile, final boolean deleteOnSuccess) {
        ChunkDeleter chunkDeleter;
        try {
            chunkDeleter = createFromFile(chunkFile);
        }
        catch (final JsonSyntaxException | IOException e) {
            ChunkDeleter.LOGGER.error("Could not parse chunk deletion file. Invalid file?", (Throwable)e);
            return;
        }
        ChunkDeleter.LOGGER.info("Found chunk deletions. Proceeding with deletion...");
        final long start = System.currentTimeMillis();
        if (chunkDeleter.runDeleter()) {
            ChunkDeleter.LOGGER.info("Successfully deleted {} matching chunks (out of {}, taking {} ms).", (Object)chunkDeleter.getDeletedChunkCount(), (Object)chunkDeleter.getDeletionsRequested(), (Object)(System.currentTimeMillis() - start));
            if (deleteOnSuccess) {
                boolean deletedFile = false;
                try {
                    deletedFile = Files.deleteIfExists(chunkFile);
                }
                catch (final IOException ex) {}
                if (!deletedFile) {
                    ChunkDeleter.LOGGER.warn("Chunk deletion file could not be cleaned up. This may have unintended consequences on next startup, or if /delchunks is used again.");
                }
            }
        }
        else {
            ChunkDeleter.LOGGER.error("Error occurred while deleting chunks. If world errors occur, stop the server and restore the *.bak backup files.");
        }
    }
    
    private ChunkDeleter(final ChunkDeletionInfo chunkDeletionInfo) {
        this.backedUpRegions = new HashSet<Path>();
        this.debugRate = 100;
        this.totalChunksDeleted = 0;
        this.deletionsRequested = 0;
        this.chunkDeletionInfo = chunkDeletionInfo;
    }
    
    private static ChunkDeleter createFromFile(final Path chunkFile) throws IOException {
        final ChunkDeletionInfo info = readInfo(chunkFile);
        if (info == null) {
            throw new IOException("Read null json. Empty file?");
        }
        return new ChunkDeleter(info);
    }
    
    private boolean runDeleter() {
        return this.chunkDeletionInfo.batches.stream().allMatch((Predicate<? super Object>)this::runBatch);
    }
    
    private boolean runBatch(final ChunkDeletionInfo.ChunkBatch chunkBatch) {
        final int chunkCount = chunkBatch.getChunkCount();
        ChunkDeleter.LOGGER.info("Processing deletion batch with {} chunks.", (Object)chunkCount);
        final Map<Path, Stream<BlockVector2>> regionToChunkList = this.groupChunks(chunkBatch);
        final BiPredicate<RegionAccess, BlockVector2> predicate = this.createPredicates(chunkBatch.deletionPredicates);
        this.shouldPreload = (chunkBatch.chunks == null);
        this.deletionsRequested += chunkCount;
        this.debugRate = chunkCount / 10;
        return regionToChunkList.entrySet().stream().allMatch(entry -> {
            final Path regionPath = entry.getKey();
            if (!Files.exists(regionPath, new LinkOption[0])) {
                return true;
            }
            else {
                if (chunkBatch.backup && !this.backedUpRegions.contains(regionPath)) {
                    try {
                        this.backupRegion(regionPath);
                    }
                    catch (final IOException e) {
                        ChunkDeleter.LOGGER.warn("Error backing up region file: " + regionPath + ". Aborting the process.", (Throwable)e);
                        return false;
                    }
                }
                return this.deleteChunks(regionPath, entry.getValue(), predicate);
            }
        });
    }
    
    private Map<Path, Stream<BlockVector2>> groupChunks(final ChunkDeletionInfo.ChunkBatch chunkBatch) {
        final Path worldPath = Paths.get(chunkBatch.worldPath, new String[0]);
        if (chunkBatch.chunks != null) {
            return chunkBatch.chunks.stream().collect((Collector<? super Object, ?, Map<Object, List<? super Object>>>)Collectors.groupingBy((Function<? super Object, ?>)RegionFilePos::new)).entrySet().stream().collect(Collectors.toMap(e -> worldPath.resolve("region").resolve(e.getKey().getFileName()), e -> e.getValue().stream().sorted(ChunkDeleter.chunkSorter)));
        }
        final BlockVector2 minChunk = chunkBatch.minChunk;
        final BlockVector2 maxChunk = chunkBatch.maxChunk;
        final RegionFilePos minRegion = new RegionFilePos(minChunk);
        final RegionFilePos maxRegion = new RegionFilePos(maxChunk);
        final Map<Path, Stream<BlockVector2>> groupedChunks = new HashMap<Path, Stream<BlockVector2>>();
        for (int regX = minRegion.getX(); regX <= maxRegion.getX(); ++regX) {
            for (int regZ = minRegion.getZ(); regZ <= maxRegion.getZ(); ++regZ) {
                final Path regionPath = worldPath.resolve("region").resolve(new RegionFilePos(regX, regZ).getFileName());
                if (Files.exists(regionPath, new LinkOption[0])) {
                    final int startX = regX << 5;
                    final int endX = (regX << 5) + 31;
                    final int startZ = regZ << 5;
                    final int endZ = (regZ << 5) + 31;
                    final int minX = Math.max(Math.min(startX, endX), minChunk.getBlockX());
                    final int minZ = Math.max(Math.min(startZ, endZ), minChunk.getBlockZ());
                    final int maxX = Math.min(Math.max(startX, endX), maxChunk.getBlockX());
                    final int maxZ = Math.min(Math.max(startZ, endZ), maxChunk.getBlockZ());
                    final Stream<BlockVector2> stream = Stream.iterate(BlockVector2.at(minX, minZ), bv2 -> {
                        int nextX = bv2.getBlockX();
                        int nextZ = bv2.getBlockZ();
                        if (++nextX > maxX) {
                            nextX = minX;
                            if (++nextZ > maxZ) {
                                return null;
                            }
                        }
                        return BlockVector2.at(nextX, nextZ);
                    });
                    groupedChunks.put(regionPath, stream);
                }
            }
        }
        return groupedChunks;
    }
    
    private BiPredicate<RegionAccess, BlockVector2> createPredicates(final List<ChunkDeletionInfo.DeletionPredicate> deletionPredicates) {
        if (deletionPredicates == null) {
            return (r, p) -> true;
        }
        return deletionPredicates.stream().map((Function<? super Object, ? extends BiPredicate<RegionAccess, BlockVector2>>)this::createPredicate).reduce(BiPredicate::and).orElse((r, p) -> true);
    }
    
    private BiPredicate<RegionAccess, BlockVector2> createPredicate(final ChunkDeletionInfo.DeletionPredicate deletionPredicate) {
        if (!"modification".equals(deletionPredicate.property)) {
            throw new IllegalStateException("Unexpected property value: " + deletionPredicate.property);
        }
        int time;
        try {
            time = Integer.parseInt(deletionPredicate.value);
        }
        catch (final NumberFormatException e) {
            throw new IllegalStateException("Modification time predicate specified invalid time: " + deletionPredicate.value);
        }
        final String comparison = deletionPredicate.comparison;
        switch (comparison) {
            case "<": {
                return (r, p) -> {
                    try {
                        return r.getModificationTime(p) < time;
                    }
                    catch (final IOException e2) {
                        return false;
                    }
                };
            }
            case ">": {
                return (r, p) -> {
                    try {
                        return r.getModificationTime(p) > time;
                    }
                    catch (final IOException e3) {
                        return false;
                    }
                };
            }
            default: {
                throw new IllegalStateException("Unexpected comparison value: " + deletionPredicate.comparison);
            }
        }
    }
    
    private void backupRegion(final Path regionFile) throws IOException {
        final Path backupFile = regionFile.resolveSibling(regionFile.getFileName() + ".bak");
        Files.copy(regionFile, backupFile, StandardCopyOption.REPLACE_EXISTING);
        this.backedUpRegions.add(backupFile);
    }
    
    private boolean deleteChunks(final Path regionFile, final Stream<BlockVector2> chunks, final BiPredicate<RegionAccess, BlockVector2> deletionPredicate) {
        try (final RegionAccess region = new RegionAccess(regionFile, this.shouldPreload)) {
            for (final BlockVector2 chunk : chunks) {
                if (chunk == null) {
                    break;
                }
                if (deletionPredicate.test(region, chunk)) {
                    region.deleteChunk(chunk);
                    ++this.totalChunksDeleted;
                    if (this.debugRate == 0 || this.totalChunksDeleted % this.debugRate != 0) {
                        continue;
                    }
                    ChunkDeleter.LOGGER.info("Deleted {} chunks so far.", (Object)this.totalChunksDeleted);
                }
                else {
                    ChunkDeleter.LOGGER.warn("Chunk did not match predicates: {}", (Object)chunk);
                }
            }
            return true;
        }
        catch (final IOException e) {
            ChunkDeleter.LOGGER.warn("Error deleting chunks from region: " + regionFile + ". Aborting the process.", (Throwable)e);
            return false;
        }
    }
    
    public int getDeletedChunkCount() {
        return this.totalChunksDeleted;
    }
    
    public int getDeletionsRequested() {
        return this.deletionsRequested;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        chunkSorter = Comparator.comparing(pos -> (pos.getBlockX() & 0x1F) + (pos.getBlockZ() & 0x1F) * 32);
        chunkDeleterGson = new GsonBuilder().registerTypeAdapter((Type)BlockVector2.class, (Object)new BlockVector2Adapter().nullSafe()).setPrettyPrinting().create();
    }
    
    private static class BlockVector2Adapter extends TypeAdapter<BlockVector2>
    {
        public void write(final JsonWriter out, final BlockVector2 value) throws IOException {
            out.beginArray();
            out.value((long)value.getBlockX());
            out.value((long)value.getBlockZ());
            out.endArray();
        }
        
        public BlockVector2 read(final JsonReader in) throws IOException {
            in.beginArray();
            final int x = in.nextInt();
            final int z = in.nextInt();
            in.endArray();
            return BlockVector2.at(x, z);
        }
    }
    
    private static class RegionFilePos
    {
        private final int x;
        private final int z;
        
        RegionFilePos(final BlockVector2 chunk) {
            this.x = chunk.getBlockX() >> 5;
            this.z = chunk.getBlockZ() >> 5;
        }
        
        RegionFilePos(final int regX, final int regZ) {
            this.x = regX;
            this.z = regZ;
        }
        
        public int getX() {
            return this.x;
        }
        
        public int getZ() {
            return this.z;
        }
        
        public String getFileName() {
            return "r." + this.x + "." + this.z + ".mca";
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final RegionFilePos that = (RegionFilePos)o;
            return this.x == that.x && this.z == that.z;
        }
        
        @Override
        public int hashCode() {
            int result = this.x;
            result = 31 * result + this.z;
            return result;
        }
        
        @Override
        public String toString() {
            return "(" + this.x + ", " + this.z;
        }
    }
}
