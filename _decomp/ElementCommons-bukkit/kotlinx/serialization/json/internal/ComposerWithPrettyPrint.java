// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.Json;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lkotlinx/serialization/json/internal/ComposerWithPrettyPrint;", "Lkotlinx/serialization/json/internal/Composer;", "writer", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "json", "Lkotlinx/serialization/json/Json;", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;Lkotlinx/serialization/json/Json;)V", "level", "", "indent", "", "unIndent", "nextItem", "nextItemIfNotFirst", "space", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nComposers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composers.kt\nkotlinx/serialization/json/internal/ComposerWithPrettyPrint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n" })
public final class ComposerWithPrettyPrint extends Composer
{
    @NotNull
    private final Json json;
    private int level;
    
    public ComposerWithPrettyPrint(@NotNull final InternalJsonWriter writer, @NotNull final Json json) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        super(writer);
        this.json = json;
    }
    
    @Override
    public void indent() {
        this.setWritingFirst(true);
        ++this.level;
    }
    
    @Override
    public void unIndent() {
        --this.level;
    }
    
    @Override
    public void nextItem() {
        this.setWritingFirst(false);
        this.print("\n");
        for (int level = this.level, i = 0; i < level; ++i) {
            final int it = i;
            final int n = 0;
            this.print(this.json.getConfiguration().getPrettyPrintIndent());
        }
    }
    
    @Override
    public void nextItemIfNotFirst() {
        if (this.getWritingFirst()) {
            this.setWritingFirst(false);
        }
        else {
            this.nextItem();
        }
    }
    
    @Override
    public void space() {
        this.print(' ');
    }
}
