# 🧩 Vending Machine System — Database Structure 


---

## 1. `person_master` — People registry

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `person_id` | INT | Unique person identifier | **PK** |
| `person_name` | VARCHAR | Person full name |  |
| `person_type` | INT | Role code (e.g., customer, staff) | **FK →** `code_list.cl_id` |
| `person_status` | INT | Status code (active, blocked, etc.) | **FK →** `code_list.cl_id` |
| `person_created_at` | DATETIME | Creation timestamp |  |
| `person_last_login` | DATETIME | Last login timestamp |  |

---

## 2. `customer_master` — Customer profile

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `cus_id` | INT | Customer identifier | **PK**, **FK →** `person_master.person_id` |
| `cus_gender` | VARCHAR | Gender value |  |
| `cus_dob` | DATE | Date of birth |  |

---

## 3. `staff_master` — Staff details

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `stf_id` | INT | Staff identifier | **PK**, **FK →** `person_master.person_id` |
| `stf_role` | INT | Staff role code | **FK →** `code_list.cl_id` |
| `stf_org_id` | INT | Organization assignment | **FK →** `organization.org_id` |
| `stf_gender` | VARCHAR | Gender value |  |
| `stf_dob` | DATE | Date of birth |  |

---

## 4. `contact_details` — Contact info per person

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `cnt_id` | INT | Contact record ID | **PK** |
| `cnt_person_id` | INT | Owner person | **FK →** `person_master.person_id` |
| `cnt_email` | VARCHAR | Email address |  |
| `cnt_phone` | VARCHAR | Phone number |  |

---

## 5. `tb_user` — Application credentials

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `user_id` | INT | User account ID | **PK** |
| `user_name` | VARCHAR | Login username |  |
| `user_email_id` | VARCHAR | Login useremail |  |
| `user_password` | VARCHAR | Password hash |  |
| `user_person_id` | INT | Linked person | **FK →** `person_master.person_id` |

---

## 6. `organization` — Organizations

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `org_id` | INT | Organization ID | **PK** |
| `org_name` | VARCHAR | Organization name |  |
| `org_place_id` | VARCHAR | Place / location identifier |  |

---

## 7. `code_list` — Lookup values

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `cl_id` | INT | Code ID | **PK** |
| `cl_group` | VARCHAR | Group/category |  |
| `cl_label` | VARCHAR | Display label |  |
| `cl_status` | VARCHAR | Status or active flag |  |

---

## 8. `tb_products` — Product catalog

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `prd_id` | INT | Product ID | **PK** |
| `prd_name` | VARCHAR | Product name |  |
| `prd_description` | TEXT | Description |  |
| `prd_image_url` | VARCHAR | Image URL |  |
| `prd_category` | INT | Category code | **FK →** `code_list.cl_id` |
| `prd_price` | DECIMAL | Base price (if stored globally) |  |

---

## 9. `tb_vending_machines` — Machines

| Column               | Suggested Type   | Description                          | Keys / Relations |
|----------------------|------------------|--------------------------------------|------------------|
| `mch_id`             | UUID             | Unique machine identifier            | **PK** |
| `mch_secret`         | VARCHAR(128)     | Permanent secure token for QR access | **UNIQUE** |
| `mch_location`       | VARCHAR(255)     | Physical installation location       |  |
| `mch_status`         | INT              | Status code (ACTIVE, OFFLINE, etc.)  | **FK →** `code_list.cl_id` |
| `mch_last_restocked` | DATETIME         | Last restock timestamp               |  |
| `mch_last_maintained`| DATETIME         | Last maintenance timestamp           |  |

---

## 10. `tb_machine_slots` — Slot inventory

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `slt_id` | INT | Slot ID | **PK** |
| `slt_machine_id` | INT | Parent machine | **FK →** `tb_vending_machines.mch_id` |
| `slt_product_id` | INT | Product stored | **FK →** `tb_products.prd_id` |
| `slt_slot_number` | INT | Physical slot number |  |
| `slt_quantity` | INT | Current stock |  |
| `slt_max_capacity` | INT | Maximum capacity |  |

---

## 11. `tb_cart` — Active cart per user/machine

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `crt_id` | INT | Cart ID | **PK** |
| `crt_user_id` | INT | Cart owner | **FK →** `person_master.person_id` |
| `crt_machine_id` | INT | Machine being used | **FK →** `tb_vending_machines.mch_id` |
| `crt_created_at` | DATETIME | Cart creation time |  |

---

## 12. `tb_cart_items` — Items inside carts

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `cit_id` | INT | Cart item ID | **PK** |
| `cit_cart_id` | INT | Parent cart | **FK →** `tb_cart.crt_id` |
| `cit_product_id` | INT | Product added | **FK →** `tb_products.prd_id` |
| `cit_quantity` | INT | Quantity added |  |
| `cit_total_amount` | DECIMAL | Line total amount |  |

---

## 13. `tb_orders` — Orders

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `ord_id` | INT | Order ID | **PK** |
| `ord_user_id` | INT | Ordering user | **FK →** `person_master.person_id` |
| `ord_machine_id` | INT | Machine dispensing | **FK →** `tb_vending_machines.mch_id` |
| `ord_total_amount` | DECIMAL | Total amount |  |
| `ord_status` | INT | Status code | **FK →** `code_list.cl_id` |
| `ord_payment_reference` | VARCHAR | Payment reference |  |
| `ord_created_at` | DATETIME | Order timestamp |  |

---

## 14. `tb_order_items` — Order line items

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `oit_id` | INT | Order item ID | **PK** |
| `oit_order_id` | INT | Parent order | **FK →** `tb_orders.ord_id` |
| `oit_slot_id` | INT | Dispensed from slot | **FK →** `tb_machine_slots.slt_id` |
| `oit_quantity` | INT | Quantity purchased |  |
| `oit_unit_price` | DECIMAL | Unit price at purchase |  |

---

## 15. `tb_dispense_logs` — Dispensing events

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `dsp_id` | INT | Dispense log ID | **PK** |
| `dsp_order_id` | INT | Related order | **FK →** `tb_orders.ord_id` |
| `dsp_slot_id` | INT | Slot used | **FK →** `tb_machine_slots.slt_id` |
| `dsp_machine_id` | INT | Machine involved | **FK →** `tb_vending_machines.mch_id` |
| `dsp_quantity` | INT | Quantity dispensed |  |
| `dsp_status` | INT | Hardware/flow status code | **FK →** `code_list.cl_id` |
| `dsp_timestamp` | DATETIME | Event time |  |

---

## 16. `tb_maintenance_logs` — Machine issue tracking

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `log_id` | INT | Maintenance log ID | **PK** |
| `log_machine_id` | INT | Machine with issue | **FK →** `tb_vending_machines.mch_id` |
| `log_mechanic_id` | INT | Assigned mechanic | **FK →** `person_master.person_id` |
| `log_issue` | TEXT | Issue description |  |
| `log_status` | INT | Status code | **FK →** `code_list.cl_id` |
| `log_created_at` | DATETIME | Reported at |  |
| `log_resolved_at` | DATETIME | Resolved at |  |

---

## 17. `tb_transaction_history` — Payment tracking

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `th_id` | INT | Transaction record ID | **PK** |
| `th_pay_id` | INT | Payment record ID | **FK→** `tb_payments.pay_id` |
| `th_order_id` | INT | Related order | **FK →** `tb_orders.ord_id` |
| `th_user_id` | INT | User who paid | **FK →** `person_master.person_id` |
| `th_time_of_transaction` | DATETIME | Transaction timestamp |  |
| `th_amount` | DECIMAL | Amount paid |  |
| `th_status` | INT | Result code | **FK →** `code_list.cl_id` |

---

## 18. `tb_payments` — Payment records

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `pay_id` | INT | Payment ID | **PK** |
| `pay_user_id` | INT | Payer | **FK →** `person_master.person_id` |
| `pay_machine_id` | INT | Machine associated | **FK →** `tb_vending_machines.mch_id` |
| `pay_total_amount` | DECIMAL | Total payment amount |  |
| `pay_status` | INT | Payment status code | **FK →** `code_list.cl_id` |
| `pay_transaction_reference` | VARCHAR | External reference |  |
| `pay_created_at` | DATETIME | Created at |  |
| `pay_updated_at` | DATETIME | Updated at |  |
| `pay_remarks` | TEXT | Notes/remarks |  |

---

## 19. `tb_payment_details` — Payment breakdown

| Column | Suggested Type | Description | Keys / Relations |
|--------|----------------|-------------|------------------|
| `pdt_id` | INT | Payment detail ID | **PK** |
| `pdt_pay_id` | INT | Parent payment | **FK →** `tb_payments.pay_id` |
| `pdt_prd_id` | INT | Product paid for | **FK →** `tb_products.prd_id` |
| `pdt_quantity` | INT | Quantity |  |
| `pdt_unit_price` | DECIMAL | Unit price |  |
| `pdt_subtotal` | DECIMAL | Line subtotal |  |
| `pdt_dispense_status` | INT | Dispense status code | **FK →** `code_list.cl_id` |
| `pdt_dispensed_at` | DATETIME | Dispensed timestamp |  |

---

## Schema overview (quick reference)

| Table | Purpose |
|-------|---------|
| `person_master` | Base people registry + type/status codes |
| `customer_master` | Customer-specific attributes |
| `staff_master` | Staff roles and organization links |
| `contact_details` | Email/phone per person |
| `tb_user` | Application login accounts |
| `organization` | Organization definitions |
| `code_list` | Lookup values for statuses/roles/categories |
| `tb_products` | Product catalog |
| `tb_vending_machines` | Machine definitions |
| `tb_machine_slots` | Slot inventory within machines |
| `tb_cart` | Active carts |
| `tb_cart_items` | Items inside carts |
| `tb_orders` | Orders created |
| `tb_order_items` | Items within orders |
| `tb_dispense_logs` | Dispensing events from hardware |
| `tb_maintenance_logs` | Machine issues and resolutions |
| `tb_transaction_history` | Payment transaction history |
| `tb_payments` | Payment records |
| `tb_payment_details` | Payment line items |
