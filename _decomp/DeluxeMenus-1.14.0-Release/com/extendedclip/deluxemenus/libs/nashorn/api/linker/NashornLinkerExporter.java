// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.linker;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.Bootstrap;
import jdk.dynalink.linker.GuardingDynamicLinker;
import java.util.List;
import jdk.dynalink.linker.GuardingDynamicLinkerExporter;

public final class NashornLinkerExporter extends GuardingDynamicLinkerExporter
{
    @Override
    public List<GuardingDynamicLinker> get() {
        return Bootstrap.getExposedLinkers();
    }
}
