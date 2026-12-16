// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree;

import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public interface HierarchyInfoProvider<T>
{
    String getNamespace();
    
    @Nullable
    String resolveField(final String p0, final String p1, @Nullable final String p2);
    
    @Nullable
    String resolveMethod(final String p0, final String p1, @Nullable final String p2);
    
    @Nullable
    T getMethodHierarchy(final String p0, final String p1, @Nullable final String p2);
    
    @Nullable
    default T getMethodHierarchy(final MappingTreeView.MethodMappingView method) {
        final int nsId = method.getTree().getNamespaceId(this.getNamespace());
        if (nsId == -2) {
            throw new IllegalArgumentException("disassociated namespace");
        }
        final String owner = method.getOwner().getName(nsId);
        final String name = method.getName(nsId);
        final String desc = method.getDesc(nsId);
        if (owner == null || name == null) {
            return null;
        }
        return this.getMethodHierarchy(owner, name, desc);
    }
    
    int getHierarchySize(final T p0);
    
    Collection<? extends MappingTreeView.MethodMappingView> getHierarchyMethods(final T p0, final MappingTreeView p1);
    
    default Collection<? extends MappingTree.MethodMapping> getHierarchyMethods(final T hierarchy, final MappingTree tree) {
        return (Collection<? extends MappingTree.MethodMapping>)this.getHierarchyMethods(hierarchy, (MappingTreeView)tree);
    }
}
