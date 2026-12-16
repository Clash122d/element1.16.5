// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.BlockNBTComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 3 }, bv = { 1, 0, 3 }, k = 2, xi = 48, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002¨\u0006\u0005" }, d2 = { "component1", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/BlockNBTComponent$WorldPos$Coordinate;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/BlockNBTComponent$WorldPos;", "component2", "component3", "adventure-extra-kotlin" })
public final class NBTComponentExtensionsKt
{
    @NotNull
    public static final BlockNBTComponent.WorldPos.Coordinate component1(@NotNull final BlockNBTComponent.WorldPos $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        final BlockNBTComponent.WorldPos.Coordinate x = $this$component1.x();
        Intrinsics.checkNotNullExpressionValue(x, "x()");
        return x;
    }
    
    @NotNull
    public static final BlockNBTComponent.WorldPos.Coordinate component2(@NotNull final BlockNBTComponent.WorldPos $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        final BlockNBTComponent.WorldPos.Coordinate y = $this$component2.y();
        Intrinsics.checkNotNullExpressionValue(y, "y()");
        return y;
    }
    
    @NotNull
    public static final BlockNBTComponent.WorldPos.Coordinate component3(@NotNull final BlockNBTComponent.WorldPos $this$component3) {
        Intrinsics.checkNotNullParameter($this$component3, "<this>");
        final BlockNBTComponent.WorldPos.Coordinate z = $this$component3.z();
        Intrinsics.checkNotNullExpressionValue(z, "z()");
        return z;
    }
}
