// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMultibindingsScanner;", "", "()V", "asModule", "Lru/elementcraft/commons/__libraries__/com/google/inject/Module;", "kotlin-guice" })
public final class KotlinMultibindingsScanner
{
    @NotNull
    public static final KotlinMultibindingsScanner INSTANCE;
    
    @NotNull
    public final Module asModule() {
        return (Module)new KotlinMultibindingsScanner$asModule.KotlinMultibindingsScanner$asModule$1();
    }
    
    private KotlinMultibindingsScanner() {
    }
    
    static {
        INSTANCE = new KotlinMultibindingsScanner();
    }
}
