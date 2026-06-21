package  com.deepak.portifolio.enums;
public enum OrderTypeEnum {
    BUY(1, "Buy / Bid", "Purchase an asset"),
   SELL(2, "Sell / Ask", "Liquidate or short an asset");
    private final int code;
   private final String displayName;
   private final String description;
    OrderTypeEnum(int code, String displayName, String description) {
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