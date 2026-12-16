// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public enum PrimitiveType
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Name typeName;
    @NotNull
    private final Name arrayTypeName;
    @NotNull
    private final Lazy typeFqName$delegate;
    @NotNull
    private final Lazy arrayTypeFqName$delegate;
    @JvmField
    @NotNull
    public static final Set<PrimitiveType> NUMBER_TYPES;
    
    BOOLEAN("Boolean"), 
    CHAR("Char"), 
    BYTE("Byte"), 
    SHORT("Short"), 
    INT("Int"), 
    FLOAT("Float"), 
    LONG("Long"), 
    DOUBLE("Double");
    
    private static final /* synthetic */ PrimitiveType[] $VALUES;
    
    private PrimitiveType(final String typeName) {
        final Name identifier = Name.identifier(typeName);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        this.typeName = identifier;
        final Name identifier2 = Name.identifier(typeName + "Array");
        Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
        this.arrayTypeName = identifier2;
        this.typeFqName$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new PrimitiveType$$Lambda$0(this));
        this.arrayTypeFqName$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new PrimitiveType$$Lambda$1(this));
    }
    
    @NotNull
    public final Name getTypeName() {
        return this.typeName;
    }
    
    @NotNull
    public final Name getArrayTypeName() {
        return this.arrayTypeName;
    }
    
    @NotNull
    public final FqName getTypeFqName() {
        final FqName value = this.typeFqName$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
    
    @NotNull
    public final FqName getArrayTypeFqName() {
        final FqName value = this.arrayTypeFqName$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
    
    private static final FqName typeFqName_delegate$lambda$0(final PrimitiveType this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(this$0.typeName);
    }
    
    private static final FqName arrayTypeFqName_delegate$lambda$1(final PrimitiveType this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(this$0.arrayTypeName);
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])PrimitiveType.$VALUES);
        Companion = new Companion(null);
        NUMBER_TYPES = SetsKt__SetsKt.setOf(new PrimitiveType[] { PrimitiveType.CHAR, PrimitiveType.BYTE, PrimitiveType.SHORT, PrimitiveType.INT, PrimitiveType.FLOAT, PrimitiveType.LONG, PrimitiveType.DOUBLE });
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
