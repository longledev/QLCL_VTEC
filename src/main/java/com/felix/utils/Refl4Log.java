/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.felix.utils;


import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/**
 *
 * @author nghiadoan
 *
 * This class is used to extracting for logging all data members (recursively if
 * contains any not-primitive data member, i.e. all data memberss' content will
 * also be extracted in the same manner).
 *
 * For performance reason, this has to be used with care in order to not slow
 * down the system.
 *
 * Additional functionalities also be provided in order to have short, higher-
 * performance logging.
 */
@SuppressWarnings("rawtypes")
public final class Refl4Log {

    private Refl4Log() {
    }
    private static final int DEPTH = 2; // Default depth of data tree
    private static final String AJC = "ajc$";

    public static String toLogStr(Object object) {
        return toLogStr(object, false, DEPTH);
    }

    public static String toLogStr(Object object, int depth) {
        return toLogStr(object, false, depth);
    }

    /*
     * object - Object for logging return value - String to be used with Log4j
     * or similar
     */
    public static String toLogStr(Object object, boolean withType, int depth) {
        if (object == null) {
            return null;
        }

        Class objClass = object.getClass();

        // Check if primitive class then return standard toString() value
        if (objClass.equals(Boolean.class) || objClass.equals(Byte.class)
                || objClass.equals(Character.class) || objClass.equals(Short.class)
                || objClass.equals(Integer.class) || objClass.equals(Long.class)
                || objClass.equals(Double.class) || objClass.equals(Float.class)
                || objClass.equals(BigDecimal.class) || objClass.equals(Date.class)
                || objClass.equals(String.class) || objClass.equals(BitSet.class)
                || objClass.equals(Calendar.class) || objClass.equals(GregorianCalendar.class)
                || objClass.equals(Currency.class) || objClass.equals(Locale.class)) {
            return simpleToLogStr(objClass, object, withType);
        }

        if (depth == 0) {
            return withType ? ("(" + objClass.getSimpleName() + ":...)") : "...";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(objClass.getSimpleName()).append(" "); //.append("{");
            if (objClass.isArray()) { // check if it is an array []
                sb = arrayToLogStr(object, sb, withType, depth);
            } else if (AbstractCollection.class.isInstance(object)) { // check if it is a collection
                sb = collectionToLogStr(object, sb, withType, depth);
            } else if (AbstractMap.class.isInstance(object)) { // check if it is a map
                sb = mapToLogStr(object, sb, withType, depth);
            } else { // If this is not an array
                sb = singleToLogStr(objClass, object, sb, withType, depth);
            }
            return sb.toString();
        }
    }

    private static String simpleToLogStr(Class objClass, Object object, boolean withType) {
        return withType ? ("(" + objClass.getSimpleName() + ":" + object.toString() + ")") : object.toString();
    }

    private static StringBuilder arrayToLogStr(Object object, StringBuilder sb, boolean withType, int depth) {
        int length = Array.getLength(object); // find length
        sb.append("[");
        if (length == 0) {
            sb.append("empty array");
        } else {
            for (int i = 0; i < length; i++) { // extract each array's item
                sb.append(toLogStr(Array.get(object, i), withType, depth - 1));
                if (i < length - 1) {
                    sb.append(";");
                }
            }
        }
        sb.append("]");
        return sb;
    }

    private static StringBuilder collectionToLogStr(Object object, StringBuilder sb, boolean withType, int depth) {
        AbstractCollection collection = AbstractCollection.class.cast(object);
        sb.append("[");
        int size = collection.size(); // find size
        if (size == 0) {
            sb.append("empty collection");
        } else {
            for (Iterator it = collection.iterator(); it.hasNext();) {
                Object o = it.next();
                sb.append(toLogStr(o, withType, depth - 1));
                if (it.hasNext()) {
                    sb.append(";");
                }
            }
        }
        sb.append("]");
        return sb;
    }

    private static StringBuilder mapToLogStr(Object object, StringBuilder sb, boolean withType, int depth) {
        AbstractMap map = AbstractMap.class.cast(object);
        sb.append("[");
        int size = map.size(); // find size
        if (size == 0) {
            sb.append("empty map");
        } else {
            for (Iterator it = map.entrySet().iterator(); it.hasNext();) {
                Map.Entry entry = (Map.Entry) it.next();
                sb.append("{")
                        .append(toLogStr(entry.getKey(), withType, depth - 1))
                        .append(" -> ")
                        .append(toLogStr(entry.getValue(), withType, depth - 1))
                        .append("}");
                if (it.hasNext()) {
                    sb.append(";");
                }
            }
        }
        sb.append("]");
        return sb;
    }

    private static StringBuilder singleToLogStr(Class<?> objClass, Object object, StringBuilder sb, boolean withType, int depth) {
        Field[] fieldList = objClass.getDeclaredFields();
        if ((fieldList == null) || (fieldList.length == 0)) {
            sb.append("[no members]");
        }
        sb.append("{");
        for (int i = 0; i < fieldList.length; i++) { // recursively extract each field
            try {
                Class[] types = {}; // empty (), used for getter
                if (!fieldList[i].getName().startsWith(AJC)) {
                    String capFieldName = Character.toUpperCase(fieldList[i].getName().charAt(0)) + fieldList[i].getName().substring(1);
                    Method method = objClass.getDeclaredMethod("get" + capFieldName, types);
                    method.setAccessible(true); // make method accessible
                    fieldList[i].setAccessible(true); // make field accessible
                    Object[] args = {}; // empty (), used for getter
                    Object fieldValue = method.invoke(object, args);
                    sb.append(fieldList[i].getName()).append(":");
                    if (depth > 0) {
                        sb.append(toLogStr(fieldValue, withType, depth - 1));
                    } else {
                        sb.append(simpleToLogStr(fieldValue.getClass(), fieldValue, withType));
                    }
                    if (i < fieldList.length - 1) {
                        sb.append(",");
                    }
                }
            } catch (IllegalAccessException ex) { // the class method or member can not be accessed
                sb.append("(").append(fieldList[i].getName()).append(":INACESSIBLE)");
            } catch (IllegalArgumentException ex) { // getter needs arguments
                sb.append("(").append(fieldList[i].getName()).append(":NEEDS ARGS)");
            } catch (InvocationTargetException ex) { // getter failed
                sb.append("(").append(fieldList[i].getName()).append(":GETTER FAILED)");
            } catch (NoSuchMethodException ex) { // no getter method
                sb.append("(").append(fieldList[i].getName()).append(":NO GETTER)");
            } catch (SecurityException ex) { // security issue: can not access or wrong policy
                sb.append("(").append(fieldList[i].getName()).append(":SECURITY ISSUE)");
            }
        }
        sb.append("}");
        return sb;
    }
}
