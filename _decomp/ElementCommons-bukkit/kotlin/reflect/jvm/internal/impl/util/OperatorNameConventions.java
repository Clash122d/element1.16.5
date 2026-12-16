// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.TuplesKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import java.util.Set;
import kotlin.text.Regex;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public final class OperatorNameConventions
{
    @NotNull
    public static final OperatorNameConventions INSTANCE;
    @JvmField
    @NotNull
    public static final Name GET_VALUE;
    @JvmField
    @NotNull
    public static final Name SET_VALUE;
    @JvmField
    @NotNull
    public static final Name PROVIDE_DELEGATE;
    @JvmField
    @NotNull
    public static final Name EQUALS;
    @JvmField
    @NotNull
    public static final Name HASH_CODE;
    @JvmField
    @NotNull
    public static final Name COMPARE_TO;
    @JvmField
    @NotNull
    public static final Name CONTAINS;
    @JvmField
    @NotNull
    public static final Name INVOKE;
    @JvmField
    @NotNull
    public static final Name ITERATOR;
    @JvmField
    @NotNull
    public static final Name GET;
    @JvmField
    @NotNull
    public static final Name SET;
    @JvmField
    @NotNull
    public static final Name NEXT;
    @JvmField
    @NotNull
    public static final Name HAS_NEXT;
    @JvmField
    @NotNull
    public static final Name TO_STRING;
    @JvmField
    @NotNull
    public static final Regex COMPONENT_REGEX;
    @JvmField
    @NotNull
    public static final Name AND;
    @JvmField
    @NotNull
    public static final Name OR;
    @JvmField
    @NotNull
    public static final Name XOR;
    @JvmField
    @NotNull
    public static final Name INV;
    @JvmField
    @NotNull
    public static final Name SHL;
    @JvmField
    @NotNull
    public static final Name SHR;
    @JvmField
    @NotNull
    public static final Name USHR;
    @JvmField
    @NotNull
    public static final Name INC;
    @JvmField
    @NotNull
    public static final Name DEC;
    @JvmField
    @NotNull
    public static final Name PLUS;
    @JvmField
    @NotNull
    public static final Name MINUS;
    @JvmField
    @NotNull
    public static final Name NOT;
    @JvmField
    @NotNull
    public static final Name UNARY_MINUS;
    @JvmField
    @NotNull
    public static final Name UNARY_PLUS;
    @JvmField
    @NotNull
    public static final Name TIMES;
    @JvmField
    @NotNull
    public static final Name DIV;
    @JvmField
    @NotNull
    public static final Name MOD;
    @JvmField
    @NotNull
    public static final Name REM;
    @JvmField
    @NotNull
    public static final Name RANGE_TO;
    @JvmField
    @NotNull
    public static final Name RANGE_UNTIL;
    @JvmField
    @NotNull
    public static final Name TIMES_ASSIGN;
    @JvmField
    @NotNull
    public static final Name DIV_ASSIGN;
    @JvmField
    @NotNull
    public static final Name MOD_ASSIGN;
    @JvmField
    @NotNull
    public static final Name REM_ASSIGN;
    @JvmField
    @NotNull
    public static final Name PLUS_ASSIGN;
    @JvmField
    @NotNull
    public static final Name MINUS_ASSIGN;
    @JvmField
    @NotNull
    public static final Name TO_DOUBLE;
    @JvmField
    @NotNull
    public static final Name TO_FLOAT;
    @JvmField
    @NotNull
    public static final Name TO_LONG;
    @JvmField
    @NotNull
    public static final Name TO_INT;
    @JvmField
    @NotNull
    public static final Name TO_CHAR;
    @JvmField
    @NotNull
    public static final Name TO_SHORT;
    @JvmField
    @NotNull
    public static final Name TO_BYTE;
    @JvmField
    @NotNull
    public static final Set<Name> UNARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> SIMPLE_UNARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> BINARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> SIMPLE_BINARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> BITWISE_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> SIMPLE_BITWISE_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> ALL_BINARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> ASSIGNMENT_OPERATIONS;
    @JvmField
    @NotNull
    public static final Set<Name> DELEGATED_PROPERTY_OPERATORS;
    @JvmField
    @NotNull
    public static final Map<Name, Name> MOD_OPERATORS_REPLACEMENT;
    @JvmField
    @NotNull
    public static final Set<Name> STATEMENT_LIKE_OPERATORS;
    @JvmField
    @NotNull
    public static final Set<Name> NUMBER_CONVERSIONS;
    @NotNull
    private static final Map<Name, String> TOKENS_BY_OPERATOR_NAME;
    
    private OperatorNameConventions() {
    }
    
    static {
        INSTANCE = new OperatorNameConventions();
        final Name identifier = Name.identifier("getValue");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        GET_VALUE = identifier;
        final Name identifier2 = Name.identifier("setValue");
        Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
        SET_VALUE = identifier2;
        final Name identifier3 = Name.identifier("provideDelegate");
        Intrinsics.checkNotNullExpressionValue(identifier3, "identifier(...)");
        PROVIDE_DELEGATE = identifier3;
        final Name identifier4 = Name.identifier("equals");
        Intrinsics.checkNotNullExpressionValue(identifier4, "identifier(...)");
        EQUALS = identifier4;
        final Name identifier5 = Name.identifier("hashCode");
        Intrinsics.checkNotNullExpressionValue(identifier5, "identifier(...)");
        HASH_CODE = identifier5;
        final Name identifier6 = Name.identifier("compareTo");
        Intrinsics.checkNotNullExpressionValue(identifier6, "identifier(...)");
        COMPARE_TO = identifier6;
        final Name identifier7 = Name.identifier("contains");
        Intrinsics.checkNotNullExpressionValue(identifier7, "identifier(...)");
        CONTAINS = identifier7;
        final Name identifier8 = Name.identifier("invoke");
        Intrinsics.checkNotNullExpressionValue(identifier8, "identifier(...)");
        INVOKE = identifier8;
        final Name identifier9 = Name.identifier("iterator");
        Intrinsics.checkNotNullExpressionValue(identifier9, "identifier(...)");
        ITERATOR = identifier9;
        final Name identifier10 = Name.identifier("get");
        Intrinsics.checkNotNullExpressionValue(identifier10, "identifier(...)");
        GET = identifier10;
        final Name identifier11 = Name.identifier("set");
        Intrinsics.checkNotNullExpressionValue(identifier11, "identifier(...)");
        SET = identifier11;
        final Name identifier12 = Name.identifier("next");
        Intrinsics.checkNotNullExpressionValue(identifier12, "identifier(...)");
        NEXT = identifier12;
        final Name identifier13 = Name.identifier("hasNext");
        Intrinsics.checkNotNullExpressionValue(identifier13, "identifier(...)");
        HAS_NEXT = identifier13;
        final Name identifier14 = Name.identifier("toString");
        Intrinsics.checkNotNullExpressionValue(identifier14, "identifier(...)");
        TO_STRING = identifier14;
        COMPONENT_REGEX = new Regex("component\\d+");
        final Name identifier15 = Name.identifier("and");
        Intrinsics.checkNotNullExpressionValue(identifier15, "identifier(...)");
        AND = identifier15;
        final Name identifier16 = Name.identifier("or");
        Intrinsics.checkNotNullExpressionValue(identifier16, "identifier(...)");
        OR = identifier16;
        final Name identifier17 = Name.identifier("xor");
        Intrinsics.checkNotNullExpressionValue(identifier17, "identifier(...)");
        XOR = identifier17;
        final Name identifier18 = Name.identifier("inv");
        Intrinsics.checkNotNullExpressionValue(identifier18, "identifier(...)");
        INV = identifier18;
        final Name identifier19 = Name.identifier("shl");
        Intrinsics.checkNotNullExpressionValue(identifier19, "identifier(...)");
        SHL = identifier19;
        final Name identifier20 = Name.identifier("shr");
        Intrinsics.checkNotNullExpressionValue(identifier20, "identifier(...)");
        SHR = identifier20;
        final Name identifier21 = Name.identifier("ushr");
        Intrinsics.checkNotNullExpressionValue(identifier21, "identifier(...)");
        USHR = identifier21;
        final Name identifier22 = Name.identifier("inc");
        Intrinsics.checkNotNullExpressionValue(identifier22, "identifier(...)");
        INC = identifier22;
        final Name identifier23 = Name.identifier("dec");
        Intrinsics.checkNotNullExpressionValue(identifier23, "identifier(...)");
        DEC = identifier23;
        final Name identifier24 = Name.identifier("plus");
        Intrinsics.checkNotNullExpressionValue(identifier24, "identifier(...)");
        PLUS = identifier24;
        final Name identifier25 = Name.identifier("minus");
        Intrinsics.checkNotNullExpressionValue(identifier25, "identifier(...)");
        MINUS = identifier25;
        final Name identifier26 = Name.identifier("not");
        Intrinsics.checkNotNullExpressionValue(identifier26, "identifier(...)");
        NOT = identifier26;
        final Name identifier27 = Name.identifier("unaryMinus");
        Intrinsics.checkNotNullExpressionValue(identifier27, "identifier(...)");
        UNARY_MINUS = identifier27;
        final Name identifier28 = Name.identifier("unaryPlus");
        Intrinsics.checkNotNullExpressionValue(identifier28, "identifier(...)");
        UNARY_PLUS = identifier28;
        final Name identifier29 = Name.identifier("times");
        Intrinsics.checkNotNullExpressionValue(identifier29, "identifier(...)");
        TIMES = identifier29;
        final Name identifier30 = Name.identifier("div");
        Intrinsics.checkNotNullExpressionValue(identifier30, "identifier(...)");
        DIV = identifier30;
        final Name identifier31 = Name.identifier("mod");
        Intrinsics.checkNotNullExpressionValue(identifier31, "identifier(...)");
        MOD = identifier31;
        final Name identifier32 = Name.identifier("rem");
        Intrinsics.checkNotNullExpressionValue(identifier32, "identifier(...)");
        REM = identifier32;
        final Name identifier33 = Name.identifier("rangeTo");
        Intrinsics.checkNotNullExpressionValue(identifier33, "identifier(...)");
        RANGE_TO = identifier33;
        final Name identifier34 = Name.identifier("rangeUntil");
        Intrinsics.checkNotNullExpressionValue(identifier34, "identifier(...)");
        RANGE_UNTIL = identifier34;
        final Name identifier35 = Name.identifier("timesAssign");
        Intrinsics.checkNotNullExpressionValue(identifier35, "identifier(...)");
        TIMES_ASSIGN = identifier35;
        final Name identifier36 = Name.identifier("divAssign");
        Intrinsics.checkNotNullExpressionValue(identifier36, "identifier(...)");
        DIV_ASSIGN = identifier36;
        final Name identifier37 = Name.identifier("modAssign");
        Intrinsics.checkNotNullExpressionValue(identifier37, "identifier(...)");
        MOD_ASSIGN = identifier37;
        final Name identifier38 = Name.identifier("remAssign");
        Intrinsics.checkNotNullExpressionValue(identifier38, "identifier(...)");
        REM_ASSIGN = identifier38;
        final Name identifier39 = Name.identifier("plusAssign");
        Intrinsics.checkNotNullExpressionValue(identifier39, "identifier(...)");
        PLUS_ASSIGN = identifier39;
        final Name identifier40 = Name.identifier("minusAssign");
        Intrinsics.checkNotNullExpressionValue(identifier40, "identifier(...)");
        MINUS_ASSIGN = identifier40;
        final Name identifier41 = Name.identifier("toDouble");
        Intrinsics.checkNotNullExpressionValue(identifier41, "identifier(...)");
        TO_DOUBLE = identifier41;
        final Name identifier42 = Name.identifier("toFloat");
        Intrinsics.checkNotNullExpressionValue(identifier42, "identifier(...)");
        TO_FLOAT = identifier42;
        final Name identifier43 = Name.identifier("toLong");
        Intrinsics.checkNotNullExpressionValue(identifier43, "identifier(...)");
        TO_LONG = identifier43;
        final Name identifier44 = Name.identifier("toInt");
        Intrinsics.checkNotNullExpressionValue(identifier44, "identifier(...)");
        TO_INT = identifier44;
        final Name identifier45 = Name.identifier("toChar");
        Intrinsics.checkNotNullExpressionValue(identifier45, "identifier(...)");
        TO_CHAR = identifier45;
        final Name identifier46 = Name.identifier("toShort");
        Intrinsics.checkNotNullExpressionValue(identifier46, "identifier(...)");
        TO_SHORT = identifier46;
        final Name identifier47 = Name.identifier("toByte");
        Intrinsics.checkNotNullExpressionValue(identifier47, "identifier(...)");
        TO_BYTE = identifier47;
        UNARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.INC, OperatorNameConventions.DEC, OperatorNameConventions.UNARY_PLUS, OperatorNameConventions.UNARY_MINUS, OperatorNameConventions.NOT, OperatorNameConventions.INV });
        SIMPLE_UNARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.UNARY_PLUS, OperatorNameConventions.UNARY_MINUS, OperatorNameConventions.NOT, OperatorNameConventions.INV });
        BINARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.TIMES, OperatorNameConventions.PLUS, OperatorNameConventions.MINUS, OperatorNameConventions.DIV, OperatorNameConventions.MOD, OperatorNameConventions.REM, OperatorNameConventions.RANGE_TO, OperatorNameConventions.RANGE_UNTIL });
        SIMPLE_BINARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.TIMES, OperatorNameConventions.PLUS, OperatorNameConventions.MINUS, OperatorNameConventions.DIV, OperatorNameConventions.MOD, OperatorNameConventions.REM });
        BITWISE_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.AND, OperatorNameConventions.OR, OperatorNameConventions.XOR, OperatorNameConventions.INV, OperatorNameConventions.SHL, OperatorNameConventions.SHR, OperatorNameConventions.USHR });
        SIMPLE_BITWISE_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.AND, OperatorNameConventions.OR, OperatorNameConventions.XOR, OperatorNameConventions.SHL, OperatorNameConventions.SHR, OperatorNameConventions.USHR });
        ALL_BINARY_OPERATION_NAMES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends Name>)OperatorNameConventions.BINARY_OPERATION_NAMES, (Iterable<? extends Name>)OperatorNameConventions.BITWISE_OPERATION_NAMES), (Iterable<? extends Name>)SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.EQUALS, OperatorNameConventions.CONTAINS, OperatorNameConventions.COMPARE_TO }));
        ASSIGNMENT_OPERATIONS = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.TIMES_ASSIGN, OperatorNameConventions.DIV_ASSIGN, OperatorNameConventions.MOD_ASSIGN, OperatorNameConventions.REM_ASSIGN, OperatorNameConventions.PLUS_ASSIGN, OperatorNameConventions.MINUS_ASSIGN });
        DELEGATED_PROPERTY_OPERATORS = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.GET_VALUE, OperatorNameConventions.SET_VALUE, OperatorNameConventions.PROVIDE_DELEGATE });
        MOD_OPERATORS_REPLACEMENT = MapsKt__MapsKt.mapOf(TuplesKt.to(OperatorNameConventions.MOD, OperatorNameConventions.REM), TuplesKt.to(OperatorNameConventions.MOD_ASSIGN, OperatorNameConventions.REM_ASSIGN));
        STATEMENT_LIKE_OPERATORS = SetsKt___SetsKt.plus((Set<? extends Name>)SetsKt__SetsJVMKt.setOf(OperatorNameConventions.SET), (Iterable<? extends Name>)OperatorNameConventions.ASSIGNMENT_OPERATIONS);
        NUMBER_CONVERSIONS = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.TO_DOUBLE, OperatorNameConventions.TO_FLOAT, OperatorNameConventions.TO_LONG, OperatorNameConventions.TO_INT, OperatorNameConventions.TO_SHORT, OperatorNameConventions.TO_BYTE, OperatorNameConventions.TO_CHAR });
        TOKENS_BY_OPERATOR_NAME = MapsKt__MapsKt.mapOf(TuplesKt.to(OperatorNameConventions.INC, "++"), TuplesKt.to(OperatorNameConventions.DEC, "--"), TuplesKt.to(OperatorNameConventions.UNARY_PLUS, "+"), TuplesKt.to(OperatorNameConventions.UNARY_MINUS, "-"), TuplesKt.to(OperatorNameConventions.NOT, "!"), TuplesKt.to(OperatorNameConventions.TIMES, "*"), TuplesKt.to(OperatorNameConventions.PLUS, "+"), TuplesKt.to(OperatorNameConventions.MINUS, "-"), TuplesKt.to(OperatorNameConventions.DIV, "/"), TuplesKt.to(OperatorNameConventions.REM, "%"), TuplesKt.to(OperatorNameConventions.RANGE_TO, ".."), TuplesKt.to(OperatorNameConventions.RANGE_UNTIL, "..<"));
    }
}
