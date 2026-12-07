package com.sixtyseven.legacy.staff;

public record StaffNameRecord(String name, String rankLabel, int color, boolean vanished, int latency, int priority) {
   public boolean hasColor() {
      return (this.color & 16777215) != 0;
   }
}
