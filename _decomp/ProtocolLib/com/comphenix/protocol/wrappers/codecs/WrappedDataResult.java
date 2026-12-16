// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.codecs;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.NoSuchElementException;
import java.util.function.Function;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.util.Optional;
import com.comphenix.protocol.wrappers.AbstractWrapper;

public class WrappedDataResult extends AbstractWrapper
{
    private static final Class<?> HANDLE_TYPE;
    private static final Optional<Class<?>> PARTIAL_DATA_RESULT_CLASS;
    private static final MethodAccessor ERROR_ACCESSOR;
    private static final MethodAccessor RESULT_ACCESSOR;
    private static MethodAccessor PARTIAL_RESULT_MESSAGE_ACCESSOR;
    
    public WrappedDataResult(final Object handle) {
        super(WrappedDataResult.HANDLE_TYPE);
        this.setHandle(handle);
    }
    
    public static WrappedDataResult fromHandle(final Object handle) {
        return new WrappedDataResult(handle);
    }
    
    public Optional<Object> getResult() {
        return (Optional)WrappedDataResult.RESULT_ACCESSOR.invoke(this.handle, new Object[0]);
    }
    
    public Optional<String> getErrorMessage() {
        return (Optional)WrappedDataResult.ERROR_ACCESSOR.invoke(this.handle, new Object[0]);
    }
    
    public Object getOrThrow(final Function<String, Throwable> errorHandler) {
        final Optional<String> err = this.getErrorMessage();
        if (err.isPresent()) {
            return errorHandler.apply((String)WrappedDataResult.PARTIAL_RESULT_MESSAGE_ACCESSOR.invoke(err.get(), new Object[0]));
        }
        final Optional<Object> result = this.getResult();
        if (result.isPresent()) {
            return result.get();
        }
        throw new NoSuchElementException();
    }
    
    static {
        HANDLE_TYPE = MinecraftReflection.getLibraryClass("com.mojang.serialization.DataResult");
        PARTIAL_DATA_RESULT_CLASS = MinecraftReflection.getOptionalLibraryClass("com.mojang.serialization.DataResult$PartialResult");
        ERROR_ACCESSOR = Accessors.getMethodAccessor(WrappedDataResult.HANDLE_TYPE, "error", (Class<?>[])new Class[0]);
        RESULT_ACCESSOR = Accessors.getMethodAccessor(WrappedDataResult.HANDLE_TYPE, "result", (Class<?>[])new Class[0]);
        if (WrappedDataResult.PARTIAL_DATA_RESULT_CLASS.isPresent()) {
            WrappedDataResult.PARTIAL_RESULT_MESSAGE_ACCESSOR = Accessors.getMethodAccessor(WrappedDataResult.PARTIAL_DATA_RESULT_CLASS.get(), "message", (Class<?>[])new Class[0]);
        }
    }
}
