// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic;

import java.util.Calendar;
import com.sk89q.jchronic.tags.Pointer;

public class Options
{
    private Pointer.PointerType _context;
    private Calendar _now;
    private boolean _guess;
    private boolean _debug;
    private int _ambiguousTimeRange;
    private boolean _compatibilityMode;
    
    public Options() {
        this(Pointer.PointerType.FUTURE, Calendar.getInstance(), true, 6);
    }
    
    public Options(final Calendar now) {
        this(Pointer.PointerType.FUTURE, now, true, 6);
    }
    
    public Options(final Calendar now, final boolean guess) {
        this(Pointer.PointerType.FUTURE, now, guess, 6);
    }
    
    public Options(final Pointer.PointerType context) {
        this(context, Calendar.getInstance(), true, 6);
    }
    
    public Options(final boolean guess) {
        this(Pointer.PointerType.FUTURE, Calendar.getInstance(), guess, 6);
    }
    
    public Options(final int ambiguousTimeRange) {
        this(Pointer.PointerType.FUTURE, Calendar.getInstance(), true, ambiguousTimeRange);
    }
    
    public Options(final Pointer.PointerType context, final Calendar now, final boolean guess, final int ambiguousTimeRange) {
        this._context = context;
        this._now = now;
        this._guess = guess;
        this._ambiguousTimeRange = ambiguousTimeRange;
    }
    
    public void setDebug(final boolean debug) {
        this._debug = debug;
    }
    
    public boolean isDebug() {
        return this._debug;
    }
    
    public void setCompatibilityMode(final boolean compatibilityMode) {
        this._compatibilityMode = compatibilityMode;
    }
    
    public boolean isCompatibilityMode() {
        return this._compatibilityMode;
    }
    
    public void setContext(final Pointer.PointerType context) {
        this._context = context;
    }
    
    public Pointer.PointerType getContext() {
        return this._context;
    }
    
    public void setNow(final Calendar now) {
        this._now = now;
    }
    
    public Calendar getNow() {
        return this._now;
    }
    
    public void setGuess(final boolean guess) {
        this._guess = guess;
    }
    
    public boolean isGuess() {
        return this._guess;
    }
    
    public void setAmbiguousTimeRange(final int ambiguousTimeRange) {
        this._ambiguousTimeRange = ambiguousTimeRange;
    }
    
    public int getAmbiguousTimeRange() {
        return this._ambiguousTimeRange;
    }
}
