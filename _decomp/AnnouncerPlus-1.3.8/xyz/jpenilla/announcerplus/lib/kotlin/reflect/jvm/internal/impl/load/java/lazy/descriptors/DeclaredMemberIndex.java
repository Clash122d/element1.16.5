// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;

public interface DeclaredMemberIndex
{
    @NotNull
    Collection<JavaMethod> findMethodsByName(@NotNull final Name p0);
    
    @NotNull
    Set<Name> getMethodNames();
    
    @Nullable
    JavaField findFieldByName(@NotNull final Name p0);
    
    @NotNull
    Set<Name> getFieldNames();
    
    @NotNull
    Set<Name> getRecordComponentNames();
    
    @Nullable
    JavaRecordComponent findRecordComponentByName(@NotNull final Name p0);
    
    public static final class Empty implements DeclaredMemberIndex
    {
        @NotNull
        public static final Empty INSTANCE;
        
        private Empty() {
        }
        
        @NotNull
        @Override
        public List<JavaMethod> findMethodsByName(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Set<Name> getMethodNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        @Nullable
        @Override
        public JavaField findFieldByName(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }
        
        @NotNull
        @Override
        public Set<Name> getFieldNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        @NotNull
        @Override
        public Set<Name> getRecordComponentNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        @Nullable
        @Override
        public JavaRecordComponent findRecordComponentByName(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }
        
        static {
            INSTANCE = new Empty();
        }
    }
}
