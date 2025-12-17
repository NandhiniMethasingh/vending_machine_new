# 🧩 Vending Machine System — Database Structure 
# UPDATED DATABASE TABLES AND THEIR FIELDS:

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
person_org_id                   INT(11)      DEFAULT NULL
person_company_id               INT(11)      DEFAULT '0'
person_department_id            INT(11)      DEFAULT '0'
person_marital_status    INT(11)      DEFAULT NULL
person_user_id                  INT(11)      DEFAULT 0
person_occupation               VARCHAR(45)  DEFAULT NULL
person_image_path        VARCHAR(200) DEFAULT NULL
person_country_uid       VARCHAR(45)  DEFAULT NULL
person_created_at        DATETIME     DEFAULT CURRENT_TIMESTAMP
person_updated_on        DATETIME     DEFAULT UPDATED_TIMESTAMP


PK: person_id

FKs:

person_type → code_list.cl_id

person_sex → code_list.cl_id (if used as code)

person_active → code_list.cl_id (status codes)

person_organization_id → organization.org_id

person_user_id → tb_user.user_id (optional link — exists here because you provided user_id in person)

2) customer_master
cus_id                  INT(11) NOT NULL AUTO_INCREMENT
cus_person_id               INT(11) NOT NULL
cus_user_id             INT(11)      DEFAULT 0
cus_phone               VARCHAR(50) DEFAULT NULL
cus_email               VARCHAR(255) DEFAULT NULL
cus_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP
cus_updated_on     DATETIME DEFAULT UPDATED_TIMESTAMP


PK: cus_id

FK: cus_person_id → person_master.person_id

FK: cus_user_id → tb_user.user_id 

3) employee_master (replaced staff_master)
emp_person_id                INT(10) NOT NULL     -- PK, links to person_master.person_id
emp_type                    INT(2)  NOT NULL DEFAULT 0
emp_id                      INT(10) NOT NULL DEFAULT 0
emp_dept_id                     INT(11) NOT NULL
emp_user_id             INT(11)      DEFAULT 0
emp_grade                   INT(11) DEFAULT 0
emp_doj                     DATE DEFAULT NULL
emp_dol                     DATE DEFAULT NULL
emp_pay_mode                INT(11) DEFAULT 0
emp_med_nonmed              INT(11) DEFAULT 0
emp_pf_number               VARCHAR(300) DEFAULT NULL
emp_esi_number              VARCHAR(300) DEFAULT NULL
emp_performance_cycle           INT(11) DEFAULT 0
emp_currency_id                 INT(11) DEFAULT 0
emp_email                   TEXT DEFAULT NULL
emp_email_hostname          TEXT DEFAULT NULL
emp_email_password          VARCHAR(250) DEFAULT NULL
emp_notice_period           INT(11) DEFAULT 0
emp_pan_num                 VARCHAR(100) DEFAULT NULL
emp_uan_num                 VARCHAR(100) DEFAULT NULL
emp_leave_reason                INT(11) NOT NULL DEFAULT 0
emp_probation_period        TINYINT(1) DEFAULT 0
emp_probation_date          DATE DEFAULT NULL
emp_leave_en_id             INT(11) NOT NULL DEFAULT 0
emp_created_at         DATETIME DEFAULT CURRENT_TIMESTAMP
emp_updated_on         DATETIME DEFAULT UPDATED_TIMESTAMP


PK: emp_person_id

FKs:

emp_person_id → person_master.person_id

emp_dept_id → department.dept_id 

emp_type, emp_blood_group, emp_currency_id, emp_leave_reason, emp_pay_mode, emp_med_nonmed → code_list.cl_id (as code values)


4) tb_department

dept_id INT(11) NOT NULL AUTO_INCREMENT
dept_name VARCHAR(255) DEFAULT NULL
dept_code VARCHAR(100) DEFAULT NULL
dept_description VARCHAR(500) DEFAULT NULL
dept_head_person_id INT(11) DEFAULT NULL
dept_org_id INT(11) DEFAULT NULL
dept_created_at DATETIME DEFAULT CURRENT_TIMESTAMP
dept_updated_on DATETIME DEFAULT UPDATED_TIMESTAMP

PK: dept_id

FKs:
dept_head_person_id → person_master.person_id
dept_org_id → organization.org_id 

5) contact_details (replaced with cd_ fields)
cd_person_id          INT(10) NOT NULL DEFAULT 1000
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
cd_default            TINYINT(1) NOT NULL DEFAULT 0
cd_status            INT(11) DEFAULT 0
cd_phoneno           VARCHAR(20) DEFAULT NULL
cd_created_at   DATETIME DEFAULT CURRENT_TIMESTAMP
cd_updated_on   DATETIME DEFAULT UPDATED_TIMESTAMP


PK: cd_id

FKs:

cd_person_id → person_master.person_id

cd_state, cd_country, cd_status → code_list.cl_id

6) tb_user
user_id          INT(11) NOT NULL AUTO_INCREMENT
user_person_id   INT(11) NOT NULL
user_org_id      INT(11) DEFAULT NULL
user_cus_id      INT(11) NOT NULL
user_name        VARCHAR(255) DEFAULT NULL
user_email_id    VARCHAR(255) DEFAULT NULL
user_password    VARCHAR(255) DEFAULT NULL
user_status      INT(11) NOT NULL (from code list table)
user_created_at  DATETIME DEFAULT CURRENT_TIMESTAMP
user_updated_on  DATETIME DEFAULT UPDATED_TIMESTAMP


PK: user_id

FKs:

user_person_id → person_master.person_id

user_cus_id → customer_master.cus_id 

user_org_id → organization.org_id

Note: You earlier allowed carts/orders to reference tb_user.user_id; I kept that mapping. If you prefer carts/orders reference person_master.person_id instead, say so.

7) organization
org_id           INT(11) NOT NULL AUTO_INCREMENT
org_name         VARCHAR(255) DEFAULT NULL
org_loc_id       INT(11) DEFAULT NULL
org_created_at   DATETIME DEFAULT CURRENT_TIMESTAMP
org_updated_on   DATETIME DEFAULT UPDATED_TIMESTAMP


PK: org_id

FK: org_loc_id → location_master.loc_id (recommended) or → code_list.cl_id (if loc_name codes)

8) location_master
loc_id             INT(11) NOT NULL AUTO_INCREMENT
loc_name           INT(11) NOT NULL   -- references code_list.cl_id
location_created_at DATETIME DEFAULT CURRENT_TIMESTAMP
location_updated_on DATETIME DEFAULT UPDATED_TIMESTAMP


PK: loc_id

FK: loc_name → code_list.cl_id

9) code_list
cl_id         INT(11) NOT NULL AUTO_INCREMENT
cl_group      VARCHAR(255) DEFAULT NULL
cl_label      VARCHAR(255) DEFAULT NULL
cl_status     VARCHAR(50) DEFAULT NULL
cl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP
cl_updated_on DATETIME DEFAULT UPDATED_TIMESTAMP


PK: cl_id

Used widely for status/role/category codes.

10) tb_items
item_id             INT(11) NOT NULL AUTO_INCREMENT
item_rcm_id         INT(11) NOT NULL
item_name           VARCHAR(255) DEFAULT NULL
item_description    TEXT DEFAULT NULL
item_image_url      VARCHAR(1024) DEFAULT NULL
item_category       INT(11) DEFAULT NULL
item_created_at DATETIME DEFAULT CURRENT_TIMESTAMP
item_updated_on DATETIME DEFAULT UPDATED_TIMESTAMP


PK: item_id

FK:

 item_category → code_list.cl_id

 item_rcm_id → tb_rate_card_master.rcm_id


11) tb_vending_machines
mch_id               INT(11) NOT NULL AUTO_INCREMENT
mch_secret           VARCHAR(128) NOT NULL UNIQUE (used for individual machine identification from admin side)
mch_org_id           INT(11) NOT NULL
mch_loc_id           INT(11) NOT NULL
mch_location         VARCHAR(255) DEFAULT NULL
mch_status           INT(11) DEFAULT NULL
mch_last_restocked   DATETIME DEFAULT NULL
mch_last_maintained  DATETIME DEFAULT NULL
mch_created_at       DATETIME DEFAULT CURRENT_TIMESTAMP
mch_updated_on      DATETIME DEFAULT UPDATED_TIMESTAMP


PK: mch_id

FK:

 mch_status → code_list.cl_id

 mch_org_id → organization.org_id

 mch_loc_id → location_master.loc_id

12) tb_machine_slots
slt_id             INT(11) NOT NULL AUTO_INCREMENT
slt_machine_id     INT(11) NOT NULL
slt_item_id     INT(11) NOT NULL
slt_slot_number    INT NOT NULL
slt_quantity       INT NOT NULL
slt_max_capacity   INT NOT NULL
slt_rotations      INT DEFAULT 0
slt_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP
slt_updated_on     DATETIME DEFAULT UPDATED_TIMESTAMP


PK: slt_id

FKs:

slt_machine_id → tb_vending_machines.mch_id

slt_item_id → tb_items.item_id

13) tb_cart
crt_id              INT(11) NOT NULL AUTO_INCREMENT
crt_user_id         INT(11) NOT NULL
crt_machine_id      INT(11) NOT NULL
crt_total_quantity  INT DEFAULT 0
crt_total_amount    DECIMAL(10,2) DEFAULT 0.00
crt_status          INT DEFAULT 0
crt_created_at      DATETIME DEFAULT CURRENT_TIMESTAMP
crt_updated_on      DATETIME DEFAULT UPDATED_TIMESTAMP


PK: crt_id

FKs:

crt_user_id → tb_user.user_id (cart belongs to a login user)

crt_machine_id → tb_vending_machines.mch_id

crt_status → code_list.cl_id (checkout, pending)

14) tb_cart_items
cit_id             INT(11) NOT NULL AUTO_INCREMENT
cit_cart_id        INT(11) NOT NULL
cit_item_id     INT(11) NOT NULL
cit_quantity       INT NOT NULL
cit_total_amount   DECIMAL(10,2) DEFAULT 0.00
cit_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP
cit_updated_on     DATETIME DEFAULT UPDATED_TIMESTAMP


PK: cit_id

FKs:

cit_cart_id → tb_cart.crt_id

cit_item_id → tb_items.item_id

15) tb_orders
ord_id                 INT(11) NOT NULL AUTO_INCREMENT
ord_user_id            INT(11) NOT NULL
ord_machine_id         INT(11) NOT NULL
ord_cart_id            INT(11) DEFAULT NULL
ord_total_quantity     INT DEFAULT 0
ord_total_amount       DECIMAL(10,2) DEFAULT 0.00
ord_status             INT DEFAULT 0
ord_payment_reference  VARCHAR(255) DEFAULT NULL
ord_created_at         DATETIME DEFAULT CURRENT_TIMESTAMP
ord_updated_on        DATETIME DEFAULT UPDATED_TIMESTAMP


PK: ord_id

FKs:

ord_user_id → tb_user.user_id (or person_master.person_id if you prefer)

ord_machine_id → tb_vending_machines.mch_id

ord_cart_id → tb_cart.crt_id

ord_status → code_list.cl_id

16) tb_order_items
oit_id             INT(11) NOT NULL AUTO_INCREMENT
oit_order_id       INT(11) NOT NULL
oit_slot_id        INT(11) NOT NULL
oit_item_id        INT(11) NOT NULL   -- FK (PK from tb_items)
oit_item_status    INT(11) NOT NULL   --from cl_id (code list table)
oit_paid_status    INT(11) NOT NULL   --from cl_id (code list table)
oit_unit_price     DECIMAL(10,2) DEFAULT 0.00
oit_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP
oit_updated_on    DATETIME DEFAULT UPDATED_TIMESTAMP


PK: oit_id

FKs:

oit_order_id → tb_orders.ord_id

oit_slot_id → tb_machine_slots.slt_id

oit_item_id → tb_items.item_id

17) tb_dispense_logs
dsp_id             INT(11) NOT NULL AUTO_INCREMENT
dsp_order_id       INT(11) NOT NULL
dsp_slot_id        INT(11) NOT NULL
dsp_machine_id     INT(11) NOT NULL
dsp_quantity       INT NOT NULL
dsp_status         INT DEFAULT NULL
dsp_created_at      DATETIME DEFAULT CURRENT_TIMESTAMP
dsp_updated_on      DATETIME DEFAULT UPDATED_TIMESTAMP


PK: dsp_id

FKs:

dsp_order_id → tb_orders.ord_id

dsp_slot_id → tb_machine_slots.slt_id

dsp_machine_id → tb_vending_machines.mch_id

dsp_status → code_list.cl_id

18) tb_maintenance_logs
log_id             INT(11) NOT NULL AUTO_INCREMENT
log_machine_id     INT(11) NOT NULL
log_mechanic_id    INT(11) NOT NULL
log_issue          TEXT DEFAULT NULL
log_status         INT DEFAULT NULL
log_created_at     DATETIME DEFAULT CURRENT_TIMESTAMP
log_resolved_at    DATETIME DEFAULT NULL
log_updated_on     DATETIME DEFAULT UPDATED_TIMESTAMP


PK: log_id

FKs:

log_machine_id → tb_vending_machines.mch_id

log_mechanic_id → person_master.person_id

log_status → code_list.cl_id

19) tb_payments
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
pay_updated_on                DATETIME DEFAULT UPDATED_TIMESTAMP


PK: pay_id

FKs:

pay_user_id → tb_user.user_id (or person_master.person_id if you prefer)

pay_machine_id → tb_vending_machines.mch_id

pay_order_id → tb_orders.ord_id

pay_cart_id → tb_cart.crt_id

pay_status, pay_payment_mode → code_list.cl_id

20) tb_payment_details
pdt_id             INT(11) NOT NULL AUTO_INCREMENT
pdt_pay_id         INT(11) NOT NULL
pdt_item_id         INT(11) NOT NULL
pdt_quantity       INT NOT NULL
pdt_unit_price     DECIMAL(10,2) DEFAULT 0.00
pdt_subtotal       DECIMAL(10,2) DEFAULT 0.00
pdt_dispense_status INT DEFAULT NULL
pdt_dispensed_at    DATETIME DEFAULT NULL
pdt_created_at      DATETIME DEFAULT CURRENT_TIMESTAMP
pdt_updated_on      DATETIME DEFAULT UPDATED_TIMESTAMP



PK: pdt_id

FKs:

pdt_pay_id → tb_payments.pay_id

pdt_item_id → tb_items.item_id

pdt_dispense_status → code_list.cl_id

21) rate_card_master
rcm_id                     INT(11) NOT NULL   --PK
rcm_person_id              INT(11) NOT NULL
rcm_machine_id             INT(11) NOT NULL
rcm_item_id             INT(11) NOT NULL
rcm_item_price          DECIMAL(10,2) DEFAULT 0.00
rcm_tax_rate            DECIMAL(5,2)  NOT NULL
rcm_hsn                 VARCHAR(10) NOT NULL
igst_rate               DECIMAL(5,2)
igst_value              DECIMAL(10,2)
cgst_rate               DECIMAL(5,2)
cgst_value              DECIMAL(10,2)
sgst_rate               DECIMAL(5,2)
sgst_value              DECIMAL(10,2)
rcm_effective_price_from   DATE DEFAULT NULL
rcm_effective_price_to     DATE DEFAULT NULL
rcm_created_at             DATETIME DEFAULT CURRENT_TIMESTAMP
rcm_updated_on             DATETIME DEFAULT UPDATED_TIMESTAMP


PK: (none specified — if desired, use composite PK on (rcm_person_id, rcm_machine_id, rcm_product_id, rcm_effective_price_from))

FKs:

rcm_person_id → person_master.person_id

rcm_machine_id → tb_vending_machines.mch_id

rcm_item_id → tb_items.item_id
