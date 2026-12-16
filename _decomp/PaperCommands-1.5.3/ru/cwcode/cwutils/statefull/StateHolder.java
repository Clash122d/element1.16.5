// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.statefull;

public class StateHolder<H extends StateHolder<H, S>, S extends State<H, S>>
{
    private S state;
    
    public void setState(final S state) {
        if (this.state != null) {
            ((State<H, S>)this.state).onDisable(this.self());
        }
        this.state = state;
        if (this.state != null) {
            ((State<H, S>)this.state).onEnable(this.self());
        }
    }
    
    private H self() {
        return (H)this;
    }
    
    public S getState() {
        return this.state;
    }
}
