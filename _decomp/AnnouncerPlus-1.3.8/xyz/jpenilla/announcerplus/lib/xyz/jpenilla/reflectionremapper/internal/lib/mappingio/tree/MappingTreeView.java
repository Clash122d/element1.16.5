// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree;

import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public interface MappingTreeView
{
    public static final int SRC_NAMESPACE_ID = -1;
    public static final int MIN_NAMESPACE_ID = -1;
    public static final int NULL_NAMESPACE_ID = -2;
    
    @Nullable
    String getSrcNamespace();
    
    List<String> getDstNamespaces();
    
    default int getMaxNamespaceId() {
        return this.getDstNamespaces().size();
    }
    
    default int getMinNamespaceId() {
        return -1;
    }
    
    default int getNamespaceId(final String namespace) {
        if (namespace.equals(this.getSrcNamespace())) {
            return -1;
        }
        final int ret = this.getDstNamespaces().indexOf(namespace);
        return (ret >= 0) ? ret : -2;
    }
    
    default String getNamespaceName(final int id) {
        if (id < 0) {
            return this.getSrcNamespace();
        }
        return this.getDstNamespaces().get(id);
    }
    
    List<? extends MetadataEntryView> getMetadata();
    
    List<? extends MetadataEntryView> getMetadata(final String p0);
    
    Collection<? extends ClassMappingView> getClasses();
    
    @Nullable
    ClassMappingView getClass(final String p0);
    
    @Nullable
    default ClassMappingView getClass(final String name, final int namespace) {
        if (namespace < 0) {
            return this.getClass(name);
        }
        for (final ClassMappingView cls : this.getClasses()) {
            if (name.equals(cls.getDstName(namespace))) {
                return cls;
            }
        }
        return null;
    }
    
    @Nullable
    default FieldMappingView getField(final String srcClsName, final String srcName, @Nullable final String srcDesc) {
        final ClassMappingView owner = this.getClass(srcClsName);
        return (owner != null) ? owner.getField(srcName, srcDesc) : null;
    }
    
    @Nullable
    default FieldMappingView getField(final String clsName, final String name, @Nullable final String desc, final int namespace) {
        final ClassMappingView owner = this.getClass(clsName, namespace);
        return (owner != null) ? owner.getField(name, desc, namespace) : null;
    }
    
    @Nullable
    default MethodMappingView getMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc) {
        final ClassMappingView owner = this.getClass(srcClsName);
        return (owner != null) ? owner.getMethod(srcName, srcDesc) : null;
    }
    
    @Nullable
    default MethodMappingView getMethod(final String clsName, final String name, @Nullable final String desc, final int namespace) {
        final ClassMappingView owner = this.getClass(clsName, namespace);
        return (owner != null) ? owner.getMethod(name, desc, namespace) : null;
    }
    
    default void accept(final MappingVisitor visitor) throws IOException {
        this.accept(visitor, VisitOrder.createByInputOrder());
    }
    
    void accept(final MappingVisitor p0, final VisitOrder p1) throws IOException;
    
    default String mapClassName(final String name, final int namespace) {
        return this.mapClassName(name, -1, namespace);
    }
    
    default String mapClassName(final String name, final int srcNamespace, final int dstNamespace) {
        assert name.indexOf(46) < 0;
        if (srcNamespace == dstNamespace) {
            return name;
        }
        final ClassMappingView cls = this.getClass(name, srcNamespace);
        if (cls == null) {
            return name;
        }
        final String ret = cls.getName(dstNamespace);
        return (ret != null) ? ret : name;
    }
    
    default String mapDesc(final CharSequence desc, final int namespace) {
        return this.mapDesc(desc, 0, desc.length(), -1, namespace);
    }
    
    default String mapDesc(final CharSequence desc, final int srcNamespace, final int dstNamespace) {
        return this.mapDesc(desc, 0, desc.length(), srcNamespace, dstNamespace);
    }
    
    default String mapDesc(final CharSequence desc, final int start, final int end, final int namespace) {
        return this.mapDesc(desc, start, end, -1, namespace);
    }
    
    default String mapDesc(final CharSequence desc, final int start, final int end, final int srcNamespace, final int dstNamespace) {
        if (srcNamespace == dstNamespace) {
            return desc.subSequence(start, end).toString();
        }
        StringBuilder ret = null;
        int copyOffset = start;
        int idEnd = 0;
        for (int offset = start; offset < end; offset = idEnd + 1) {
            char c = desc.charAt(offset++);
            if (c == 'L') {
                for (idEnd = offset; idEnd < end; ++idEnd) {
                    c = desc.charAt(idEnd);
                    if (c == ';') {
                        break;
                    }
                }
                if (idEnd >= end) {
                    throw new IllegalArgumentException("invalid descriptor: " + (Object)desc.subSequence(start, end));
                }
                final String cls = desc.subSequence(offset, idEnd).toString();
                final String mappedCls = this.mapClassName(cls, srcNamespace, dstNamespace);
                if (mappedCls != null && !mappedCls.equals(cls)) {
                    if (ret == null) {
                        ret = new StringBuilder(end - start);
                    }
                    ret.append(desc, copyOffset, offset);
                    ret.append(mappedCls);
                    copyOffset = idEnd;
                }
            }
        }
        if (ret == null) {
            return desc.subSequence(start, end).toString();
        }
        ret.append(desc, copyOffset, end);
        return ret.toString();
    }
    
    default static {
        if (MappingTreeView$1.$assertionsDisabled) {}
    }
    
    public interface ElementMappingView
    {
        MappingTreeView getTree();
        
        String getSrcName();
        
        @Nullable
        String getDstName(final int p0);
        
        @Nullable
        default String getName(final int namespace) {
            if (namespace < 0) {
                return this.getSrcName();
            }
            return this.getDstName(namespace);
        }
        
        @Nullable
        default String getName(final String namespace) {
            final int nsId = this.getTree().getNamespaceId(namespace);
            if (nsId == -2) {
                return null;
            }
            return this.getName(nsId);
        }
        
        @Nullable
        String getComment();
    }
    
    public interface ClassMappingView extends ElementMappingView
    {
        Collection<? extends FieldMappingView> getFields();
        
        @Nullable
        FieldMappingView getField(final String p0, @Nullable final String p1);
        
        @Nullable
        default FieldMappingView getField(final String name, @Nullable final String desc, final int namespace) {
            if (namespace < 0) {
                return this.getField(name, desc);
            }
            for (final FieldMappingView field : this.getFields()) {
                if (!name.equals(field.getDstName(namespace))) {
                    continue;
                }
                final String mDesc;
                if (desc != null && (mDesc = field.getDesc(namespace)) != null && !desc.equals(mDesc)) {
                    continue;
                }
                return field;
            }
            return null;
        }
        
        Collection<? extends MethodMappingView> getMethods();
        
        @Nullable
        MethodMappingView getMethod(final String p0, @Nullable final String p1);
        
        @Nullable
        default MethodMappingView getMethod(final String name, @Nullable final String desc, final int namespace) {
            if (namespace < 0) {
                return this.getMethod(name, desc);
            }
            for (final MethodMappingView method : this.getMethods()) {
                if (!name.equals(method.getDstName(namespace))) {
                    continue;
                }
                final String mDesc;
                if (desc != null && (mDesc = method.getDesc(namespace)) != null && !desc.equals(mDesc)) {
                    if (!desc.endsWith(")")) {
                        continue;
                    }
                    if (!mDesc.startsWith(desc)) {
                        continue;
                    }
                }
                return method;
            }
            return null;
        }
    }
    
    public interface MemberMappingView extends ElementMappingView
    {
        ClassMappingView getOwner();
        
        @Nullable
        String getSrcDesc();
        
        @Nullable
        default String getDstDesc(final int namespace) {
            final String srcDesc = this.getSrcDesc();
            return (srcDesc != null) ? this.getTree().mapDesc(srcDesc, namespace) : null;
        }
        
        @Nullable
        default String getDesc(final int namespace) {
            final String srcDesc = this.getSrcDesc();
            if (namespace < 0 || srcDesc == null) {
                return srcDesc;
            }
            return this.getTree().mapDesc(srcDesc, namespace);
        }
        
        @Nullable
        default String getDesc(final String namespace) {
            final int nsId = this.getTree().getNamespaceId(namespace);
            if (nsId == -2) {
                return null;
            }
            return this.getDesc(nsId);
        }
    }
    
    public interface FieldMappingView extends MemberMappingView
    {
    }
    
    public interface MethodMappingView extends MemberMappingView
    {
        Collection<? extends MethodArgMappingView> getArgs();
        
        @Nullable
        MethodArgMappingView getArg(final int p0, final int p1, @Nullable final String p2);
        
        Collection<? extends MethodVarMappingView> getVars();
        
        @Nullable
        MethodVarMappingView getVar(final int p0, final int p1, final int p2, final int p3, @Nullable final String p4);
    }
    
    public interface MethodArgMappingView extends ElementMappingView
    {
        MethodMappingView getMethod();
        
        int getArgPosition();
        
        int getLvIndex();
    }
    
    public interface MethodVarMappingView extends ElementMappingView
    {
        MethodMappingView getMethod();
        
        int getLvtRowIndex();
        
        int getLvIndex();
        
        int getStartOpIdx();
        
        int getEndOpIdx();
    }
    
    public interface MetadataEntryView
    {
        String getKey();
        
        @Nullable
        String getValue();
    }
}
