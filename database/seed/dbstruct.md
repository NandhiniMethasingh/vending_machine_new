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


UPDATED DATABASE TABLES AND THEIR FIELDS:

1) person_master
person_id                INT(11)      NOT NULL AUTO_INCREMENT
person_type              INT(11)      NOT NULL
person_title             INT(11)      NOT NULL DEFAULT 0
person_fname             VARCHAR(100) DEFAULT NULL
person_mname             VARCHAR(100) DEFAULT NULL
person_lname             VARCHAR(100) DEFAULT NULL
person_sex               INT(11)      NOT NULL DEFAULT 0
person_dob               DATE         DEFAULT NULL
person_uid               VARCHAR(40)  DEFAULT '0'
person_age               INT(11)      NOT NULL DEFAULT 0
person_active            INT(11)      NOT NULL DEFAULT 0
person_location          INT(11)      NOT NULL DEFAULT 0
person_company           INT(11)      NOT NULL DEFAULT 0
person_datereg           DATETIME     NOT NULL DEFAULT '0000-00-00 00:00:00'
org_id                   INT(11)      DEFAULT NULL
company_id               INT(11)      DEFAULT '0'
department_id            INT(11)      DEFAULT '0'
person_fat_hus_name      VARCHAR(25)  DEFAULT NULL
person_mot_wife_name     VARCHAR(25)  DEFAULT NULL
person_marital_status    INT(11)      DEFAULT NULL
user_id                  INT(11)      DEFAULT 0
person_language_known    TEXT
occupation               VARCHAR(45)  DEFAULT NULL
person_image_path        VARCHAR(200) DEFAULT NULL
person_country_uid       VARCHAR(45)  DEFAULT NULL
person_created_at        DATETIME     DEFAULT CURRENT_TIMESTAMP


PK: person_id

FKs:

person_type → code_list.cl_id

person_sex → code_list.cl_id (if used as code)

person_active → code_list.cl_id (status codes)

org_id → organization.org_id

user_id → tb_user.user_id (optional link — exists here because you provided user_id in person)

2) customer_master
cus_id                  INT(11) NOT NULL AUTO_INCREMENT
person_id               INT(11) NOT NULL
cus_phone               VARCHAR(50) DEFAULT NULL
cus_email               VARCHAR(255) DEFAULT NULL
customer_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP


PK: cus_id

FK: person_id → person_master.person_id

3) employee_master (replaced staff_master)
emp_personid                INT(10) NOT NULL     -- PK, links to person_master.person_id
emp_type                    INT(2)  NOT NULL DEFAULT 0
emp_id                      INT(10) NOT NULL DEFAULT 0
dept_id                     INT(11) NOT NULL
emp_grade                   INT(11) DEFAULT 0
emp_doj                     DATE DEFAULT NULL
blood_group                 INT(11) DEFAULT 0
person_edu_qualification    VARCHAR(200) DEFAULT NULL
person_tech_qualification   VARCHAR(200) DEFAULT NULL
emp_dol                     DATE DEFAULT NULL
emp_pay_mode                INT(11) DEFAULT 0
emp_med_nonmed              INT(11) DEFAULT 0
emp_pf_number               VARCHAR(300) DEFAULT NULL
emp_esi_number              VARCHAR(300) DEFAULT NULL
performance_cycle           INT(11) DEFAULT 0
currency_id                 INT(11) DEFAULT 0
emp_email                   TEXT DEFAULT NULL
emp_email_hostname          TEXT DEFAULT NULL
emp_email_password          VARCHAR(250) DEFAULT NULL
emp_notice_period           INT(11) DEFAULT 0
emp_pan_num                 VARCHAR(100) DEFAULT NULL
emp_uan_num                 VARCHAR(100) DEFAULT NULL
leave_reason                INT(11) NOT NULL DEFAULT 0
emp_probation_period        TINYINT(1) DEFAULT 0
emp_probation_date          DATE DEFAULT NULL
emp_leave_en_id             INT(11) NOT NULL DEFAULT 0
employee_created_at         DATETIME DEFAULT CURRENT_TIMESTAMP


PK: emp_personid

FKs:

emp_personid → person_master.person_id

dept_id → department.(your_column) (if you have a department table)

emp_type, blood_group, currency_id, leave_reason, emp_pay_mode, emp_med_nonmed → code_list.cl_id (as code values)

4) contact_details (replaced with cd_ fields)
cd_personid          INT(10) NOT NULL DEFAULT 1000
cd_no                VARCHAR(250) DEFAULT NULL
cd_mobile            VARCHAR(20) DEFAULT NULL
cd_streetname1       VARCHAR(100) DEFAULT '0'
cd_streetname2       VARCHAR(250) DEFAULT NULL
cd_streetname3       VARCHAR(100) DEFAULT NULL
cd_flatname          VARCHAR(50) DEFAULT NULL
ct_locality          VARCHAR(50) DEFAULT NULL
cd_city              VARCHAR(50) DEFAULT NULL
cd_state             INT(10) DEFAULT 0
cd_country           INT(10) DEFAULT 0
cd_pincode           INT(10) DEFAULT 0
cd_offphno           VARCHAR(50) DEFAULT NULL
cd_phno              VARCHAR(50) DEFAULT NULL
cd_emailid           VARCHAR(255) DEFAULT NULL
cd_id                INT(11) NOT NULL AUTO_INCREMENT  -- PK
cd_landmark          VARCHAR(20) DEFAULT NULL
cd_name              VARCHAR(20) DEFAULT NULL
cd_defult            TINYINT(1) NOT NULL DEFAULT 0
cd_status            INT(11) DEFAULT 0
cd_phoneno           VARCHAR(20) DEFAULT NULL
contact_created_at   DATETIME DEFAULT CURRENT_TIMESTAMP


PK: cd_id

FKs:

cd_personid → person_master.person_id

optional: cd_state, cd_country, cd_status → code_list.cl_id

5) tb_user
user_id          INT(11) NOT NULL AUTO_INCREMENT
user_name        VARCHAR(255) DEFAULT NULL
user_email_id    VARCHAR(255) DEFAULT NULL
user_password    VARCHAR(255) DEFAULT NULL
user_person_id   INT(11) NOT NULL
user_org_id      INT(11) DEFAULT NULL
user_created_at  DATETIME DEFAULT CURRENT_TIMESTAMP


PK: user_id

FKs:

user_person_id → person_master.person_id

user_org_id → organization.org_id

Note: You earlier allowed carts/orders to reference tb_user.user_id; I kept that mapping. If you prefer carts/orders reference person_master.person_id instead, say so.

6) organization
org_id           INT(11) NOT NULL AUTO_INCREMENT
org_name         VARCHAR(255) DEFAULT NULL
org_loc_id       INT(11) DEFAULT NULL
org_created_at   DATETIME DEFAULT CURRENT_TIMESTAMP


PK: org_id

FK: org_loc_id → location_master.loc_id (recommended) or → code_list.cl_id (if loc_name codes)

7) location_master
loc_id             INT(11) NOT NULL AUTO_INCREMENT
loc_name           INT(11) NOT NULL   -- references code_list.cl_id
location_created_at DATETIME DEFAULT CURRENT_TIMESTAMP


PK: loc_id

FK: loc_name → code_list.cl_id

8) code_list
cl_id         INT(11) NOT NULL AUTO_INCREMENT
cl_group      VARCHAR(255) DEFAULT NULL
cl_label      VARCHAR(255) DEFAULT NULL
cl_status     VARCHAR(50) DEFAULT NULL
cl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP


PK: cl_id

Used widely for status/role/category codes.

9) tb_products
prd_id             INT(11) NOT NULL AUTO_INCREMENT
prd_name           VARCHAR(255) DEFAULT NULL
prd_description    TEXT DEFAULT NULL
prd_image_url      VARCHAR(1024) DEFAULT NULL
prd_category       INT(11) DEFAULT NULL
prd_MRP            DECIMAL(10,2) DEFAULT 0.00
product_created_at DATETIME DEFAULT CURRENT_TIMESTAMP


PK: prd_id

FK: prd_category → code_list.cl_id

10) tb_vending_machines
mch_id               INT(11) NOT NULL AUTO_INCREMENT
mch_secret           VARCHAR(128) NOT NULL UNIQUE
mch_location         VARCHAR(255) DEFAULT NULL
mch_status           INT(11) DEFAULT NULL
mch_last_restocked   DATETIME DEFAULT NULL
mch_last_maintained  DATETIME DEFAULT NULL
mch_created_at       DATETIME DEFAULT CURRENT_TIMESTAMP


PK: mch_id

FK: mch_status → code_list.cl_id

11) tb_machine_slots
slt_id             INT(11) NOT NULL AUTO_INCREMENT
slt_machine_id     INT(11) NOT NULL
slt_product_id     INT(11) NOT NULL
slt_slot_number    INT NOT NULL
slt_quantity       INT NOT NULL
slt_max_capacity   INT NOT NULL
slt_rotations      INT DEFAULT 0
slt_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP


PK: slt_id

FKs:

slt_machine_id → tb_vending_machines.mch_id

slt_product_id → tb_products.prd_id

12) tb_cart
crt_id              INT(11) NOT NULL AUTO_INCREMENT
crt_user_id         INT(11) NOT NULL
crt_machine_id      INT(11) NOT NULL
crt_created_at      DATETIME DEFAULT CURRENT_TIMESTAMP
crt_total_quantity  INT DEFAULT 0
crt_total_amount    DECIMAL(10,2) DEFAULT 0.00
crt_status          INT DEFAULT 0


PK: crt_id

FKs:

crt_user_id → tb_user.user_id (cart belongs to a login user)

crt_machine_id → tb_vending_machines.mch_id

crt_status → code_list.cl_id (checkout, pending)

13) tb_cart_items
cit_id             INT(11) NOT NULL AUTO_INCREMENT
cit_cart_id        INT(11) NOT NULL
cit_product_id     INT(11) NOT NULL
cit_quantity       INT NOT NULL
cit_total_amount   DECIMAL(10,2) DEFAULT 0.00
cit_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP


PK: cit_id

FKs:

cit_cart_id → tb_cart.crt_id

cit_product_id → tb_products.prd_id

14) tb_orders
ord_id                 INT(11) NOT NULL AUTO_INCREMENT
ord_user_id            INT(11) NOT NULL
ord_machine_id         INT(11) NOT NULL
ord_cart_id            INT(11) DEFAULT NULL
ord_total_quantity     INT DEFAULT 0
ord_total_amount       DECIMAL(10,2) DEFAULT 0.00
ord_status             INT DEFAULT 0
ord_payment_reference  VARCHAR(255) DEFAULT NULL
ord_created_at         DATETIME DEFAULT CURRENT_TIMESTAMP


PK: ord_id

FKs:

ord_user_id → tb_user.user_id (or person_master.person_id if you prefer)

ord_machine_id → tb_vending_machines.mch_id

ord_cart_id → tb_cart.crt_id

ord_status → code_list.cl_id

15) tb_order_items
oit_id             INT(11) NOT NULL AUTO_INCREMENT
oit_order_id       INT(11) NOT NULL
oit_slot_id        INT(11) NOT NULL
oit_item_id        INT(11) NOT NULL   -- FK to future items table
oit_unit_price     DECIMAL(10,2) DEFAULT 0.00
oit_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP


PK: oit_id

FKs:

oit_order_id → tb_orders.ord_id

oit_slot_id → tb_machine_slots.slt_id

oit_item_id → items.item_id (future table you will provide)

16) tb_dispense_logs
dsp_id             INT(11) NOT NULL AUTO_INCREMENT
dsp_order_id       INT(11) NOT NULL
dsp_slot_id        INT(11) NOT NULL
dsp_machine_id     INT(11) NOT NULL
dsp_quantity       INT NOT NULL
dsp_status         INT DEFAULT NULL
dsp_timestamp      DATETIME DEFAULT CURRENT_TIMESTAMP


PK: dsp_id

FKs:

dsp_order_id → tb_orders.ord_id

dsp_slot_id → tb_machine_slots.slt_id

dsp_machine_id → tb_vending_machines.mch_id

dsp_status → code_list.cl_id

17) tb_maintenance_logs
log_id             INT(11) NOT NULL AUTO_INCREMENT
log_machine_id     INT(11) NOT NULL
log_mechanic_id    INT(11) NOT NULL
log_issue          TEXT DEFAULT NULL
log_status         INT DEFAULT NULL
log_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP
log_resolved_at    DATETIME DEFAULT NULL


PK: log_id

FKs:

log_machine_id → tb_vending_machines.mch_id

log_mechanic_id → person_master.person_id

log_status → code_list.cl_id

18) tb_payments
pay_id                        INT(11) NOT NULL AUTO_INCREMENT
pay_user_id                   INT(11) NOT NULL
pay_machine_id                INT(11) NOT NULL
pay_order_id                  INT(11) DEFAULT NULL
pay_cart_id                   INT(11) DEFAULT NULL
pay_total_amount              DECIMAL(10,2) DEFAULT 0.00
pay_status                    INT DEFAULT 0
pay_payment_mode              INT DEFAULT NULL
pay_payment_upi_mode          VARCHAR(255) DEFAULT NULL
pay_transaction_reference     VARCHAR(255) DEFAULT NULL
pay_remarks                   TEXT DEFAULT NULL
pay_created_at                DATETIME DEFAULT CURRENT_TIMESTAMP


PK: pay_id

FKs:

pay_user_id → tb_user.user_id (or person_master.person_id if you prefer)

pay_machine_id → tb_vending_machines.mch_id

pay_order_id → tb_orders.ord_id

pay_cart_id → tb_cart.crt_id

pay_status, pay_payment_mode → code_list.cl_id

19) tb_payment_details
pdt_id             INT(11) NOT NULL AUTO_INCREMENT
pdt_pay_id         INT(11) NOT NULL
pdt_prd_id         INT(11) NOT NULL
pdt_quantity       INT NOT NULL
pdt_unit_price     DECIMAL(10,2) DEFAULT 0.00
pdt_subtotal       DECIMAL(10,2) DEFAULT 0.00
pdt_dispense_status INT DEFAULT NULL
pdt_dispensed_at    DATETIME DEFAULT NULL
pdt_created_at      DATETIME DEFAULT CURRENT_TIMESTAMP


PK: pdt_id

FKs:

pdt_pay_id → tb_payments.pay_id

pdt_prd_id → tb_products.prd_id

pdt_dispense_status → code_list.cl_id

20) rate_card_master
rcm_person_id              INT(11) NOT NULL
rcm_machine_id             INT(11) NOT NULL
rcm_product_id             INT(11) NOT NULL
rcm_product_price          DECIMAL(10,2) DEFAULT 0.00
rcm_effective_price_from   DATE DEFAULT NULL
rcm_effective_price_to     DATE DEFAULT NULL
rcm_created_at             DATETIME DEFAULT CURRENT_TIMESTAMP


PK: (none specified — if desired, use composite PK on (rcm_person_id, rcm_machine_id, rcm_product_id, rcm_effective_price_from))

FKs:

rcm_person_id → person_master.person_id

rcm_machine_id → tb_vending_machines.mch_id

rcm_product_id → tb_products.prd_id
