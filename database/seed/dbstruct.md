<<<<<<< HEAD
1️⃣ tb_code_list
Field	Datatype
cl_id	INT (PK, AUTO_INCREMENT)
cl_group	VARCHAR(255)
cl_label	VARCHAR(255)
cl_status	VARCHAR(50)
cl_created_at	DATETIME
cl_updated_on	DATETIME
cl_timestamp	TIMESTAMP

2️⃣ tb_location_master
Field	Datatype
loc_id	INT (PK, AUTO_INCREMENT)
loc_name	INT (FK → tb_code_list.cl_id)
location_created_at	DATETIME
location_updated_on	DATETIME
location_timestamp	TIMESTAMP

3️⃣ tb_organization
Field	Datatype
org_id	INT (PK, AUTO_INCREMENT)
org_name	VARCHAR(255)
org_loc_id	INT (FK → tb_location_master.loc_id)
org_created_at	DATETIME
org_updated_on	DATETIME
org_timestamp	TIMESTAMP

4️⃣ tb_person_master
Field	Datatype
person_id	INT (PK, AUTO_INCREMENT)
person_type	INT (FK → tb_code_list.cl_id)
person_title	INT
person_fname	VARCHAR(100)
person_mname	VARCHAR(100)
person_lname	VARCHAR(100)
person_sex	INT (FK → tb_code_list.cl_id)
person_dob	DATE
person_uid	VARCHAR(40)
person_age	INT
person_active	INT (FK → tb_code_list.cl_id)
person_location	INT
person_company	INT
person_datereg	DATETIME
person_org_id	INT (FK → tb_organization.org_id)
person_company_id	INT
person_department_id	INT
person_image_path	VARCHAR(200)
person_country_uid	VARCHAR(45)
person_created_at	DATETIME
person_updated_on	DATETIME
person_timestamp	TIMESTAMP

5️⃣ tb_department
Field	Datatype
dept_id	INT (PK, AUTO_INCREMENT)
dept_name	VARCHAR(255)
dept_code	VARCHAR(100)
dept_description	VARCHAR(500)
dept_head_person_id	INT (FK → tb_person_master.person_id)
dept_org_id	INT (FK → tb_organization.org_id)
dept_created_at	DATETIME
dept_updated_on	DATETIME
dept_timestamp	TIMESTAMP

6️⃣ tb_employee_master
Field	Datatype
emp_id	VARCHAR(30) (PK)
emp_person_id	INT (FK → tb_person_master.person_id)
emp_type	INT (FK → tb_code_list.cl_id)
emp_grade	INT
emp_doj	DATE
emp_dol	DATE
emp_created_at	DATETIME
emp_updated_on	DATETIME
emp_timestamp	TIMESTAMP

7️⃣ tb_customer_master
Field	Datatype
cus_id	VARCHAR(30) (PK)
cus_person_id	INT (FK → tb_person_master.person_id)
cus_password	VARCHAR(255)
cus_mobile	VARCHAR(10)
cus_email	VARCHAR(255)
cus_created_at	DATETIME
cus_updated_on	DATETIME
cus_timestamp	TIMESTAMP

8️⃣ tb_user
Field	Datatype
user_id	INT (PK, AUTO_INCREMENT)
user_person_id	INT (FK → tb_person_master.person_id)
user_org_id	INT (FK → tb_organization.org_id)
user_name	VARCHAR(255)
user_email_id	VARCHAR(255)
user_password	VARCHAR(255)
user_status	INT (FK → tb_code_list.cl_id)
user_created_at	DATETIME
user_updated_on	DATETIME
user_timestamp	TIMESTAMP

9️⃣ tb_vending_machines
Field	Datatype
mch_id	INT (PK, AUTO_INCREMENT)
mch_serial_number	VARCHAR(128)
mch_org_id	INT (FK → tb_organization.org_id)
mch_status	INT (FK → tb_code_list.cl_id)
mch_last_restocked	TIMESTAMP
mch_last_maintained	TIMESTAMP
mch_vm_loc_id	INT (FK → tb_vm_location.vm_loc_id)
mch_created_at	DATETIME
mch_updated_on	DATETIME
mch_timestamp	TIMESTAMP

🔟 tb_vm_location
Field	Datatype
vm_loc_id	INT (PK, AUTO_INCREMENT)
vm_mch_id	INT (FK → tb_vending_machines.mch_id)
vm_loc_id_ref	INT (FK → tb_location_master.loc_id)
vm_date_of_installation	DATE
vm_date_of_removal	DATE
vm_loc_info	VARCHAR(255)
vm_created_at	DATETIME
vm_updated_on	DATETIME
vm_timestamp	TIMESTAMP

1️⃣1️⃣ tb_items
Field	Datatype
item_id	INT (PK, AUTO_INCREMENT)
item_name	VARCHAR(255)
item_description	TEXT
item_image_url	VARCHAR(1024)
item_category	INT (FK → tb_code_list.cl_id)
item_gst_percentage	DECIMAL(5,2)
item_hsn_code	VARCHAR(10)
item_tax_rate	DECIMAL(5,2)
item_created_at	DATETIME
item_updated_on	DATETIME
item_timestamp	TIMESTAMP

1️⃣2️⃣ tb_rate_card_master
Field	Datatype
rcm_id	INT (PK, AUTO_INCREMENT)
rcm_person_id	INT (FK → tb_person_master.person_id)
rcm_vending_machine_id	INT (FK → tb_vending_machines.mch_id)
rcm_item_id	INT (FK → tb_items.item_id)
rcm_loc_id	INT (FK → tb_location_master.loc_id)
rcm_item_price	DECIMAL(10,2)
rcm_effective_price_from	DATE
rcm_effective_price_to	DATE
rcm_created_at	DATETIME
rcm_updated_on	DATETIME
rcm_timestamp	TIMESTAMP

1️⃣3️⃣ tb_machine_slots
Field	Datatype
slt_id	INT (PK, AUTO_INCREMENT)
slt_vending_machine_id	INT (FK → tb_vending_machines.mch_id)
slt_slot_number	INT
slt_max_capacity	INT
slt_rotations	INT
slt_created_at	DATETIME
slt_updated_on	DATETIME
slt_timestamp	TIMESTAMP

1️⃣4️⃣ tb_vm_inventory_master
Field	Datatype
vmi_id	INT (PK, AUTO_INCREMENT)
vmi_slt_id	INT (FK → tb_machine_slots.slt_id)
vmi_slt_quantity	INT
vmi_vending_machine_id	INT (FK → tb_vending_machines.mch_id)
vmi_last_vending_date	DATETIME
vmi_last_loading_date	DATETIME
vmi_last_dispense_date	DATETIME

1️⃣5️⃣ tb_cart
Field	Datatype
crt_id	INT (PK, AUTO_INCREMENT)
crt_user_id	INT (FK → tb_user.user_id)
crt_machine_id	INT (FK → tb_vending_machines.mch_id)
crt_total_pieces	INT
crt_total_amount	DECIMAL(10,2)
crt_status	INT (FK → tb_code_list.cl_id)
crt_created_at	DATETIME
crt_updated_on	DATETIME
crt_timestamp	TIMESTAMP

1️⃣6️⃣ tb_cart_items
Field	Datatype
cit_id	INT (PK, AUTO_INCREMENT)
cit_cart_id	INT (FK → tb_cart.crt_id)
cit_item_id	INT (FK → tb_items.item_id)
cit_quantity	INT
cit_unit_price	DECIMAL(10,2)
cit_tax_rate	DECIMAL(5,2)
cit_total_amount	DECIMAL(10,2)
cit_created_at	DATETIME
cit_updated_on	DATETIME
cit_timestamp	TIMESTAMP

1️⃣7️⃣ tb_orders
Field	Datatype
ord_id	INT (PK, AUTO_INCREMENT)
ord_user_id	INT (FK → tb_user.user_id)
ord_machine_id	INT (FK → tb_vending_machines.mch_id)
ord_cart_id	INT (FK → tb_cart.crt_id)
ord_paid_status	INT
ord_total_quantity	INT
ord_total_amount	DECIMAL(10,2)
ord_status	INT (FK → tb_code_list.cl_id)
ord_payment_reference	VARCHAR(255)
ord_created_at	DATETIME
ord_updated_on	DATETIME
ord_timestamp	TIMESTAMP

1️⃣8️⃣ tb_order_items
Field	Datatype
oit_id	INT (PK, AUTO_INCREMENT)
oit_order_id	INT (FK → tb_orders.ord_id)
oit_slot_id	INT
oit_item_id	INT (FK → tb_items.item_id)
oit_item_status	INT (FK → tb_code_list.cl_id)
oit_unit_price	DECIMAL(10,2)
oit_total_quantity	INT
oit_total_amount	DECIMAL(10,2)
oit_created_at	DATETIME
oit_updated_on	DATETIME
oit_timestamp	TIMESTAMP

1️⃣9️⃣ tb_dispense_logs
Field	Datatype
dsp_id	INT (PK, AUTO_INCREMENT)
dsp_order_id	INT (FK → tb_orders.ord_id)
dsp_slot_id	INT
dsp_machine_id	INT (FK → tb_vending_machines.mch_id)
dsp_quantity	INT
dsp_status	INT (FK → tb_code_list.cl_id)
dsp_created_at	DATETIME
dsp_updated_on	DATETIME
dsp_timestamp	TIMESTAMP

2️⃣0️⃣ tb_maintenance_logs
Field	Datatype
log_id	INT (PK, AUTO_INCREMENT)
log_machine_id	INT (FK → tb_vending_machines.mch_id)
log_mechanic_id	INT (FK → tb_person_master.person_id)
log_issue	TEXT
log_status	INT (FK → tb_code_list.cl_id)
log_created_at	DATETIME
log_updated_on	DATETIME
log_timestamp	TIMESTAMP

2️⃣1️⃣ tb_payments
Field	Datatype
pay_id	INT (PK, AUTO_INCREMENT)
pay_user_id	INT (FK → tb_user.user_id)
pay_machine_id	INT (FK → tb_vending_machines.mch_id)
pay_order_id	INT (FK → tb_orders.ord_id)
pay_total_amount	DECIMAL(10,2)
pay_status	INT (FK → tb_code_list.cl_id)
pay_payment_mode	INT (FK → tb_code_list.cl_id)
pay_transaction_reference	VARCHAR(255)
pay_remarks	TEXT
pay_created_at	DATETIME
pay_updated_on	DATETIME
pay_timestamp	TIMESTAMP
=======
1. person_master

Fields:

person_id

person_name

person_type

person_status

person_gender

person_dob

person_created_at

person_last_login

person_organization_id

PK: person_id
FK: person_type → code_list.cl_id
FK: person_status → code_list.cl_id
FK: person_gender → code_list.cl_id
FK: person_organization_id → organization.org_id

2. customer_master

Fields:

cus_id

PK: cus_id
FK: cus_id → person_master.person_id

3. staff_master

Fields:

stf_id

stf_role

stf_org_id

PK: stf_id
FK: stf_id → person_master.person_id
FK: stf_role → code_list.cl_id
FK: stf_org_id → organization.org_id

4. contact_details

Fields:

cnt_id

cnt_person_id

cnt_email

cnt_phone

PK: cnt_id
FK: cnt_person_id → person_master.person_id

5. tb_user (NEW)

Fields:

user_id

user_name

user_password

user_person_id

PK: user_id
FK: user_person_id → person_master.person_id

6. organization

Fields:

org_id

org_name

org_place_id

PK: org_id

7. code_list

Fields:

cl_id

cl_group

cl_label

cl_status

PK: cl_id

8. tb_products

Fields:

prd_id

prd_name

prd_description

prd_image_url

prd_category

PK: prd_id
FK: prd_category → code_list.cl_id

9. tb_vending_machines

Fields:

mch_id

mch_location

mch_status

mch_last_restocked

mch_last_maintained

PK: mch_id
FK: mch_status → code_list.cl_id

10. tb_machine_slots

Fields:

slt_id

slt_machine_id

slt_product_id

slt_slot_number

slt_quantity

slt_max_capacity

slt_price

PK: slt_id
FK: slt_machine_id → tb_vending_machines.mch_id
FK: slt_product_id → tb_products.prd_id

11. tb_cart

Fields:

crt_id

crt_user_id

crt_machine_id

crt_created_at

PK: crt_id
FK: crt_user_id → person_master.person_id
FK: crt_machine_id → tb_vending_machines.mch_id

12. tb_cart_items

Fields:

cit_id

cit_cart_id

cit_slot_id

cit_quantity

cit_total_amount

PK: cit_id
FK: cit_cart_id → tb_cart.crt_id
FK: cit_slot_id → tb_machine_slots.slt_id

13. tb_orders

Fields:

ord_id

ord_user_id

ord_machine_id

ord_total_amount

ord_status

ord_payment_reference

ord_created_at

PK: ord_id
FK: ord_user_id → person_master.person_id
FK: ord_machine_id → tb_vending_machines.mch_id
FK: ord_status → code_list.cl_id

14. tb_order_items

Fields:

oit_id

oit_order_id

oit_slot_id

oit_quantity

oit_unit_price

PK: oit_id
FK: oit_order_id → tb_orders.ord_id
FK: oit_slot_id → tb_machine_slots.slt_id

15. tb_dispense_logs

Fields:

dsp_id

dsp_order_id

dsp_slot_id

dsp_quantity

dsp_status

dsp_timestamp

PK: dsp_id
FK: dsp_order_id → tb_orders.ord_id
FK: dsp_slot_id → tb_machine_slots.slt_id
FK: dsp_status → code_list.cl_id

16. tb_maintenance_logs

Fields:

log_id

log_machine_id

log_mechanic_id

log_issue

log_status

log_created_at

log_resolved_at

PK: log_id
FK: log_machine_id → tb_vending_machines.mch_id
FK: log_mechanic_id → person_master.person_id
FK: log_status → code_list.cl_id

17. tb_transaction_history

Fields:

th_id

th_order_id

th_user_id

th_time_of_transaction

th_amount

th_status

PK: th_id
FK: th_order_id → tb_orders.ord_id
FK: th_user_id → person_master.person_id
FK: th_status → code_list.cl_id

18. tb_payments

Fields:

pay_id

pay_user_id

pay_machine_id

pay_total_amount

pay_status

pay_transaction_reference

pay_created_at

pay_updated_at

pay_remarks

PK: pay_id
FK: pay_user_id → person_master.person_id
FK: pay_machine_id → tb_vending_machines.mch_id
FK: pay_status → code_list.cl_id

19. tb_payment_details

Fields:

pdt_id

pdt_pay_id

pdt_prd_id

pdt_quantity

pdt_unit_price

pdt_subtotal

pdt_dispense_status

pdt_dispensed_at

PK: pdt_id
FK: pdt_pay_id → tb_payments.pay_id
FK: pdt_prd_id → tb_products.prd_id
FK: pdt_dispense_status → code_list.cl_id
>>>>>>> b009eefdda304fcdfaf0429d423c19299db7a673
