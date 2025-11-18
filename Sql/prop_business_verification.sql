create table if not exists prop_business_verification(
verification_id bigint not null,
onboarding_id bigint null,
verification_type varchar(255) null,
verification_status varchar(255) null,
verification_remarks varchar(255) null,
submitted_by varchar(255) null,
submitted_string varchar(255) null,
reviewed_by varchar(255) null,
reviewed_string varchar(255) null,
last_updated_by varchar(255) null,
last_updated_string varchar(255) null,
constraint prop_business_verification_pk primary key(verification_id));