// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.util;

import com.sekwah.advancedportals.shadowed.inject.internal.asm.$AnnotationVisitor;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$FieldVisitor;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$Label;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$MethodVisitor;
import java.lang.reflect.Constructor;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$Type;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.lang.reflect.Member;
import java.io.InputStream;
import java.io.IOException;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$ClassVisitor;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$ClassReader;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import java.util.Map;

final class LineNumbers
{
    private static final int ASM_API_LEVEL = 589824;
    private final Class<?> type;
    private final Map<String, Integer> lines;
    private String source;
    private int firstLine;
    
    public LineNumbers(final Class<?> type) throws IOException {
        this.lines = (Map<String, Integer>)Maps.newHashMap();
        this.firstLine = Integer.MAX_VALUE;
        this.type = type;
        if (!type.isArray()) {
            InputStream in = null;
            try {
                final String replace = type.getName().replace('.', '/');
                in = type.getResourceAsStream(new StringBuilder(7 + String.valueOf(replace).length()).append("/").append(replace).append(".class").toString());
            }
            catch (final IllegalStateException ex) {}
            if (in != null) {
                try {
                    new $ClassReader(in).accept(new LineNumberReader(), 4);
                }
                catch (final UnsupportedOperationException ex2) {}
                finally {
                    try {
                        in.close();
                    }
                    catch (final IOException ex3) {}
                }
            }
        }
    }
    
    public String getSource() {
        return this.source;
    }
    
    public Integer getLineNumber(final Member member) {
        Preconditions.checkArgument(this.type == member.getDeclaringClass(), "Member %s belongs to %s, not %s", member, member.getDeclaringClass(), this.type);
        return this.lines.get(this.memberKey(member));
    }
    
    public int getFirstLine() {
        return (this.firstLine == Integer.MAX_VALUE) ? 1 : this.firstLine;
    }
    
    private String memberKey(final Member member) {
        Preconditions.checkNotNull(member, (Object)"member");
        if (member instanceof Field) {
            return member.getName();
        }
        if (member instanceof Method) {
            final String value = String.valueOf(member.getName());
            final String value2 = String.valueOf($Type.getMethodDescriptor((Method)member));
            return (value2.length() != 0) ? value.concat(value2) : new String(value);
        }
        if (member instanceof Constructor) {
            final StringBuilder sb = new StringBuilder().append("<init>(");
            for (final Class<?> param : ((Constructor)member).getParameterTypes()) {
                sb.append($Type.getDescriptor(param));
            }
            return sb.append(")V").toString();
        }
        final String value3 = String.valueOf(member.getClass());
        throw new IllegalArgumentException(new StringBuilder(45 + String.valueOf(value3).length()).append("Unsupported implementation class for Member, ").append(value3).toString());
    }
    
    private class LineNumberReader extends $ClassVisitor
    {
        private int line;
        private String pendingMethod;
        private String name;
        
        LineNumberReader() {
            super(589824);
            this.line = -1;
        }
        
        @Override
        public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
            this.name = name;
        }
        
        @Override
        public $MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            if ((access & 0x2) != 0x0) {
                return null;
            }
            final String value = String.valueOf(name);
            final String value2 = String.valueOf(desc);
            this.pendingMethod = ((value2.length() != 0) ? value.concat(value2) : new String(value));
            this.line = -1;
            return new LineNumberMethodVisitor();
        }
        
        @Override
        public void visitSource(final String source, final String debug) {
            LineNumbers.this.source = source;
        }
        
        public void visitLineNumber(final int line, final $Label start) {
            if (line < LineNumbers.this.firstLine) {
                LineNumbers.this.firstLine = line;
            }
            this.line = line;
            if (this.pendingMethod != null) {
                LineNumbers.this.lines.put(this.pendingMethod, line);
                this.pendingMethod = null;
            }
        }
        
        @Override
        public $FieldVisitor visitField(final int access, final String name, final String desc, final String signature, final Object value) {
            return null;
        }
        
        @Override
        public $AnnotationVisitor visitAnnotation(final String desc, final boolean visible) {
            return new LineNumberAnnotationVisitor();
        }
        
        public $AnnotationVisitor visitParameterAnnotation(final int parameter, final String desc, final boolean visible) {
            return new LineNumberAnnotationVisitor();
        }
        
        class LineNumberMethodVisitor extends $MethodVisitor
        {
            LineNumberMethodVisitor() {
                super(589824);
            }
            
            @Override
            public $AnnotationVisitor visitAnnotation(final String desc, final boolean visible) {
                return new LineNumberAnnotationVisitor();
            }
            
            @Override
            public $AnnotationVisitor visitAnnotationDefault() {
                return new LineNumberAnnotationVisitor();
            }
            
            @Override
            public void visitFieldInsn(final int opcode, final String owner, final String name, final String desc) {
                if (opcode == 181 && LineNumberReader.this.name.equals(owner) && !LineNumbers.this.lines.containsKey(name) && LineNumberReader.this.line != -1) {
                    LineNumbers.this.lines.put(name, LineNumberReader.this.line);
                }
            }
            
            @Override
            public void visitLineNumber(final int line, final $Label start) {
                LineNumberReader.this.visitLineNumber(line, start);
            }
        }
        
        class LineNumberAnnotationVisitor extends $AnnotationVisitor
        {
            LineNumberAnnotationVisitor(final LineNumberReader this$1) {
                super(589824);
            }
            
            @Override
            public $AnnotationVisitor visitAnnotation(final String name, final String desc) {
                return this;
            }
            
            @Override
            public $AnnotationVisitor visitArray(final String name) {
                return this;
            }
            
            public void visitLocalVariable(final String name, final String desc, final String signature, final $Label start, final $Label end, final int index) {
            }
        }
    }
}
