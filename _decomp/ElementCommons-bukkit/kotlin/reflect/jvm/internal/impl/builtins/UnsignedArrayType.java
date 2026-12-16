// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public enum UnsignedArrayType
{
    @NotNull
    private final ClassId classId;
    @NotNull
    private final Name typeName;
    
    UBYTEARRAY(ClassId.Companion.fromString$default(ClassId.Companion, "kotlin/UByteArray", false, 2, null)), 
    USHORTARRAY(ClassId.Companion.fromString$default(ClassId.Companion, "kotlin/UShortArray", false, 2, null)), 
    UINTARRAY(ClassId.Companion.fromString$default(ClassId.Companion, "kotlin/UIntArray", false, 2, null)), 
    ULONGARRAY(ClassId.Companion.fromString$default(ClassId.Companion, "kotlin/ULongArray", false, 2, null));
    
    private static final /* synthetic */ UnsignedArrayType[] $VALUES;
    
    private UnsignedArrayType(final ClassId classId) {
        this.classId = classId;
        this.typeName = this.classId.getShortClassName();
    }
    
    @NotNull
    public final Name getTypeName() {
        return this.typeName;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])UnsignedArrayType.$VALUES);
    }
}
