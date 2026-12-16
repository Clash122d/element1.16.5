// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.CaseFormat;
import java.util.Optional;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;

abstract class InternalErrorDetail<T extends ErrorDetail<T>> extends ErrorDetail<T>
{
    private static final ImmutableSet<ErrorId> DOCUMENTED_ERRORS;
    private static final String DOC_BASE_URL = "https://github.com/google/guice/wiki/";
    protected final ErrorId errorId;
    
    protected InternalErrorDetail(final ErrorId errorId, final String message, final List<Object> sources, final Throwable cause) {
        super(message, sources, cause);
        this.errorId = errorId;
    }
    
    @Override
    protected final Optional<String> getLearnMoreLink() {
        if (InternalErrorDetail.DOCUMENTED_ERRORS.contains(this.errorId)) {
            return Optional.of("https://github.com/google/guice/wiki/" + this.errorId.name());
        }
        return Optional.empty();
    }
    
    @Override
    protected final Optional<String> getErrorIdentifier() {
        if (this.errorId == ErrorId.OTHER) {
            return Optional.empty();
        }
        final String id = "Guice/" + CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, this.errorId.name());
        return Optional.of(id);
    }
    
    static {
        DOCUMENTED_ERRORS = ImmutableSet.builder().add(ErrorId.BINDING_ALREADY_SET).add(ErrorId.CAN_NOT_PROXY_CLASS).add(ErrorId.CIRCULAR_PROXY_DISABLED).add(ErrorId.DUPLICATE_BINDING_ANNOTATIONS).add(ErrorId.DUPLICATE_ELEMENT).add(ErrorId.DUPLICATE_SCOPES).add(ErrorId.ERROR_INJECTING_CONSTRUCTOR).add(ErrorId.ERROR_INJECTING_METHOD).add(ErrorId.ERROR_IN_CUSTOM_PROVIDER).add(ErrorId.INJECT_INNER_CLASS).add(ErrorId.MISSING_CONSTRUCTOR).add(ErrorId.MISSING_IMPLEMENTATION).add(ErrorId.NULL_INJECTED_INTO_NON_NULLABLE).add(ErrorId.NULL_VALUE_IN_MAP).add(ErrorId.SCOPE_NOT_FOUND).add(ErrorId.TOO_MANY_CONSTRUCTORS).build();
    }
}
