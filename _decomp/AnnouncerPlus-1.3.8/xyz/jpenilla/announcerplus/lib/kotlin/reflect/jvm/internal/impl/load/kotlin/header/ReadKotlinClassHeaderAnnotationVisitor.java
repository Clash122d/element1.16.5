// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.ArrayList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.HashMap;
import java.security.AccessControlException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.BitEncoding;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;

public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor
{
    private static boolean IGNORE_OLD_METADATA;
    private static final Map<ClassId, KotlinClassHeader.Kind> HEADER_KINDS;
    private int[] metadataVersionArray;
    private String extraString;
    private int extraInt;
    private String packageName;
    private String[] data;
    private String[] strings;
    private String[] incompatibleData;
    private KotlinClassHeader.Kind headerKind;
    private String[] serializedIrFields;
    
    public ReadKotlinClassHeaderAnnotationVisitor() {
        this.metadataVersionArray = null;
        this.extraString = null;
        this.extraInt = 0;
        this.packageName = null;
        this.data = null;
        this.strings = null;
        this.incompatibleData = null;
        this.headerKind = null;
        this.serializedIrFields = null;
    }
    
    @Nullable
    public KotlinClassHeader createHeaderWithDefaultMetadataVersion() {
        return this.createHeader(JvmMetadataVersion.INSTANCE);
    }
    
    @Nullable
    public KotlinClassHeader createHeader(final JvmMetadataVersion metadataVersionFromLanguageVersion) {
        if (this.headerKind == null || this.metadataVersionArray == null) {
            return null;
        }
        final JvmMetadataVersion metadataVersion = new JvmMetadataVersion(this.metadataVersionArray, (this.extraInt & 0x8) != 0x0);
        if (!metadataVersion.isCompatible(metadataVersionFromLanguageVersion)) {
            this.incompatibleData = this.data;
            this.data = null;
        }
        else if (this.shouldHaveData() && this.data == null) {
            return null;
        }
        byte[] serializedIr = null;
        if (this.serializedIrFields != null) {
            serializedIr = BitEncoding.decodeBytes(this.serializedIrFields);
        }
        return new KotlinClassHeader(this.headerKind, metadataVersion, this.data, this.incompatibleData, this.strings, this.extraString, this.extraInt, this.packageName, serializedIr);
    }
    
    private boolean shouldHaveData() {
        return this.headerKind == KotlinClassHeader.Kind.CLASS || this.headerKind == KotlinClassHeader.Kind.FILE_FACADE || this.headerKind == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART;
    }
    
    @Nullable
    @Override
    public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@NotNull final ClassId classId, @NotNull final SourceElement source) {
        if (classId == null) {
            $$$reportNull$$$0(0);
        }
        if (source == null) {
            $$$reportNull$$$0(1);
        }
        final FqName fqName = classId.asSingleFqName();
        if (fqName.equals(JvmAnnotationNames.METADATA_FQ_NAME)) {
            return new KotlinMetadataArgumentVisitor();
        }
        if (fqName.equals(JvmAnnotationNames.SERIALIZED_IR_FQ_NAME)) {
            return new KotlinSerializedIrArgumentVisitor();
        }
        if (ReadKotlinClassHeaderAnnotationVisitor.IGNORE_OLD_METADATA) {
            return null;
        }
        if (this.headerKind != null) {
            return null;
        }
        final KotlinClassHeader.Kind newKind = ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.get(classId);
        if (newKind != null) {
            this.headerKind = newKind;
            return new OldDeprecatedAnnotationArgumentVisitor();
        }
        return null;
    }
    
    @Override
    public void visitEnd() {
    }
    
    static {
        try {
            ReadKotlinClassHeaderAnnotationVisitor.IGNORE_OLD_METADATA = "true".equals(System.getProperty("xyz.jpenilla.announcerplus.lib.kotlin.ignore.old.metadata"));
        }
        catch (final AccessControlException e) {
            ReadKotlinClassHeaderAnnotationVisitor.IGNORE_OLD_METADATA = false;
        }
        (HEADER_KINDS = new HashMap<ClassId, KotlinClassHeader.Kind>()).put(ClassId.topLevel(new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        ReadKotlinClassHeaderAnnotationVisitor.HEADER_KINDS.put(ClassId.topLevel(new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] args = new Object[3];
        switch (n) {
            default: {
                args[0] = "classId";
                break;
            }
            case 1: {
                args[0] = "source";
                break;
            }
        }
        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        args[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format(format, args));
    }
    
    private class KotlinMetadataArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor
    {
        @Override
        public void visit(@Nullable final Name name, @Nullable final Object value) {
            if (name == null) {
                return;
            }
            final String string = name.asString();
            if ("k".equals(string)) {
                if (value instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.headerKind = KotlinClassHeader.Kind.getById((int)value);
                }
            }
            else if ("mv".equals(string)) {
                if (value instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.metadataVersionArray = (int[])value;
                }
            }
            else if ("xs".equals(string)) {
                if (value instanceof String && !((String)value).isEmpty()) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.extraString = (String)value;
                }
            }
            else if ("xi".equals(string)) {
                if (value instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.extraInt = (int)value;
                }
            }
            else if ("pn".equals(string) && value instanceof String && !((String)value).isEmpty()) {
                ReadKotlinClassHeaderAnnotationVisitor.this.packageName = (String)value;
            }
        }
        
        @Override
        public void visitClassLiteral(@Nullable final Name name, @NotNull final ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                $$$reportNull$$$0(0);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(@Nullable final Name name) {
            final String string = (name != null) ? name.asString() : null;
            if ("d1".equals(string)) {
                return this.dataArrayVisitor();
            }
            if ("d2".equals(string)) {
                return this.stringsArrayVisitor();
            }
            return null;
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] result) {
                    if (result == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.data = result;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
                }
            };
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] result) {
                    if (result == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.strings = result;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
                }
            };
        }
        
        @Override
        public void visitEnum(@Nullable final Name name, @NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            if (enumClassId == null) {
                $$$reportNull$$$0(1);
            }
            if (enumEntryName == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@Nullable final Name name, @NotNull final ClassId classId) {
            if (classId == null) {
                $$$reportNull$$$0(3);
            }
            return null;
        }
        
        @Override
        public void visitEnd() {
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "classLiteralValue";
                    break;
                }
                case 1: {
                    args[0] = "enumClassId";
                    break;
                }
                case 2: {
                    args[0] = "enumEntryName";
                    break;
                }
                case 3: {
                    args[0] = "classId";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            switch (n) {
                default: {
                    args[2] = "visitClassLiteral";
                    break;
                }
                case 1:
                case 2: {
                    args[2] = "visitEnum";
                    break;
                }
                case 3: {
                    args[2] = "visitAnnotation";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
    
    private class OldDeprecatedAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor
    {
        @Override
        public void visit(@Nullable final Name name, @Nullable final Object value) {
            if (name == null) {
                return;
            }
            final String string = name.asString();
            if ("version".equals(string)) {
                if (value instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.metadataVersionArray = (int[])value;
                }
            }
            else if ("multifileClassName".equals(string)) {
                ReadKotlinClassHeaderAnnotationVisitor.this.extraString = ((value instanceof String) ? ((String)value) : null);
            }
        }
        
        @Override
        public void visitClassLiteral(@Nullable final Name name, @NotNull final ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                $$$reportNull$$$0(0);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(@Nullable final Name name) {
            final String string = (name != null) ? name.asString() : null;
            if ("data".equals(string) || "filePartClassNames".equals(string)) {
                return this.dataArrayVisitor();
            }
            if ("strings".equals(string)) {
                return this.stringsArrayVisitor();
            }
            return null;
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] data) {
                    if (data == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.data = data;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
                }
            };
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] data) {
                    if (data == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.strings = data;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
                }
            };
        }
        
        @Override
        public void visitEnum(@Nullable final Name name, @NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            if (enumClassId == null) {
                $$$reportNull$$$0(1);
            }
            if (enumEntryName == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@Nullable final Name name, @NotNull final ClassId classId) {
            if (classId == null) {
                $$$reportNull$$$0(3);
            }
            return null;
        }
        
        @Override
        public void visitEnd() {
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "classLiteralValue";
                    break;
                }
                case 1: {
                    args[0] = "enumClassId";
                    break;
                }
                case 2: {
                    args[0] = "enumEntryName";
                    break;
                }
                case 3: {
                    args[0] = "classId";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            switch (n) {
                default: {
                    args[2] = "visitClassLiteral";
                    break;
                }
                case 1:
                case 2: {
                    args[2] = "visitEnum";
                    break;
                }
                case 3: {
                    args[2] = "visitAnnotation";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
    
    private class KotlinSerializedIrArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor
    {
        @Override
        public void visit(@Nullable final Name name, @Nullable final Object value) {
        }
        
        @Override
        public void visitClassLiteral(@Nullable final Name name, @NotNull final ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                $$$reportNull$$$0(0);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(@Nullable final Name name) {
            final String string = (name != null) ? name.asString() : null;
            if ("b".equals(string)) {
                return this.serializedIrArrayVisitor();
            }
            return null;
        }
        
        @NotNull
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor serializedIrArrayVisitor() {
            return new CollectStringArrayAnnotationVisitor() {
                @Override
                protected void visitEnd(@NotNull final String[] result) {
                    if (result == null) {
                        $$$reportNull$$$0(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.serializedIrFields = result;
                }
                
                private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
                }
            };
        }
        
        @Override
        public void visitEnum(@Nullable final Name name, @NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            if (enumClassId == null) {
                $$$reportNull$$$0(1);
            }
            if (enumEntryName == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@Nullable final Name name, @NotNull final ClassId classId) {
            if (classId == null) {
                $$$reportNull$$$0(3);
            }
            return null;
        }
        
        @Override
        public void visitEnd() {
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "classLiteralValue";
                    break;
                }
                case 1: {
                    args[0] = "enumClassId";
                    break;
                }
                case 2: {
                    args[0] = "enumEntryName";
                    break;
                }
                case 3: {
                    args[0] = "classId";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            switch (n) {
                default: {
                    args[2] = "visitClassLiteral";
                    break;
                }
                case 1:
                case 2: {
                    args[2] = "visitEnum";
                    break;
                }
                case 3: {
                    args[2] = "visitAnnotation";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
    
    private abstract static class CollectStringArrayAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    {
        private final List<String> strings;
        
        public CollectStringArrayAnnotationVisitor() {
            this.strings = new ArrayList<String>();
        }
        
        @Override
        public void visit(@Nullable final Object value) {
            if (value instanceof String) {
                this.strings.add((String)value);
            }
        }
        
        @Override
        public void visitEnum(@NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            if (enumClassId == null) {
                $$$reportNull$$$0(0);
            }
            if (enumEntryName == null) {
                $$$reportNull$$$0(1);
            }
        }
        
        @Override
        public void visitClassLiteral(@NotNull final ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@NotNull final ClassId classId) {
            if (classId == null) {
                $$$reportNull$$$0(3);
            }
            return null;
        }
        
        @Override
        public void visitEnd() {
            this.visitEnd(this.strings.toArray(new String[0]));
        }
        
        protected abstract void visitEnd(@NotNull final String[] p0);
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "enumClassId";
                    break;
                }
                case 1: {
                    args[0] = "enumEntryName";
                    break;
                }
                case 2: {
                    args[0] = "classLiteralValue";
                    break;
                }
                case 3: {
                    args[0] = "classId";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            switch (n) {
                default: {
                    args[2] = "visitEnum";
                    break;
                }
                case 2: {
                    args[2] = "visitClassLiteral";
                    break;
                }
                case 3: {
                    args[2] = "visitAnnotation";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
}
