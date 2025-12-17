# 🧾 Vending Machine Database Structure

This document describes the **database schema** for the Vending Machine Management System in a **clean, simple, and readable format**.

---

## 🧑 Person & User Management

### 1️⃣ person_master
Stores all people in the system (customers, staff, mechanics, admins).

| Column | Type | Description |
|------|------|-------------|
| person_id | INT (PK) | Unique person ID |
| person_name | VARCHAR | Full name |
| person_type | INT (FK) | Type (Customer / Staff / Admin) |
| person_status | INT (FK) | Active / Inactive |
| person_gender | INT (FK) | Gender code |
| person_dob | DATE | Date of birth |
| person_created_at | TIMESTAMP | Account created time |
| person_last_login | TIMESTAMP | Last login time |
| person_organization_id | INT (FK) | Organization mapping |

---

### 2️⃣ customer_master
Customer-specific mapping (inherits from `person_master`).

| Column | Type | Description |
|------|------|-------------|
| cus_id | INT (PK, FK) | References person_master |

---

### 3️⃣ staff_master
Staff details (technicians, admins, operators).

| Column | Type | Description |
|------|------|-------------|
| stf_id | INT (PK, FK) | References person_master |
| stf_role | INT (FK) | Staff role |
| stf_org_id | INT (FK) | Organization |

---

### 4️⃣ contact_details
Stores contact information for people.

| Column | Type | Description |
|------|------|-------------|
| cnt_id | INT (PK) | Contact ID |
| cnt_person_id | INT (FK) | Person ID |
| cnt_email | VARCHAR | Email address |
| cnt_phone | VARCHAR | Phone number |

---

### 5️⃣ tb_user
Authentication table.

| Column | Type | Description |
|------|------|-------------|
| user_id | INT (PK) | User ID |
| user_name | VARCHAR | Login username |
| user_password | VARCHAR | Encrypted password |
| user_person_id | INT (FK) | Linked person |

---

## 🏢 Organization & Codes

### 6️⃣ organization
Stores company / vendor / operator details.

| Column | Type | Description |
|------|------|-------------|
| org_id | INT (PK) | Organization ID |
| org_name | VARCHAR | Organization name |
| org_place_id | INT (FK) | Location code |

---

### 7️⃣ code_list
Master lookup table for statuses, roles, types, categories.

| Column | Type | Description |
|------|------|-------------|
| cl_id | INT (PK) | Code ID |
| cl_group | VARCHAR | Code group (STATUS, ROLE, etc.) |
| cl_label | VARCHAR | Display label |
| cl_status | INT | Active / Inactive |

---

## 🛒 Product & Machine Management

### 8️⃣ tb_products
Product catalog.

| Column | Type | Description |
|------|------|-------------|
| prd_id | BIGINT (PK) | Product ID |
| prd_name | VARCHAR | Product name |
| prd_description | TEXT | Description |
| prd_image_url | VARCHAR | Image URL |
| prd_category | INT (FK) | Category code |

---

### 9️⃣ tb_vending_machines
Vending machine details.

| Column | Type | Description |
|------|------|-------------|
| mch_id | BIGINT (PK) | Machine ID |
| mch_scrt | CHAR(6) | Unique machine secret |
| mch_location | VARCHAR | Location |
| mch_qr_image_url | VARCHAR | QR code image |
| mch_status | INT (FK) | Machine status |
| mch_last_restocked | TIMESTAMP | Last restock time |
| mch_last_maintained | TIMESTAMP | Last maintenance |

---

### 🔟 tb_machine_slots
Individual slots inside machines.

| Column | Type | Description |
|------|------|-------------|
| slt_id | BIGINT (PK) | Slot ID |
| slt_machine_id | BIGINT (FK) | Machine ID |
| slt_product_id | BIGINT (FK) | Product ID |
| slt_slot_number | INT | Slot number |
| slt_quantity | INT | Current quantity |
| slt_max_capacity | INT | Max capacity |
| slt_price | DECIMAL | Price |

---

## 🛍️ Cart & Orders

### 1️⃣1️⃣ tb_cart
Temporary cart per user per machine.

| Column | Type | Description |
|------|------|-------------|
| crt_id | INT (PK) | Cart ID |
| crt_user_id | INT (FK) | User |
| crt_machine_id | BIGINT (FK) | Machine |
| crt_created_at | TIMESTAMP | Created time |

---

### 1️⃣2️⃣ tb_cart_items
Items inside cart.

| Column | Type | Description |
|------|------|-------------|
| cit_id | INT (PK) | Item ID |
| cit_cart_id | INT (FK) | Cart ID |
| cit_slot_id | BIGINT (FK) | Slot |
| cit_quantity | INT | Quantity |
| cit_total_amount | DECIMAL | Total price |

---

### 1️⃣3️⃣ tb_orders
Confirmed orders.

| Column | Type | Description |
|------|------|-------------|
| ord_id | INT (PK) | Order ID |
| ord_user_id | INT (FK) | User |
| ord_machine_id | BIGINT (FK) | Machine |
| ord_total_amount | DECIMAL | Total amount |
| ord_status | INT (FK) | Order status |
| ord_payment_reference | VARCHAR | Payment ref |
| ord_created_at | TIMESTAMP | Created time |

---

### 1️⃣4️⃣ tb_order_items
Order item details.

| Column | Type | Description |
|------|------|-------------|
| oit_id | INT (PK) | Order item ID |
| oit_order_id | INT (FK) | Order ID |
| oit_slot_id | BIGINT (FK) | Slot |
| oit_quantity | INT | Quantity |
| oit_unit_price | DECIMAL | Unit price |

---

## ⚙️ Operations & Logs

### 1️⃣5️⃣ tb_dispense_logs
Tracks dispensing operations.

| Column | Type | Description |
|------|------|-------------|
| dsp_id | INT (PK) | Log ID |
| dsp_order_id | INT (FK) | Order ID |
| dsp_slot_id | BIGINT (FK) | Slot |
| dsp_quantity | INT | Quantity |
| dsp_status | INT (FK) | Dispense status |
| dsp_timestamp | TIMESTAMP | Time |

---

### 1️⃣6️⃣ tb_maintenance_logs
Machine maintenance history.

| Column | Type | Description |
|------|------|-------------|
| log_id | INT (PK) | Log ID |
| log_machine_id | BIGINT (FK) | Machine |
| log_mechanic_id | INT (FK) | Mechanic |
| log_issue | TEXT | Issue |
| log_status | INT (FK) | Status |
| log_created_at | TIMESTAMP | Created |
| log_resolved_at | TIMESTAMP | Resolved |

---

## 💳 Payments & Transactions

### 1️⃣7️⃣ tb_transaction_history
Tracks financial transactions.

| Column | Type | Description |
|------|------|-------------|
| th_id | INT (PK) | Transaction ID |
| th_order_id | INT (FK) | Order |
| th_user_id | INT (FK) | User |
| th_time_of_transaction | TIMESTAMP | Time |
| th_amount | DECIMAL | Amount |
| th_status | INT (FK) | Status |

---

### 1️⃣8️⃣ tb_payments
Payment records.

| Column | Type | Description |
|------|------|-------------|
| pay_id | INT (PK) | Payment ID |
| pay_user_id | INT (FK) | User |
| pay_machine_id | BIGINT (FK) | Machine |
| pay_total_amount | DECIMAL | Amount |
| pay_status | INT (FK) | Status |
| pay_transaction_reference | VARCHAR | Transaction ref |
| pay_created_at | TIMESTAMP | Created |
| pay_updated_at | TIMESTAMP | Updated |
| pay_remarks | TEXT | Notes |

---

### 1️⃣9️⃣ tb_payment_details
Item-wise payment breakup.

| Column | Type | Description |
|------|------|-------------|
| pdt_id | INT (PK) | Detail ID |
| pdt_pay_id | INT (FK) | Payment |
| pdt_prd_id | BIGINT (FK) | Product |
| pdt_quantity | INT | Quantity |
| pdt_unit_price | DECIMAL | Unit price |
| pdt_subtotal | DECIMAL | Subtotal |
| pdt_dispense_status | INT (FK) | Dispense status |
| pdt_dispensed_at | TIMESTAMP | Dispensed time |

---

## ✅ Notes
- `code_list` is a **central master table** for statuses, roles, types, categories.
- `person_master` is the **base identity table**.
- All transactional tables maintain **referential integrity** using foreign keys.

---

📌 **This file is copy-paste ready as `db-structure.md`**

