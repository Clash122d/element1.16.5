// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.publicsuffix;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import ru.elementcraft.commons.__libraries__.okio.GzipSource;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import ru.elementcraft.commons.__libraries__.okio.Source;
import java.io.Closeable;
import kotlin.jvm.internal.Ref;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import java.net.IDN;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "()V", "listRead", "Ljava/util/concurrent/atomic/AtomicBoolean;", "publicSuffixExceptionListBytes", "", "publicSuffixListBytes", "readCompleteLatch", "Ljava/util/concurrent/CountDownLatch;", "findMatchingRule", "", "", "domainLabels", "getEffectiveTldPlusOne", "domain", "readTheList", "", "readTheListUninterruptibly", "setListBytes", "splitDomain", "Companion", "okhttp" })
public final class PublicSuffixDatabase
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final AtomicBoolean listRead;
    @NotNull
    private final CountDownLatch readCompleteLatch;
    private byte[] publicSuffixListBytes;
    private byte[] publicSuffixExceptionListBytes;
    @NotNull
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    @NotNull
    private static final byte[] WILDCARD_LABEL;
    @NotNull
    private static final List<String> PREVAILING_RULE;
    private static final char EXCEPTION_MARKER = '!';
    @NotNull
    private static final PublicSuffixDatabase instance;
    
    public PublicSuffixDatabase() {
        this.listRead = new AtomicBoolean(false);
        this.readCompleteLatch = new CountDownLatch(1);
    }
    
    @Nullable
    public final String getEffectiveTldPlusOne(@NotNull final String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        final String unicodeDomain = IDN.toUnicode(domain);
        Intrinsics.checkNotNullExpressionValue(unicodeDomain, "unicodeDomain");
        final List domainLabels = this.splitDomain(unicodeDomain);
        final List rule = this.findMatchingRule(domainLabels);
        if (domainLabels.size() == rule.size() && rule.get(0).charAt(0) != '!') {
            return null;
        }
        final int firstLabelOffset = (rule.get(0).charAt(0) == '!') ? (domainLabels.size() - rule.size()) : (domainLabels.size() - (rule.size() + 1));
        return SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.drop(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.splitDomain(domain)), firstLabelOffset), ".", null, null, 0, null, null, 62, null);
    }
    
    private final List<String> splitDomain(final String domain) {
        final List domainLabels = StringsKt__StringsKt.split$default(domain, new char[] { '.' }, false, 0, 6, null);
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List<?>)domainLabels), "")) {
            return CollectionsKt___CollectionsKt.dropLast((List<? extends String>)domainLabels, 1);
        }
        return domainLabels;
    }
    
    private final List<String> findMatchingRule(final List<String> domainLabels) {
        if (!this.listRead.get() && this.listRead.compareAndSet(false, true)) {
            this.readTheListUninterruptibly();
        }
        else {
            try {
                this.readCompleteLatch.await();
            }
            catch (final InterruptedException _) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.publicSuffixListBytes == null) {
            final int n = 0;
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int j = 0;
        final int size = domainLabels.size();
        final byte[][] array = new byte[size][];
        while (j < size) {
            final int n2 = j;
            final byte[][] array2 = array;
            final int n3 = n2;
            final String s = domainLabels.get(n2);
            final Charset utf_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(utf_8, "UTF_8");
            final byte[] bytes = s.getBytes(utf_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            array2[n3] = bytes;
            ++j;
        }
        final byte[][] domainLabelsUtf8Bytes = array;
        String exactMatch = null;
        for (int i = 0; i < domainLabelsUtf8Bytes.length; ++i) {
            final Companion companion = PublicSuffixDatabase.Companion;
            byte[] publicSuffixListBytes;
            if ((publicSuffixListBytes = this.publicSuffixListBytes) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                publicSuffixListBytes = null;
            }
            final String rule = companion.binarySearch(publicSuffixListBytes, domainLabelsUtf8Bytes, i);
            if (rule != null) {
                exactMatch = rule;
                break;
            }
        }
        String wildcardMatch = null;
        if (domainLabelsUtf8Bytes.length > 1) {
            final byte[][] labelsWithWildcard = (byte[][])domainLabelsUtf8Bytes.clone();
            for (int labelIndex = 0; labelIndex < labelsWithWildcard.length - 1; ++labelIndex) {
                labelsWithWildcard[labelIndex] = PublicSuffixDatabase.WILDCARD_LABEL;
                final Companion companion2 = PublicSuffixDatabase.Companion;
                byte[] publicSuffixListBytes2;
                if ((publicSuffixListBytes2 = this.publicSuffixListBytes) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                    publicSuffixListBytes2 = null;
                }
                final String rule2 = companion2.binarySearch(publicSuffixListBytes2, labelsWithWildcard, labelIndex);
                if (rule2 != null) {
                    wildcardMatch = rule2;
                    break;
                }
            }
        }
        String exception = null;
        if (wildcardMatch != null) {
            for (int labelIndex = 0; labelIndex < domainLabelsUtf8Bytes.length - 1; ++labelIndex) {
                final Companion companion3 = PublicSuffixDatabase.Companion;
                byte[] publicSuffixExceptionListBytes;
                if ((publicSuffixExceptionListBytes = this.publicSuffixExceptionListBytes) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicSuffixExceptionListBytes");
                    publicSuffixExceptionListBytes = null;
                }
                final String rule2 = companion3.binarySearch(publicSuffixExceptionListBytes, domainLabelsUtf8Bytes, labelIndex);
                if (rule2 != null) {
                    exception = rule2;
                    break;
                }
            }
        }
        if (exception != null) {
            exception = '!' + exception;
            return StringsKt__StringsKt.split$default(exception, new char[] { '.' }, false, 0, 6, null);
        }
        if (exactMatch == null && wildcardMatch == null) {
            return PublicSuffixDatabase.PREVAILING_RULE;
        }
        final String s2 = exactMatch;
        List<Object> list;
        if (s2 == null || (list = StringsKt__StringsKt.split$default(s2, new char[] { '.' }, false, 0, 6, null)) == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        final List exactRuleLabels = list;
        final String s3 = wildcardMatch;
        List<Object> list2;
        if (s3 == null || (list2 = StringsKt__StringsKt.split$default(s3, new char[] { '.' }, false, 0, 6, null)) == null) {
            list2 = CollectionsKt__CollectionsKt.emptyList();
        }
        final List wildcardRuleLabels = list2;
        return (exactRuleLabels.size() > wildcardRuleLabels.size()) ? exactRuleLabels : wildcardRuleLabels;
    }
    
    private final void readTheListUninterruptibly() {
        boolean interrupted = false;
        try {
            while (true) {
                try {
                    this.readTheList();
                }
                catch (final InterruptedIOException _) {
                    Thread.interrupted();
                    interrupted = true;
                }
                catch (final IOException e) {
                    Platform.Companion.get().log("Failed to read public suffix list", 5, e);
                }
            }
        }
        finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    private final void readTheList() throws IOException {
        try {
            final Ref.ObjectRef publicSuffixListBytes = new Ref.ObjectRef();
            final Ref.ObjectRef publicSuffixExceptionListBytes = new Ref.ObjectRef();
            final InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                return;
            }
            final InputStream resource = resourceAsStream;
            final Closeable $this$closeFinally = Okio.buffer(new GzipSource(Okio.source(resource)));
            Throwable cause = null;
            try {
                final BufferedSource bufferedSource = (BufferedSource)$this$closeFinally;
                final int n = 0;
                final int totalBytes = bufferedSource.readInt();
                publicSuffixListBytes.element = (T)(Object)bufferedSource.readByteArray(totalBytes);
                final int totalExceptionBytes = bufferedSource.readInt();
                publicSuffixExceptionListBytes.element = (T)(Object)bufferedSource.readByteArray(totalExceptionBytes);
                final Unit instance = Unit.INSTANCE;
            }
            catch (final Throwable t) {
                cause = t;
                throw t;
            }
            finally {
                CloseableKt.closeFinally($this$closeFinally, cause);
            }
            synchronized (this) {
                final int n2 = 0;
                final T element = publicSuffixListBytes.element;
                Intrinsics.checkNotNull(element);
                this.publicSuffixListBytes = (byte[])(Object)element;
                final T element2 = publicSuffixExceptionListBytes.element;
                Intrinsics.checkNotNull(element2);
                this.publicSuffixExceptionListBytes = (byte[])(Object)element2;
                final Unit instance2 = Unit.INSTANCE;
            }
        }
        finally {
            this.readCompleteLatch.countDown();
        }
    }
    
    public final void setListBytes(@NotNull final byte[] publicSuffixListBytes, @NotNull final byte[] publicSuffixExceptionListBytes) {
        Intrinsics.checkNotNullParameter(publicSuffixListBytes, "publicSuffixListBytes");
        Intrinsics.checkNotNullParameter(publicSuffixExceptionListBytes, "publicSuffixExceptionListBytes");
        this.publicSuffixListBytes = publicSuffixListBytes;
        this.publicSuffixExceptionListBytes = publicSuffixExceptionListBytes;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
    
    public static final /* synthetic */ PublicSuffixDatabase access$getInstance$cp() {
        return PublicSuffixDatabase.instance;
    }
    
    static {
        Companion = new Companion(null);
        WILDCARD_LABEL = new byte[] { 42 };
        PREVAILING_RULE = CollectionsKt__CollectionsJVMKt.listOf("*");
        instance = new PublicSuffixDatabase();
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\fJ)\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/publicsuffix/PublicSuffixDatabase$Companion;", "", "()V", "EXCEPTION_MARKER", "", "PREVAILING_RULE", "", "", "PUBLIC_SUFFIX_RESOURCE", "WILDCARD_LABEL", "", "instance", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/publicsuffix/PublicSuffixDatabase;", "get", "binarySearch", "labels", "", "labelIndex", "", "([B[[BI)Ljava/lang/String;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.access$getInstance$cp();
        }
        
        private final String binarySearch(final byte[] $this$binarySearch, final byte[][] labels, final int labelIndex) {
            int low = 0;
            int high = $this$binarySearch.length;
            String match = null;
            while (low < high) {
                int mid;
                for (mid = (low + high) / 2; mid > -1 && $this$binarySearch[mid] != 10; --mid) {}
                ++mid;
                int end;
                for (end = 1; $this$binarySearch[mid + end] != 10; ++end) {}
                final int publicSuffixLength = mid + end - mid;
                int compareResult = 0;
                int currentLabelIndex = labelIndex;
                int currentLabelByteIndex = 0;
                int publicSuffixByteIndex = 0;
                boolean expectDot = false;
                while (true) {
                    int byte0 = 0;
                    if (expectDot) {
                        byte0 = 46;
                        expectDot = false;
                    }
                    else {
                        byte0 = Util.and(labels[currentLabelIndex][currentLabelByteIndex], 255);
                    }
                    final int byte2 = Util.and($this$binarySearch[mid + publicSuffixByteIndex], 255);
                    compareResult = byte0 - byte2;
                    if (compareResult != 0) {
                        break;
                    }
                    ++publicSuffixByteIndex;
                    ++currentLabelByteIndex;
                    if (publicSuffixByteIndex == publicSuffixLength) {
                        break;
                    }
                    if (labels[currentLabelIndex].length != currentLabelByteIndex) {
                        continue;
                    }
                    if (currentLabelIndex == labels.length - 1) {
                        break;
                    }
                    ++currentLabelIndex;
                    currentLabelByteIndex = -1;
                    expectDot = true;
                }
                if (compareResult < 0) {
                    high = mid - 1;
                }
                else if (compareResult > 0) {
                    low = mid + end + 1;
                }
                else {
                    final int publicSuffixBytesLeft = publicSuffixLength - publicSuffixByteIndex;
                    int labelBytesLeft = labels[currentLabelIndex].length - currentLabelByteIndex;
                    for (int i = currentLabelIndex + 1; i < labels.length; ++i) {
                        labelBytesLeft += labels[i].length;
                    }
                    if (labelBytesLeft < publicSuffixBytesLeft) {
                        high = mid - 1;
                    }
                    else {
                        if (labelBytesLeft <= publicSuffixBytesLeft) {
                            final Charset utf_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(utf_8, "UTF_8");
                            match = new String($this$binarySearch, mid, publicSuffixLength, utf_8);
                            break;
                        }
                        low = mid + end + 1;
                    }
                }
            }
            return match;
        }
    }
}
