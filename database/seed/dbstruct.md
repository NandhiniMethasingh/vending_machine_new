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
