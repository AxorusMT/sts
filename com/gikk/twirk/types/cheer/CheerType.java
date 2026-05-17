package com.gikk.twirk.types.cheer;

public enum CheerType {
   ANIMATED("animated"),
   STATIC("static");

   private final String value;

   CheerType(String s) {
      this.value = s;
   }

   String getValue() {
      return this.value;
   }
}
