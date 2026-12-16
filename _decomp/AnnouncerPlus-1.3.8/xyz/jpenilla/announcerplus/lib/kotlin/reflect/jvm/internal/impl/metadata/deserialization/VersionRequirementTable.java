// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class VersionRequirementTable
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<ProtoBuf.VersionRequirement> infos;
    @NotNull
    private static final VersionRequirementTable EMPTY;
    
    private VersionRequirementTable(final List<ProtoBuf.VersionRequirement> infos) {
        this.infos = infos;
    }
    
    public static final /* synthetic */ VersionRequirementTable access$getEMPTY$cp() {
        return VersionRequirementTable.EMPTY;
    }
    
    static {
        Companion = new Companion(null);
        EMPTY = new VersionRequirementTable(CollectionsKt__CollectionsKt.emptyList());
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final VersionRequirementTable getEMPTY() {
            return VersionRequirementTable.access$getEMPTY$cp();
        }
        
        @NotNull
        public final VersionRequirementTable create(@NotNull final ProtoBuf.VersionRequirementTable table) {
            Intrinsics.checkNotNullParameter(table, "table");
            VersionRequirementTable empty;
            if (table.getRequirementCount() == 0) {
                empty = this.getEMPTY();
            }
            else {
                final List<ProtoBuf.VersionRequirement> requirementList;
                empty = new VersionRequirementTable(requirementList, null);
                requirementList = table.getRequirementList();
                Intrinsics.checkNotNullExpressionValue(requirementList, "getRequirementList(...)");
            }
            return empty;
        }
    }
}
