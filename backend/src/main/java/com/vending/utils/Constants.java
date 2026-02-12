package com.vending.utils;

public final class Constants {

    private Constants() {
        // prevent instantiation
    }

    /* ===============================
       CART STATUS
       =============================== */

    public static final int CART_STATUS_ACTIVE       = 1;
    public static final int CART_STATUS_CHECKED_OUT  = 2;
    public static final int CART_STATUS_CLOSED       = 3;
    public static final int CART_STATUS_ABANDONED    = 4;


    /* ===============================
       ORDER STATUS
       =============================== */

    public static final int ORDER_STATUS_CREATED            = 1;
    public static final int ORDER_STATUS_PAID               = 2;
    public static final int ORDER_STATUS_PROCESSING         = 3;
    public static final int ORDER_STATUS_VEND_REQUESTED     = 4;
    public static final int ORDER_STATUS_VENDING_IN_PROGRESS= 5;
    public static final int ORDER_STATUS_VEND_SUCCESS       = 6;
    public static final int ORDER_STATUS_PARTIAL_SUCCESS    = 7;
    public static final int ORDER_STATUS_VEND_FAILED        = 8;
    public static final int ORDER_STATUS_CANCELLED          = 9;
    
    
    /* ================= PAYMENT STATUS ================= */

    public static final int PAYMENT_STATUS_INITIATED        = 1;
    public static final int PAYMENT_STATUS_PENDING          = 2;
    public static final int PAYMENT_STATUS_PAID             = 3;
    public static final int PAYMENT_STATUS_FAILED           = 4;
    public static final int PAYMENT_STATUS_CANCELLED        = 5;
    public static final int PAYMENT_STATUS_REFUND_INITIATED = 6;
    public static final int PAYMENT_STATUS_REFUNDED         = 7;
    
 // GST calculation type
    public static final int GST_INCLUSIVE = 1;
    public static final int GST_EXCLUSIVE = 2;


    /* ===============================
       PAYMENT MODE
       =============================== */

    public static final int PAYMENT_MODE_CASH = 1;
    public static final int PAYMENT_MODE_CARD = 2;
    public static final int PAYMENT_MODE_UPI  = 3;


    /* ===============================
       ITEM CATEGORY
       =============================== */

    public static final int ITEM_CATEGORY_BEVERAGES = 1;
    public static final int ITEM_CATEGORY_SNACKS    = 2;
    public static final int ITEM_CATEGORY_CANDIES   = 3;
    public static final int ITEM_CATEGORY_HEALTHY   = 4;


    /* ===============================
       PERSON TYPE
       =============================== */
    public static final int PERSON_TYPE_ADMIN    = 1;
    public static final int PERSON_TYPE_OPERATOR = 2;
    public static final int PERSON_TYPE_CUSTOMER = 3;



    /* ===============================
       GENERIC STATUS
       =============================== */

    public static final int STATUS_ACTIVE   = 1;
    public static final int STATUS_INACTIVE = 0;

}
