// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Iterator;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import java.util.List;

public final class JvmNameResolverKt
{
    @NotNull
    public static final List<JvmProtoBuf.StringTableTypes.Record> toExpandedRecordsList(@NotNull final List<JvmProtoBuf.StringTableTypes.Record> $this$toExpandedRecordsList) {
        Intrinsics.checkNotNullParameter($this$toExpandedRecordsList, "<this>");
        final ArrayList list;
        final ArrayList list2 = list = new ArrayList();
        final int n = 0;
        list.ensureCapacity($this$toExpandedRecordsList.size());
        for (final JvmProtoBuf.StringTableTypes.Record record : $this$toExpandedRecordsList) {
            for (int range = record.getRange(), i = 0; i < range; ++i) {
                final int it = i;
                final int n2 = 0;
                list.add(record);
            }
        }
        list.trimToSize();
        return list2;
    }
}
