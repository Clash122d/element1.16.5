// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\noverridingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1628#2,3:85\n855#2,2:88\n*S KotlinDebug\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n*L\n40#1:85,3\n72#1:88,2\n*E\n" })
public final class OverridingUtilsKt
{
    @NotNull
    public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(@NotNull final Collection<? extends H> $this$selectMostSpecificInEachOverridableGroup, @NotNull final Function1<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        Intrinsics.checkNotNullParameter($this$selectMostSpecificInEachOverridableGroup, "<this>");
        Intrinsics.checkNotNullParameter(descriptorByHandle, "descriptorByHandle");
        if ($this$selectMostSpecificInEachOverridableGroup.size() <= 1) {
            return (Collection<H>)$this$selectMostSpecificInEachOverridableGroup;
        }
        final LinkedList queue = new LinkedList((Collection<? extends E>)$this$selectMostSpecificInEachOverridableGroup);
        final SmartSet result = SmartSet.Companion.create();
        while (!queue.isEmpty()) {
            final Object nextHandle = CollectionsKt___CollectionsKt.first((List<?>)queue);
            final SmartSet conflictedHandles = SmartSet.Companion.create();
            final Collection<Object> membersOverridableInBothWays = OverridingUtil.extractMembersOverridableInBothWays(nextHandle, queue, (Function1<Object, CallableDescriptor>)descriptorByHandle, new OverridingUtilsKt$$Lambda$1(conflictedHandles));
            Intrinsics.checkNotNullExpressionValue(membersOverridableInBothWays, "extractMembersOverridableInBothWays(...)");
            final Collection overridableGroup = membersOverridableInBothWays;
            if (overridableGroup.size() == 1 && conflictedHandles.isEmpty()) {
                final SmartSet set = result;
                final Object single = CollectionsKt___CollectionsKt.single((Iterable<?>)overridableGroup);
                Intrinsics.checkNotNullExpressionValue(single, "single(...)");
                set.add(single);
            }
            else {
                final Object mostSpecific = OverridingUtil.selectMostSpecificMember(overridableGroup, (Function1<H, CallableDescriptor>)descriptorByHandle);
                final CallableDescriptor mostSpecificDescriptor = descriptorByHandle.invoke(mostSpecific);
                final Iterable $this$filterNotTo$iv = overridableGroup;
                final int $i$f$filterNotTo = 0;
                for (final Object it : $this$filterNotTo$iv) {
                    final Object element$iv = it;
                    final int n = 0;
                    final CallableDescriptor a = mostSpecificDescriptor;
                    Intrinsics.checkNotNull(it);
                    if (!OverridingUtil.isMoreSpecific(a, descriptorByHandle.invoke(it))) {
                        conflictedHandles.add(element$iv);
                    }
                }
                final Collection collection = conflictedHandles;
                if (!conflictedHandles.isEmpty()) {
                    result.addAll(conflictedHandles);
                }
                result.add(mostSpecific);
            }
        }
        return result;
    }
    
    private static final Unit selectMostSpecificInEachOverridableGroup$lambda$2(final SmartSet $conflictedHandles, final Object it) {
        Intrinsics.checkNotNullParameter($conflictedHandles, "$conflictedHandles");
        Intrinsics.checkNotNull(it);
        $conflictedHandles.add(it);
        return Unit.INSTANCE;
    }
}
