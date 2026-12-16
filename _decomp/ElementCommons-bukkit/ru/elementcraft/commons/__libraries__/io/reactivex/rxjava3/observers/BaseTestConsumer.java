// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.VolatileSizeArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>>
{
    protected final CountDownLatch done;
    protected final List<T> values;
    protected final List<Throwable> errors;
    protected long completions;
    protected Thread lastThread;
    protected boolean checkSubscriptionOnce;
    protected CharSequence tag;
    protected boolean timeout;
    
    public BaseTestConsumer() {
        this.values = new VolatileSizeArrayList<T>();
        this.errors = new VolatileSizeArrayList<Throwable>();
        this.done = new CountDownLatch(1);
    }
    
    @NonNull
    public final List<T> values() {
        return this.values;
    }
    
    @NonNull
    protected final AssertionError fail(@NonNull final String message) {
        final StringBuilder b = new StringBuilder(64 + message.length());
        b.append(message);
        b.append(" (").append("latch = ").append(this.done.getCount()).append(", ").append("values = ").append(this.values.size()).append(", ").append("errors = ").append(this.errors.size()).append(", ").append("completions = ").append(this.completions);
        if (this.timeout) {
            b.append(", timeout!");
        }
        if (this.isDisposed()) {
            b.append(", disposed!");
        }
        final CharSequence tag = this.tag;
        if (tag != null) {
            b.append(", tag = ").append(tag);
        }
        b.append(')');
        final AssertionError ae = new AssertionError((Object)b.toString());
        if (!this.errors.isEmpty()) {
            if (this.errors.size() == 1) {
                ae.initCause(this.errors.get(0));
            }
            else {
                final CompositeException ce = new CompositeException(this.errors);
                ae.initCause(ce);
            }
        }
        return ae;
    }
    
    @NonNull
    public final U await() throws InterruptedException {
        if (this.done.getCount() == 0L) {
            return (U)this;
        }
        this.done.await();
        return (U)this;
    }
    
    public final boolean await(final long time, @NonNull final TimeUnit unit) throws InterruptedException {
        final boolean d = this.done.getCount() == 0L || this.done.await(time, unit);
        this.timeout = !d;
        return d;
    }
    
    @NonNull
    public final U assertComplete() {
        final long c = this.completions;
        if (c == 0L) {
            throw this.fail("Not completed");
        }
        if (c > 1L) {
            throw this.fail("Multiple completions: " + c);
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertNotComplete() {
        final long c = this.completions;
        if (c == 1L) {
            throw this.fail("Completed!");
        }
        if (c > 1L) {
            throw this.fail("Multiple completions: " + c);
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertNoErrors() {
        final int s = this.errors.size();
        if (s != 0) {
            throw this.fail("Error(s) present: " + this.errors);
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertError(@NonNull final Throwable error) {
        return this.assertError(Functions.equalsWith(error), true);
    }
    
    @NonNull
    public final U assertError(@NonNull final Class<? extends Throwable> errorClass) {
        return this.assertError(Functions.isInstanceOf(errorClass), true);
    }
    
    @NonNull
    public final U assertError(@NonNull final Predicate<Throwable> errorPredicate) {
        return this.assertError(errorPredicate, false);
    }
    
    @NonNull
    private U assertError(@NonNull final Predicate<Throwable> errorPredicate, final boolean exact) {
        final int s = this.errors.size();
        if (s == 0) {
            throw this.fail("No errors");
        }
        boolean found = false;
        for (final Throwable e : this.errors) {
            try {
                if (errorPredicate.test(e)) {
                    found = true;
                    break;
                }
                continue;
            }
            catch (final Throwable ex) {
                throw ExceptionHelper.wrapOrThrow(ex);
            }
        }
        if (found) {
            if (s == 1) {
                return (U)this;
            }
            if (exact) {
                throw this.fail("Error present but other errors as well");
            }
            throw this.fail("One error passed the predicate but other errors are present as well");
        }
        else {
            if (exact) {
                throw this.fail("Error not present");
            }
            throw this.fail("No error(s) passed the predicate");
        }
    }
    
    @NonNull
    public final U assertValue(@NonNull final T value) {
        final int s = this.values.size();
        if (s != 1) {
            throw this.fail("\nexpected: " + valueAndClass(value) + "\ngot: " + this.values);
        }
        final T v = this.values.get(0);
        if (!Objects.equals(value, v)) {
            throw this.fail("\nexpected: " + valueAndClass(value) + "\ngot: " + valueAndClass(v));
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertValue(@NonNull final Predicate<T> valuePredicate) {
        this.assertValueAt(0, valuePredicate);
        if (this.values.size() > 1) {
            throw this.fail("The first value passed the predicate but this consumer received more than one value");
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertValueAt(final int index, @NonNull final T value) {
        final int s = this.values.size();
        if (s == 0) {
            throw this.fail("No values");
        }
        if (index < 0 || index >= s) {
            throw this.fail("Index " + index + " is out of range [0, " + s + ")");
        }
        final T v = this.values.get(index);
        if (!Objects.equals(value, v)) {
            throw this.fail("\nexpected: " + valueAndClass(value) + "\ngot: " + valueAndClass(v) + "; Value at position " + index + " differ");
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertValueAt(final int index, @NonNull final Predicate<T> valuePredicate) {
        final int s = this.values.size();
        if (s == 0) {
            throw this.fail("No values");
        }
        if (index < 0 || index >= s) {
            throw this.fail("Index " + index + " is out of range [0, " + s + ")");
        }
        boolean found = false;
        final T v = this.values.get(index);
        try {
            if (valuePredicate.test(v)) {
                found = true;
            }
        }
        catch (final Throwable ex) {
            throw ExceptionHelper.wrapOrThrow(ex);
        }
        if (!found) {
            throw this.fail("Value " + valueAndClass(v) + " at position " + index + " did not pass the predicate");
        }
        return (U)this;
    }
    
    @NonNull
    public static String valueAndClass(@Nullable final Object o) {
        if (o != null) {
            return o + " (class: " + o.getClass().getSimpleName() + ")";
        }
        return "null";
    }
    
    @NonNull
    public final U assertValueCount(final int count) {
        final int s = this.values.size();
        if (s != count) {
            throw this.fail("\nexpected: " + count + "\ngot: " + s + "; Value counts differ");
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertNoValues() {
        return this.assertValueCount(0);
    }
    
    @SafeVarargs
    @NonNull
    public final U assertValues(@NonNull final T... values) {
        final int s = this.values.size();
        if (s != values.length) {
            throw this.fail("\nexpected: " + values.length + " " + Arrays.toString(values) + "\ngot: " + s + " " + this.values + "; Value count differs");
        }
        for (int i = 0; i < s; ++i) {
            final T v = this.values.get(i);
            final T u = values[i];
            if (!Objects.equals(u, v)) {
                throw this.fail("\nexpected: " + valueAndClass(u) + "\ngot: " + valueAndClass(v) + "; Value at position " + i + " differ");
            }
        }
        return (U)this;
    }
    
    @SafeVarargs
    @NonNull
    public final U assertValuesOnly(@NonNull final T... values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertSubscribed:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     4: aload_1         /* values */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertValues:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     8: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertNoErrors:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    11: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertNotComplete:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    14: areturn        
        //    Signature:
        //  ([TT;)TU;
        //    RuntimeInvisibleTypeAnnotations: 00 02 14 00 00 2E 00 00 16 00 01 00 00 00 2E 00 00
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  values  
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
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:778)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2483)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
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
    
    @NonNull
    public final U assertValueSequence(@NonNull final Iterable<? extends T> sequence) {
        int i = 0;
        final Iterator<T> actualIterator = this.values.iterator();
        final Iterator<? extends T> expectedIterator = sequence.iterator();
        while (true) {
            final boolean expectedNext = expectedIterator.hasNext();
            final boolean actualNext = actualIterator.hasNext();
            if (actualNext && expectedNext) {
                final T u = (T)expectedIterator.next();
                final T v = actualIterator.next();
                if (!Objects.equals(u, v)) {
                    throw this.fail("\nexpected: " + valueAndClass(u) + "\ngot: " + valueAndClass(v) + "; Value at position " + i + " differ");
                }
                ++i;
            }
            else {
                if (actualNext) {
                    throw this.fail("More values received than expected (" + i + ")");
                }
                if (expectedNext) {
                    throw this.fail("Fewer values received than expected (" + i + ")");
                }
                return (U)this;
            }
        }
    }
    
    @NonNull
    protected abstract U assertSubscribed();
    
    @SafeVarargs
    @NonNull
    public final U assertResult(@NonNull final T... values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertSubscribed:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     4: aload_1         /* values */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertValues:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     8: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertNoErrors:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    11: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertComplete:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    14: areturn        
        //    Signature:
        //  ([TT;)TU;
        //    RuntimeInvisibleTypeAnnotations: 00 02 14 00 00 2E 00 00 16 00 01 00 00 00 2E 00 00
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  values  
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
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:778)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2483)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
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
    
    @SafeVarargs
    @NonNull
    public final U assertFailure(@NonNull final Class<? extends Throwable> error, @NonNull final T... values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertSubscribed:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     4: aload_2         /* values */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertValues:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     8: aload_1         /* error */
        //     9: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertError:(Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    12: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertNotComplete:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    15: areturn        
        //    Signature:
        //  (Ljava/lang/Class<+Ljava/lang/Throwable;>;[TT;)TU;
        //    RuntimeInvisibleTypeAnnotations: 00 03 14 00 00 2E 00 00 16 00 00 00 2E 00 00 16 01 01 00 00 00 2E 00 00
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  error   
        //  values  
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
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:778)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2483)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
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
    
    @NonNull
    public final U awaitDone(final long time, @NonNull final TimeUnit unit) {
        try {
            if (!this.done.await(time, unit)) {
                this.timeout = true;
                this.dispose();
            }
        }
        catch (final InterruptedException ex) {
            this.dispose();
            throw ExceptionHelper.wrapOrThrow(ex);
        }
        return (U)this;
    }
    
    @NonNull
    public final U assertEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertSubscribed:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     4: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertNoValues:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //     7: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertNoErrors:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    10: invokevirtual   ru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer.assertNotComplete:()Lru/elementcraft/commons/__libraries__/io/reactivex/rxjava3/observers/BaseTestConsumer;
        //    13: areturn        
        //    Signature:
        //  ()TU;
        //    RuntimeInvisibleTypeAnnotations: 00 01 14 00 00 2E 00 00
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
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:778)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2483)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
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
    
    @NonNull
    public final U withTag(@Nullable final CharSequence tag) {
        this.tag = tag;
        return (U)this;
    }
    
    @NonNull
    public final U awaitCount(final int atLeast) {
        final long start = System.currentTimeMillis();
        final long timeoutMillis = 5000L;
        while (System.currentTimeMillis() - start < timeoutMillis) {
            if (this.done.getCount() != 0L) {
                if (this.values.size() < atLeast) {
                    try {
                        Thread.sleep(10L);
                        continue;
                    }
                    catch (final InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
            return (U)this;
        }
        this.timeout = true;
        return (U)this;
    }
    
    protected abstract boolean isDisposed();
    
    protected abstract void dispose();
}
