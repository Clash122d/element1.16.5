// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import java.util.GregorianCalendar;
import ru.elementcraft.commons.__libraries__.okio.FileMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import java.util.Iterator;
import java.util.Comparator;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.Pair;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.FileHandle;
import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.ZipFileSystem;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.okio.FileSystem;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.Path;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000j\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0002\u001a\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001b\u001a.\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020#0\"H\u0000\u001a\f\u0010$\u001a\u00020\u0015*\u00020%H\u0000\u001a\f\u0010&\u001a\u00020'*\u00020%H\u0002\u001a.\u0010(\u001a\u00020)*\u00020%2\u0006\u0010*\u001a\u00020\u00012\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020)0,H\u0002\u001a\u0014\u0010-\u001a\u00020.*\u00020%2\u0006\u0010/\u001a\u00020.H\u0000\u001a\u0018\u00100\u001a\u0004\u0018\u00010.*\u00020%2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002\u001a\u0014\u00101\u001a\u00020'*\u00020%2\u0006\u00102\u001a\u00020'H\u0002\u001a\f\u00103\u001a\u00020)*\u00020%H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u00064" }, d2 = { "BIT_FLAG_ENCRYPTED", "", "BIT_FLAG_UNSUPPORTED_MASK", "CENTRAL_FILE_HEADER_SIGNATURE", "COMPRESSION_METHOD_DEFLATED", "COMPRESSION_METHOD_STORED", "END_OF_CENTRAL_DIRECTORY_SIGNATURE", "HEADER_ID_EXTENDED_TIMESTAMP", "HEADER_ID_ZIP64_EXTENDED_INFO", "LOCAL_FILE_HEADER_SIGNATURE", "MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE", "", "ZIP64_EOCD_RECORD_SIGNATURE", "ZIP64_LOCATOR_SIGNATURE", "hex", "", "getHex", "(I)Ljava/lang/String;", "buildIndex", "", "Lru/elementcraft/commons/__libraries__/okio/Path;", "Lru/elementcraft/commons/__libraries__/okio/internal/ZipEntry;", "entries", "", "dosDateTimeToEpochMillis", "date", "time", "(II)Ljava/lang/Long;", "openZip", "Lru/elementcraft/commons/__libraries__/okio/ZipFileSystem;", "zipPath", "fileSystem", "Lru/elementcraft/commons/__libraries__/okio/FileSystem;", "predicate", "Lkotlin/Function1;", "", "readEntry", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "readEocdRecord", "Lru/elementcraft/commons/__libraries__/okio/internal/EocdRecord;", "readExtra", "", "extraSize", "block", "Lkotlin/Function2;", "readLocalHeader", "Lru/elementcraft/commons/__libraries__/okio/FileMetadata;", "basicMetadata", "readOrSkipLocalHeader", "readZip64EocdRecord", "regularRecord", "skipLocalHeader", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nZipFiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,459:1\n1045#2:460\n*S KotlinDebug\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n156#1:460\n*E\n" })
public final class ZipFilesKt
{
    private static final int LOCAL_FILE_HEADER_SIGNATURE = 67324752;
    private static final int CENTRAL_FILE_HEADER_SIGNATURE = 33639248;
    private static final int END_OF_CENTRAL_DIRECTORY_SIGNATURE = 101010256;
    private static final int ZIP64_LOCATOR_SIGNATURE = 117853008;
    private static final int ZIP64_EOCD_RECORD_SIGNATURE = 101075792;
    public static final int COMPRESSION_METHOD_DEFLATED = 8;
    public static final int COMPRESSION_METHOD_STORED = 0;
    private static final int BIT_FLAG_ENCRYPTED = 1;
    private static final int BIT_FLAG_UNSUPPORTED_MASK = 1;
    private static final long MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE = 4294967295L;
    private static final int HEADER_ID_ZIP64_EXTENDED_INFO = 1;
    private static final int HEADER_ID_EXTENDED_TIMESTAMP = 21589;
    
    @NotNull
    public static final ZipFileSystem openZip(@NotNull final Path zipPath, @NotNull final FileSystem fileSystem, @NotNull final Function1<? super ZipEntry, Boolean> predicate) throws IOException {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final Closeable $this$closeFinally = fileSystem.openReadOnly(zipPath);
        Throwable cause = null;
        try {
            final FileHandle fileHandle = (FileHandle)$this$closeFinally;
            final int n = 0;
            long scanOffset = fileHandle.size() - 22;
            if (scanOffset < 0L) {
                throw new IOException("not a zip: size=" + fileHandle.size());
            }
            final long stopOffset = Math.max(scanOffset - 65536L, 0L);
            long eocdOffset = 0L;
            Object record = null;
            String comment = null;
            do {
                final BufferedSource source = Okio.buffer(fileHandle.source(scanOffset));
                Label_0221: {
                    try {
                        if (source.readIntLe() == 101010256) {
                            eocdOffset = scanOffset;
                            record = readEocdRecord(source);
                            comment = source.readUtf8(((EocdRecord)record).getCommentByteCount());
                            break Label_0221;
                        }
                    }
                    finally {
                        source.close();
                    }
                    --scanOffset;
                    continue;
                }
                final long zip64LocatorOffset = eocdOffset - 20;
                if (zip64LocatorOffset > 0L) {
                    final Closeable $this$closeFinally2 = Okio.buffer(fileHandle.source(zip64LocatorOffset));
                    Throwable cause2 = null;
                    try {
                        final BufferedSource zip64LocatorSource = (BufferedSource)$this$closeFinally2;
                        final int n2 = 0;
                        if (zip64LocatorSource.readIntLe() == 117853008) {
                            final int diskWithCentralDir = zip64LocatorSource.readIntLe();
                            final long zip64EocdRecordOffset = zip64LocatorSource.readLongLe();
                            final int numDisks = zip64LocatorSource.readIntLe();
                            if (numDisks != 1 || diskWithCentralDir != 0) {
                                throw new IOException("unsupported zip: spanned");
                            }
                            final Closeable $this$closeFinally3 = Okio.buffer(fileHandle.source(zip64EocdRecordOffset));
                            Throwable cause3 = null;
                            try {
                                final BufferedSource zip64EocdSource = (BufferedSource)$this$closeFinally3;
                                final int n3 = 0;
                                final int zip64EocdSignature = zip64EocdSource.readIntLe();
                                if (zip64EocdSignature != 101075792) {
                                    throw new IOException("bad zip: expected " + getHex(101075792) + " but was " + getHex(zip64EocdSignature));
                                }
                                record = readZip64EocdRecord(zip64EocdSource, (EocdRecord)record);
                                final Unit instance = Unit.INSTANCE;
                            }
                            catch (final Throwable t) {
                                cause3 = t;
                                throw t;
                            }
                            finally {
                                CloseableKt.closeFinally($this$closeFinally3, cause3);
                            }
                        }
                        final Unit instance2 = Unit.INSTANCE;
                    }
                    catch (final Throwable t2) {
                        cause2 = t2;
                        throw t2;
                    }
                    finally {
                        CloseableKt.closeFinally($this$closeFinally2, cause2);
                    }
                }
                final List entries = new ArrayList();
                final Closeable $this$closeFinally4 = Okio.buffer(fileHandle.source(((EocdRecord)record).getCentralDirectoryOffset()));
                Throwable cause4 = null;
                try {
                    final BufferedSource source2 = (BufferedSource)$this$closeFinally4;
                    final int n4 = 0;
                    for (long i = 0L; i < ((EocdRecord)record).getEntryCount(); ++i) {
                        final ZipEntry entry = readEntry(source2);
                        if (entry.getOffset() >= ((EocdRecord)record).getCentralDirectoryOffset()) {
                            throw new IOException("bad zip: local file header offset >= central directory offset");
                        }
                        if (predicate.invoke(entry)) {
                            entries.add(entry);
                        }
                    }
                    final Unit instance3 = Unit.INSTANCE;
                }
                catch (final Throwable t3) {
                    cause4 = t3;
                    throw t3;
                }
                finally {
                    CloseableKt.closeFinally($this$closeFinally4, cause4);
                }
                final Map index = buildIndex(entries);
                return new ZipFileSystem(zipPath, fileSystem, index, comment);
            } while (scanOffset >= stopOffset);
            throw new IOException("not a zip: end of central directory signature not found");
        }
        catch (final Throwable t4) {
            cause = t4;
            throw t4;
        }
        finally {
            CloseableKt.closeFinally($this$closeFinally, cause);
        }
    }
    
    private static final Map<Path, ZipEntry> buildIndex(final List<ZipEntry> entries) {
        final Path root = Path.Companion.get$default(Path.Companion, "/", false, 1, null);
        final Map result = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(root, new ZipEntry(root, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null)));
        final Iterable $this$sortedBy$iv = entries;
        final int $i$f$sortedBy = 0;
        for (final ZipEntry entry : CollectionsKt___CollectionsKt.sortedWith((Iterable<? extends ZipEntry>)$this$sortedBy$iv, (Comparator<? super ZipEntry>)new Comparator<Object>() {
            @Override
            public final int compare(final T a, final T b) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: checkcast       Lru/elementcraft/commons/__libraries__/okio/internal/ZipEntry;
                //     4: astore_3        /* it */
                //     5: iconst_0       
                //     6: istore          $i$a$-sortedBy-ZipFilesKt$buildIndex$1
                //     8: aload_3         /* it */
                //     9: invokevirtual   ru/elementcraft/commons/__libraries__/okio/internal/ZipEntry.getCanonicalPath:()Lru/elementcraft/commons/__libraries__/okio/Path;
                //    12: checkcast       Ljava/lang/Comparable;
                //    15: aload_2         /* b */
                //    16: checkcast       Lru/elementcraft/commons/__libraries__/okio/internal/ZipEntry;
                //    19: astore_3       
                //    20: astore          5
                //    22: iconst_0       
                //    23: istore          $i$a$-sortedBy-ZipFilesKt$buildIndex$1
                //    25: aload_3         /* it */
                //    26: invokevirtual   ru/elementcraft/commons/__libraries__/okio/internal/ZipEntry.getCanonicalPath:()Lru/elementcraft/commons/__libraries__/okio/Path;
                //    29: aload           5
                //    31: swap           
                //    32: checkcast       Ljava/lang/Comparable;
                //    35: invokestatic    kotlin/comparisons/ComparisonsKt.compareValues:(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
                //    38: ireturn        
                //    Signature:
                //  (TT;TT;)I
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        })) {
            final ZipEntry replaced = result.put(entry.getCanonicalPath(), entry);
            if (replaced == null) {
                ZipEntry child = entry;
                while (true) {
                    final Path parent = child.getCanonicalPath().parent();
                    if (parent == null) {
                        break;
                    }
                    final Path parentPath = parent;
                    ZipEntry parentEntry = result.get(parentPath);
                    if (parentEntry != null) {
                        parentEntry.getChildren().add(child.getCanonicalPath());
                        break;
                    }
                    parentEntry = new ZipEntry(parentPath, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null);
                    result.put(parentPath, parentEntry);
                    parentEntry.getChildren().add(child.getCanonicalPath());
                    child = parentEntry;
                }
            }
        }
        return result;
    }
    
    @NotNull
    public static final ZipEntry readEntry(@NotNull final BufferedSource $this$readEntry) throws IOException {
        Intrinsics.checkNotNullParameter($this$readEntry, "<this>");
        final int signature = $this$readEntry.readIntLe();
        if (signature != 33639248) {
            throw new IOException("bad zip: expected " + getHex(33639248) + " but was " + getHex(signature));
        }
        $this$readEntry.skip(4L);
        final int bitFlag = $this$readEntry.readShortLe() & 0xFFFF;
        if ((bitFlag & 0x1) != 0x0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + getHex(bitFlag));
        }
        final int compressionMethod = $this$readEntry.readShortLe() & 0xFFFF;
        final int time = $this$readEntry.readShortLe() & 0xFFFF;
        final int date = $this$readEntry.readShortLe() & 0xFFFF;
        final Long lastModifiedAtMillis = dosDateTimeToEpochMillis(date, time);
        final long crc = (long)$this$readEntry.readIntLe() & 0xFFFFFFFFL;
        final Ref.LongRef compressedSize = new Ref.LongRef();
        compressedSize.element = ((long)$this$readEntry.readIntLe() & 0xFFFFFFFFL);
        final Ref.LongRef size = new Ref.LongRef();
        size.element = ((long)$this$readEntry.readIntLe() & 0xFFFFFFFFL);
        final int nameSize = $this$readEntry.readShortLe() & 0xFFFF;
        final int extraSize = $this$readEntry.readShortLe() & 0xFFFF;
        final int commentByteCount = $this$readEntry.readShortLe() & 0xFFFF;
        $this$readEntry.skip(8L);
        final Ref.LongRef offset = new Ref.LongRef();
        offset.element = ((long)$this$readEntry.readIntLe() & 0xFFFFFFFFL);
        final String name = $this$readEntry.readUtf8(nameSize);
        if (StringsKt__StringsKt.contains$default(name, '\0', false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        final BufferedSource $this$readEntry_u24lambda_u245 = $this$readEntry;
        final int n = 0;
        long result = 0L;
        if (size.element == 4294967295L) {
            result += 8;
        }
        if (compressedSize.element == 4294967295L) {
            result += 8;
        }
        if (offset.element == 4294967295L) {
            result += 8;
        }
        final long requiredZip64ExtraSize = result;
        final Ref.BooleanRef hasZip64Extra = new Ref.BooleanRef();
        readExtra($this$readEntry, extraSize, (Function2<? super Integer, ? super Long, Unit>)new ZipFilesKt$readEntry.ZipFilesKt$readEntry$1(hasZip64Extra, requiredZip64ExtraSize, size, $this$readEntry, compressedSize, offset));
        if (requiredZip64ExtraSize > 0L && !hasZip64Extra.element) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        final String comment = $this$readEntry.readUtf8(commentByteCount);
        final Path canonicalPath = Path.Companion.get$default(Path.Companion, "/", false, 1, null).resolve(name);
        final boolean isDirectory = StringsKt__StringsJVMKt.endsWith$default(name, "/", false, 2, null);
        return new ZipEntry(canonicalPath, isDirectory, comment, crc, compressedSize.element, size.element, compressionMethod, lastModifiedAtMillis, offset.element);
    }
    
    private static final EocdRecord readEocdRecord(final BufferedSource $this$readEocdRecord) throws IOException {
        final int diskNumber = $this$readEocdRecord.readShortLe() & 0xFFFF;
        final int diskWithCentralDir = $this$readEocdRecord.readShortLe() & 0xFFFF;
        final long entryCount = $this$readEocdRecord.readShortLe() & 0xFFFF;
        final long totalEntryCount = $this$readEocdRecord.readShortLe() & 0xFFFF;
        if (entryCount != totalEntryCount || diskNumber != 0 || diskWithCentralDir != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        $this$readEocdRecord.skip(4L);
        final long centralDirectoryOffset = (long)$this$readEocdRecord.readIntLe() & 0xFFFFFFFFL;
        final int commentByteCount = $this$readEocdRecord.readShortLe() & 0xFFFF;
        return new EocdRecord(entryCount, centralDirectoryOffset, commentByteCount);
    }
    
    private static final EocdRecord readZip64EocdRecord(final BufferedSource $this$readZip64EocdRecord, final EocdRecord regularRecord) throws IOException {
        $this$readZip64EocdRecord.skip(12L);
        final int diskNumber = $this$readZip64EocdRecord.readIntLe();
        final int diskWithCentralDirStart = $this$readZip64EocdRecord.readIntLe();
        final long entryCount = $this$readZip64EocdRecord.readLongLe();
        final long totalEntryCount = $this$readZip64EocdRecord.readLongLe();
        if (entryCount != totalEntryCount || diskNumber != 0 || diskWithCentralDirStart != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        $this$readZip64EocdRecord.skip(8L);
        final long centralDirectoryOffset = $this$readZip64EocdRecord.readLongLe();
        return new EocdRecord(entryCount, centralDirectoryOffset, regularRecord.getCommentByteCount());
    }
    
    private static final void readExtra(final BufferedSource $this$readExtra, final int extraSize, final Function2<? super Integer, ? super Long, Unit> block) {
        long dataSize;
        for (long remaining = extraSize; remaining != 0L; remaining -= dataSize) {
            if (remaining < 4L) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            final int headerId = $this$readExtra.readShortLe() & 0xFFFF;
            dataSize = ((long)$this$readExtra.readShortLe() & 0xFFFFL);
            remaining -= 4;
            if (remaining < dataSize) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            $this$readExtra.require(dataSize);
            final long sizeBefore = $this$readExtra.getBuffer().size();
            block.invoke(headerId, dataSize);
            final long fieldRemaining = dataSize + $this$readExtra.getBuffer().size() - sizeBefore;
            if (fieldRemaining < 0L) {
                throw new IOException("unsupported zip: too many bytes processed for " + headerId);
            }
            if (fieldRemaining > 0L) {
                $this$readExtra.getBuffer().skip(fieldRemaining);
            }
        }
    }
    
    public static final void skipLocalHeader(@NotNull final BufferedSource $this$skipLocalHeader) {
        Intrinsics.checkNotNullParameter($this$skipLocalHeader, "<this>");
        readOrSkipLocalHeader($this$skipLocalHeader, null);
    }
    
    @NotNull
    public static final FileMetadata readLocalHeader(@NotNull final BufferedSource $this$readLocalHeader, @NotNull final FileMetadata basicMetadata) {
        Intrinsics.checkNotNullParameter($this$readLocalHeader, "<this>");
        Intrinsics.checkNotNullParameter(basicMetadata, "basicMetadata");
        final FileMetadata orSkipLocalHeader = readOrSkipLocalHeader($this$readLocalHeader, basicMetadata);
        Intrinsics.checkNotNull(orSkipLocalHeader);
        return orSkipLocalHeader;
    }
    
    private static final FileMetadata readOrSkipLocalHeader(final BufferedSource $this$readOrSkipLocalHeader, final FileMetadata basicMetadata) {
        final Ref.ObjectRef lastModifiedAtMillis = new Ref.ObjectRef();
        lastModifiedAtMillis.element = (T)((basicMetadata != null) ? basicMetadata.getLastModifiedAtMillis() : null);
        final Ref.ObjectRef lastAccessedAtMillis = new Ref.ObjectRef();
        final Ref.ObjectRef createdAtMillis = new Ref.ObjectRef();
        final int signature = $this$readOrSkipLocalHeader.readIntLe();
        if (signature != 67324752) {
            throw new IOException("bad zip: expected " + getHex(67324752) + " but was " + getHex(signature));
        }
        $this$readOrSkipLocalHeader.skip(2L);
        final int bitFlag = $this$readOrSkipLocalHeader.readShortLe() & 0xFFFF;
        if ((bitFlag & 0x1) != 0x0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + getHex(bitFlag));
        }
        $this$readOrSkipLocalHeader.skip(18L);
        final long fileNameLength = (long)$this$readOrSkipLocalHeader.readShortLe() & 0xFFFFL;
        final int extraSize = $this$readOrSkipLocalHeader.readShortLe() & 0xFFFF;
        $this$readOrSkipLocalHeader.skip(fileNameLength);
        if (basicMetadata == null) {
            $this$readOrSkipLocalHeader.skip(extraSize);
            return null;
        }
        readExtra($this$readOrSkipLocalHeader, extraSize, (Function2<? super Integer, ? super Long, Unit>)new ZipFilesKt$readOrSkipLocalHeader.ZipFilesKt$readOrSkipLocalHeader$1($this$readOrSkipLocalHeader, lastModifiedAtMillis, lastAccessedAtMillis, createdAtMillis));
        return new FileMetadata(basicMetadata.isRegularFile(), basicMetadata.isDirectory(), null, basicMetadata.getSize(), (Long)createdAtMillis.element, (Long)lastModifiedAtMillis.element, (Long)lastAccessedAtMillis.element, null, 128, null);
    }
    
    private static final Long dosDateTimeToEpochMillis(final int date, final int time) {
        if (time == -1) {
            return null;
        }
        final GregorianCalendar cal = new GregorianCalendar();
        cal.set(14, 0);
        final int year = 1980 + (date >> 9 & 0x7F);
        final int month = date >> 5 & 0xF;
        final int day = date & 0x1F;
        final int hour = time >> 11 & 0x1F;
        final int minute = time >> 5 & 0x3F;
        final int second = (time & 0x1F) << 1;
        cal.set(year, month - 1, day, hour, minute, second);
        return cal.getTime().getTime();
    }
    
    private static final String getHex(final int $this$hex) {
        final StringBuilder append = new StringBuilder().append("0x");
        final String string = Integer.toString($this$hex, CharsKt__CharJVMKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        return append.append(string).toString();
    }
}
