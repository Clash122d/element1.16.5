// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SpreadBuilder;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.lang.reflect.Member;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 #*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\b\u001c\u001d\u001e\u001f !\"#B5\b\u0004\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0004R\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0007$%&'()*¨\u0006+" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "M", "Ljava/lang/reflect/Member;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "member", "returnType", "Ljava/lang/reflect/Type;", "instanceClass", "Ljava/lang/Class;", "valueParameterTypes", "", "<init>", "(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V", "getMember", "()Ljava/lang/reflect/Member;", "Ljava/lang/reflect/Member;", "getReturnType", "()Ljava/lang/reflect/Type;", "getInstanceClass", "()Ljava/lang/Class;", "parameterTypes", "", "getParameterTypes", "()Ljava/util/List;", "checkObjectInstance", "", "obj", "", "Constructor", "BoundConstructor", "AccessorForHiddenConstructor", "AccessorForHiddenBoundConstructor", "Method", "FieldGetter", "FieldSetter", "Companion", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$BoundConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Constructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n1#2:266\n*E\n" })
public abstract class CallerImpl<M extends Member> implements Caller<M>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final M member;
    @NotNull
    private final Type returnType;
    @Nullable
    private final Class<?> instanceClass;
    @NotNull
    private final List<Type> parameterTypes;
    
    private CallerImpl(final M member, final Type returnType, final Class<?> instanceClass, final Type[] valueParameterTypes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   java/lang/Object.<init>:()V
        //     4: aload_0         /* this */
        //     5: aload_1         /* member */
        //     6: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl.member:Ljava/lang/reflect/Member;
        //     9: aload_0         /* this */
        //    10: aload_2         /* returnType */
        //    11: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl.returnType:Ljava/lang/reflect/Type;
        //    14: aload_0         /* this */
        //    15: aload_3         /* instanceClass */
        //    16: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl.instanceClass:Ljava/lang/Class;
        //    19: aload_0         /* this */
        //    20: aload_0         /* this */
        //    21: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl.instanceClass:Ljava/lang/Class;
        //    24: dup            
        //    25: ifnull          83
        //    28: astore          5
        //    30: astore          8
        //    32: iconst_0       
        //    33: istore          $i$a$-let-CallerImpl$parameterTypes$1
        //    35: new             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder;
        //    38: dup            
        //    39: iconst_2       
        //    40: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.<init>:(I)V
        //    43: astore          7
        //    45: aload           7
        //    47: aload           it
        //    49: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.add:(Ljava/lang/Object;)V
        //    52: aload           7
        //    54: aload           valueParameterTypes
        //    56: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.addSpread:(Ljava/lang/Object;)V
        //    59: aload           7
        //    61: aload           7
        //    63: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.size:()I
        //    66: anewarray       Ljava/lang/reflect/Type;
        //    69: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    75: aload           8
        //    77: swap           
        //    78: nop            
        //    79: dup            
        //    80: ifnonnull       89
        //    83: pop            
        //    84: aload           valueParameterTypes
        //    86: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.toList:([Ljava/lang/Object;)Ljava/util/List;
        //    89: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl.parameterTypes:Ljava/util/List;
        //    92: return         
        //    Signature:
        //  (TM;Ljava/lang/reflect/Type;Ljava/lang/Class<*>;[Ljava/lang/reflect/Type;)V
        //    StackMapTable: 00 02 FF 00 53 00 05 00 00 00 00 07 00 80 00 02 07 00 02 07 00 05 FF 00 05 00 00 00 02 07 00 02 07 00 87
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public final M getMember() {
        return this.member;
    }
    
    @NotNull
    @Override
    public final Type getReturnType() {
        return this.returnType;
    }
    
    @Nullable
    public final Class<?> getInstanceClass() {
        return this.instanceClass;
    }
    
    @NotNull
    @Override
    public List<Type> getParameterTypes() {
        return this.parameterTypes;
    }
    
    protected final void checkObjectInstance(@Nullable final Object obj) {
        if (obj == null || !this.member.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }
    
    public void checkArguments(@NotNull final Object[] args) {
        DefaultImpls.checkArguments((Caller<? extends Member>)this, args);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Constructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class Constructor extends CallerImpl<java.lang.reflect.Constructor<?>>
    {
        public Constructor(@NotNull final java.lang.reflect.Constructor<?> constructor) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "constructor"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: aload_1         /* constructor */
            //     8: checkcast       Ljava/lang/reflect/Member;
            //    11: aload_1         /* constructor */
            //    12: invokevirtual   java/lang/reflect/Constructor.getDeclaringClass:()Ljava/lang/Class;
            //    15: dup            
            //    16: ldc             "getDeclaringClass(...)"
            //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    21: checkcast       Ljava/lang/reflect/Type;
            //    24: aload_1         /* constructor */
            //    25: invokevirtual   java/lang/reflect/Constructor.getDeclaringClass:()Ljava/lang/Class;
            //    28: astore_2       
            //    29: astore          7
            //    31: astore          6
            //    33: astore          5
            //    35: iconst_0       
            //    36: istore_3        /* $i$a$-let-CallerImpl$Constructor$1 */
            //    37: aload_2         /* klass */
            //    38: invokevirtual   java/lang/Class.getDeclaringClass:()Ljava/lang/Class;
            //    41: astore          outerClass
            //    43: aload           outerClass
            //    45: ifnull          63
            //    48: aload_2         /* klass */
            //    49: invokevirtual   java/lang/Class.getModifiers:()I
            //    52: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
            //    55: ifne            63
            //    58: aload           outerClass
            //    60: goto            64
            //    63: aconst_null    
            //    64: astore          8
            //    66: aload           5
            //    68: aload           6
            //    70: aload           7
            //    72: aload           8
            //    74: nop            
            //    75: aload_1         /* constructor */
            //    76: invokevirtual   java/lang/reflect/Constructor.getGenericParameterTypes:()[Ljava/lang/reflect/Type;
            //    79: dup            
            //    80: ldc             "getGenericParameterTypes(...)"
            //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    85: aconst_null    
            //    86: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl.<init>:(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
            //    89: return         
            //    Signature:
            //  (Ljava/lang/reflect/Constructor<*>;)V
            //    StackMapTable: 00 02 FF 00 3F 00 08 06 07 00 2A 00 00 00 06 07 00 28 07 00 35 00 00 40 07 00 37
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            return ((CallerImpl<java.lang.reflect.Constructor<Object>>)this).getMember().newInstance(Arrays.copyOf(args, args.length));
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$BoundConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "boundReceiver", "", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class BoundConstructor extends CallerImpl<java.lang.reflect.Constructor<?>> implements BoundCaller
    {
        @Nullable
        private final Object boundReceiver;
        
        public BoundConstructor(@NotNull final java.lang.reflect.Constructor<?> constructor, @Nullable final Object boundReceiver) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            final Member member = constructor;
            final Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            final Type returnType = declaringClass;
            final Class instanceClass = null;
            final Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(member, returnType, instanceClass, genericParameterTypes, null);
            this.boundReceiver = boundReceiver;
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            final java.lang.reflect.Constructor constructor = ((CallerImpl<java.lang.reflect.Constructor>)this).getMember();
            final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(this.boundReceiver);
            spreadBuilder.addSpread(args);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    @SourceDebugExtension({ "SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,265:1\n258#2:266\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor\n*L\n62#1:266\n*E\n" })
    public static final class AccessorForHiddenConstructor extends CallerImpl<java.lang.reflect.Constructor<?>>
    {
        public AccessorForHiddenConstructor(@NotNull final java.lang.reflect.Constructor<?> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            final Member member = constructor;
            final Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            final Type returnType = declaringClass;
            final Class instanceClass = null;
            final Companion companion = CallerImpl.Companion;
            final Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            final Object[] $this$dropLast$iv = genericParameterTypes;
            final int $i$f$dropLast = 0;
            super(member, returnType, instanceClass, ($this$dropLast$iv.length <= 1) ? new Type[0] : ArraysKt___ArraysJvmKt.copyOfRange($this$dropLast$iv, 0, $this$dropLast$iv.length - 1), null);
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            final java.lang.reflect.Constructor constructor = ((CallerImpl<java.lang.reflect.Constructor>)this).getMember();
            final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.addSpread(args);
            spreadBuilder.add(null);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u00020\u0003B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "constructor", "boundReceiver", "", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    @SourceDebugExtension({ "SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,265:1\n262#2:266\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor\n*L\n76#1:266\n*E\n" })
    public static final class AccessorForHiddenBoundConstructor extends CallerImpl<java.lang.reflect.Constructor<?>> implements BoundCaller
    {
        @Nullable
        private final Object boundReceiver;
        
        public AccessorForHiddenBoundConstructor(@NotNull final java.lang.reflect.Constructor<?> constructor, @Nullable final Object boundReceiver) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            final Member member = constructor;
            final Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            final Type returnType = declaringClass;
            final Class instanceClass = null;
            final Companion companion = CallerImpl.Companion;
            final Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            final Object[] $this$dropFirstAndLast$iv = genericParameterTypes;
            final int $i$f$dropFirstAndLast = 0;
            super(member, returnType, instanceClass, ($this$dropFirstAndLast$iv.length <= 2) ? new Type[0] : ArraysKt___ArraysJvmKt.copyOfRange($this$dropFirstAndLast$iv, 1, $this$dropFirstAndLast$iv.length - 1), null);
            this.boundReceiver = boundReceiver;
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            final java.lang.reflect.Constructor constructor = ((CallerImpl<java.lang.reflect.Constructor>)this).getMember();
            final SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.add(this.boundReceiver);
            spreadBuilder.addSpread(args);
            spreadBuilder.add(null);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017B+\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0004¢\u0006\u0002\u0010\u0010R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Method;", "method", "requiresInstance", "", "parameterTypes", "", "Ljava/lang/reflect/Type;", "<init>", "(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;)V", "isVoidMethod", "callMethod", "", "instance", "args", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "Static", "Instance", "JvmStaticInObject", "BoundStatic", "BoundStaticMultiFieldValueClass", "BoundInstance", "BoundJvmStaticInObject", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundInstance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundJvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$Static;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public abstract static class Method extends CallerImpl<java.lang.reflect.Method>
    {
        private final boolean isVoidMethod;
        
        private Method(final java.lang.reflect.Method method, final boolean requiresInstance, final Type[] parameterTypes) {
            final Member member = method;
            final Type genericReturnType = method.getGenericReturnType();
            Intrinsics.checkNotNullExpressionValue(genericReturnType, "getGenericReturnType(...)");
            super(member, genericReturnType, requiresInstance ? method.getDeclaringClass() : null, parameterTypes, null);
            this.isVoidMethod = Intrinsics.areEqual(this.getReturnType(), Void.TYPE);
        }
        
        @Nullable
        protected final Object callMethod(@Nullable final Object instance, @NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            final Object result = this.getMember().invoke(instance, Arrays.copyOf(args, args.length));
            return this.isVoidMethod ? Unit.INSTANCE : result;
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$Static;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class Static extends Method
        {
            public Static(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkNotNullParameter(method, "method");
                super(method, false, null, 6, null);
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                return this.callMethod(null, args);
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        @SourceDebugExtension({ "SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,265:1\n254#2:266\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance\n*L\n113#1:266\n*E\n" })
        public static final class Instance extends Method
        {
            public Instance(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkNotNullParameter(method, "method");
                super(method, false, null, 6, null);
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                final Object instance = args[0];
                final Companion companion = CallerImpl.Companion;
                final Object[] $this$dropFirst$iv = args;
                final int $i$f$dropFirst = 0;
                return this.callMethod(instance, ($this$dropFirst$iv.length <= 1) ? new Object[0] : ArraysKt___ArraysJvmKt.copyOfRange($this$dropFirst$iv, 1, $this$dropFirst$iv.length));
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        @SourceDebugExtension({ "SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,265:1\n254#2:266\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject\n*L\n121#1:266\n*E\n" })
        public static final class JvmStaticInObject extends Method
        {
            public JvmStaticInObject(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkNotNullParameter(method, "method");
                super(method, true, null, 4, null);
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                this.checkObjectInstance(ArraysKt___ArraysKt.firstOrNull(args));
                final Object instance = null;
                final Companion companion = CallerImpl.Companion;
                final Object[] $this$dropFirst$iv = args;
                final int $i$f$dropFirst = 0;
                return this.callMethod(instance, ($this$dropFirst$iv.length <= 1) ? new Object[0] : ArraysKt___ArraysJvmKt.copyOfRange($this$dropFirst$iv, 1, $this$dropFirst$iv.length));
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0002\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "boundReceiver", "", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "getBoundReceiver$kotlin_reflection", "()Ljava/lang/Object;", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        @SourceDebugExtension({ "SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,265:1\n254#2:266\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic\n*L\n126#1:266\n*E\n" })
        public static final class BoundStatic extends Method implements BoundCaller
        {
            @Nullable
            private final Object boundReceiver;
            
            public BoundStatic(@NotNull final java.lang.reflect.Method method, @Nullable final Object boundReceiver) {
                Intrinsics.checkNotNullParameter(method, "method");
                final boolean requiresInstance = false;
                final Companion companion = CallerImpl.Companion;
                final Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                final Object[] $this$dropFirst$iv = genericParameterTypes;
                final int $i$f$dropFirst = 0;
                super(method, requiresInstance, ($this$dropFirst$iv.length <= 1) ? new Type[0] : ArraysKt___ArraysJvmKt.copyOfRange($this$dropFirst$iv, 1, $this$dropFirst$iv.length), null);
                this.boundReceiver = boundReceiver;
            }
            
            @Nullable
            public final Object getBoundReceiver$kotlin_reflection() {
                return this.boundReceiver;
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                final Object instance = null;
                final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.add(this.boundReceiver);
                spreadBuilder.addSpread(args);
                return this.callMethod(instance, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00072\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0002\u0010\u000fR\u001e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "boundReceiverComponents", "", "", "<init>", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V", "getBoundReceiverComponents$kotlin_reflection", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "call", "args", "([Ljava/lang/Object;)Ljava/lang/Object;", "receiverComponentsCount", "", "getReceiverComponentsCount", "()I", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        @SourceDebugExtension({ "SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,265:1\n37#2,2:266\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass\n*L\n139#1:266,2\n*E\n" })
        public static final class BoundStaticMultiFieldValueClass extends Method implements BoundCaller
        {
            @NotNull
            private final Object[] boundReceiverComponents;
            
            public BoundStaticMultiFieldValueClass(@NotNull final java.lang.reflect.Method method, @NotNull final Object[] boundReceiverComponents) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(boundReceiverComponents, "boundReceiverComponents");
                final boolean requiresInstance = false;
                final Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                final Collection $this$toTypedArray$iv = ArraysKt___ArraysKt.drop((Object[])genericParameterTypes, boundReceiverComponents.length);
                final int $i$f$toTypedArray = 0;
                final Collection thisCollection$iv = $this$toTypedArray$iv;
                super(method, requiresInstance, thisCollection$iv.toArray(new Type[0]), null);
                this.boundReceiverComponents = boundReceiverComponents;
            }
            
            @NotNull
            public final Object[] getBoundReceiverComponents$kotlin_reflection() {
                return this.boundReceiverComponents;
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                final Object instance = null;
                final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.addSpread(this.boundReceiverComponents);
                spreadBuilder.addSpread(args);
                return this.callMethod(instance, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            }
            
            public final int getReceiverComponentsCount() {
                return this.boundReceiverComponents.length;
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundInstance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "boundReceiver", "", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class BoundInstance extends Method implements BoundCaller
        {
            @Nullable
            private final Object boundReceiver;
            
            public BoundInstance(@NotNull final java.lang.reflect.Method method, @Nullable final Object boundReceiver) {
                Intrinsics.checkNotNullParameter(method, "method");
                super(method, false, null, 4, null);
                this.boundReceiver = boundReceiver;
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                return this.callMethod(this.boundReceiver, args);
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundJvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class BoundJvmStaticInObject extends Method implements BoundCaller
        {
            public BoundJvmStaticInObject(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkNotNullParameter(method, "method");
                super(method, false, null, 4, null);
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                return this.callMethod(null, args);
            }
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\f\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Field;", "field", "requiresInstance", "", "<init>", "(Ljava/lang/reflect/Field;Z)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "Static", "Instance", "JvmStaticInObject", "BoundInstance", "BoundJvmStaticInObject", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundInstance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundJvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Instance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$JvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Static;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public abstract static class FieldGetter extends CallerImpl<Field>
    {
        private FieldGetter(final Field field, final boolean requiresInstance) {
            final Member member = field;
            final Type genericType = field.getGenericType();
            Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
            super(member, genericType, requiresInstance ? field.getDeclaringClass() : null, new Type[0], null);
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            return this.getMember().get((this.getInstanceClass() != null) ? ArraysKt___ArraysKt.first(args) : null);
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Static;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "<init>", "(Ljava/lang/reflect/Field;)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class Static extends FieldGetter
        {
            public Static(@NotNull final Field field) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, false, null);
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Instance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "<init>", "(Ljava/lang/reflect/Field;)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class Instance extends FieldGetter
        {
            public Instance(@NotNull final Field field) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, true, null);
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$JvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "<init>", "(Ljava/lang/reflect/Field;)V", "checkArguments", "", "args", "", "([Ljava/lang/Object;)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class JvmStaticInObject extends FieldGetter
        {
            public JvmStaticInObject(@NotNull final Field field) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, true, null);
            }
            
            @Override
            public void checkArguments(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                super.checkArguments(args);
                this.checkObjectInstance(ArraysKt___ArraysKt.firstOrNull(args));
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundInstance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "boundReceiver", "", "<init>", "(Ljava/lang/reflect/Field;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class BoundInstance extends FieldGetter implements BoundCaller
        {
            @Nullable
            private final Object boundReceiver;
            
            public BoundInstance(@NotNull final Field field, @Nullable final Object boundReceiver) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, false, null);
                this.boundReceiver = boundReceiver;
            }
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                return this.getMember().get(this.boundReceiver);
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundJvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "<init>", "(Ljava/lang/reflect/Field;)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class BoundJvmStaticInObject extends FieldGetter implements BoundCaller
        {
            public BoundJvmStaticInObject(@NotNull final Field field) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, false, null);
            }
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u0011\u0012\u0013\u0014\u0015B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0002\u0010\rJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Field;", "field", "notNull", "", "requiresInstance", "<init>", "(Ljava/lang/reflect/Field;ZZ)V", "checkArguments", "", "args", "", "([Ljava/lang/Object;)V", "call", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "Static", "Instance", "JvmStaticInObject", "BoundInstance", "BoundJvmStaticInObject", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundInstance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundJvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Instance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$JvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Static;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public abstract static class FieldSetter extends CallerImpl<Field>
    {
        private final boolean notNull;
        
        private FieldSetter(final Field field, final boolean notNull, final boolean requiresInstance) {
            final Member member = field;
            final Class<Void> type = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(type, "TYPE");
            super(member, type, requiresInstance ? field.getDeclaringClass() : null, new Type[] { field.getGenericType() }, null);
            this.notNull = notNull;
        }
        
        @Override
        public void checkArguments(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            super.checkArguments(args);
            if (this.notNull && ArraysKt___ArraysKt.last(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            this.getMember().set((this.getInstanceClass() != null) ? ArraysKt___ArraysKt.first(args) : null, ArraysKt___ArraysKt.last(args));
            return Unit.INSTANCE;
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Static;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "<init>", "(Ljava/lang/reflect/Field;Z)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class Static extends FieldSetter
        {
            public Static(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, notNull, false, null);
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Instance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "<init>", "(Ljava/lang/reflect/Field;Z)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class Instance extends FieldSetter
        {
            public Instance(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, notNull, true, null);
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$JvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "<init>", "(Ljava/lang/reflect/Field;Z)V", "checkArguments", "", "args", "", "([Ljava/lang/Object;)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class JvmStaticInObject extends FieldSetter
        {
            public JvmStaticInObject(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, notNull, true, null);
            }
            
            @Override
            public void checkArguments(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                super.checkArguments(args);
                this.checkObjectInstance(ArraysKt___ArraysKt.firstOrNull(args));
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0002\u0010\u000eR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundInstance;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "boundReceiver", "", "<init>", "(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class BoundInstance extends FieldSetter implements BoundCaller
        {
            @Nullable
            private final Object boundReceiver;
            
            public BoundInstance(@NotNull final Field field, final boolean notNull, @Nullable final Object boundReceiver) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, notNull, false, null);
                this.boundReceiver = boundReceiver;
            }
            
            @NotNull
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                this.getMember().set(this.boundReceiver, ArraysKt___ArraysKt.first(args));
                return Unit.INSTANCE;
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundJvmStaticInObject;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "<init>", "(Ljava/lang/reflect/Field;Z)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
        public static final class BoundJvmStaticInObject extends FieldSetter implements BoundCaller
        {
            public BoundJvmStaticInObject(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkNotNullParameter(field, "field");
                super(field, notNull, false, null);
            }
            
            @NotNull
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                this.checkArguments(args);
                this.getMember().set(null, ArraysKt___ArraysKt.last(args));
                return Unit.INSTANCE;
            }
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0006\b\u0001\u0010\u0006\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00060\u0005H\u0086\b¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0006\b\u0001\u0010\u0006\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00060\u0005H\u0086\b¢\u0006\u0002\u0010\u0007J(\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0006\b\u0001\u0010\u0006\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00060\u0005H\u0086\b¢\u0006\u0002\u0010\u0007¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/CallerImpl$Companion;", "", "<init>", "()V", "dropFirst", "", "T", "([Ljava/lang/Object;)[Ljava/lang/Object;", "dropLast", "dropFirstAndLast", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
