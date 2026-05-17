package com.sun.jna;

import java.lang.reflect.Method;

abstract class VarArgsChecker {
   private VarArgsChecker() {
   }

   static VarArgsChecker create() {
      try {
         Method isVarArgsMethod = Method.class.getMethod("isVarArgs");
         return isVarArgsMethod != null ? new VarArgsChecker.RealVarArgsChecker() : new VarArgsChecker.NoVarArgsChecker();
      } catch (NoSuchMethodException e) {
         return new VarArgsChecker.NoVarArgsChecker();
      } catch (SecurityException e) {
         return new VarArgsChecker.NoVarArgsChecker();
      }
   }

   abstract boolean isVarArgs(Method var1);

   abstract int fixedArgs(Method var1);

   private static final class NoVarArgsChecker extends VarArgsChecker {
      private NoVarArgsChecker() {
      }

      @Override
      boolean isVarArgs(Method m) {
         return false;
      }

      @Override
      int fixedArgs(Method m) {
         return 0;
      }
   }

   private static final class RealVarArgsChecker extends VarArgsChecker {
      private RealVarArgsChecker() {
      }

      @Override
      boolean isVarArgs(Method m) {
         return m.isVarArgs();
      }

      @Override
      int fixedArgs(Method m) {
         return m.isVarArgs() ? m.getParameterTypes().length - 1 : 0;
      }
   }
}
