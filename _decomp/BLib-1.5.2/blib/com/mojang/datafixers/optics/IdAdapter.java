// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

class IdAdapter<S, T> implements Adapter<S, T, S, T>
{
    static final IdAdapter<?, ?> INSTANCE;
    
    private IdAdapter() {
    }
    
    @Override
    public S from(final S s) {
        return s;
    }
    
    @Override
    public T to(final T b) {
        return b;
    }
    
    @Override
    public String toString() {
        return "id";
    }
    
    static {
        INSTANCE = new IdAdapter<Object, Object>();
    }
}
