// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.kotlin.Triple;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class NameResolverImpl implements NameResolver
{
    @NotNull
    private final ProtoBuf.StringTable strings;
    @NotNull
    private final ProtoBuf.QualifiedNameTable qualifiedNames;
    
    public NameResolverImpl(@NotNull final ProtoBuf.StringTable strings, @NotNull final ProtoBuf.QualifiedNameTable qualifiedNames) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(qualifiedNames, "qualifiedNames");
        this.strings = strings;
        this.qualifiedNames = qualifiedNames;
    }
    
    @NotNull
    @Override
    public String getString(final int index) {
        final String string = this.strings.getString(index);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
    
    @NotNull
    @Override
    public String getQualifiedClassName(final int index) {
        final Triple<List<String>, List<String>, Boolean> traverseIds = this.traverseIds(index);
        final List packageFqNameSegments = traverseIds.component1();
        final List relativeClassNameSegments = traverseIds.component2();
        final String className = CollectionsKt___CollectionsKt.joinToString$default(relativeClassNameSegments, ".", null, null, 0, null, null, 62, null);
        return packageFqNameSegments.isEmpty() ? className : (CollectionsKt___CollectionsKt.joinToString$default(packageFqNameSegments, "/", null, null, 0, null, null, 62, null) + '/' + className);
    }
    
    @Override
    public boolean isLocalClassName(final int index) {
        return this.traverseIds(index).getThird();
    }
    
    private final Triple<List<String>, List<String>, Boolean> traverseIds(final int startingIndex) {
        int index = startingIndex;
        final LinkedList packageNameSegments = new LinkedList();
        final LinkedList relativeClassNameSegments = new LinkedList();
        boolean local = false;
        while (index != -1) {
            final ProtoBuf.QualifiedNameTable.QualifiedName proto = this.qualifiedNames.getQualifiedName(index);
            final String shortName = this.strings.getString(proto.getShortName());
            final ProtoBuf.QualifiedNameTable.QualifiedName.Kind kind = proto.getKind();
            Intrinsics.checkNotNull(kind);
            switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1: {
                    relativeClassNameSegments.addFirst(shortName);
                    break;
                }
                case 2: {
                    packageNameSegments.addFirst(shortName);
                    break;
                }
                case 3: {
                    relativeClassNameSegments.addFirst(shortName);
                    local = true;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            index = proto.getParentQualifiedName();
        }
        return new Triple<List<String>, List<String>, Boolean>(packageNameSegments, relativeClassNameSegments, local);
    }
}
