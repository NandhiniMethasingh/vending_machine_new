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
