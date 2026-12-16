// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

import com.graphbuilder.struc.Stack;

public class ExpressionTree
{
    private ExpressionTree() {
    }
    
    public static Expression parse(final String s) {
        if (s == null) {
            throw new ExpressionParseException("Expression string cannot be null.", -1);
        }
        return build(s, 0);
    }
    
    private static Expression build(final String s, final int indexErrorOffset) {
        if (s.trim().length() == 0) {
            return null;
        }
        final Stack s2 = new Stack();
        final Stack s3 = new Stack();
        boolean term = true;
        boolean signed = false;
        boolean negate = false;
    Label_1199:
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c != ' ' && c != '\t') {
                if (c != '\n') {
                    if (term) {
                        if (c == '(') {
                            if (negate) {
                                throw new ExpressionParseException("Open bracket found after negate.", i);
                            }
                            s3.push("(");
                        }
                        else if (!signed && (c == '+' || c == '-')) {
                            signed = true;
                            if (c == '-') {
                                negate = true;
                            }
                        }
                        else if ((c >= '0' && c <= '9') || c == '.') {
                            int j = i + 1;
                            while (j < s.length()) {
                                c = s.charAt(j);
                                if ((c >= '0' && c <= '9') || c == '.') {
                                    ++j;
                                }
                                else {
                                    if (c == 'e' || c == 'E') {
                                        if (++j < s.length()) {
                                            c = s.charAt(j);
                                            if (c != '+' && c != '-' && (c < '0' || c > '9')) {
                                                throw new ExpressionParseException("Expected digit, plus sign or minus sign but found: " + String.valueOf(c), j + indexErrorOffset);
                                            }
                                            ++j;
                                        }
                                        while (j < s.length()) {
                                            c = s.charAt(j);
                                            if (c < '0') {
                                                break;
                                            }
                                            if (c > '9') {
                                                break;
                                            }
                                            ++j;
                                        }
                                        break;
                                    }
                                    break;
                                }
                            }
                            double d = 0.0;
                            final String _d = s.substring(i, j);
                            try {
                                d = Double.parseDouble(_d);
                            }
                            catch (final Throwable t) {
                                throw new ExpressionParseException("Improperly formatted value: " + _d, i + indexErrorOffset);
                            }
                            if (negate) {
                                d = -d;
                            }
                            s2.push(new ValNode(d));
                            i = j - 1;
                            negate = false;
                            term = false;
                            signed = false;
                        }
                        else {
                            if (c == ',' || c == ')' || c == '^' || c == '*' || c == '/' || c == '+' || c == '-') {
                                throw new ExpressionParseException("Unexpected character: " + String.valueOf(c), i + indexErrorOffset);
                            }
                            int j;
                            for (j = i + 1; j < s.length(); ++j) {
                                c = s.charAt(j);
                                if (c == ',' || c == ' ' || c == '\t' || c == '\n' || c == '(' || c == ')' || c == '^' || c == '*' || c == '/' || c == '+' || c == '-') {
                                    break;
                                }
                            }
                            if (j < s.length()) {
                                int k;
                                for (k = j; (c == ' ' || c == '\t' || c == '\n') && ++k != s.length(); c = s.charAt(k)) {}
                                if (c == '(') {
                                    final FuncNode fn = new FuncNode(s.substring(i, j), negate);
                                    int b = 1;
                                    int kOld = k + 1;
                                    while (b != 0) {
                                        if (++k >= s.length()) {
                                            throw new ExpressionParseException("Missing function close bracket.", i + indexErrorOffset);
                                        }
                                        c = s.charAt(k);
                                        if (c == ')') {
                                            --b;
                                        }
                                        else if (c == '(') {
                                            ++b;
                                        }
                                        else {
                                            if (c != ',' || b != 1) {
                                                continue;
                                            }
                                            final Expression o = build(s.substring(kOld, k), kOld);
                                            if (o == null) {
                                                throw new ExpressionParseException("Incomplete function.", kOld + indexErrorOffset);
                                            }
                                            fn.add(o);
                                            kOld = k + 1;
                                        }
                                    }
                                    final Expression o = build(s.substring(kOld, k), kOld);
                                    if (o == null) {
                                        if (fn.numChildren() > 0) {
                                            throw new ExpressionParseException("Incomplete function.", kOld + indexErrorOffset);
                                        }
                                    }
                                    else {
                                        fn.add(o);
                                    }
                                    s2.push(fn);
                                    i = k;
                                }
                                else {
                                    s2.push(new VarNode(s.substring(i, j), negate));
                                    i = k - 1;
                                }
                            }
                            else {
                                s2.push(new VarNode(s.substring(i, j), negate));
                                i = j - 1;
                            }
                            negate = false;
                            term = false;
                            signed = false;
                        }
                    }
                    else {
                        if (c == ')') {
                            final Stack s4 = new Stack();
                            final Stack s5 = new Stack();
                            while (!s3.isEmpty()) {
                                final Object o2 = s3.pop();
                                if (o2.equals("(")) {
                                    s4.addToTail(s2.pop());
                                    s2.push(build(s4, s5));
                                    continue Label_1199;
                                }
                                s4.addToTail(s2.pop());
                                s5.addToTail(o2);
                            }
                            throw new ExpressionParseException("Missing open bracket.", i + indexErrorOffset);
                        }
                        if (c != '^' && c != '*' && c != '/' && c != '+' && c != '-') {
                            throw new ExpressionParseException("Expected operator or close bracket but found: " + String.valueOf(c), i + indexErrorOffset);
                        }
                        term = true;
                        s3.push(String.valueOf(c));
                    }
                }
            }
        }
        if (s2.size() != s3.size() + 1) {
            throw new ExpressionParseException("Incomplete expression.", indexErrorOffset + s.length());
        }
        return build(s2, s3);
    }
    
    private static Expression build(final Stack s1, final Stack s2) {
        final Stack s3 = new Stack();
        final Stack s4 = new Stack();
        while (!s2.isEmpty()) {
            final Object o = s2.removeTail();
            final Object o2 = s1.removeTail();
            final Object o3 = s1.removeTail();
            if (o.equals("^")) {
                s1.addToTail(new PowNode((Expression)o2, (Expression)o3));
            }
            else {
                s1.addToTail(o3);
                s4.push(o);
                s3.push(o2);
            }
        }
        s3.push(s1.pop());
        while (!s4.isEmpty()) {
            final Object o = s4.removeTail();
            final Object o2 = s3.removeTail();
            final Object o3 = s3.removeTail();
            if (o.equals("*")) {
                s3.addToTail(new MultNode((Expression)o2, (Expression)o3));
            }
            else if (o.equals("/")) {
                s3.addToTail(new DivNode((Expression)o2, (Expression)o3));
            }
            else {
                s3.addToTail(o3);
                s2.push(o);
                s1.push(o2);
            }
        }
        s1.push(s3.pop());
        while (!s2.isEmpty()) {
            final Object o = s2.removeTail();
            final Object o2 = s1.removeTail();
            final Object o3 = s1.removeTail();
            if (o.equals("+")) {
                s1.addToTail(new AddNode((Expression)o2, (Expression)o3));
            }
            else {
                if (!o.equals("-")) {
                    throw new ExpressionParseException("Unknown operator: " + o, -1);
                }
                s1.addToTail(new SubNode((Expression)o2, (Expression)o3));
            }
        }
        return (Expression)s1.pop();
    }
}
