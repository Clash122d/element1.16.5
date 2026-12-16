// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import blib.com.mojang.serialization.Dynamic;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.types.templates.RecursivePoint;
import com.google.common.collect.ImmutableList;
import blib.com.mojang.datafixers.kinds.Const;
import blib.com.mojang.datafixers.kinds.Monoid;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import blib.com.mojang.datafixers.optics.Traversal;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.IdF;
import java.util.function.Supplier;
import blib.com.mojang.datafixers.optics.profunctors.TraversalP;
import blib.com.mojang.datafixers.optics.Optic;
import java.util.function.BiFunction;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.optics.ReForgetC;
import blib.com.mojang.datafixers.optics.ForgetOpt;
import java.util.Optional;
import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.Optics;
import java.util.function.Function;
import blib.com.mojang.datafixers.optics.Forget;
import com.google.common.reflect.TypeToken;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.types.Type;

public final class Typed<A>
{
    protected final Type<A> type;
    protected final DynamicOps<?> ops;
    protected final A value;
    
    public Typed(final Type<A> type, final DynamicOps<?> ops, final A value) {
        this.type = type;
        this.ops = ops;
        this.value = value;
    }
    
    @Override
    public String toString() {
        return "Typed[" + this.value;
    }
    
    public <FT> FT get(final OpticFinder<FT> optic) {
        return Forget.unbox((App2<Forget.Mu<FT>, A, Object>)optic.findType(this.type, false).orThrow().apply((TypeToken)new TypeToken<Forget.Instance.Mu<FT>>() {}, (App)new Forget.Instance(), (App2)Optics.forget(Function.identity()))).run(this.value);
    }
    
    public <FT> Typed<FT> getTyped(final OpticFinder<FT> optic) {
        final TypedOptic<A, ?, FT, FT> o = optic.findType(this.type, false).orThrow();
        return new Typed<FT>(o.aType(), this.ops, Forget.unbox((App2<Forget.Mu<FT>, A, Object>)o.apply((com.google.common.reflect.TypeToken<K1>)new TypeToken<Forget.Instance.Mu<FT>>() {}, (App<K1, Forget.Mu<R>>)new Forget.Instance(), (App2<Forget.Mu<R>, FT, FT>)Optics.forget(Function.identity()))).run(this.value));
    }
    
    public <FT> Optional<FT> getOptional(final OpticFinder<FT> optic) {
        final TypedOptic<A, ?, FT, FT> optic2 = optic.findType(this.type, false).orThrow();
        return ForgetOpt.unbox((App2<ForgetOpt.Mu<FT>, A, Object>)optic2.apply((com.google.common.reflect.TypeToken<K1>)new TypeToken<ForgetOpt.Instance.Mu<FT>>() {}, (App<K1, ForgetOpt.Mu<R>>)new ForgetOpt.Instance(), (App2<ForgetOpt.Mu<R>, FT, FT>)Optics.forgetOpt(Optional::of))).run(this.value);
    }
    
    public <FT> FT getOrCreate(final OpticFinder<FT> optic) {
        return DataFixUtils.or((Optional<? extends FT>)this.getOptional((OpticFinder<? extends U>)optic), () -> optic.type().point(this.ops)).orElseThrow(() -> new IllegalStateException("Could not create default value for type: " + optic.type()));
    }
    
    public <FT> FT getOrDefault(final OpticFinder<FT> optic, final FT def) {
        return ForgetOpt.unbox((App2<ForgetOpt.Mu<FT>, A, Object>)optic.findType(this.type, false).orThrow().apply((TypeToken)new TypeToken<ForgetOpt.Instance.Mu<FT>>() {}, (App)new ForgetOpt.Instance(), (App2)Optics.forgetOpt(Optional::of))).run(this.value).orElse(def);
    }
    
    public <FT> Optional<Typed<FT>> getOptionalTyped(final OpticFinder<FT> optic) {
        final TypedOptic<A, ?, FT, FT> o = optic.findType(this.type, false).orThrow();
        return ForgetOpt.unbox((App2<ForgetOpt.Mu<Object>, A, Object>)o.apply((com.google.common.reflect.TypeToken<K1>)new TypeToken<ForgetOpt.Instance.Mu<FT>>() {}, (App<K1, ForgetOpt.Mu<R>>)new ForgetOpt.Instance(), (App2<ForgetOpt.Mu<R>, FT, FT>)Optics.forgetOpt(Optional::of))).run(this.value).map(v -> new Typed(o.aType(), this.ops, v));
    }
    
    public <FT> Typed<FT> getOrCreateTyped(final OpticFinder<FT> optic) {
        return DataFixUtils.or((Optional<? extends Typed<FT>>)this.getOptionalTyped(optic), () -> optic.type().pointTyped(this.ops)).orElseThrow(() -> new IllegalStateException("Could not create default value for type: " + optic.type()));
    }
    
    public <FT> Typed<?> set(final OpticFinder<FT> optic, final FT newValue) {
        return this.set(optic, new Typed<Object>((Type<Object>)optic.type(), this.ops, newValue));
    }
    
    public <FT, FR> Typed<?> set(final OpticFinder<FT> optic, final Type<FR> newType, final FR newValue) {
        return this.set(optic, new Typed<Object>((Type<Object>)newType, this.ops, newValue));
    }
    
    public <FT, FR> Typed<?> set(final OpticFinder<FT> optic, final Typed<FR> newValue) {
        final TypedOptic<A, ?, FT, FR> field = optic.findType(this.type, newValue.type, false).orThrow();
        return this.setCap(field, newValue);
    }
    
    private <B, FT, FR> Typed<B> setCap(final TypedOptic<A, B, FT, FR> field, final Typed<FR> newValue) {
        final B b = ReForgetC.unbox((App2<ReForgetC.Mu<FR>, A, B>)field.apply((com.google.common.reflect.TypeToken<K1>)new TypeToken<ReForgetC.Instance.Mu<FR>>() {}, (App<K1, ReForgetC.Mu<R>>)new ReForgetC.Instance(), (App2<ReForgetC.Mu<R>, FT, FR>)Optics.reForgetC("set", (Either<Function<Object, Object>, BiFunction<Object, Object, Object>>)Either.left((Function<R, B>)Function.identity())))).run(this.value, newValue.value);
        return new Typed<B>(field.tType(), this.ops, b);
    }
    
    public <FT> Typed<?> updateTyped(final OpticFinder<FT> optic, final Function<Typed<?>, Typed<?>> updater) {
        return this.updateTyped(optic, optic.type(), updater);
    }
    
    public <FT, FR> Typed<?> updateTyped(final OpticFinder<FT> optic, final Type<FR> newType, final Function<Typed<?>, Typed<?>> updater) {
        final TypedOptic<A, ?, FT, FR> field = optic.findType(this.type, newType, false).orThrow();
        return this.updateCap(field, ft -> {
            final Typed<?> newValue = updater.apply(new Typed(optic.type(), this.ops, ft));
            return field.bType().ifSame(newValue).orElseThrow(() -> new IllegalArgumentException("Function didn't update to the expected type"));
        });
    }
    
    public <FT> Typed<?> update(final OpticFinder<FT> optic, final Function<FT, FT> updater) {
        return this.update(optic, optic.type(), updater);
    }
    
    public <FT, FR> Typed<?> update(final OpticFinder<FT> optic, final Type<FR> newType, final Function<FT, FR> updater) {
        final TypedOptic<A, ?, FT, FR> field = optic.findType(this.type, newType, false).orThrow();
        return this.updateCap(field, updater);
    }
    
    public <FT> Typed<?> updateRecursiveTyped(final OpticFinder<FT> optic, final Function<Typed<?>, Typed<?>> updater) {
        return this.updateRecursiveTyped(optic, optic.type(), updater);
    }
    
    public <FT, FR> Typed<?> updateRecursiveTyped(final OpticFinder<FT> optic, final Type<FR> newType, final Function<Typed<?>, Typed<?>> updater) {
        final TypedOptic<A, ?, FT, FR> field = optic.findType(this.type, newType, true).orThrow();
        return this.updateCap(field, ft -> {
            final Typed<?> newValue = updater.apply(new Typed(optic.type(), this.ops, ft));
            return field.bType().ifSame(newValue).orElseThrow(() -> new IllegalArgumentException("Function didn't update to the expected type"));
        });
    }
    
    public <FT> Typed<?> updateRecursive(final OpticFinder<FT> optic, final Function<FT, FT> updater) {
        return this.updateRecursive(optic, optic.type(), updater);
    }
    
    public <FT, FR> Typed<?> updateRecursive(final OpticFinder<FT> optic, final Type<FR> newType, final Function<FT, FR> updater) {
        final TypedOptic<A, ?, FT, FR> field = optic.findType(this.type, newType, true).orThrow();
        return this.updateCap(field, updater);
    }
    
    private <B, FT, FR> Typed<B> updateCap(final TypedOptic<A, B, FT, FR> field, final Function<FT, FR> updater) {
        final Traversal<A, B, FT, FR> traversal = Optics.toTraversal(field.upCast(TraversalP.Mu.TYPE_TOKEN).orElseThrow((Supplier<? extends Throwable>)IllegalArgumentException::new));
        final B b = IdF.get((App<IdF.Mu, B>)traversal.wander((Applicative<K1, ?>)IdF.Instance.INSTANCE, ft -> IdF.create(updater.apply(ft))).apply(this.value));
        return new Typed<B>(field.tType(), this.ops, b);
    }
    
    public <FT> List<Typed<FT>> getAllTyped(final OpticFinder<FT> optic) {
        final TypedOptic<A, ?, FT, ?> field = optic.findType(this.type, optic.type(), false).orThrow();
        return this.getAll(field).stream().map(ft -> new Typed(optic.type(), this.ops, ft)).collect((Collector<? super Object, ?, List<Typed<FT>>>)Collectors.toList());
    }
    
    public <FT> List<FT> getAll(final TypedOptic<A, ?, FT, ?> field) {
        final Traversal<A, ?, FT, ?> traversal = Optics.toTraversal(field.upCast(TraversalP.Mu.TYPE_TOKEN).orElseThrow((Supplier<? extends Throwable>)IllegalArgumentException::new));
        return Const.unbox((App<Const.Mu<List<FT>>, Object>)traversal.wander((Applicative<K1, ?>)new Const.Instance((Monoid<Object>)Monoid.listMonoid()), ft -> Const.create(ImmutableList.of(ft))).apply(this.value));
    }
    
    public Typed<A> out() {
        if (!(this.type instanceof RecursivePoint.RecursivePointType)) {
            throw new IllegalArgumentException("Not recursive");
        }
        final Type<A> unfold = ((RecursivePoint.RecursivePointType)this.type).unfold();
        return new Typed<A>(unfold, this.ops, this.value);
    }
    
    public <B> Typed<Either<A, B>> inj1(final Type<B> type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* this */
        //     5: getfield        blib/com/mojang/datafixers/Typed.type:Lblib/com/mojang/datafixers/types/Type;
        //     8: aload_1         /* type */
        //     9: invokestatic    blib/com/mojang/datafixers/DSL.or:(Lblib/com/mojang/datafixers/types/Type;Lblib/com/mojang/datafixers/types/Type;)Lblib/com/mojang/datafixers/types/Type;
        //    12: aload_0         /* this */
        //    13: getfield        blib/com/mojang/datafixers/Typed.ops:Lblib/com/mojang/serialization/DynamicOps;
        //    16: invokestatic    blib/com/mojang/datafixers/optics/Optics.inj1:()Lblib/com/mojang/datafixers/optics/Inj1;
        //    19: aload_0         /* this */
        //    20: getfield        blib/com/mojang/datafixers/Typed.value:Ljava/lang/Object;
        //    23: invokevirtual   blib/com/mojang/datafixers/optics/Inj1.build:(Ljava/lang/Object;)Lblib/com/mojang/datafixers/util/Either;
        //    26: invokespecial   blib/com/mojang/datafixers/Typed.<init>:(Lblib/com/mojang/datafixers/types/Type;Lblib/com/mojang/serialization/DynamicOps;Ljava/lang/Object;)V
        //    29: areturn        
        //    Signature:
        //  <B:Ljava/lang/Object;>(Lblib/com/mojang/datafixers/types/Type<TB;>;)Lblib/com/mojang/datafixers/Typed<Lblib/com/mojang/datafixers/util/Either<TA;TB;>;>;
        // 
        // The error that occurred was:
        // 
        // java.lang.UnsupportedOperationException: The requested operation is not supported.
        //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
        //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.MetadataHelper.substituteGenericArguments(MetadataHelper.java:1205)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2673)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypesForVariables(TypeAnalysis.java:593)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:405)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:109)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public <B> Typed<Either<B, A>> inj2(final Type<B> type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_1         /* type */
        //     5: aload_0         /* this */
        //     6: getfield        blib/com/mojang/datafixers/Typed.type:Lblib/com/mojang/datafixers/types/Type;
        //     9: invokestatic    blib/com/mojang/datafixers/DSL.or:(Lblib/com/mojang/datafixers/types/Type;Lblib/com/mojang/datafixers/types/Type;)Lblib/com/mojang/datafixers/types/Type;
        //    12: aload_0         /* this */
        //    13: getfield        blib/com/mojang/datafixers/Typed.ops:Lblib/com/mojang/serialization/DynamicOps;
        //    16: invokestatic    blib/com/mojang/datafixers/optics/Optics.inj2:()Lblib/com/mojang/datafixers/optics/Inj2;
        //    19: aload_0         /* this */
        //    20: getfield        blib/com/mojang/datafixers/Typed.value:Ljava/lang/Object;
        //    23: invokevirtual   blib/com/mojang/datafixers/optics/Inj2.build:(Ljava/lang/Object;)Lblib/com/mojang/datafixers/util/Either;
        //    26: invokespecial   blib/com/mojang/datafixers/Typed.<init>:(Lblib/com/mojang/datafixers/types/Type;Lblib/com/mojang/serialization/DynamicOps;Ljava/lang/Object;)V
        //    29: areturn        
        //    Signature:
        //  <B:Ljava/lang/Object;>(Lblib/com/mojang/datafixers/types/Type<TB;>;)Lblib/com/mojang/datafixers/Typed<Lblib/com/mojang/datafixers/util/Either<TB;TA;>;>;
        // 
        // The error that occurred was:
        // 
        // java.lang.UnsupportedOperationException: The requested operation is not supported.
        //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
        //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.MetadataHelper.substituteGenericArguments(MetadataHelper.java:1205)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2673)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypesForVariables(TypeAnalysis.java:593)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:405)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:109)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static <A, B> Typed<Pair<A, B>> pair(final Typed<A> first, final Typed<B> second) {
        return new Typed<Pair<A, B>>(DSL.and(first.type, second.type), first.ops, Pair.of(first.value, second.value));
    }
    
    public Type<A> getType() {
        return this.type;
    }
    
    public DynamicOps<?> getOps() {
        return this.ops;
    }
    
    public A getValue() {
        return this.value;
    }
    
    public DataResult<? extends Dynamic<?>> write() {
        return this.type.writeDynamic(this.ops, this.value);
    }
}
