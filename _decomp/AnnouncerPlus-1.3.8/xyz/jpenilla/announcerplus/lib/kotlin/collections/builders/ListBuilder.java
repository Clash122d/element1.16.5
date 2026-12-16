// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.collections.builders;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableListIterator;
import org.jetbrains.annotations.Nullable;
import java.util.Arrays;
import java.util.ListIterator;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList;
import java.io.NotSerializableException;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableList;
import java.io.Serializable;
import java.util.RandomAccess;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractMutableList;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 Q*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0003PQRB\u000f\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u001d\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016J\u0016\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016J&\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\u001f\u001a\u00020\tH\u0002J\u001d\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0019J\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\"J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u0017H\u0016J\u0014\u0010%\u001a\u00020\u000f2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\"H\u0002J\u0010\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\tH\u0002J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\tH\u0002J\u0013\u0010*\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010+H\u0096\u0002J\u0016\u0010,\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0096\u0002¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\tH\u0016J\u0015\u0010/\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00100J\u0018\u00101\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002J\b\u00102\u001a\u00020\u000fH\u0016J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0096\u0002J\u0015\u00105\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00100J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0016J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00028\u0000072\u0006\u0010\u0018\u001a\u00020\tH\u0016J\b\u00108\u001a\u00020\u0017H\u0002J\u0015\u00109\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0016\u0010:\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016J\u0015\u0010;\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0002\u0010-J\u0015\u0010<\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0002\u0010-J\u0018\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tH\u0002J\u0016\u0010@\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016J.\u0010A\u001a\u00020\t2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010B\u001a\u00020\u000fH\u0002J\u001e\u0010C\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010DJ\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010F\u001a\u00020\t2\u0006\u0010G\u001a\u00020\tH\u0016J\u0015\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\fH\u0016¢\u0006\u0002\u0010IJ'\u0010H\u001a\b\u0012\u0004\u0012\u0002HJ0\f\"\u0004\b\u0001\u0010J2\f\u0010K\u001a\b\u0012\u0004\u0012\u0002HJ0\fH\u0016¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020NH\u0016J\b\u0010O\u001a\u00020+H\u0002R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006S" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/RandomAccess;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/Serializable;", "initialCapacity", "", "(I)V", "backing", "", "[Ljava/lang/Object;", "isReadOnly", "", "length", "size", "getSize", "()I", "add", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "addAllInternal", "i", "n", "addAtInternal", "build", "", "checkIsMutable", "clear", "contentEquals", "other", "ensureCapacityInternal", "minCapacity", "ensureExtraCapacity", "equals", "", "get", "(I)Ljava/lang/Object;", "hashCode", "indexOf", "(Ljava/lang/Object;)I", "insertAtInternal", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "registerModification", "remove", "removeAll", "removeAt", "removeAtInternal", "removeRangeInternal", "rangeOffset", "rangeLength", "retainAll", "retainOrRemoveAllInternal", "retain", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "toArray", "()[Ljava/lang/Object;", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "toString", "", "writeReplace", "BuilderSubList", "Companion", "Itr", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n" })
public final class ListBuilder<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList
{
    @NotNull
    private static final Companion Companion;
    @NotNull
    private E[] backing;
    private int length;
    private boolean isReadOnly;
    @NotNull
    private static final ListBuilder Empty;
    
    public ListBuilder(final int initialCapacity) {
        this.backing = ListBuilderKt.arrayOfUninitializedElements(initialCapacity);
    }
    
    @NotNull
    public final List<E> build() {
        this.checkIsMutable();
        this.isReadOnly = true;
        return (this.length > 0) ? this : ((List)ListBuilder.Empty);
    }
    
    private final Object writeReplace() {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }
    
    @Override
    public int getSize() {
        return this.length;
    }
    
    @Override
    public boolean isEmpty() {
        return this.length == 0;
    }
    
    @Override
    public E get(final int index) {
        xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(index, this.length);
        return this.backing[index];
    }
    
    @Override
    public E set(final int index, final E element) {
        this.checkIsMutable();
        xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(index, this.length);
        final Object old = this.backing[index];
        this.backing[index] = element;
        return (E)old;
    }
    
    @Override
    public int indexOf(final Object element) {
        for (int i = 0; i < this.length; ++i) {
            if (Intrinsics.areEqual(this.backing[i], element)) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final Object element) {
        for (int i = this.length - 1; i >= 0; --i) {
            if (Intrinsics.areEqual(this.backing[i], element)) {
                return i;
            }
        }
        return -1;
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        return this.listIterator(0);
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator() {
        return this.listIterator(0);
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator(final int index) {
        xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(index, this.length);
        return new Itr<E>(this, index);
    }
    
    @Override
    public boolean add(final E element) {
        this.checkIsMutable();
        this.addAtInternal(this.length, element);
        return true;
    }
    
    @Override
    public void add(final int index, final E element) {
        this.checkIsMutable();
        xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(index, this.length);
        this.addAtInternal(index, element);
    }
    
    @Override
    public boolean addAll(@NotNull final Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.checkIsMutable();
        final int n = elements.size();
        this.addAllInternal(this.length, elements, n);
        return n > 0;
    }
    
    @Override
    public boolean addAll(final int index, @NotNull final Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.checkIsMutable();
        xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(index, this.length);
        final int n = elements.size();
        this.addAllInternal(index, elements, n);
        return n > 0;
    }
    
    @Override
    public void clear() {
        this.checkIsMutable();
        this.removeRangeInternal(0, this.length);
    }
    
    @Override
    public E removeAt(final int index) {
        this.checkIsMutable();
        xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(index, this.length);
        return this.removeAtInternal(index);
    }
    
    @Override
    public boolean remove(final Object element) {
        this.checkIsMutable();
        final int i = this.indexOf(element);
        if (i >= 0) {
            this.remove(i);
        }
        return i >= 0;
    }
    
    @Override
    public boolean removeAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.checkIsMutable();
        return this.retainOrRemoveAllInternal(0, this.length, (Collection<? extends E>)elements, false) > 0;
    }
    
    @Override
    public boolean retainAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.checkIsMutable();
        return this.retainOrRemoveAllInternal(0, this.length, (Collection<? extends E>)elements, true) > 0;
    }
    
    @NotNull
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(fromIndex, toIndex, this.length);
        return new BuilderSubList<E>(this.backing, fromIndex, toIndex - fromIndex, null, this);
    }
    
    @NotNull
    @Override
    public <T> T[] toArray(@NotNull final T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < this.length) {
            final Object[] copyOfRange = Arrays.copyOfRange(this.backing, 0, this.length, (Class<? extends T[]>)array.getClass());
            Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
            return (T[])copyOfRange;
        }
        ArraysKt___ArraysJvmKt.copyInto(this.backing, array, 0, 0, this.length);
        return CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(this.length, array);
    }
    
    @NotNull
    @Override
    public Object[] toArray() {
        return ArraysKt___ArraysJvmKt.copyOfRange(this.backing, 0, this.length);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other == this || (other instanceof List && this.contentEquals((List<?>)other));
    }
    
    @Override
    public int hashCode() {
        return ListBuilderKt.access$subarrayContentHashCode(this.backing, 0, this.length);
    }
    
    @NotNull
    @Override
    public String toString() {
        return ListBuilderKt.access$subarrayContentToString(this.backing, 0, this.length, this);
    }
    
    private final void registerModification() {
        ++this.modCount;
    }
    
    private final void checkIsMutable() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }
    
    private final void ensureExtraCapacity(final int n) {
        this.ensureCapacityInternal(this.length + n);
    }
    
    private final void ensureCapacityInternal(final int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        if (minCapacity > this.backing.length) {
            final int newSize = xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.newCapacity$kotlin_stdlib(this.backing.length, minCapacity);
            this.backing = ListBuilderKt.copyOfUninitializedElements(this.backing, newSize);
        }
    }
    
    private final boolean contentEquals(final List<?> other) {
        return ListBuilderKt.access$subarrayContentEquals(this.backing, 0, this.length, other);
    }
    
    private final void insertAtInternal(final int i, final int n) {
        this.ensureExtraCapacity(n);
        ArraysKt___ArraysJvmKt.copyInto(this.backing, this.backing, i + n, i, this.length);
        this.length += n;
    }
    
    private final void addAtInternal(final int i, final E element) {
        this.registerModification();
        this.insertAtInternal(i, 1);
        this.backing[i] = element;
    }
    
    private final void addAllInternal(final int i, final Collection<? extends E> elements, final int n) {
        this.registerModification();
        this.insertAtInternal(i, n);
        int j = 0;
        final Iterator it = elements.iterator();
        while (j < n) {
            this.backing[i + j] = it.next();
            ++j;
        }
    }
    
    private final E removeAtInternal(final int i) {
        this.registerModification();
        final Object old = this.backing[i];
        ArraysKt___ArraysJvmKt.copyInto(this.backing, this.backing, i, i + 1, this.length);
        ListBuilderKt.resetAt(this.backing, this.length - 1);
        --this.length;
        return (E)old;
    }
    
    private final void removeRangeInternal(final int rangeOffset, final int rangeLength) {
        if (rangeLength > 0) {
            this.registerModification();
        }
        ArraysKt___ArraysJvmKt.copyInto(this.backing, this.backing, rangeOffset, rangeOffset + rangeLength, this.length);
        ListBuilderKt.resetRange(this.backing, this.length - rangeLength, this.length);
        this.length -= rangeLength;
    }
    
    private final int retainOrRemoveAllInternal(final int rangeOffset, final int rangeLength, final Collection<? extends E> elements, final boolean retain) {
        int i = 0;
        int j = 0;
        while (i < rangeLength) {
            if (elements.contains(this.backing[rangeOffset + i]) == retain) {
                this.backing[rangeOffset + j++] = this.backing[rangeOffset + i++];
            }
            else {
                ++i;
            }
        }
        final int removed = rangeLength - j;
        ArraysKt___ArraysJvmKt.copyInto(this.backing, this.backing, rangeOffset + j, rangeOffset + rangeLength, this.length);
        ListBuilderKt.resetRange(this.backing, this.length - removed, this.length);
        if (removed > 0) {
            this.registerModification();
        }
        this.length -= removed;
        return removed;
    }
    
    public ListBuilder() {
        this(0, 1, null);
    }
    
    public static final /* synthetic */ int access$getModCount$p$s-2084097795(final ListBuilder $this) {
        return $this.modCount;
    }
    
    public static final /* synthetic */ int access$getLength$p(final ListBuilder $this) {
        return $this.length;
    }
    
    public static final /* synthetic */ Object[] access$getBacking$p(final ListBuilder $this) {
        return $this.backing;
    }
    
    public static final /* synthetic */ boolean access$isReadOnly$p(final ListBuilder $this) {
        return $this.isReadOnly;
    }
    
    static {
        Companion = new Companion(null);
        final ListBuilder it = new ListBuilder(0);
        final int n = 0;
        it.isReadOnly = true;
        Empty = it;
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder$Companion;", "", "()V", "Empty", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder;", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    private static final class Companion
    {
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000bH\u0002J\t\u0010\u000f\u001a\u00020\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u000e\u0010\u0012\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\r\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder$Itr;", "E", "", "list", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder;", "index", "", "(Lkotlin/collections/builders/ListBuilder;I)V", "expectedModCount", "lastIndex", "add", "", "element", "(Ljava/lang/Object;)V", "checkForComodification", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "previous", "previousIndex", "remove", "set", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    @SourceDebugExtension({ "SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n" })
    private static final class Itr<E> implements ListIterator<E>, KMutableListIterator
    {
        @NotNull
        private final ListBuilder<E> list;
        private int index;
        private int lastIndex;
        private int expectedModCount;
        
        public Itr(@NotNull final ListBuilder<E> list, final int index) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
            this.index = index;
            this.lastIndex = -1;
            this.expectedModCount = ListBuilder.access$getModCount$p$s-2084097795((ListBuilder<Object>)this.list);
        }
        
        @Override
        public boolean hasPrevious() {
            return this.index > 0;
        }
        
        @Override
        public boolean hasNext() {
            return this.index < ListBuilder.access$getLength$p((ListBuilder<Object>)this.list);
        }
        
        @Override
        public int previousIndex() {
            return this.index - 1;
        }
        
        @Override
        public int nextIndex() {
            return this.index;
        }
        
        @Override
        public E previous() {
            this.checkForComodification();
            if (this.index <= 0) {
                throw new NoSuchElementException();
            }
            --this.index;
            this.lastIndex = this.index;
            return (E)ListBuilder.access$getBacking$p((ListBuilder<Object>)this.list)[this.lastIndex];
        }
        
        @Override
        public E next() {
            this.checkForComodification();
            if (this.index >= ListBuilder.access$getLength$p((ListBuilder<Object>)this.list)) {
                throw new NoSuchElementException();
            }
            this.lastIndex = this.index++;
            return (E)ListBuilder.access$getBacking$p((ListBuilder<Object>)this.list)[this.lastIndex];
        }
        
        @Override
        public void set(final E element) {
            this.checkForComodification();
            if (this.lastIndex == -1) {
                final int n = 0;
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
            this.list.set(this.lastIndex, element);
        }
        
        @Override
        public void add(final E element) {
            this.checkForComodification();
            this.list.add(this.index++, element);
            this.lastIndex = -1;
            this.expectedModCount = ListBuilder.access$getModCount$p$s-2084097795((ListBuilder<Object>)this.list);
        }
        
        @Override
        public void remove() {
            this.checkForComodification();
            if (this.lastIndex == -1) {
                final int n = 0;
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }
            this.list.remove(this.lastIndex);
            this.index = this.lastIndex;
            this.lastIndex = -1;
            this.expectedModCount = ListBuilder.access$getModCount$p$s-2084097795((ListBuilder<Object>)this.list);
        }
        
        private final void checkForComodification() {
            if (ListBuilder.access$getModCount$p$s-2084097795((ListBuilder<Object>)this.list) != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0001PBA\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\u001d\u0010\u0018\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016J\u0016\u0010\u001e\u001a\u00020\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016J&\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010#\u001a\u00020\u000bH\u0002J\u001d\u0010$\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010\u001dJ\b\u0010%\u001a\u00020\u001bH\u0002J\b\u0010&\u001a\u00020\u001bH\u0002J\b\u0010'\u001a\u00020\u001bH\u0016J\u0014\u0010(\u001a\u00020\u00132\n\u0010)\u001a\u0006\u0012\u0002\b\u00030*H\u0002J\u0013\u0010+\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010,H\u0096\u0002J\u0016\u0010-\u001a\u00028\u00012\u0006\u0010\u001c\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020\u000bH\u0016J\u0015\u00100\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00101J\b\u00102\u001a\u00020\u0013H\u0016J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00028\u000104H\u0096\u0002J\u0015\u00105\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00028\u0001H\u0016¢\u0006\u0002\u00101J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00028\u000107H\u0016J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00028\u0001072\u0006\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u00108\u001a\u00020\u001bH\u0002J\u0015\u00109\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\u0016\u0010:\u001a\u00020\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016J\u0015\u0010;\u001a\u00028\u00012\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010.J\u0015\u0010<\u001a\u00028\u00012\u0006\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010.J\u0018\u0010=\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0002J\u0016\u0010@\u001a\u00020\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016J.\u0010A\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010B\u001a\u00020\u0013H\u0002J\u001e\u0010C\u001a\u00028\u00012\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010DJ\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010F\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000bH\u0016J\u0015\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\tH\u0016¢\u0006\u0002\u0010IJ'\u0010H\u001a\b\u0012\u0004\u0012\u0002HJ0\t\"\u0004\b\u0002\u0010J2\f\u0010K\u001a\b\u0012\u0004\u0012\u0002HJ0\tH\u0016¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020NH\u0016J\b\u0010O\u001a\u00020,H\u0002R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006Q" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder$BuilderSubList;", "E", "", "Ljava/util/RandomAccess;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/RandomAccess;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/Serializable;", "backing", "", "offset", "", "length", "parent", "root", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder;", "([Ljava/lang/Object;IILkotlin/collections/builders/ListBuilder$BuilderSubList;Lkotlin/collections/builders/ListBuilder;)V", "[Ljava/lang/Object;", "isReadOnly", "", "()Z", "size", "getSize", "()I", "add", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "addAllInternal", "i", "n", "addAtInternal", "checkForComodification", "checkIsMutable", "clear", "contentEquals", "other", "", "equals", "", "get", "(I)Ljava/lang/Object;", "hashCode", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "registerModification", "remove", "removeAll", "removeAt", "removeAtInternal", "removeRangeInternal", "rangeOffset", "rangeLength", "retainAll", "retainOrRemoveAllInternal", "retain", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "toArray", "()[Ljava/lang/Object;", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "toString", "", "writeReplace", "Itr", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public static final class BuilderSubList<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList
    {
        @NotNull
        private E[] backing;
        private final int offset;
        private int length;
        @Nullable
        private final BuilderSubList<E> parent;
        @NotNull
        private final ListBuilder<E> root;
        
        public BuilderSubList(@NotNull final E[] backing, final int offset, final int length, @Nullable final BuilderSubList<E> parent, @NotNull final ListBuilder<E> root) {
            Intrinsics.checkNotNullParameter(backing, "backing");
            Intrinsics.checkNotNullParameter(root, "root");
            this.backing = backing;
            this.offset = offset;
            this.length = length;
            this.parent = parent;
            this.root = root;
            this.modCount = ListBuilder.access$getModCount$p$s-2084097795((ListBuilder<Object>)this.root);
        }
        
        private final Object writeReplace() {
            if (this.isReadOnly()) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }
        
        @Override
        public int getSize() {
            this.checkForComodification();
            return this.length;
        }
        
        @Override
        public boolean isEmpty() {
            this.checkForComodification();
            return this.length == 0;
        }
        
        @Override
        public E get(final int index) {
            this.checkForComodification();
            xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(index, this.length);
            return this.backing[this.offset + index];
        }
        
        @Override
        public E set(final int index, final E element) {
            this.checkIsMutable();
            this.checkForComodification();
            xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(index, this.length);
            final Object old = this.backing[this.offset + index];
            this.backing[this.offset + index] = element;
            return (E)old;
        }
        
        @Override
        public int indexOf(final Object element) {
            this.checkForComodification();
            for (int i = 0; i < this.length; ++i) {
                if (Intrinsics.areEqual(this.backing[this.offset + i], element)) {
                    return i;
                }
            }
            return -1;
        }
        
        @Override
        public int lastIndexOf(final Object element) {
            this.checkForComodification();
            for (int i = this.length - 1; i >= 0; --i) {
                if (Intrinsics.areEqual(this.backing[this.offset + i], element)) {
                    return i;
                }
            }
            return -1;
        }
        
        @NotNull
        @Override
        public Iterator<E> iterator() {
            return this.listIterator(0);
        }
        
        @NotNull
        @Override
        public ListIterator<E> listIterator() {
            return this.listIterator(0);
        }
        
        @NotNull
        @Override
        public ListIterator<E> listIterator(final int index) {
            this.checkForComodification();
            xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(index, this.length);
            return new Itr<E>(this, index);
        }
        
        @Override
        public boolean add(final E element) {
            this.checkIsMutable();
            this.checkForComodification();
            this.addAtInternal(this.offset + this.length, element);
            return true;
        }
        
        @Override
        public void add(final int index, final E element) {
            this.checkIsMutable();
            this.checkForComodification();
            xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(index, this.length);
            this.addAtInternal(this.offset + index, element);
        }
        
        @Override
        public boolean addAll(@NotNull final Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            final int n = elements.size();
            this.addAllInternal(this.offset + this.length, elements, n);
            return n > 0;
        }
        
        @Override
        public boolean addAll(final int index, @NotNull final Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(index, this.length);
            final int n = elements.size();
            this.addAllInternal(this.offset + index, elements, n);
            return n > 0;
        }
        
        @Override
        public void clear() {
            this.checkIsMutable();
            this.checkForComodification();
            this.removeRangeInternal(this.offset, this.length);
        }
        
        @Override
        public E removeAt(final int index) {
            this.checkIsMutable();
            this.checkForComodification();
            xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(index, this.length);
            return this.removeAtInternal(this.offset + index);
        }
        
        @Override
        public boolean remove(final Object element) {
            this.checkIsMutable();
            this.checkForComodification();
            final int i = this.indexOf(element);
            if (i >= 0) {
                this.remove(i);
            }
            return i >= 0;
        }
        
        @Override
        public boolean removeAll(@NotNull final Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            return this.retainOrRemoveAllInternal(this.offset, this.length, (Collection<? extends E>)elements, false) > 0;
        }
        
        @Override
        public boolean retainAll(@NotNull final Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            return this.retainOrRemoveAllInternal(this.offset, this.length, (Collection<? extends E>)elements, true) > 0;
        }
        
        @NotNull
        @Override
        public List<E> subList(final int fromIndex, final int toIndex) {
            xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(fromIndex, toIndex, this.length);
            return new BuilderSubList(this.backing, this.offset + fromIndex, toIndex - fromIndex, (BuilderSubList<Object>)this, (ListBuilder<Object>)this.root);
        }
        
        @NotNull
        @Override
        public <T> T[] toArray(@NotNull final T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.checkForComodification();
            if (array.length < this.length) {
                final Object[] copyOfRange = Arrays.copyOfRange(this.backing, this.offset, this.offset + this.length, (Class<? extends T[]>)array.getClass());
                Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
                return (T[])copyOfRange;
            }
            ArraysKt___ArraysJvmKt.copyInto(this.backing, array, 0, this.offset, this.offset + this.length);
            return CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(this.length, array);
        }
        
        @NotNull
        @Override
        public Object[] toArray() {
            this.checkForComodification();
            return ArraysKt___ArraysJvmKt.copyOfRange(this.backing, this.offset, this.offset + this.length);
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            this.checkForComodification();
            return other == this || (other instanceof List && this.contentEquals((List<?>)other));
        }
        
        @Override
        public int hashCode() {
            this.checkForComodification();
            return ListBuilderKt.access$subarrayContentHashCode(this.backing, this.offset, this.length);
        }
        
        @NotNull
        @Override
        public String toString() {
            this.checkForComodification();
            return ListBuilderKt.access$subarrayContentToString(this.backing, this.offset, this.length, this);
        }
        
        private final void registerModification() {
            ++this.modCount;
        }
        
        private final void checkForComodification() {
            if (ListBuilder.access$getModCount$p$s-2084097795((ListBuilder<Object>)this.root) != this.modCount) {
                throw new ConcurrentModificationException();
            }
        }
        
        private final void checkIsMutable() {
            if (this.isReadOnly()) {
                throw new UnsupportedOperationException();
            }
        }
        
        private final boolean isReadOnly() {
            return ListBuilder.access$isReadOnly$p((ListBuilder<Object>)this.root);
        }
        
        private final boolean contentEquals(final List<?> other) {
            return ListBuilderKt.access$subarrayContentEquals(this.backing, this.offset, this.length, other);
        }
        
        private final void addAtInternal(final int i, final E element) {
            this.registerModification();
            if (this.parent != null) {
                this.parent.addAtInternal(i, element);
            }
            else {
                ((ListBuilder<Object>)this.root).addAtInternal(i, element);
            }
            this.backing = (E[])ListBuilder.access$getBacking$p((ListBuilder<Object>)this.root);
            ++this.length;
        }
        
        private final void addAllInternal(final int i, final Collection<? extends E> elements, final int n) {
            this.registerModification();
            if (this.parent != null) {
                this.parent.addAllInternal(i, elements, n);
            }
            else {
                ((ListBuilder<Object>)this.root).addAllInternal(i, elements, n);
            }
            this.backing = (E[])ListBuilder.access$getBacking$p((ListBuilder<Object>)this.root);
            this.length += n;
        }
        
        private final E removeAtInternal(final int i) {
            this.registerModification();
            final Object old = (this.parent != null) ? this.parent.removeAtInternal(i) : ((ListBuilder<Object>)this.root).removeAtInternal(i);
            --this.length;
            return (E)old;
        }
        
        private final void removeRangeInternal(final int rangeOffset, final int rangeLength) {
            if (rangeLength > 0) {
                this.registerModification();
            }
            if (this.parent != null) {
                this.parent.removeRangeInternal(rangeOffset, rangeLength);
            }
            else {
                ((ListBuilder<Object>)this.root).removeRangeInternal(rangeOffset, rangeLength);
            }
            this.length -= rangeLength;
        }
        
        private final int retainOrRemoveAllInternal(final int rangeOffset, final int rangeLength, final Collection<? extends E> elements, final boolean retain) {
            final int removed = (this.parent != null) ? this.parent.retainOrRemoveAllInternal(rangeOffset, rangeLength, elements, retain) : ((ListBuilder<Object>)this.root).retainOrRemoveAllInternal(rangeOffset, rangeLength, elements, retain);
            if (removed > 0) {
                this.registerModification();
            }
            this.length -= removed;
            return removed;
        }
        
        public static final /* synthetic */ int access$getModCount$p$s1462993667(final BuilderSubList $this) {
            return $this.modCount;
        }
        
        public static final /* synthetic */ int access$getLength$p(final BuilderSubList $this) {
            return $this.length;
        }
        
        public static final /* synthetic */ Object[] access$getBacking$p(final BuilderSubList $this) {
            return $this.backing;
        }
        
        public static final /* synthetic */ int access$getOffset$p(final BuilderSubList $this) {
            return $this.offset;
        }
        
        public static final /* synthetic */ ListBuilder access$getRoot$p(final BuilderSubList $this) {
            return $this.root;
        }
        
        @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000bH\u0002J\t\u0010\u000f\u001a\u00020\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u000e\u0010\u0012\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\r\u0010\u0015\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder$BuilderSubList$Itr;", "E", "", "list", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/builders/ListBuilder$BuilderSubList;", "index", "", "(Lkotlin/collections/builders/ListBuilder$BuilderSubList;I)V", "expectedModCount", "lastIndex", "add", "", "element", "(Ljava/lang/Object;)V", "checkForComodification", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "previous", "previousIndex", "remove", "set", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
        @SourceDebugExtension({ "SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$BuilderSubList$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n" })
        private static final class Itr<E> implements ListIterator<E>, KMutableListIterator
        {
            @NotNull
            private final BuilderSubList<E> list;
            private int index;
            private int lastIndex;
            private int expectedModCount;
            
            public Itr(@NotNull final BuilderSubList<E> list, final int index) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.list = list;
                this.index = index;
                this.lastIndex = -1;
                this.expectedModCount = BuilderSubList.access$getModCount$p$s1462993667((BuilderSubList<Object>)this.list);
            }
            
            @Override
            public boolean hasPrevious() {
                return this.index > 0;
            }
            
            @Override
            public boolean hasNext() {
                return this.index < BuilderSubList.access$getLength$p((BuilderSubList<Object>)this.list);
            }
            
            @Override
            public int previousIndex() {
                return this.index - 1;
            }
            
            @Override
            public int nextIndex() {
                return this.index;
            }
            
            @Override
            public E previous() {
                this.checkForComodification();
                if (this.index <= 0) {
                    throw new NoSuchElementException();
                }
                --this.index;
                this.lastIndex = this.index;
                return (E)BuilderSubList.access$getBacking$p((BuilderSubList<Object>)this.list)[BuilderSubList.access$getOffset$p((BuilderSubList<Object>)this.list) + this.lastIndex];
            }
            
            @Override
            public E next() {
                this.checkForComodification();
                if (this.index >= BuilderSubList.access$getLength$p((BuilderSubList<Object>)this.list)) {
                    throw new NoSuchElementException();
                }
                this.lastIndex = this.index++;
                return (E)BuilderSubList.access$getBacking$p((BuilderSubList<Object>)this.list)[BuilderSubList.access$getOffset$p((BuilderSubList<Object>)this.list) + this.lastIndex];
            }
            
            @Override
            public void set(final E element) {
                this.checkForComodification();
                if (this.lastIndex == -1) {
                    final int n = 0;
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                this.list.set(this.lastIndex, element);
            }
            
            @Override
            public void add(final E element) {
                this.checkForComodification();
                this.list.add(this.index++, element);
                this.lastIndex = -1;
                this.expectedModCount = BuilderSubList.access$getModCount$p$s1462993667((BuilderSubList<Object>)this.list);
            }
            
            @Override
            public void remove() {
                this.checkForComodification();
                if (this.lastIndex == -1) {
                    final int n = 0;
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                this.list.remove(this.lastIndex);
                this.index = this.lastIndex;
                this.lastIndex = -1;
                this.expectedModCount = BuilderSubList.access$getModCount$p$s1462993667((BuilderSubList<Object>)this.list);
            }
            
            private final void checkForComodification() {
                if (ListBuilder.access$getModCount$p$s-2084097795(BuilderSubList.access$getRoot$p((BuilderSubList<Object>)this.list)) != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }
}
