// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Regex;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;

public final class Checks
{
    @Nullable
    private final Name name;
    @Nullable
    private final Regex regex;
    @Nullable
    private final Collection<Name> nameList;
    @NotNull
    private final Function1<FunctionDescriptor, String> additionalCheck;
    @NotNull
    private final Check[] checks;
    
    private Checks(final Name name, final Regex regex, final Collection<Name> nameList, final Function1<? super FunctionDescriptor, String> additionalCheck, final Check... checks) {
        this.name = name;
        this.regex = regex;
        this.nameList = nameList;
        this.additionalCheck = (Function1<FunctionDescriptor, String>)additionalCheck;
        this.checks = checks;
    }
    
    public final boolean isApplicable(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        if (this.name != null && !Intrinsics.areEqual(functionDescriptor.getName(), this.name)) {
            return false;
        }
        if (this.regex != null) {
            final String string = functionDescriptor.getName().asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            if (!this.regex.matches(string)) {
                return false;
            }
        }
        return this.nameList == null || this.nameList.contains(functionDescriptor.getName());
    }
    
    @NotNull
    public final CheckResult checkAll(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        final Check[] checks = this.checks;
        for (int i = 0; i < checks.length; ++i) {
            final Check check = checks[i];
            final String checkResult = check.invoke(functionDescriptor);
            if (checkResult != null) {
                return new CheckResult.IllegalSignature(checkResult);
            }
        }
        final String additionalCheckResult = this.additionalCheck.invoke(functionDescriptor);
        if (additionalCheckResult != null) {
            return new CheckResult.IllegalSignature(additionalCheckResult);
        }
        return CheckResult.SuccessCheck.INSTANCE;
    }
    
    public Checks(@NotNull final Name name, @NotNull final Check[] checks, @NotNull final Function1<? super FunctionDescriptor, String> additionalChecks) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
        this(name, null, null, additionalChecks, (Check[])Arrays.copyOf(checks, checks.length));
    }
    
    public Checks(@NotNull final Regex regex, @NotNull final Check[] checks, @NotNull final Function1<? super FunctionDescriptor, String> additionalChecks) {
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
        this(null, regex, null, additionalChecks, (Check[])Arrays.copyOf(checks, checks.length));
    }
    
    public Checks(@NotNull final Collection<Name> nameList, @NotNull final Check[] checks, @NotNull final Function1<? super FunctionDescriptor, String> additionalChecks) {
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
        this(null, null, nameList, additionalChecks, (Check[])Arrays.copyOf(checks, checks.length));
    }
}
