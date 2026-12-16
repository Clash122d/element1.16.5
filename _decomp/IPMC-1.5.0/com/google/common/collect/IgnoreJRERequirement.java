// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.collect;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.TYPE })
@ElementTypesAreNonnullByDefault
@interface IgnoreJRERequirement {
}
