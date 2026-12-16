// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.ProgressionUtilKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class ClassMapperLite
{
    @NotNull
    public static final ClassMapperLite INSTANCE;
    @NotNull
    private static final String kotlin;
    @NotNull
    private static final Map<String, String> map;
    
    private ClassMapperLite() {
    }
    
    @JvmStatic
    @NotNull
    public static final String mapClass(@NotNull final String classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        String string;
        if ((string = ClassMapperLite.map.get(classId)) == null) {
            string = 'L' + StringsKt__StringsJVMKt.replace$default(classId, '.', '$', false, 4, null) + ';';
        }
        return string;
    }
    
    private static final void map$lambda$0$add(final Map<String, String> $this_apply, final String kotlinSimpleName, final String javaInternalName) {
        $this_apply.put(ClassMapperLite.kotlin + '/' + kotlinSimpleName, 'L' + javaInternalName + ';');
    }
    
    static {
        INSTANCE = new ClassMapperLite();
        kotlin = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf(new Character[] { 'k', 'o', 't', 'l', 'i', 'n' }), "", null, null, 0, null, null, 62, null);
        final Map $this$map_u24lambda_u240;
        final Map map2 = $this$map_u24lambda_u240 = new LinkedHashMap();
        final int n = 0;
        final List primitives = CollectionsKt__CollectionsKt.listOf(new String[] { "Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D" });
        final int end = primitives.size() - 1;
        int i = 0;
        final int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, end, 2);
        if (i <= progressionLastElement) {
            while (true) {
                $this$map_u24lambda_u240.put(ClassMapperLite.kotlin + '/' + primitives.get(i), primitives.get(i + 1));
                $this$map_u24lambda_u240.put(ClassMapperLite.kotlin + '/' + primitives.get(i) + "Array", '[' + primitives.get(i + 1));
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
            }
        }
        $this$map_u24lambda_u240.put(ClassMapperLite.kotlin + "/Unit", "V");
        map$lambda$0$add($this$map_u24lambda_u240, "Any", "java/lang/Object");
        map$lambda$0$add($this$map_u24lambda_u240, "Nothing", "java/lang/Void");
        map$lambda$0$add($this$map_u24lambda_u240, "Annotation", "java/lang/annotation/Annotation");
        for (final String klass : CollectionsKt__CollectionsKt.listOf(new String[] { "String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum" })) {
            map$lambda$0$add($this$map_u24lambda_u240, klass, "java/lang/" + klass);
        }
        for (final String klass : CollectionsKt__CollectionsKt.listOf(new String[] { "Iterator", "Collection", "List", "Set", "Map", "ListIterator" })) {
            map$lambda$0$add($this$map_u24lambda_u240, "collections/" + klass, "java/util/" + klass);
            map$lambda$0$add($this$map_u24lambda_u240, "collections/Mutable" + klass, "java/util/" + klass);
        }
        map$lambda$0$add($this$map_u24lambda_u240, "collections/Iterable", "java/lang/Iterable");
        map$lambda$0$add($this$map_u24lambda_u240, "collections/MutableIterable", "java/lang/Iterable");
        map$lambda$0$add($this$map_u24lambda_u240, "collections/Map.Entry", "java/util/Map$Entry");
        map$lambda$0$add($this$map_u24lambda_u240, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int j = 0; j < 23; ++j) {
            map$lambda$0$add($this$map_u24lambda_u240, "Function" + j, ClassMapperLite.kotlin + "/jvm/functions/Function" + j);
            map$lambda$0$add($this$map_u24lambda_u240, "reflect/KFunction" + j, ClassMapperLite.kotlin + "/reflect/KFunction");
        }
        for (final String klass : CollectionsKt__CollectionsKt.listOf(new String[] { "Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum" })) {
            map$lambda$0$add($this$map_u24lambda_u240, klass + ".Companion", ClassMapperLite.kotlin + "/jvm/internal/" + klass + "CompanionObject");
        }
        map = map2;
    }
}
