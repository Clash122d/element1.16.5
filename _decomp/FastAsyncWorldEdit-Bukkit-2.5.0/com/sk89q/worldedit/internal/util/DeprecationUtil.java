// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.util;

import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.world.block.BlockCategories;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Iterator;
import java.util.function.Function;
import java.util.stream.Stream;
import com.google.common.base.Joiner;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import com.google.common.base.Throwables;

public class DeprecationUtil
{
    private DeprecationUtil() {
    }
    
    public static void checkDelegatingOverride(final Class<?> implementingClass) {
        final StackTraceElement caller = Throwables.lazyStackTrace(new Throwable()).get(1);
        final Method callingMethod = getCallingMethod(caller);
        final NonAbstractForCompatibility annotation = callingMethod.getAnnotation(NonAbstractForCompatibility.class);
        Method deprecatedMethod;
        try {
            deprecatedMethod = implementingClass.getMethod(annotation.delegateName(), annotation.delegateParams());
        }
        catch (final NoSuchMethodException e) {
            throw new AssertionError("Missing method referenced by " + NonAbstractForCompatibility.class, (Throwable)e);
        }
        if (deprecatedMethod.getDeclaringClass().getName().equals(caller.getClassName())) {
            throw new IllegalStateException("Class " + implementingClass.getName() + " must override " + methodToString(callingMethod));
        }
    }
    
    private static Method getCallingMethod(final StackTraceElement callerInfo) {
        Method[] declaredMethods;
        try {
            declaredMethods = Class.forName(callerInfo.getClassName()).getDeclaredMethods();
        }
        catch (final ClassNotFoundException e) {
            throw new AssertionError("Caller class missing?", e);
        }
        for (final Method declaredMethod : declaredMethods) {
            if (declaredMethod.isAnnotationPresent(NonAbstractForCompatibility.class) && declaredMethod.getName().equals(callerInfo.getMethodName())) {
                return declaredMethod;
            }
        }
        throw new IllegalStateException("Failed to find caller method " + callerInfo.getMethodName() + " annotated with " + NonAbstractForCompatibility.class);
    }
    
    private static String methodToString(final Method method) {
        final StringBuilder builder = new StringBuilder(method.getDeclaringClass().getCanonicalName()).append('.').append(method.getName()).append('(');
        Joiner.on(", ").appendTo(builder, (Iterator)Stream.of(method.getParameterTypes()).map((Function<? super Class<?>, ?>)Class::getSimpleName).iterator());
        builder.append(')');
        return builder.toString();
    }
    
    public static boolean isSign(final BlockType blockType) {
        final BlockType sign = BlockTypes.SIGN;
        final BlockType wallSign = BlockTypes.WALL_SIGN;
        return blockType == sign || blockType == wallSign || BlockCategories.SIGNS.contains(blockType);
    }
    
    public static String getHeadOwnerKey() {
        final int dataVersion = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getDataVersion();
        return (dataVersion >= 2566) ? "SkullOwner" : "Owner";
    }
}
