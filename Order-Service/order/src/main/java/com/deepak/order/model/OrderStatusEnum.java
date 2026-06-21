package com.deepak.order.model;


public enum OrderStatusEnum {
  PENDING (1,"STATUS:PENDING","YOUR ORDER IS CURRENTLY PENDING"),
  COMPLETED(2,"STATUS:COMPLETD","YOUR ORDER COMPLTED"),
  REJECTED(3,"STATUS:REJECTED","YOUR ORDER REJECTED");
  private int code;
  private String displayName;
  private String description;
  OrderStatusEnum (int code,String displayName,String description) {
     this.code = code;
      this.displayName = displayName;
      this.description = description;
  }
   public int getCode() {
      return this.code;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getDescription() {
      return this.description;
   }
}
