// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface ImplicitContextReceiver extends ImplicitReceiver
{
    @Nullable
    Name getCustomLabelName();
}
