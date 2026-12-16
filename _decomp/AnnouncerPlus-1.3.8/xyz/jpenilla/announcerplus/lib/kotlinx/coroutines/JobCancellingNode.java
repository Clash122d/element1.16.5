// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellingNode;", "J", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;", "job", "(Lkotlinx/coroutines/Job;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class JobCancellingNode<J extends Job> extends JobNode<J>
{
    public JobCancellingNode(@NotNull final J job) {
        super(job);
    }
}
