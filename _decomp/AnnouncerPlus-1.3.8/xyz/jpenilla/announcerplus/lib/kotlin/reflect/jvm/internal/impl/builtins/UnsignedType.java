// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;

public enum UnsignedType
{
    @NotNull
    private final ClassId classId;
    @NotNull
    private final Name typeName;
    @NotNull
    private final ClassId arrayClassId;
    
    UBYTE(ClassId.Companion.fromString$default(ClassId.Companion, "xyz/jpenilla/announcerplus/lib/kotlin/UByte", false, 2, null)), 
    USHORT(ClassId.Companion.fromString$default(ClassId.Companion, "xyz/jpenilla/announcerplus/lib/kotlin/UShort", false, 2, null)), 
    UINT(ClassId.Companion.fromString$default(ClassId.Companion, "xyz/jpenilla/announcerplus/lib/kotlin/UInt", false, 2, null)), 
    ULONG(ClassId.Companion.fromString$default(ClassId.Companion, "xyz/jpenilla/announcerplus/lib/kotlin/ULong", false, 2, null));
    
    private static final /* synthetic */ UnsignedType[] $VALUES;
    
    private UnsignedType(final ClassId classId) {
        this.classId = classId;
        this.typeName = this.classId.getShortClassName();
        final FqName packageFqName = this.classId.getPackageFqName();
        final Name identifier = Name.identifier(this.typeName.asString() + "Array");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        this.arrayClassId = new ClassId(packageFqName, identifier);
    }
    
    @NotNull
    public final ClassId getClassId() {
        return this.classId;
    }
    
    @NotNull
    public final Name getTypeName() {
        return this.typeName;
    }
    
    @NotNull
    public final ClassId getArrayClassId() {
        return this.arrayClassId;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])UnsignedType.$VALUES);
    }
}
