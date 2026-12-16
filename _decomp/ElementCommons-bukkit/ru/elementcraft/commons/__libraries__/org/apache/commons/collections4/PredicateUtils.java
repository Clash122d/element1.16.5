// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.TransformedPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.NullIsTruePredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.NullIsFalsePredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.NullIsExceptionPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.TransformerPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.NotPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.NonePredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.OnePredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.AnyPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.OrPredicate;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.AllPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.AndPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.InvokerTransformer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.UniquePredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.InstanceofPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.IdentityPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.EqualPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.NotNullPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.NullPredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.FalsePredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.TruePredicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.ExceptionPredicate;

public class PredicateUtils
{
    private PredicateUtils() {
    }
    
    public static <T> Predicate<T> exceptionPredicate() {
        return ExceptionPredicate.exceptionPredicate();
    }
    
    public static <T> Predicate<T> truePredicate() {
        return TruePredicate.truePredicate();
    }
    
    public static <T> Predicate<T> falsePredicate() {
        return FalsePredicate.falsePredicate();
    }
    
    public static <T> Predicate<T> nullPredicate() {
        return NullPredicate.nullPredicate();
    }
    
    public static <T> Predicate<T> notNullPredicate() {
        return NotNullPredicate.notNullPredicate();
    }
    
    public static <T> Predicate<T> equalPredicate(final T value) {
        return EqualPredicate.equalPredicate(value);
    }
    
    public static <T> Predicate<T> identityPredicate(final T value) {
        return IdentityPredicate.identityPredicate(value);
    }
    
    public static Predicate<Object> instanceofPredicate(final Class<?> type) {
        return InstanceofPredicate.instanceOfPredicate(type);
    }
    
    public static <T> Predicate<T> uniquePredicate() {
        return UniquePredicate.uniquePredicate();
    }
    
    public static <T> Predicate<T> invokerPredicate(final String methodName) {
        return asPredicate(InvokerTransformer.invokerTransformer(methodName));
    }
    
    public static <T> Predicate<T> invokerPredicate(final String methodName, final Class<?>[] paramTypes, final Object[] args) {
        return asPredicate(InvokerTransformer.invokerTransformer(methodName, paramTypes, args));
    }
    
    public static <T> Predicate<T> andPredicate(final Predicate<? super T> predicate1, final Predicate<? super T> predicate2) {
        return AndPredicate.andPredicate(predicate1, predicate2);
    }
    
    public static <T> Predicate<T> allPredicate(final Predicate<? super T>... predicates) {
        return AllPredicate.allPredicate(predicates);
    }
    
    public static <T> Predicate<T> allPredicate(final Collection<? extends Predicate<? super T>> predicates) {
        return AllPredicate.allPredicate(predicates);
    }
    
    public static <T> Predicate<T> orPredicate(final Predicate<? super T> predicate1, final Predicate<? super T> predicate2) {
        return OrPredicate.orPredicate(predicate1, predicate2);
    }
    
    public static <T> Predicate<T> anyPredicate(final Predicate<? super T>... predicates) {
        return AnyPredicate.anyPredicate(predicates);
    }
    
    public static <T> Predicate<T> anyPredicate(final Collection<? extends Predicate<? super T>> predicates) {
        return AnyPredicate.anyPredicate(predicates);
    }
    
    public static <T> Predicate<T> eitherPredicate(final Predicate<? super T> predicate1, final Predicate<? super T> predicate2) {
        final Predicate<T> onePredicate = onePredicate(predicate1, predicate2);
        return onePredicate;
    }
    
    public static <T> Predicate<T> onePredicate(final Predicate<? super T>... predicates) {
        return OnePredicate.onePredicate(predicates);
    }
    
    public static <T> Predicate<T> onePredicate(final Collection<? extends Predicate<? super T>> predicates) {
        return OnePredicate.onePredicate(predicates);
    }
    
    public static <T> Predicate<T> neitherPredicate(final Predicate<? super T> predicate1, final Predicate<? super T> predicate2) {
        final Predicate<T> nonePredicate = nonePredicate(predicate1, predicate2);
        return nonePredicate;
    }
    
    public static <T> Predicate<T> nonePredicate(final Predicate<? super T>... predicates) {
        return NonePredicate.nonePredicate(predicates);
    }
    
    public static <T> Predicate<T> nonePredicate(final Collection<? extends Predicate<? super T>> predicates) {
        return NonePredicate.nonePredicate(predicates);
    }
    
    public static <T> Predicate<T> notPredicate(final Predicate<? super T> predicate) {
        return NotPredicate.notPredicate(predicate);
    }
    
    public static <T> Predicate<T> asPredicate(final Transformer<? super T, Boolean> transformer) {
        return TransformerPredicate.transformerPredicate(transformer);
    }
    
    public static <T> Predicate<T> nullIsExceptionPredicate(final Predicate<? super T> predicate) {
        return NullIsExceptionPredicate.nullIsExceptionPredicate(predicate);
    }
    
    public static <T> Predicate<T> nullIsFalsePredicate(final Predicate<? super T> predicate) {
        return NullIsFalsePredicate.nullIsFalsePredicate(predicate);
    }
    
    public static <T> Predicate<T> nullIsTruePredicate(final Predicate<? super T> predicate) {
        return NullIsTruePredicate.nullIsTruePredicate(predicate);
    }
    
    public static <T> Predicate<T> transformedPredicate(final Transformer<? super T, ? extends T> transformer, final Predicate<? super T> predicate) {
        return TransformedPredicate.transformedPredicate(transformer, predicate);
    }
}
