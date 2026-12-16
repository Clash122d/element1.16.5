// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Immutable;

@Immutable
public abstract class BaseNode extends Expression implements FunctionCall, Optimistic
{
    private static final long serialVersionUID = 1L;
    protected final Expression base;
    private final boolean isFunction;
    protected final Type type;
    protected final int programPoint;
    private final boolean isSuper;
    
    public BaseNode(final long token, final int finish, final Expression base, final boolean isFunction, final boolean isSuper) {
        super(token, base.getStart(), finish);
        this.base = base;
        this.isFunction = isFunction;
        this.type = null;
        this.programPoint = -1;
        this.isSuper = isSuper;
    }
    
    protected BaseNode(final BaseNode baseNode, final Expression base, final boolean isFunction, final Type callSiteType, final int programPoint, final boolean isSuper) {
        super(baseNode);
        this.base = base;
        this.isFunction = isFunction;
        this.type = callSiteType;
        this.programPoint = programPoint;
        this.isSuper = isSuper;
    }
    
    public Expression getBase() {
        return this.base;
    }
    
    @Override
    public boolean isFunction() {
        return this.isFunction;
    }
    
    @Override
    public Type getType() {
        return (this.type == null) ? this.getMostPessimisticType() : this.type;
    }
    
    @Override
    public int getProgramPoint() {
        return this.programPoint;
    }
    
    @Override
    public Type getMostOptimisticType() {
        return Type.INT;
    }
    
    @Override
    public Type getMostPessimisticType() {
        return Type.OBJECT;
    }
    
    @Override
    public boolean canBeOptimistic() {
        return true;
    }
    
    public boolean isIndex() {
        return this.isTokenType(TokenType.LBRACKET);
    }
    
    public abstract BaseNode setIsFunction();
    
    public boolean isSuper() {
        return this.isSuper;
    }
    
    public abstract BaseNode setIsSuper();
}
