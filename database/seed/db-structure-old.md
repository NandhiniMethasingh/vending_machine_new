# 🧩 Vending Machine System — Sample Database Schema

Clean, structured, and ready to use in documentation or production apps.

---

## **1. `tb_users` — User Accounts**
Stores all system users: customers, admins, mechanics.

| Column             | Type                          | Description |
|--------------------|-------------------------------|-------------|
| `usr_user_id` (PK) | INT                           | Unique user ID |
| `usr_email`        | VARCHAR                       | Login email |
| `usr_password_hash`| VARCHAR                       | Secure hashed password |
| `usr_full_name`    | VARCHAR                       | Full name |
| `usr_phone`        | VARCHAR                       | Phone / OTP contact |
| `usr_role`         | ENUM(`admin`, `user`, `mechanic`) | Permission role |
| `usr_created_at`   | DATETIME                      | Account creation time |
| `usr_last_login`   | DATETIME                      | Last login time |

---

## **2. `tb_products` — Product Catalog**
Central product definitions (no pricing here).

| Column              | Type      | Description |
|---------------------|-----------|-------------|
| `prd_product_id` (PK)| INT      | Product ID |
| `prd_name`          | VARCHAR   | Product name |
| `prd_description`   | TEXT      | Product details |
| `prd_image_url`     | VARCHAR   | Image URL |
| `prd_category`      | VARCHAR   | Category (chips, drink, snack) |

📌 **Pricing is per machine slot, not stored here.**

---

## **3. `tb_vending_machines` — Physical Machines**

| Column                  | Type                                 | Description |
|-------------------------|--------------------------------------|-------------|
| `mch_machine_id` (PK)   | INT                                  | Machine ID |
| `mch_location`          | VARCHAR                              | Installation location |
| `mch_status`            | ENUM(`active`, `offline`, `maintenance`) | Machine status |
| `mch_last_restocked`    | DATETIME                             | Last restocking time |
| `mch_last_maintained`   | DATETIME                             | Last maintenance check |

---

## **4. `tb_machine_slots` — Slot Inventory & Pricing**
Each slot in a vending machine represents a product with its own price.

| Column               | Type      | Description |
|----------------------|-----------|-------------|
| `slt_slot_id` (PK)   | INT       | Slot ID |
| `slt_machine_id` (FK)| INT       | Belongs to machine |
| `slt_product_id` (FK)| INT       | Product inside slot |
| `slt_slot_number`    | INT       | Physical slot number |
| `slt_quantity`       | INT       | Current stock |
| `slt_max_capacity`   | INT       | Maximum capacity |
| `slt_price`          | DECIMAL   | Price for this slot |

📌 Different machines can sell the **same product at different prices**.

---

## **5. `tb_cart` — Active User Cart**
One active cart per user per machine.

| Column                | Type      | Description |
|-----------------------|-----------|-------------|
| `crt_cart_id` (PK)    | INT       | Cart ID |
| `crt_user_id` (FK)    | INT       | Owner |
| `crt_machine_id` (FK) | INT       | Machine being used |
| `crt_created_at`      | DATETIME  | Cart creation |

---

## **6. `tb_cart_items` — Items Inside Cart**

| Column                     | Type      | Description |
|----------------------------|-----------|-------------|
| `cit_cart_item_id` (PK)    | INT       | Item ID |
| `cit_cart_id` (FK)         | INT       | Parent cart |
| `cit_slot_id` (FK)         | INT       | Source slot (pricing derived from slot) |
| `cit_quantity`             | INT       | Quantity added |

---

## **7. `tb_orders` — Final Orders**
Created after successful payment initiation.

| Column                       | Type                                       | Description |
|------------------------------|--------------------------------------------|-------------|
| `ord_order_id` (PK)          | INT                                        | Order ID |
| `ord_user_id` (FK)           | INT                                        | Customer |
| `ord_machine_id` (FK)        | INT                                        | Machine dispensing |
| `ord_total_amount`           | DECIMAL                                    | Total amount |
| `ord_status`                 | ENUM(`pending`, `paid`, `failed`, `dispensing`, `completed`) | Order status |
| `ord_payment_reference`      | VARCHAR                                    | Payment gateway ref |
| `ord_created_at`             | DATETIME                                   | Order timestamp |

---

## **8. `tb_order_items` — Items Purchased in an Order**

| Column                     | Type      | Description |
|----------------------------|-----------|-------------|
| `oit_order_item_id` (PK)   | INT       | Item ID |
| `oit_order_id` (FK)        | INT       | Parent order |
| `oit_slot_id` (FK)         | INT       | Dispensed from slot |
| `oit_quantity`             | INT       | Quantity purchased |
| `oit_unit_price`           | DECIMAL   | Price at purchase time |

---

## **9. `tb_dispense_logs` — Hardware Interaction Logs**
Tracks what the vending machine actually dispensed.

| Column             | Type                                   | Description |
|--------------------|-----------------------------------------|-------------|
| `dsp_id` (PK)      | INT                                    | Log ID |
| `dsp_order_id` (FK)| INT                                    | Related order |
| `dsp_slot_id` (FK) | INT                                    | Slot dispensing |
| `dsp_quantity`     | INT                                    | Quantity |
| `dsp_status`       | ENUM(`pending`, `success`, `failed`)   | Hardware response |
| `dsp_timestamp`    | DATETIME                               | Event time |

---

## **10. `tb_maintenance_logs` — Machine Issue Tracking**

| Column                  | Type                               | Description |
|-------------------------|--------------------------------------|-------------|
| `log_log_id` (PK)       | INT                                 | Log entry ID |
| `log_machine_id` (FK)   | INT                                 | Machine with issue |
| `log_mechanic_id` (FK)  | INT                                 | Assigned mechanic |
| `log_issue`             | TEXT                                | Reported issue |
| `log_status`            | ENUM(`open`, `in_progress`, `closed`)| Status |
| `log_created_at`        | DATETIME                            | Time reported |
| `log_resolved_at`       | DATETIME                            | Time resolved |

---

## **11. `tb_transaction_history` — Payment Tracking**

| Column                        | Type                                 | Description |
|-------------------------------|--------------------------------------|-------------|
| `th_transaction_id` (PK)      | INT                                  | Transaction ID |
| `th_order_id` (FK)            | INT                                  | Related order |
| `th_user_id` (FK)             | INT                                  | User who paid |
| `th_time_of_transaction`      | DATETIME                             | Timestamp |
| `th_amount`                   | DECIMAL                              | Amount paid |
| `th_status`                   | ENUM(`success`, `failed`, `refunded`)| Result |

---

## **Schema Overview (Quick Reference)**

| Table                   | Purpose |
|-------------------------|---------|
| `tb_users`              | Store all user accounts |
| `tb_products`           | Product definitions |
| `tb_vending_machines`   | Physical machine info |
| `tb_machine_slots`      | Slot inventory + price |
| `tb_cart`               | User’s active cart |
| `tb_cart_items`         | Items inside cart |
| `tb_orders`             | Final orders |
| `tb_order_items`        | Order breakdown |
| `tb_dispense_logs`      | Hardware dispense logs |
| `tb_maintenance_logs`   | Machine maintenance tracking |
| `tb_transaction_history`| Payment history |

---
